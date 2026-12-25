# 力强二手交易平台 Android 端技术方案

> 版本：v1.0（2026-12-25）
> 输入基准：[力强二手交易平台-产品PSD文档.md](../力强二手交易平台-产品PSD文档.md) v1.0（22 个定稿页面 + 设计令牌 + 6.2 缺口清单）
> 范围：Android 端。模块划分、API 契约、设计令牌三部分为双端共享基准，iOS 方案后续直接复用第 4、7、8、13 节。

---

## 1. 方案概述

| 项目 | 结论 |
| --- | --- |
| 开发语言 | Kotlin 100%（不使用 Java / View 体系） |
| UI 框架 | Jetpack Compose + Material 3，100% 声明式 |
| 架构模式 | MVVM + 单向数据流（UDF），多模块（Multi-module） |
| 最低版本 | minSdk 26（Android 8.0，覆盖国内存量设备 99%+），targetSdk 当季最新 |
| 构建体系 | Gradle Kotlin DSL + Version Catalog |
| 关键约束 | 颜色一律引用设计令牌；页面/组件命名对应 PSD 第 4 节编号；P0 三项（商品详情、登录/注册、收银台）优先排期 |

**非目标**：后端实现（本方案只冻结 API 契约）、运营后台、iOS 端（另行出方案）。

---

## 2. 技术选型总览

版本信息核查日期 2026-12-25；除标注外，第三方库在脚手架阶段统一对齐最新稳定版并锁定进 Version Catalog。

| 领域 | 选型 | 说明 |
| --- | --- | --- |
| 语言 / 编译 | Kotlin 2.4.21 | K2 编译器；Compose Compiler 已内置于 Kotlin（Gradle 插件 `org.jetbrains.kotlin.plugin.compose`） |
| UI | Jetpack Compose（BOM 2026.12.00）+ Material 3 | 定制 `ColorScheme` 映射设计令牌，禁用 Material 默认紫 |
| 异步 | Coroutines + Flow | ViewModel 层统一 StateFlow 承载 UI 状态 |
| DI | Hilt（KSP） | KAPT 已废弃，全部走 KSP |
| 网络 | Retrofit + OkHttp + Kotlinx Serialization | JSON 序列化统一 Kotlinx，DTO 与 core-model 显式分离 |
| 分页 | Paging3 + RemoteMediator | 首页瀑布流、搜索、订单列表、消息列表统一该模式 |
| 本地存储 | Room + DataStore | Room 做业务缓存；DataStore Preferences 存偏好；DataStore 存会话令牌 |
| 图片 | Coil 3 | Compose 一等支持，配合 OkHttp 共享网络栈与缓存 |
| 导航 | Navigation Compose 类型安全路由 | `@Serializable` Route 定义，深链/App Links 同源 |
| 音视频 | CameraX + Media3 | 扫码、拍照搜图、发布拍摄、语音消息录制播放 |
| 推送 | FCM（海外）+ 国内厂商通道聚合 | 国内 GMS 不可用，厂商通道（华为/小米/OPPO/vivo/荣耀）必接 |
| 支付 | 支付宝 SDK + 微信支付 SDK | 收银台为 P0 缺口，本方案先冻结契约与页面占位 |
| 定位 | 高德 Android SDK | 附近商品/鱼塘距离展示，合规最小化申请 |

---

## 3. 应用架构

### 3.1 模块划分（与 PSD 模块一一对应）

```
:app                     壳模块：Application、导航装配、全局初始化
:feature:discovery       首页 A/B、搜索结果、鱼塘、商品详情（P0 新增）
:feature:selling         发布入口弹窗、创建商品表单、价格设置
:feature:messaging       消息中心、聊天详情
:feature:transaction     确认订单、地址管理、订单列表、订单详情（双态）
:feature:review          发表评价、评价成功
:feature:seller          我发布的、降价弹窗
:feature:profile         个人中心、芝麻信用、编辑资料、账户设置
:feature:auth            登录/注册（P0 新增）
:feature:payment         收银台、支付结果页（P0 新增）
:core:ui                 设计系统：Theme、令牌、全局组件、图标
:core:network            Retrofit/OkHttp 装配、鉴权拦截器、错误规范化
:core:database           Room 数据库、DAO、实体
:core:data               Repository 实现、DTO→领域模型映射
:core:model              纯 Kotlin 领域模型（不依赖任何框架）
:core:common             工具、扩展、结果封装、dispatchers
```

依赖规则：`feature → core:data → core:model`；`core:ui`、`core:common` 可被所有模块依赖；feature 之间禁止直接依赖，跨模块跳转一律走导航路由 + 接口回调。`:app` 是唯一聚合点。

### 3.2 分层与数据流

每个 feature 内部固定四层：

```
Composable Screen ──> ViewModel(StateFlow<UiState>, onEvent) ──> UseCase ──> Repository ──> DataSource(Room / Remote / WS)
        ▲单向数据流：UiState 下发，UiEvent 上发
```

- **UiState**：不可变数据类，`StateFlow` 暴露，`combine` 聚合多个数据源；Loading/Error/Success 显式建模（sealed 或可空字段 + 状态枚举）。
- **UiEvent**：一次性事件走 Channel/SharedFlow（导航、Toast、弹窗）。
- **UseCase**：业务规则落点（如"擦亮次数每日上限"校验），可单元测试。
- **Repository**：数据唯一来源（SSOT），决定取网/取库/合并策略；DTO 在此映射为 `core:model`。

---

## 4. 设计系统落地（core:ui）

### 4.1 令牌映射

PSD 2.1 色彩令牌直接映射为 Compose `ColorScheme` 扩展字段，禁止散落硬编码：

| PSD 令牌 | 色值 | Compose 字段 | 用途 |
| --- | --- | --- | --- |
| Primary | `#FF1F7A` | `LiqiangColorScheme.primary` | 主按钮、价格、选中态、发送气泡、星级 |
| Secondary | `#F2C40D` | `liqiangSecondary` | 营销点缀（辅助，不主导） |
| Neutral | `#0F172A` | `liqiangNeutral` | 主文字、标题 |
| Accent | `#FF69B4` | `liqiangAccent` | 浅粉高亮、标签背景、渐变过渡 |
| 背景 | 浅粉白渐变 | `liqiangGradientBackground` | 启动页、个人中心顶部 |

深色模式为 P3 事项：当前仅保证令牌结构可扩展（light scheme 先落地），不阻塞一期。

### 4.2 字体

- Display 用 **Plus Jakarta Sans**、正文用 **Manrope**。两者均上架 Google Fonts：优先使用 Compose 可下载字体（`GoogleFont` provider）减包体；国内网络环境不稳定，发布构建改为**打包字体文件**兜底。
- 重要：两款字体均无中文字形，中文一律回退 **Noto Sans SC（打包子集化）→ 系统 sans**，`fontFamily` 显式声明 fallback 链，避免部分设备衬线回退。

### 4.3 全局组件（core:ui 一次实现，全模块复用）

| 组件 | 对应 PSD 规范 | 要点 |
| --- | --- | --- |
| `LiqiangBottomBar` | 2.3 底部导航 | 5 项，中央"发布"圆形凸起实心粉，最强权重 |
| `ListingCard` | 2.3 商品卡片 | 瀑布流卡片：主图、标题、价格、头像+距离；不含信用徽章/划线原价 |
| `LiqiangButton`（Primary/Secondary/Danger） | 2.3 按钮体系 | 主=粉红实心满宽；次=描边/浅灰底；危险=退出登录 |
| `TrustBadge` | 2.3 信任标签 | 芝麻信用/平台验真/平台保障，多页面复用 |
| `ListingImageCarousel` | 商品详情 | 多图轮播 + 指示器（P0 页面用） |
| 骨架屏 / 空态 / 错误态 | 6.2 P3 | 一期即实现统一 `StateView`，各页接入 |

组件与 PSD 一致性用 **Paparazzi 截图测试**做回归（见第 11 节），像素级核对令牌。

---

## 5. 页面与导航注册表

命名遵循 AGENTS.md：组件/页面命名对应 PSD 第 4 节编号。路由用 `@Serializable` 对象定义，支持类型安全传参；下表"路由名"即 Route 对象名。

| PSD | Screen 类名 | 模块 | 路由 | 备注 |
| --- | --- | --- | --- | --- |
| 4.1 首页 A | `HomeDiscoveryScreen` | discovery | `Home` | ⭐ 主方案；瀑布流 |
| 4.2 首页 B | `HomeMinimalScreen` | discovery | `HomeMinimal` | 一期不实现，代码结构预留 |
| 4.3 搜索结果 | `SearchResultScreen` | discovery | `Search/{query}` | 筛选工具条 |
| 4.4 会玩/鱼塘 | `FishPondScreen` | discovery | `FishPond` | LBS |
| — 商品详情 | `ProductDetailScreen` | discovery | `Listing/{id}` | **P0 缺口**，见 6.2 |
| 4.5 发布弹窗 | `PostEntryOverlay` | selling | 底部导航内嵌 dialog | 毛玻璃背景 |
| 4.6 创建商品 | `CreateListingForm` | selling | `CreateListing` | 多图/视频、草稿 |
| 4.7 价格设置 | `SetPriceDetails` | selling | `SetPrice/{draftId}` | 大数字键盘 |
| 4.8 消息中心 | `MessageCenterScreen` | messaging | `Messages` | 分类图标 + 会话列表 |
| 4.9 聊天详情 | `ChatDetailScreen` | messaging | `Chat/{peerId}` | 商品悬浮卡片 |
| — 登录/注册 | `LoginRegisterScreen` | auth | `Login` | **P0 缺口**，见 6.3 |
| 4.10 确认订单 | `CheckoutConfirmation` | transaction | `Checkout/{listingId}` | |
| — 收银台 | `CashierScreen` | payment | `Cashier/{orderId}` | **P0 缺口**，见 6.6 |
| — 支付结果 | `PaymentResultScreen` | payment | `PaymentResult/{orderId}` | **P0 缺口** |
| 4.11 地址管理 | `AddressManagementScreen` | transaction | `Addresses` | |
| 4.12 订单列表 | `OrderListScreen` | transaction | `Orders?tab=` | 5 个状态标签 |
| 4.13 订单详情·待发货 | `OrderDetailPendingShipment` | transaction | `Order/{id}` | 粉色状态头 |
| 4.14 订单详情·已完成 | `OrderDetailCompleted` | transaction | `OrderCompleted/{id}` | 物流回顾 |
| 4.15 发表评价 | `PostReviewScreen` | review | `PostReview/{orderId}` | 三维度五星 |
| 4.16 评价成功 | `ReviewSuccessScreen` | review | `ReviewSuccess/{orderId}` | 猜你喜欢 |
| 4.17 我发布的 | `MyListingsManagement` | seller | `MyListings` | 擦亮/调价 |
| 4.18 降价弹窗 | `PriceReductionOverlay` | seller | 页面内 dialog | 半屏卡片 |
| 4.19 个人中心 | `ProfileCenterScreen` | profile | `Profile` | |
| 4.20 芝麻信用 | `SesameCreditScreen` | profile | `SesameCredit` | 仪表盘 |
| 4.21 编辑资料 | `EditProfileScreen` | profile | `EditProfile` | |
| 4.22 账户设置 | `AccountSettingsScreen` | profile | `Settings` | |

底部导航 4 个顶层目的地：首页 / 会玩 / 消息 / 我的；中央"+"不切换导航，弹出 `PostEntryOverlay`。

---

## 6. 核心链路技术方案

### 6.1 逛与搜（首页 / 搜索结果）

- 瀑布流用 `LazyVerticalStaggeredGrid`；数据走 `Pager`（pageSize 20）+ `RemoteMediator` 写入 Room，支持离线浏览与翻页去重。
- **扫码**：CameraX 预览 + ML Kit Barcode；**拍照搜图**：CameraX 拍照压缩后传后端图像检索接口，结果落 `SearchResultScreen`。
- 筛选（综合/最新/价格）以查询参数下发，服务端排序，本地不缓存筛选态以外逻辑。
- 距离展示：后端按经纬度返回米数，客户端格式化（<1km 显示"xxx m"，否则"x.x km"）。

### 6.2 商品详情（P0，设计稿缺失需先补）

技术侧先行冻结页面结构：图片轮播（`ListingImageCarousel`）→ 价格/成色/描述 → 卖家卡（芝麻信用）→ 底部"想要 + 立即购买"操作栏。"想要"走收藏接口（登录态拦截，未登录弹登录引导）。**依赖：PSD 6.2 P0 定稿稿**，技术方案不改设计。

### 6.3 登录/注册（P0）

- 主路径：手机号 + 短信验证码；二期可加运营商一键登录。
- 第三方：微信 OpenSDK、支付宝授权登录。首次第三方登录触发手机号绑定流程。
- 令牌：Access Token（短效）+ Refresh Token（长效），OkHttp `Authenticator` 自动刷新，并发请求经刷新锁合并；DataStore 加密存储。
- 合规：隐私政策同意前不初始化任何第三方 SDK，不发起任何网络请求（工信部硬性要求）。

### 6.4 发布流程

- 多图选择（系统 Photo Picker，免存储权限）；图片压缩（长边 1920、质量 85、HEIF 优先）；视频走 Media3 转码后分片上传，弱网断点续传。
- 草稿自动保存 Room（崩溃/切后台不丢稿），提交成功清草稿。
- 语音输入：系统 `SpeechRecognizer` 转写进描述框；需 RECORD_AUDIO 权限 + 拒绝引导。
- 价格设置页为独立路由，数字键盘自绘，回填创建表单草稿。

### 6.5 聊天（消息中心 / 聊天详情）

- 长连接：OkHttp WebSocket，协议见 7.2；应用前台连接、退后台由推送兜底，回前台增量拉取（`lastMessageId` 游标）。
- 消息落 Room 做本地会话列表与消息分页（Paging3），发送状态机：发送中/成功/失败重发。
- 语音消息：MediaRecorder AAC 录制（≤60s）→ 上传 → 气泡内 Media3 播放。
- 快捷回复语本地配置下发（远程配置）；聊天内商品悬浮卡片由会话创建时携带的 `listingId` 拉取缓存。

### 6.6 收银台与支付（P0）

交易状态机（客户端不推导状态，一律以服务端为准）：

```
下单 → 待付款 ──支付成功──> 待发货 ──卖家发货──> 待收货 ──买家确认收货──> 已完成
   └──超时/取消──> 已关闭      └──> 退款中 ──> 已退款（P1）
```

- 收银台：展示支付方式单选（支付宝/微信），点击拉起对应 SDK；App 内不接触账户明文信息。
- 结果确认双通道：SDK 同步回调（UI 乐观提示）+ 服务端异步通知驱动的订单轮询（1s×3、5s×3 退避），以服务端为准刷新。
- 支付结果页三态：成功（跳订单详情·待发货）、处理中、失败（重试/取消订单）。
- 前期依赖：支付商户资质申请周期长，**启动即并行办理**。

### 6.7 推送

- 国内厂商通道（华为/小米/OPPO/vivo/荣耀）逐一接入，FCM 仅海外构建启用；token 上报与消息分类（聊天/交易/活动）由后端路由。
- 通知点击按 payload `route` 字段直接导航到对应页面（聊天、订单详情等）；通知权限按系统版本动态申请。

### 6.8 芝麻信用

走支付宝授权（SDK `auth` 接口或 URL Scheme 唤起），授权码回传后端换取信用分；**需企业资质**，前端按接口契约预留 `SesameCreditScreen` 数据装配，未授权态展示引导。信用分展示与 PSD 4.20 仪表盘一致。

---

## 7. 网络与 API 契约（双端共享基准）

### 7.1 REST 概览（前缀 `/v1`，统一 JSON，鉴权 `Authorization: Bearer`）

| 域 | 端点（节选） |
| --- | --- |
| 认证 | `POST /auth/sms-code`、`POST /auth/login`、`POST /auth/refresh`、`POST /auth/logout`、第三方 `POST /auth/oauth/{wechat\|alipay}` |
| 商品 | `GET /listings`（feed）、`GET /search`（多维筛选）、`GET /listings/{id}`、`POST /listings`、`PUT /listings/{id}`、`POST /listings/{id}/boost`（擦亮）、`POST /listings/{id}/price` |
| 收藏 | `PUT /listings/{id}/favorite`、`GET /users/me/favorites` |
| 鱼塘 | `GET /ponds/nearby`、`GET /ponds/{id}/feed` |
| 订单 | `POST /orders`、`GET /orders?status=`、`GET /orders/{id}`、`POST /orders/{id}/confirm-receipt`、`POST /orders/{id}/cancel` |
| 支付 | `POST /payments/intent`（创建支付单）、`GET /payments/{id}/status` |
| 地址 | `GET/POST/PUT/DELETE /addresses`、`PUT /addresses/{id}/default` |
| 评价 | `POST /orders/{id}/review` |
| 文件 | `POST /files/upload-token`（直传对象存储）、`POST /files/commit` |
| 用户 | `GET /users/me`、`PUT /users/me`、`GET /users/me/stats` |

错误格式统一：`{ code, message, traceId }`；客户端按 code 分类（参数错误 / 未登录 / 风控 / 服务端）。

### 7.2 WebSocket 聊天协议

```
ws(s)://{host}/v1/ws?token=…
客户端 → { type:"msg.send", clientMsgId, toUserId, listingId?, content:{text|image|voice}, ts }
服务端 → { type:"msg.ack", clientMsgId, msgId, ts }
服务端 → { type:"msg.push", msgId, fromUserId, content, ts }
心跳：30s ping/pong；断线指数退避重连，恢复后 GET /messages?after={lastMsgId} 增量补齐
```

---

## 8. 本地数据与缓存

| 存储 | 内容 | 策略 |
| --- | --- | --- |
| Room | 商品 feed 缓存、订单、消息、会话、地址、我的发布、草稿 | feed 缓存随分页滚动自然滚动失效；订单/消息以服务端时间戳覆盖写；草稿用户手动删除 |
| DataStore | 会话令牌、隐私同意态、推送开关、缓存清理开关 | 敏感字段经 EncryptedFile/DataStore 加密 |
| Coil 磁盘缓存 | 商品图、头像 | 上限 256MB，LRU；`Settings` 页"清除缓存"一键清 |

缓存一致性原则：详情页强刷（网络优先展示缓存），feed 页缓存优先随后台静默刷新。

---

## 9. 安全与合规

- 网络：全链路 HTTPS + OkHttp 证书固定（pinner）；Release 构建禁明文流量（`usesCleartextTraffic=false`）。
- 存储：令牌与隐私字段走 Android Keystore 加密；日志禁打印敏感字段，Release 关闭 OkHttp 请求体日志。
- 加固与混淆：R8 全量混淆 + 资源压缩；Release 包启用签名校验。
- 隐私合规（工信部）：启动隐私弹窗未同意前零初始化（SDK 初始化统一走 `InitCoordinator`，按同意态编排）；权限最小化（相机/相册/定位/麦克风/通知各自在使用场景申请，附拒绝引导）；三方 SDK 清单随版本归档。
- 内容安全：发布图片/视频先审后发或同步机审，接口契约含审核状态字段。

---

## 10. 性能与质量

- 启动：SplashScreen API（与 PSD 3.2 启动页像素一致）；冷启动 < 2.5s（中端机）；Baseline Profiles 随版本迭代。
- 列表：瀑布流图片固定宽高比占位防跳动；`key` 稳定化；Heavy 操作全量 `Dispatchers.Default/IO` 切线程。
- 包体：AAB 发布；WebP 资源；字体子集化；按需 ABI。
- 监控：崩溃 + ANR（Firebase Crashlytics 或国内等价）+ 关键链路埋点（启动、发布成功率、支付成功率）。

---

## 11. 测试策略（对齐 AGENTS.md 两条主链路）

| 层 | 工具 | 覆盖点 |
| --- | --- | --- |
| 单元测试 | JUnit + Turbine + MockK | UseCase 规则、Repository 缓存策略、状态机流转 |
| Compose UI | `ui-test-junit4` | 关键页面渲染、交互（底部导航、发布表单校验） |
| 视觉回归 | Paparazzi | core:ui 组件 + 22 页截图基线，对照 PSD 像素回归 |
| E2E | Compose Test / Maestro | 买家动线（逛→搜→买→评）、卖家动线（发→管） |
| 契约 | 后端 OpenAPI 快照比对 | DTO 与 7.1 契约漂移告警 |

Mock 数据层贯穿前三层，UI 层不依赖真实后端即可开发（与后端并行）。

---

## 12. 工程化与发布

- Gradle Version Catalog 集中锁版本；模块化依赖方向用依赖约束插件静态检查（防 feature 互相引用）。
- 代码规范：ktlint + detekt 接入 CI 门禁；Conventional Commits 对齐仓库规范。
- CI 流水线：PR 触发 lint + 单测 + 截图测试；main 构建 debug/release 包并归档。
- 发布：Google Play（海外）+ 国内渠道；Release 签名走 Keystore 托管；灰度策略为先内部测试 → 20% 灰度 → 全量。

---

## 13. 里程碑建议

| 里程碑 | 周期 | 交付 | 对齐缺口 |
| --- | --- | --- | --- |
| M1 地基 | 第 1–2 周 | 脚手架、Version Catalog、`core:ui` 设计系统、CI | — |
| M2 P0 链路 | 第 3–5 周 | 登录/注册、商品详情、首页/搜索、确认订单+收银台+支付结果 | PSD 6.2 三项 P0 |
| M3 主链路 | 第 6–8 周 | 发布三页、消息中心+聊天、订单列表/详情、评价两页、个人中心四页 | 买家/卖家动线贯通 |
| M4 闭环与上线 | 第 9–10 周 | P1（待付款/待收货、确认收货、售后、我卖出的、我的收藏、钱包入口）、联调、灰度 | PSD 6.2 P1 批量 |
| M5+ 迭代 | 后续 | P2/P3 按需排期（分类消息、关注粉丝、深色模式等） | PSD 6.2 P2/P3 |

关键前置依赖（启动即办，周期不可压缩）：P0 商品详情设计稿定稿、后端 API 契约冻结、支付商户资质、推送厂商平台注册、芝麻信用企业资质。

---

## 14. 与 PSD 文档的一致性约定

- 任何页面实现以 PSD 第 4 节为准；实现中发现的走查偏差，**先更新 PSD 文档再改代码**。
- 颜色一律引用 `core:ui` 令牌；文案用简体中文并与文档措辞一致。
- 本方案变更同步更新 `力强二手交易平台-产品PSD文档.md` 第 6.2 节缺口状态（P0 三项完成即回填）。

# 力强 Android 端工程

对应 [android-technical-design.md](android-technical-design.md)（技术方案）与根目录 PSD 设计文档。当前为 **M1 框架骨架**：多模块结构、构建体系、设计系统、应用壳与 22 页路由全部就位，页面本体为占位实现，按里程碑（技术方案 §13）逐步填充。

## 环境要求

- JDK 17+（本机验证用 JDK 21）
- Android Studio 最新稳定版 + **SDK Platform 37.2**（compose-bom 2026.12 / Coil 3.7 要求 compileSdk ≥ 37.1；`local.properties` 已指向本机 SDK）
- 首次构建会自动下载 Gradle 9.7.1（wrapper）与依赖

## 常用命令

```bash
./gradlew :app:assembleDebug        # 组装 Debug 包
./gradlew testDebugUnitTest         # 单元测试（含 core:model 状态机用例）
./gradlew projects                  # 查看模块结构
```

## 模块结构（技术方案 §3.1）

| 模块 | 职责 |
| --- | --- |
| `:app` | 壳：Application、底部导航、导航装配 |
| `:core:ui` | 设计系统：色彩令牌 / 字体 / 底部导航、商品卡片、按钮、信任标签组件 |
| `:core:common` | Dispatcher 注入等通用能力 |
| `:core:model` | 纯 Kotlin 领域模型（Listing / Order / User / ChatMessage） |
| `:core:network` | Retrofit/OkHttp + 鉴权拦截器 + API 契约（DTO） |
| `:core:database` | Room：feed 缓存 + RemoteKey 表 |
| `:core:data` | Repository（SSOT）+ TokenStore（DataStore） |
| `:feature:*` | 9 个业务模块，页面与路由对应技术方案 §5 注册表 |

构建约定集中在 `build-logic/`（约定插件），版本统一锁定在 `gradle/libs.versions.toml`。

## 骨架边界（已知留白）

- 页面本体为占位（标注 `骨架占位`），M2/M3 按里程碑填充
- RemoteMediator、WebSocket、支付 SDK、推送、定位：接口与依赖已就位，链路 M2+ 接
- 字体文件（Plus Jakarta Sans / Manrope / Noto Sans SC 子集化）M2 打包接入
- Paparazzi 视觉回归、ktlint/detekt：技术方案 §11/§12，M2 引入；CI 基础工作流已就位（`.github/workflows/android-ci.yml`）

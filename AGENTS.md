# Repository Guidelines

## 项目概览

本仓库是"力强"二手交易平台（类闲鱼 C2C 社区）的设计与开发基准库，当前处于设计定稿阶段。唯一权威输入是 [力强二手交易平台-产品PSD文档.md](力强二手交易平台-产品PSD文档.md)（22 个定稿页面 + 设计令牌 + 缺口清单），后续前端代码必须严格对照该文档实现。

## 项目结构

- `力强二手交易平台-产品PSD文档.md` — 产品设计规范，任何设计变更需同步更新此文件
- `android/` — Android 端目录：`android-technical-design.md` 技术方案（技术栈、模块划分、API 契约、里程碑），后续安卓工程源码置于本目录
- `src/`（待建）— 前端源码，建议按文档模块划分：discovery / selling / messaging / transaction / profile
- `assets/`（待建）— 静态资源，图片与字体去重后存放
- 禁止提交 Stitch 导出的历史版本文件（黄色/英文版，见文档第 5.2 节）

## 构建与运行

尚无构建工具链。预览设计文档用任意 Markdown 阅读器即可。引入前端框架后在此补充命令，例如：

```bash
npm install      # 安装依赖
npm run dev      # 本地开发服务器
npm run build    # 生产构建
```

## 代码风格

- 2 空格缩进；UTF-8 编码；文件与目录名用 kebab-case
- 组件/页面命名对应 PSD 文档第 4 节编号（如 `CheckoutConfirmation`、`PostReviewScreen`）
- 颜色一律引用设计令牌（主色 `#FF1F7A`、次要色 `#F2C40D`、中性色 `#0F172A`、强调色 `#FF69B4`），禁止散落硬编码
- 字体：Display 用 Plus Jakarta Sans，正文用 Manrope；界面文案用简体中文并与文档措辞一致

## 测试

测试框架尚未引入。建立测试后在此补充运行命令与覆盖率门槛。页面级测试优先覆盖两条主链路：买家动线（逛 → 搜 → 买 → 评）与卖家动线（发 → 管）。

## 提交与 PR

仓库暂无提交历史，请采用 Conventional Commits：`feat:` / `fix:` / `docs:` / `style:` / `refactor:`，例如 `docs: 补充支付结果页设计规范`。PR 要求：说明变更动机，关联文档第 6.2 节缺口编号，涉及页面的变更需附截图。

## 协作者（Agent）提示

- 改动任何页面前，先读 PSD 文档对应模块；设计缺口以第 6.2 节为准，P0 三项（商品详情页、登录/注册、收银台）优先级最高
- 发现文档与实际实现不一致时，先更新文档再改代码


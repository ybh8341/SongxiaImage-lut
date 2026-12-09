# 松影 LUT

面向松下 LUMIX 相机的第三方 LUT 浏览、挑选与编辑工具。

**非官方项目，与 Panasonic 无任何关联。** 目录数据来自 LUMIX Lab 公开接口，本仓库不打包、不分发任何来自官方接口的 LUT 文件。
<p align="center">
  <a href="https://github.com/ybh8341/SongxiaImage-lut/releases/latest/download/LUT-1.3.0.apk">
    <img src="https://img.shields.io/badge/%E2%AC%87%20%E7%AB%8B%E5%8D%B3%E4%B8%8B%E8%BD%BD%20APK-v1.3.0%20%C2%B7%2023.4%20MiB-2E7D5B?style=for-the-badge&logo=android&logoColor=white" alt="下载 LUT-1.3.0.apk" height="44">
  </a>
</p>

## ⬇ 下载

| 版本 | 安装包 | 大小 | 适用 | 下载 |
|---|---|---|---|---|
| **1.3.0** | `LUT-1.3.0.apk` | 23.4 MiB | Android 8.0+ · arm64-v8a | **[⬇ 立即下载](https://github.com/ybh8341/SongxiaImage-lut/releases/latest/download/LUT-1.3.0.apk)**&#8203; |

> 上面的按钮和表格里的链接都走 `releases/latest/download`，永远指向最新一版，发新版后无需再改 README。
> 也可以在 [Releases 页面](https://github.com/ybh8341/SongxiaImage-lut/releases) 查看历史版本与更新说明。

---

## 功能

- LUMIX Lab 社区目录本地镜像（约 210 条），检索、筛选、排序全部在本地 SQL 完成
- 全文搜索：建议词 / 历史 / 热门词 / 结果分组
- 题材 · 格调 · 国家多维筛选，每项带实时分面计数
- 下载榜、详情弹层、样张前后滑动对比
- `.cube` 直连官方接口下载到 `下载/LUMIX_LUT/`
- 我的下载、收藏（愿望清单）
- 照片编辑器：调整 / HSL / 色调分离 / 色调曲线 / 裁剪 / 相框 / 双 LUT 叠加 / V-Log 解码 / 撤销重做 / 草稿续编
- 视频套 LUT + 变速转码导出

## 界面与交互

### 基本信息

| 项目 | 说明 |
|------|------|
| 包名 | `com.songying.lut` |
| 应用名 | 松影 LUT |
| 图标 | 深松绿底 + 三层塔松（矢量自绘） |

### 界面配色

全局固定浅色模式（不提供深色模式）；LUT 编辑器背景一并改为白色，图标按浅色调重绘，保持视觉统一。

### 底部导航

共 5 个 Tab：

- **探索**：浏览 LUT 库
- **热门**：热门排行
- **挑选**：精选内容
- **修改**：LUT 编辑器，可调整参数
- **我**：个人页面

### 国家名称

界面内国家 / 地区统一显示中文。

### 探索页首屏

精选 3 个栏目，各 6 枚，共 18 枚：

- 松下秋冬：6 款，横向滑动
- 人像专属：6 枚
- 电影感：6 枚

### 内置 LUT

打包两枚经典富士胶片模拟 LUT，固定在编辑器 LUT 列表顶部，优先展示、支持离线使用：

- Classic Chrome（经典 Chrome）
- Classic Negative（经典负片）

### 署名

在「我」页标注内容整理者，做归属与致谢。

## 构建

```bash
# 需要 JDK 17 与 Android SDK 34（platform 34 + build-tools 34.0.0）
export JAVA_HOME=/path/to/jdk-17
# local.properties 里写 sdk.dir=/path/to/Android/Sdk

./gradlew assembleRelease
# 产物：app/build/outputs/apk/release/app-release.apk
```

- `minSdk 26` / `targetSdk 34`，只打 `arm64-v8a`
- 编辑器需要 OpenGL ES 3.0；视频转码依赖 `ffmpeg-kit-min`（LGPL）

## 许可与归属

- 代码以 **MIT** 许可发布，完整条款见 `LICENSE`
- 仓库内非代码素材（富士 LUT、专题配图等）的来源与限制见 `NOTICE.md`
- 各 LUT 的版权归其创作者与 Panasonic 所有
- 内容整理：抖音 @秉 · B站 @影像奇点

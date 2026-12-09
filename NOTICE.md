# 第三方素材与授权说明

代码部分为 MIT（见 `LICENSE`），可以自由使用、修改、再发布。下面这些**不是代码**，来源与限制不同，公开发布前请逐项确认。

## 1. 富士胶片模拟 LUT（`app/src/main/assets/fuji/`）

| 文件 | 内容 |
|---|---|
| `classic_chrome_std.cube` | Fujifilm Classic Chrome 的第三方 `.cube` 转换（33³） |
| `classic_neg_std.cube` | Fujifilm Classic Neg 的第三方 `.cube` 转换（33³） |
| `cc_preview.jpg` / `nc_preview.jpg` | 用上述 `.cube` 套在自备样片上生成的效果缩略图 |

来源：用户自备文件，非 Fujifilm 官方发布，也不来自 LUMIX Lab 接口。
「Classic Chrome」「Classic Neg」是富士胶片（Fujifilm）的机型内置胶片模拟名称，相关名称与调色成果的权利归其所有。
仅供个人调色使用；**如需公开分发，请确认你对该 `.cube` 文件有再分发权，或将其从仓库中移除**。

## 2. 松下秋冬专题配图（`app/src/main/assets/season/`）

6 张 720×480 的 `jpg`，取自松下影像微信公众号 2026-11-26 推文
《秋冬专属LUT上新 | LUMIX×Viltrox上海快闪暨蓝鲸创作者活动》中每款 LUT 的「套用后」样张，
裁切、缩放后作为探索页卡片配图。

这些是 Panasonic 的市场宣传物料，**版权归 Panasonic 所有**，本仓库不因此获得任何授权。
自用、小范围分发一般不会被追究，但公开仓库 / 应用商店发布建议换成自己拍摄的样片。

对应关系（卡片 code → 文件）：

| 目录 code | 名称 | 文件 |
|---|---|---|
| `lut_0206` | SNOWGLOW | `snowglow.jpg` |
| `lut_0208` | 暖调淡青 | `warmturq.jpg` |
| `lut_0205` | AUTUMN DAWN 秋日清晨 | `autumn.jpg` |
| `lut_0209` | cp200 like | `cp200.jpg` |
| `lut_0207` | TXD GOLD AUTUMN 金秋 | `gold.jpg` |
| `lut_0210` | 经典逆光 | `backlight.jpg` |

## 3. 专题与文档配图

`app/src/main/assets/anniv25/`、`app/src/main/assets/songying/`、`docs/` 下的图片与
`lut_preview.jpg` 是本项目自带的素材，随代码一同以 MIT 提供。
其中专题翻拍样张与「松影俱乐部」相关素材的原始权利仍归 Panasonic，公开展示前请自行确认。

## 4. 目录数据

应用运行时不打包任何 LUMIX Lab 的 LUT 文件：目录元数据在首次启动时从公开接口同步到本地 SQLite，
`.cube` 下载始终直连官方地址。本仓库不含这些数据，也不含任何用户数据。

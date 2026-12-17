# my影视

基于开源项目 takagen99/Box（AGPL-3.0）修改的电视盒子影视播放器，改动清单见 NOTICE.md。

- 应用名：my影视，包名 `com.mengwei.tv`，版本 1.0.0
- 默认配置打包在 `app/src/main/assets/my/`：直播为自建聚合订阅 + EPG，点播为自建 JS spider + 公开授权样片片单，DoH 三家，解析留空；可在设置里更换接口。
- 云端编译：`.github/workflows/build-mytv.yml`（push 到 main 或手动触发），产出未签名 APK 到 Release v1.0.0，签名密钥不进仓库，本地签名后交付。

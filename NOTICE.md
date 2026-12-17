# NOTICE — my影视

「my影视」是基于开源项目 **takagen99/Box**（TVBoxOSC 的分支）修改的电视盒子影视播放器壳。

- 上游项目：takagen99/Box，HEAD `258a5fe`
- 上游许可证：AGPL-3.0（全文见 `LICENSE`，随源码保留）
- 本修改版遵循 AGPL-3.0：修改后的完整源码即本仓库，可自由获取、修改与再分发，再分发时须保留本说明与上游署名并同样以 AGPL-3.0 开源。

## 本修改版的改动清单

1. 应用名改为「my影视」，applicationId 改为 `com.mengwei.tv`，versionName 1.0.0 / versionCode 100，自有签名。
2. 默认接口地址（`strings.xml` 的 `app_source`）设为 `clan://localhost/my/config.json`，指向打包进 `assets/my/` 的自建默认配置：直播源为自建聚合订阅 + EPG，点播为自建 JS spider + 片单（公开授权样片），DoH 三家，解析留空。用户可在设置里更换接口。
3. `RemoteServer` 的 `/file/` 处理增加 assets 兜底：外部存储无此文件时从 APK assets 读取，使默认配置与 spider 随包可用。
4. 新增自建点播 spider（`assets/my/spider.js`，旧版 CatVod JS 规范）与片单（`assets/my/catalog.json`）。

除以上外，播放器、界面与源加载机制均为上游原有实现，版权归上游作者及各依赖库作者所有。

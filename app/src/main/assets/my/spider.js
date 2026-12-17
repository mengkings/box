// my影视自建点播源（Box/TVBoxOSC 旧版 CatVod JS Spider 规范）
// 数据来自 catalog.json（ext 传入其地址），只含公开授权样片，可自行往片单加片。
let catalogUrl = "";
let catalog = null;

function load() {
    if (!catalog) {
        let res = req(catalogUrl, {});
        catalog = JSON.parse(res.content);
    }
    return catalog;
}

function card(item) {
    return {
        vod_id: item.id,
        vod_name: item.name,
        vod_pic: item.pic || "",
        vod_remarks: item.remarks || "",
        vod_year: item.year || ""
    };
}

function page(items, pg) {
    let p = parseInt(pg) || 1;
    let limit = 20;
    let start = (p - 1) * limit;
    return JSON.stringify({
        page: p,
        pagecount: Math.max(1, Math.ceil(items.length / limit)),
        limit: limit,
        total: items.length,
        list: items.slice(start, start + limit)
    });
}

export default {
    init: function (cfg) {
        if (cfg && typeof cfg === "object") catalogUrl = (cfg.ext || "").trim();
        else catalogUrl = (cfg || "").trim();
        catalog = null;
    },
    home: function (filter) {
        let data = load();
        return JSON.stringify({class: data.categories || [], list: (data.items || []).map(card)});
    },
    homeVod: function () {
        let data = load();
        return JSON.stringify({list: (data.items || []).map(card)});
    },
    category: function (tid, pg, filter, extend) {
        let data = load();
        let items = (data.items || []).filter(function (item) {
            return !tid || item.category === tid;
        }).map(card);
        return page(items, pg);
    },
    detail: function (id) {
        let data = load();
        let list = [];
        (data.items || []).forEach(function (item) {
            if (item.id !== id) return;
            let cat = (data.categories || []).filter(function (c) { return c.type_id === item.category; })[0];
            let vod = card(item);
            vod.type_name = cat ? cat.type_name : "";
            vod.vod_content = item.desc || "";
            vod.vod_play_from = "my影视";
            vod.vod_play_url = "正片$" + item.url;
            list.push(vod);
        });
        return JSON.stringify({list: list});
    },
    search: function (key, quick, pg) {
        let data = load();
        let keyword = (key || "").toLowerCase();
        let items = (data.items || []).filter(function (item) {
            return item.name.toLowerCase().indexOf(keyword) >= 0;
        }).map(card);
        return page(items, pg || "1");
    },
    play: function (flag, id, flags) {
        return JSON.stringify({parse: 0, url: id});
    },
    sniffer: function () {
        return false;
    },
    isVideo: function (url) {
        return /\.(mp4|m3u8|mkv)(\?|$)/i.test(url || "");
    }
};

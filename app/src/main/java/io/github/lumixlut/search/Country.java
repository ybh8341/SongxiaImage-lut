package io.github.lumixlut.search;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * 国家代码 / 英文名 → 中文名。
 *
 * 【为什么需要这一层】
 * LUMIX Lab 的 country_code 是英文/国家码（从创作者 code 尾部或接口字段来，
 * 形如 ja / ireland / US）。界面上一堆 "JA · IRELAND" 对中文用户没有意义，
 * 2026-12 按要求在**展示层**翻成中文。
 *
 * 【约定】
 *   1. 只改显示。筛选、分面计数、SQL 的 WHERE country_code IN (...) 全部仍用原码，
 *      否则选了「日本」会查不到 —— 数据里存的是 JP。
 *   2. 查不到就原样返回，绝不编造。宁可显示 "ZZ" 也不要瞎猜成某个国家。
 *   3. 港澳台按中国表述：中国香港 / 中国澳门 / 中国台湾。
 */
public final class Country {

    /** 两位 ISO 码 + 少量三字母码（创作者 code 尾部也可能出现三字母） */
    private static final Map<String, String> CODES = new HashMap<>();
    /** 英文全名（小写、去空格/下划线后比对），如 ireland / unitedstates */
    private static final Map<String, String> NAMES = new HashMap<>();

    static {
        // —— 亚洲 ——
        put("cn", "中国");        put("chn", "中国");      put("china", "中国");
        put("jp", "日本");        put("jpn", "日本");      put("ja", "日本");
        put("japan", "日本");
        put("kr", "韩国");        put("kor", "韩国");      put("korea", "韩国");
        put("southkorea", "韩国");
        put("kp", "朝鲜");
        put("hk", "中国香港");    put("hkg", "中国香港");  put("hongkong", "中国香港");
        put("mo", "中国澳门");    put("macao", "中国澳门"); put("macau", "中国澳门");
        put("tw", "中国台湾");    put("twn", "中国台湾");  put("taiwan", "中国台湾");
        put("sg", "新加坡");      put("sgp", "新加坡");    put("singapore", "新加坡");
        put("my", "马来西亚");    put("mys", "马来西亚");  put("malaysia", "马来西亚");
        put("th", "泰国");        put("tha", "泰国");      put("thailand", "泰国");
        put("vn", "越南");        put("vnm", "越南");      put("vietnam", "越南");
        put("id", "印度尼西亚");  put("idn", "印度尼西亚"); put("indonesia", "印度尼西亚");
        put("ph", "菲律宾");      put("phl", "菲律宾");    put("philippines", "菲律宾");
        put("in", "印度");        put("ind", "印度");      put("india", "印度");
        put("pk", "巴基斯坦");    put("pakistan", "巴基斯坦");
        put("bd", "孟加拉国");    put("bangladesh", "孟加拉国");
        put("lk", "斯里兰卡");    put("srilanka", "斯里兰卡");
        put("np", "尼泊尔");      put("nepal", "尼泊尔");
        put("mm", "缅甸");        put("myanmar", "缅甸");
        put("kh", "柬埔寨");      put("cambodia", "柬埔寨");
        put("la", "老挝");        put("laos", "老挝");
        put("bn", "文莱");        put("brunei", "文莱");
        put("mn", "蒙古");        put("mongolia", "蒙古");
        put("kz", "哈萨克斯坦");  put("kazakhstan", "哈萨克斯坦");
        put("uz", "乌兹别克斯坦"); put("uzbekistan", "乌兹别克斯坦");
        put("ae", "阿联酋");      put("uae", "阿联酋");    put("unitedarabemirates", "阿联酋");
        put("sa", "沙特阿拉伯");  put("saudiarabia", "沙特阿拉伯");
        put("qa", "卡塔尔");      put("qatar", "卡塔尔");
        put("kw", "科威特");      put("kuwait", "科威特");
        put("bh", "巴林");        put("bahrain", "巴林");
        put("om", "阿曼");        put("oman", "阿曼");
        put("jo", "约旦");        put("jordan", "约旦");
        put("lb", "黎巴嫩");      put("lebanon", "黎巴嫩");
        put("il", "以色列");      put("israel", "以色列");
        put("tr", "土耳其");      put("tur", "土耳其");    put("turkey", "土耳其");
        put("ir", "伊朗");        put("iran", "伊朗");
        put("iq", "伊拉克");      put("iraq", "伊拉克");
        put("ge", "格鲁吉亚");    put("georgia", "格鲁吉亚");
        put("am", "亚美尼亚");    put("armenia", "亚美尼亚");
        put("az", "阿塞拜疆");    put("azerbaijan", "阿塞拜疆");

        // —— 欧洲 ——
        put("gb", "英国");        put("gbr", "英国");      put("uk", "英国");
        put("england", "英国");   put("scotland", "英国"); put("wales", "英国");
        put("unitedkingdom", "英国");
        put("ie", "爱尔兰");      put("irl", "爱尔兰");    put("ireland", "爱尔兰");
        put("fr", "法国");        put("fra", "法国");      put("france", "法国");
        put("de", "德国");        put("deu", "德国");      put("germany", "德国");
        put("it", "意大利");      put("ita", "意大利");    put("italy", "意大利");
        put("es", "西班牙");      put("esp", "西班牙");    put("spain", "西班牙");
        put("pt", "葡萄牙");      put("prt", "葡萄牙");    put("portugal", "葡萄牙");
        put("nl", "荷兰");        put("nld", "荷兰");      put("netherlands", "荷兰");
        put("holland", "荷兰");
        put("be", "比利时");      put("bel", "比利时");    put("belgium", "比利时");
        put("lu", "卢森堡");      put("luxembourg", "卢森堡");
        put("ch", "瑞士");        put("che", "瑞士");      put("switzerland", "瑞士");
        put("at", "奥地利");      put("aut", "奥地利");    put("austria", "奥地利");
        put("se", "瑞典");        put("swe", "瑞典");      put("sweden", "瑞典");
        put("no", "挪威");        put("nor", "挪威");      put("norway", "挪威");
        put("dk", "丹麦");        put("dnk", "丹麦");      put("denmark", "丹麦");
        put("fi", "芬兰");        put("fin", "芬兰");      put("finland", "芬兰");
        put("is", "冰岛");        put("isl", "冰岛");      put("iceland", "冰岛");
        put("pl", "波兰");        put("pol", "波兰");      put("poland", "波兰");
        put("cz", "捷克");        put("cze", "捷克");      put("czech", "捷克");
        put("czechia", "捷克");
        put("sk", "斯洛伐克");    put("svk", "斯洛伐克");  put("slovakia", "斯洛伐克");
        put("hu", "匈牙利");      put("hun", "匈牙利");    put("hungary", "匈牙利");
        put("ro", "罗马尼亚");    put("rou", "罗马尼亚");  put("romania", "罗马尼亚");
        put("bg", "保加利亚");    put("bgr", "保加利亚");  put("bulgaria", "保加利亚");
        put("gr", "希腊");        put("grc", "希腊");      put("greece", "希腊");
        put("hr", "克罗地亚");    put("hrv", "克罗地亚");  put("croatia", "克罗地亚");
        put("si", "斯洛文尼亚");  put("svn", "斯洛文尼亚"); put("slovenia", "斯洛文尼亚");
        put("rs", "塞尔维亚");    put("srb", "塞尔维亚");  put("serbia", "塞尔维亚");
        put("ba", "波黑");        put("bosnia", "波黑");
        put("me", "黑山");        put("montenegro", "黑山");
        put("mk", "北马其顿");    put("macedonia", "北马其顿");
        put("al", "阿尔巴尼亚");  put("albania", "阿尔巴尼亚");
        put("ee", "爱沙尼亚");    put("estonia", "爱沙尼亚");
        put("lv", "拉脱维亚");    put("latvia", "拉脱维亚");
        put("lt", "立陶宛");      put("lithuania", "立陶宛");
        put("by", "白俄罗斯");    put("belarus", "白俄罗斯");
        put("ua", "乌克兰");      put("ukr", "乌克兰");    put("ukraine", "乌克兰");
        put("ru", "俄罗斯");      put("rus", "俄罗斯");    put("russia", "俄罗斯");
        put("md", "摩尔多瓦");    put("moldova", "摩尔多瓦");
        put("mt", "马耳他");      put("malta", "马耳他");
        put("cy", "塞浦路斯");    put("cyprus", "塞浦路斯");

        // —— 北美洲 ——
        put("us", "美国");        put("usa", "美国");      put("unitedstates", "美国");
        put("unitedstatesofamerica", "美国");  put("america", "美国");
        put("ca", "加拿大");      put("can", "加拿大");    put("canada", "加拿大");
        put("mx", "墨西哥");      put("mex", "墨西哥");    put("mexico", "墨西哥");
        put("gt", "危地马拉");    put("guatemala", "危地马拉");
        put("cr", "哥斯达黎加");  put("costarica", "哥斯达黎加");
        put("pa", "巴拿马");      put("panama", "巴拿马");
        put("cu", "古巴");        put("cuba", "古巴");
        put("do", "多米尼加");    put("dominicanrepublic", "多米尼加");
        put("jm", "牙买加");      put("jamaica", "牙买加");
        put("pr", "波多黎各");    put("puertorico", "波多黎各");
        put("hn", "洪都拉斯");    put("honduras", "洪都拉斯");
        put("sv", "萨尔瓦多");    put("elsalvador", "萨尔瓦多");
        put("ni", "尼加拉瓜");    put("nicaragua", "尼加拉瓜");
        put("bs", "巴哈马");      put("bahamas", "巴哈马");
        put("bb", "巴巴多斯");    put("barbados", "巴巴多斯");

        // —— 南美洲 ——
        put("br", "巴西");        put("bra", "巴西");      put("brazil", "巴西");
        put("ar", "阿根廷");      put("arg", "阿根廷");    put("argentina", "阿根廷");
        put("cl", "智利");        put("chl", "智利");      put("chile", "智利");
        put("co", "哥伦比亚");    put("col", "哥伦比亚");  put("colombia", "哥伦比亚");
        put("pe", "秘鲁");        put("per", "秘鲁");      put("peru", "秘鲁");
        put("ve", "委内瑞拉");    put("venezuela", "委内瑞拉");
        put("ec", "厄瓜多尔");    put("ecuador", "厄瓜多尔");
        put("bo", "玻利维亚");    put("bolivia", "玻利维亚");
        put("py", "巴拉圭");      put("paraguay", "巴拉圭");
        put("uy", "乌拉圭");      put("uru", "乌拉圭");    put("uruguay", "乌拉圭");

        // —— 大洋洲 ——
        put("au", "澳大利亚");    put("aus", "澳大利亚");  put("australia", "澳大利亚");
        put("nz", "新西兰");      put("nzl", "新西兰");    put("newzealand", "新西兰");
        put("fj", "斐济");        put("fiji", "斐济");
        put("pg", "巴布亚新几内亚"); put("papuanewguinea", "巴布亚新几内亚");

        // —— 非洲 ——
        put("za", "南非");        put("zaf", "南非");      put("southafrica", "南非");
        put("eg", "埃及");        put("egy", "埃及");      put("egypt", "埃及");
        put("ma", "摩洛哥");      put("mar", "摩洛哥");    put("morocco", "摩洛哥");
        put("tn", "突尼斯");      put("tunisia", "突尼斯");
        put("dz", "阿尔及利亚");  put("algeria", "阿尔及利亚");
        put("ly", "利比亚");      put("libya", "利比亚");
        put("ng", "尼日利亚");    put("nga", "尼日利亚");  put("nigeria", "尼日利亚");
        put("ke", "肯尼亚");      put("ken", "肯尼亚");    put("kenya", "肯尼亚");
        put("tz", "坦桑尼亚");    put("tanzania", "坦桑尼亚");
        put("ug", "乌干达");      put("uganda", "乌干达");
        put("et", "埃塞俄比亚");  put("ethiopia", "埃塞俄比亚");
        put("gh", "加纳");        put("ghana", "加纳");
        put("sn", "塞内加尔");    put("senegal", "塞内加尔");
        put("cm", "喀麦隆");      put("cameroon", "喀麦隆");
        put("ci", "科特迪瓦");    put("ivorycoast", "科特迪瓦");
        put("zm", "赞比亚");      put("zambia", "赞比亚");
        put("zw", "津巴布韦");    put("zimbabwe", "津巴布韦");
        put("mz", "莫桑比克");    put("mozambique", "莫桑比克");
        put("ao", "安哥拉");      put("angola", "安哥拉");
        put("na", "纳米比亚");    put("namibia", "纳米比亚");
        put("bw", "博茨瓦纳");    put("botswana", "博茨瓦纳");
        put("mu", "毛里求斯");    put("mauritius", "毛里求斯");
        put("mg", "马达加斯加");  put("madagascar", "马达加斯加");
        put("rw", "卢旺达");      put("rwanda", "卢旺达");
        put("sd", "苏丹");        put("sudan", "苏丹");
    }

    private Country() {
    }

    private static void put(String key, String cn) {
        String k = norm(key);
        if (k.length() == 2) {
            CODES.put(k, cn);
        } else {
            NAMES.put(k, cn);
        }
    }

    /** 小写 + 去掉空格/下划线/连字符/点，便于匹配 "United States" / "united_states" */
    private static String norm(String s) {
        if (s == null) return "";
        return s.toLowerCase(Locale.US).replace(" ", "").replace("_", "")
                .replace("-", "").replace(".", "").trim();
    }

    /**
     * 原码 → 中文。查不到就原样返回（大写），不猜。
     */
    public static String cn(String code) {
        if (code == null) return "";
        String raw = code.trim();
        if (raw.isEmpty()) return "";
        String k = norm(raw);
        String byCode = CODES.get(k);
        if (byCode != null) return byCode;
        String byName = NAMES.get(k);
        if (byName != null) return byName;
        return raw.toUpperCase(Locale.US);
    }

    /** 一组国家码 → "日本、美国" 这样的中文串 */
    public static String join(List<String> codes, String sep) {
        if (codes == null || codes.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        for (String c : codes) {
            String cn = cn(c);
            if (cn.isEmpty()) continue;
            if (sb.length() > 0) sb.append(sep);
            sb.append(cn);
        }
        return sb.toString();
    }
}

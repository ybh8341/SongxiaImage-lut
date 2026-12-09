package io.github.lumixlut.search;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * 探索页的三个策展集：松下秋冬 6 款 / 人像专属 / 电影感。
 *
 * ## 为什么写死
 *
 * 服务端的 `photo_style` 是「照片格调」（STD / VLOG / PORT / NAT…），**不是题材**；
 * 目录里既没有「人像」「电影」这种维度，也没有「官方精选」标记。所以这三组是按
 * **官方简介文本 + 下载量**人工挑出来的，挑的理由写在下面对应处，不假装是服务端字段。
 *
 * 秋冬 6 款来自松下影像公众号的专题推文，`lut_0205`–`lut_0210` 正好是连续发布的一批。
 *
 * ## 兜底
 *
 * 卡片数据优先用本地库（能带上格调、国家、对比图）；库里还没有这条时，
 * 用这里存的字段现造一个 {@link Lut}，至少标题、作者、下载量、样张都在，
 * 点开详情仍能直接下载 —— 不会因为「没同步」「新加的条目」就整块空掉。
 */
public final class HomeSets {

    public static final class Item {
        public final String code;
        /** 卡片上显示的名字（秋冬那 6 枚用推文里的中文/混合写法，和用户看到的一致） */
        public final String title;
        public final String creator;
        public final int downloads;
        public final String thumb;
        /** 打包在 APK 里的配图（assets/…），为空表示走 {@link #thumb} 的线上样张 */
        public final String asset;
        /** 议程关键词，显示在卡片副标题上；为空沿用「格调 · 题材」 */
        public final String keywords;

        Item(String code, String title, String creator, int downloads, String thumb,
             String asset, String keywords) {
            this.code = code;
            this.title = title;
            this.creator = creator;
            this.downloads = downloads;
            this.thumb = thumb;
            this.asset = asset;
            this.keywords = keywords;
        }
    }

    private static Item it(String code, String title, String creator, int downloads) {
        return new Item(code, title, creator, downloads,
                "/lut/images/lut/" + code + "/after.jpg", "", "");
    }

    /** 带内置配图与关键词的一条（秋冬专题用）。 */
    private static Item it(String code, String title, String creator, int downloads,
                           String asset, String keywords) {
        return new Item(code, title, creator, downloads,
                "/lut/images/lut/" + code + "/after.jpg", asset, keywords);
    }

    /**
     * 松下秋冬专属 · 6 款。
     *
     * 顺序、名字、关键词都取自松下影像公众号 2026-11-26 的推文
     * 《秋冬专属LUT上新 | LUMIX×Viltrox上海快闪暨蓝鲸创作者活动》；
     * `lut_0205`–`lut_0210` 正好是那一次连续发布的一批。
     *
     * 配图是推文里每款 LUT 的 before/after 中的「after」那张，裁成 3:2 打进 assets
     * （推文原图每张只有 400~650px 宽，卡片显示宽度约 620px，放大 1.3~1.5 倍，属可接受）。
     * 之所以不用线上样张：推文这套图才是用户认得的图，线上那套是另一组实拍。
     */
    public static final List<Item> SEASON = Collections.unmodifiableList(Arrays.asList(
            it("lut_0206", "SNOWGLOW", "Plady", 6692,
                    "assets/season/snowglow.jpg", "冬日雪光 · 青蓝阴影 · 微暖亮部"),
            it("lut_0208", "暖调淡青", "德松", 6158,
                    "assets/season/warmturq.jpg", "暖调淡青 · 电影氛围 · 柔和亮部"),
            it("lut_0205", "AUTUMN DAWN 秋日清晨", "L的摄影小屋", 7039,
                    "assets/season/autumn.jpg", "秋日清晨 · 温暖清冷 · 中性色调"),
            it("lut_0209", "cp200 like", "忧郁的菠萝", 6811,
                    "assets/season/cp200.jpg", "Kodak ColorPlus 200 · 复古琥珀 · 人像肤色"),
            it("lut_0207", "TXD GOLD AUTUMN 金秋", "兔小呆", 10994,
                    "assets/season/gold.jpg", "暖调胶片 · 金秋 · 肤色偏暖"),
            it("lut_0210", "经典逆光", "注泫尚白", 4859,
                    "assets/season/backlight.jpg", "柯达胶片 · 暖色特调 · 逆光")
    ));

    /**
     * 人像专属。
     *
     * 入选理由（都出自官方简介原文）：
     * 春之肖像「对人物肤色相对友好」；薄荷「专为人像与绿植设计」；
     * 浅绿「精准保护肤色通透感，适用于人像」；冷绿「人像滤镜，肤色单独优化」；
     * 暖光「适合日常人像」；逆光 N「提亮人物肤色，建议逆光人像」。
     */
    public static final List<Item> PORTRAIT = Collections.unmodifiableList(Arrays.asList(
            it("lut_0057", "Spring Portrait", "波子", 28644),
            it("lut_0190", "Sunny Mint", "晴天", 28318),
            it("lut_0060", "Warming Light", "张恒1023", 156112),
            it("lut_0191", "Light Green", "晴天", 19630),
            it("lut_0059", "Cold Green", "波子", 18262),
            it("lut_0042", "Backlight-N", "LUMIX", 13507)
    ));

    /**
     * 电影感。
     *
     * 入选理由：Retrostyle709「电影风格的复古韵味」；Old Cinema「重现复古电影」；
     * Zell Am See「怀旧又现代的电影感」；RaG Film「电影模式 DR2 调色」；
     * Emerald CINEMA「类似电影般的视觉效果」；Filmmic「像老式一次性胶片」。
     */
    public static final List<Item> CINEMA = Collections.unmodifiableList(Arrays.asList(
            it("lut_0006", "Retrostyle709", "Kazoo", 93048),
            it("lut_0037", "Old Cinema-S", "LUMIX", 74060),
            it("lut_0180", "Zell Am See", "Daniel Kelemen", 71689),
            it("lut_0186", "RaG Film", "兔小呆", 53741),
            it("lut_0004", "Emerald CINEMA", "AKIYA", 23830),
            it("lut_0100", "Filmmic", "Matthew Dangyou", 21384)
    ));

    private HomeSets() {
    }

    /** 本地库优先，缺了用兜底字段现造一条。返回的 Lut 一定可用。 */
    public static Lut resolve(Store store, Item item) {
        Lut l = null;
        if (store != null) {
            try {
                l = store.byCode(item.code);
            } catch (Throwable ignored) {
                l = null;
            }
        }
        if (l != null && !l.code.isEmpty()) {
            // 秋冬那 6 枚的推文名和接口标题不完全一样，以推文为准，用户才对得上
            if (!item.title.isEmpty()) l.title = item.title;
            return l;
        }
        Lut f = new Lut();
        f.code = item.code;
        f.title = item.title;
        f.creatorName = item.creator;
        f.downloads = item.downloads;
        f.thumbPath = item.thumb;
        f.thumbAfter = item.thumb;
        return f;
    }

    public static List<Lut> resolveAll(Store store, List<Item> items) {
        List<Lut> out = new ArrayList<>(items.size());
        for (Item i : items) out.add(resolve(store, i));
        return out;
    }
}

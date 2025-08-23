package com.expedia.bookings.utils;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41081x;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeepLinkMarketingConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0004\"\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0004\"\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"DEEP_LINK_CAMPAIGN_ID_KEYS", "", "", "getDEEP_LINK_CAMPAIGN_ID_KEYS", "()Ljava/util/List;", "DEEP_LINK_SEO_REFERRERS", "getDEEP_LINK_SEO_REFERRERS", "DEEP_LINK_BRANDED_PAGES", "getDEEP_LINK_BRANDED_PAGES", "KNOWN_DEEP_LINK_MARKETING_ARGS", "", "getKNOWN_DEEP_LINK_MARKETING_ARGS", "()Ljava/util/Set;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DeepLinkMarketingConstantsKt {

    @NotNull
    private static final List<String> DEEP_LINK_CAMPAIGN_ID_KEYS = C41063f.m123530q("semcid", Constants.AFFILIATE_MDPCID_PARAM, "emlcid", "affcid", "olacid", "icmcid", "brandcid");

    @NotNull
    private static final List<String> DEEP_LINK_SEO_REFERRERS = C41063f.m123530q(OTVendorListMode.GOOGLE, "bing", "yahoo", "naver", "ask.com", "aol.co", "duckduckgo", "baidu", "webcrawler", "mywebsearch", "dogpile", "msn", "daum.net", "comcast.net", "docomo.ne.jp", "libero.it", "avg.com", "suche.web.de", "virgilio.it", "rakuten");

    @NotNull
    private static final List<String> DEEP_LINK_BRANDED_PAGES = C41063f.m123530q(MJExtensionShareKt.SHARE_PAGE_ID, "page.Hotels", "page.Cars", "page.Flights", "page.Packages", "page.Expedia-Holiday", "page.Short-Breaks", "last-minute", "page.Travel.Deals", "page.Activities", "bolt-on:flights:launch", "page.Cruise", "/deals", "/p/vacation-packages", "page.Cruises", "page.Deals", "page.Rewards", "groupon.tab", "/p/info-other/expedia-coupon.htm", "p/promos/expedia-summer", "page.domestic", "tools/itinerary", "p/promos/campaign", "rental-car");

    @NotNull
    private static final Set<String> KNOWN_DEEP_LINK_MARKETING_ARGS = C41081x.m123634j("affcid", "afflid", "brandcid", "emlcid", "emldtl", "icmcid", "icmdtl", Constants.AFFILIATE_MDPCID_PARAM, "mdpdtl", "olacid", "oladtl", "semcid", "semdtl", "kword", "gclid", "seocid", "pushcid", "rffrid");

    @NotNull
    public static final List<String> getDEEP_LINK_BRANDED_PAGES() {
        return DEEP_LINK_BRANDED_PAGES;
    }

    @NotNull
    public static final List<String> getDEEP_LINK_CAMPAIGN_ID_KEYS() {
        return DEEP_LINK_CAMPAIGN_ID_KEYS;
    }

    @NotNull
    public static final List<String> getDEEP_LINK_SEO_REFERRERS() {
        return DEEP_LINK_SEO_REFERRERS;
    }

    @NotNull
    public static final Set<String> getKNOWN_DEEP_LINK_MARKETING_ARGS() {
        return KNOWN_DEEP_LINK_MARKETING_ARGS;
    }
}

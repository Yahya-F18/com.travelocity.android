package com.expedia.bookings.utils;

import com.expedia.bookings.services.HTMLServices;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import zs3.InterfaceC88525o;

/* compiled from: SEOCIDProvider.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0010J*\u0010\u0017\u001a\r\u0012\t\u0012\u00070\n¢\u0006\u0002\b\u00160\u00152\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\"\u0010\u001e\u001a\u00020\n8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/utils/SEOCIDProvider;", "", "Lcom/expedia/bookings/services/HTMLServices;", "htmlServices", "Lcom/expedia/bookings/utils/HttpUrlParser;", "httpUrlParser", "<init>", "(Lcom/expedia/bookings/services/HTMLServices;Lcom/expedia/bookings/utils/HttpUrlParser;)V", "Lokhttp3/HttpUrl;", "url", "", "referrerUrl", "pageID", "buildSEOCID", "(Lokhttp3/HttpUrl;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getPageNameFromPageID", "(Ljava/lang/String;)Ljava/lang/String;", "pageName", "buildSEOCIDFromPageName", "extractedPageName", "getBrandedString", "Lws3/q;", "Lkotlin/jvm/internal/EnhancedNullability;", "getSEOCID", "(Lokhttp3/HttpUrl;Ljava/lang/String;)Lws3/q;", "", "isSEOReferrer", "(Ljava/lang/String;)Z", "Lcom/expedia/bookings/services/HTMLServices;", "Lcom/expedia/bookings/utils/HttpUrlParser;", "domain", "Ljava/lang/String;", "getDomain", "()Ljava/lang/String;", "setDomain", "(Ljava/lang/String;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SEOCIDProvider {
    public static final int $stable = 8;
    public String domain;

    @NotNull
    private final HTMLServices htmlServices;

    @NotNull
    private final HttpUrlParser httpUrlParser;

    public SEOCIDProvider(@NotNull HTMLServices htmlServices, @NotNull HttpUrlParser httpUrlParser) {
        Intrinsics.checkNotNullParameter(htmlServices, "htmlServices");
        Intrinsics.checkNotNullParameter(httpUrlParser, "httpUrlParser");
        this.htmlServices = htmlServices;
        this.httpUrlParser = httpUrlParser;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String buildSEOCID(HttpUrl url, String referrerUrl, String pageID) {
        return ((StringsKt.m130319d0(url.getUrl(), DeepLinkMarketingConstantsKt.getDEEP_LINK_CAMPAIGN_ID_KEYS(), 0, true, 2, null) == null) && isSEOReferrer(referrerUrl)) ? buildSEOCIDFromPageName(getPageNameFromPageID(pageID)) : "";
    }

    private final String buildSEOCIDFromPageName(String pageName) {
        if (StringsKt.m130339n0(pageName)) {
            return "";
        }
        return getBrandedString(pageName) + TypeaheadConstants.DOT_VALUE + getDomain() + ".PAGENAME." + pageName;
    }

    private final String getBrandedString(String extractedPageName) {
        Object next;
        Iterator<T> it = DeepLinkMarketingConstantsKt.getDEEP_LINK_BRANDED_PAGES().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C41405k.m130398A((String) next, extractedPageName, true)) {
                break;
            }
        }
        return next != null ? "B" : "U";
    }

    private final String getPageNameFromPageID(String pageID) {
        return StringsKt.m130338m1(pageID, ",", null, 2, null);
    }

    @NotNull
    public final String getDomain() {
        String str = this.domain;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("domain");
        return null;
    }

    @NotNull
    public final AbstractC80849q<String> getSEOCID(@NotNull final HttpUrl url, final String referrerUrl) {
        Intrinsics.checkNotNullParameter(url, "url");
        AbstractC80849q map = this.htmlServices.getPageIDHeader(url, referrerUrl).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.bookings.utils.SEOCIDProvider.getSEOCID.1
            @Override // zs3.InterfaceC88525o
            public final String apply(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return "";
            }
        }).map(new InterfaceC88525o() { // from class: com.expedia.bookings.utils.SEOCIDProvider.getSEOCID.2
            @Override // zs3.InterfaceC88525o
            public final String apply(String pageID) {
                Intrinsics.checkNotNullParameter(pageID, "pageID");
                return SEOCIDProvider.this.buildSEOCID(url, referrerUrl, pageID);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public final boolean isSEOReferrer(String referrerUrl) {
        String str;
        HttpUrlParser httpUrlParser = this.httpUrlParser;
        String str2 = "";
        if (referrerUrl == null) {
            referrerUrl = "";
        }
        HttpUrl httpUrl = httpUrlParser.parse(referrerUrl);
        if (httpUrl != null && (str = httpUrl.topPrivateDomain()) != null) {
            str2 = str;
        }
        setDomain(str2);
        return StringsKt.m130319d0(getDomain(), DeepLinkMarketingConstantsKt.getDEEP_LINK_SEO_REFERRERS(), 0, true, 2, null) != null;
    }

    public final void setDomain(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.domain = str;
    }
}

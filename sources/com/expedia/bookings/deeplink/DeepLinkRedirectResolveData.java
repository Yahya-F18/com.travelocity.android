package com.expedia.bookings.deeplink;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeepLinkRedirectResolveData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JG\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0013R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0013¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/DeepLinkRedirectResolveData;", "", "originalUrl", "Lokhttp3/HttpUrl;", "redirectedUrl", "urlToUse", "redirectionDuration", "", "isTimeOut", "", "isRedirect", "<init>", "(Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;DZZ)V", "getOriginalUrl", "()Lokhttp3/HttpUrl;", "getRedirectedUrl", "getUrlToUse", "getRedirectionDuration", "()D", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class DeepLinkRedirectResolveData {
    private final boolean isRedirect;
    private final boolean isTimeOut;

    @NotNull
    private final HttpUrl originalUrl;
    private final HttpUrl redirectedUrl;
    private final double redirectionDuration;

    @NotNull
    private final HttpUrl urlToUse;

    public DeepLinkRedirectResolveData(@NotNull HttpUrl originalUrl, HttpUrl httpUrl, @NotNull HttpUrl urlToUse, double d14, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
        Intrinsics.checkNotNullParameter(urlToUse, "urlToUse");
        this.originalUrl = originalUrl;
        this.redirectedUrl = httpUrl;
        this.urlToUse = urlToUse;
        this.redirectionDuration = d14;
        this.isTimeOut = z14;
        this.isRedirect = z15;
    }

    public static /* synthetic */ DeepLinkRedirectResolveData copy$default(DeepLinkRedirectResolveData deepLinkRedirectResolveData, HttpUrl httpUrl, HttpUrl httpUrl2, HttpUrl httpUrl3, double d14, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            httpUrl = deepLinkRedirectResolveData.originalUrl;
        }
        if ((i14 & 2) != 0) {
            httpUrl2 = deepLinkRedirectResolveData.redirectedUrl;
        }
        if ((i14 & 4) != 0) {
            httpUrl3 = deepLinkRedirectResolveData.urlToUse;
        }
        if ((i14 & 8) != 0) {
            d14 = deepLinkRedirectResolveData.redirectionDuration;
        }
        if ((i14 & 16) != 0) {
            z14 = deepLinkRedirectResolveData.isTimeOut;
        }
        if ((i14 & 32) != 0) {
            z15 = deepLinkRedirectResolveData.isRedirect;
        }
        double d15 = d14;
        HttpUrl httpUrl4 = httpUrl3;
        return deepLinkRedirectResolveData.copy(httpUrl, httpUrl2, httpUrl4, d15, z14, z15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final HttpUrl getOriginalUrl() {
        return this.originalUrl;
    }

    /* renamed from: component2, reason: from getter */
    public final HttpUrl getRedirectedUrl() {
        return this.redirectedUrl;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final HttpUrl getUrlToUse() {
        return this.urlToUse;
    }

    /* renamed from: component4, reason: from getter */
    public final double getRedirectionDuration() {
        return this.redirectionDuration;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsTimeOut() {
        return this.isTimeOut;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsRedirect() {
        return this.isRedirect;
    }

    @NotNull
    public final DeepLinkRedirectResolveData copy(@NotNull HttpUrl originalUrl, HttpUrl redirectedUrl, @NotNull HttpUrl urlToUse, double redirectionDuration, boolean isTimeOut, boolean isRedirect) {
        Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
        Intrinsics.checkNotNullParameter(urlToUse, "urlToUse");
        return new DeepLinkRedirectResolveData(originalUrl, redirectedUrl, urlToUse, redirectionDuration, isTimeOut, isRedirect);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeepLinkRedirectResolveData)) {
            return false;
        }
        DeepLinkRedirectResolveData deepLinkRedirectResolveData = (DeepLinkRedirectResolveData) other;
        return Intrinsics.m123810e(this.originalUrl, deepLinkRedirectResolveData.originalUrl) && Intrinsics.m123810e(this.redirectedUrl, deepLinkRedirectResolveData.redirectedUrl) && Intrinsics.m123810e(this.urlToUse, deepLinkRedirectResolveData.urlToUse) && Double.compare(this.redirectionDuration, deepLinkRedirectResolveData.redirectionDuration) == 0 && this.isTimeOut == deepLinkRedirectResolveData.isTimeOut && this.isRedirect == deepLinkRedirectResolveData.isRedirect;
    }

    @NotNull
    public final HttpUrl getOriginalUrl() {
        return this.originalUrl;
    }

    public final HttpUrl getRedirectedUrl() {
        return this.redirectedUrl;
    }

    public final double getRedirectionDuration() {
        return this.redirectionDuration;
    }

    @NotNull
    public final HttpUrl getUrlToUse() {
        return this.urlToUse;
    }

    public int hashCode() {
        int iHashCode = this.originalUrl.hashCode() * 31;
        HttpUrl httpUrl = this.redirectedUrl;
        return ((((((((iHashCode + (httpUrl == null ? 0 : httpUrl.hashCode())) * 31) + this.urlToUse.hashCode()) * 31) + Double.hashCode(this.redirectionDuration)) * 31) + Boolean.hashCode(this.isTimeOut)) * 31) + Boolean.hashCode(this.isRedirect);
    }

    public final boolean isRedirect() {
        return this.isRedirect;
    }

    public final boolean isTimeOut() {
        return this.isTimeOut;
    }

    @NotNull
    public String toString() {
        return "DeepLinkRedirectResolveData(originalUrl=" + this.originalUrl + ", redirectedUrl=" + this.redirectedUrl + ", urlToUse=" + this.urlToUse + ", redirectionDuration=" + this.redirectionDuration + ", isTimeOut=" + this.isTimeOut + ", isRedirect=" + this.isRedirect + ")";
    }
}

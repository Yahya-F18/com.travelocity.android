package com.expedia.bookings.androidcommon.socialshare.data;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.salesforce.marketingcloud.config.C20116a;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GrowthShareLogData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b.\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\rHÆ\u0003J\t\u00104\u001a\u00020\u000fHÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¿\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010;\u001a\u00020\u000f2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0018R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0018R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0018¨\u0006@"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/socialshare/data/GrowthShareLogData;", "", C20116a.f68531i, "", "screenType", C20314k.a.f69542n, "title", "brand", GrowthMobileProviderImpl.MESSAGE, "imageUrl", "urlParams", "mcicidParams", "deeplinkParams", "", "hasScreenshot", "", "lob", C20314k.a.f69530b, "siteId", "pos", "evaluatedBucketId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEndpoint", "()Ljava/lang/String;", "getScreenType", "getLocale", "getTitle", "getBrand", "getMessage", "getImageUrl", "getUrlParams", "getMcicidParams", "getDeeplinkParams", "()Ljava/util/Map;", "getHasScreenshot", "()Z", "getLob", "getPlatform", "getSiteId", "getPos", "getEvaluatedBucketId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class GrowthShareLogData {
    public static final int $stable = 8;

    @NotNull
    private final String brand;

    @NotNull
    private final Map<String, String> deeplinkParams;

    @NotNull
    private final String endpoint;
    private final String evaluatedBucketId;
    private final boolean hasScreenshot;

    @NotNull
    private final String imageUrl;

    @NotNull
    private final String lob;

    @NotNull
    private final String locale;
    private final String mcicidParams;
    private final String message;

    @NotNull
    private final String platform;

    @NotNull
    private final String pos;

    @NotNull
    private final String screenType;

    @NotNull
    private final String siteId;
    private final String title;
    private final String urlParams;

    public GrowthShareLogData(@NotNull String endpoint, @NotNull String screenType, @NotNull String locale, String str, @NotNull String brand, String str2, @NotNull String imageUrl, String str3, String str4, @NotNull Map<String, String> deeplinkParams, boolean z14, @NotNull String lob, @NotNull String platform, @NotNull String siteId, @NotNull String pos, String str5) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(deeplinkParams, "deeplinkParams");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(siteId, "siteId");
        Intrinsics.checkNotNullParameter(pos, "pos");
        this.endpoint = endpoint;
        this.screenType = screenType;
        this.locale = locale;
        this.title = str;
        this.brand = brand;
        this.message = str2;
        this.imageUrl = imageUrl;
        this.urlParams = str3;
        this.mcicidParams = str4;
        this.deeplinkParams = deeplinkParams;
        this.hasScreenshot = z14;
        this.lob = lob;
        this.platform = platform;
        this.siteId = siteId;
        this.pos = pos;
        this.evaluatedBucketId = str5;
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getEndpoint() {
        return this.endpoint;
    }

    @NotNull
    public final Map<String, String> component10() {
        return this.deeplinkParams;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getHasScreenshot() {
        return this.hasScreenshot;
    }

    @NotNull
    /* renamed from: component12, reason: from getter */
    public final String getLob() {
        return this.lob;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    @NotNull
    /* renamed from: component14, reason: from getter */
    public final String getSiteId() {
        return this.siteId;
    }

    @NotNull
    /* renamed from: component15, reason: from getter */
    public final String getPos() {
        return this.pos;
    }

    /* renamed from: component16, reason: from getter */
    public final String getEvaluatedBucketId() {
        return this.evaluatedBucketId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getScreenType() {
        return this.screenType;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    /* renamed from: component6, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* renamed from: component8, reason: from getter */
    public final String getUrlParams() {
        return this.urlParams;
    }

    /* renamed from: component9, reason: from getter */
    public final String getMcicidParams() {
        return this.mcicidParams;
    }

    @NotNull
    public final GrowthShareLogData copy(@NotNull String endpoint, @NotNull String screenType, @NotNull String locale, String title, @NotNull String brand, String message, @NotNull String imageUrl, String urlParams, String mcicidParams, @NotNull Map<String, String> deeplinkParams, boolean hasScreenshot, @NotNull String lob, @NotNull String platform, @NotNull String siteId, @NotNull String pos, String evaluatedBucketId) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(deeplinkParams, "deeplinkParams");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(siteId, "siteId");
        Intrinsics.checkNotNullParameter(pos, "pos");
        return new GrowthShareLogData(endpoint, screenType, locale, title, brand, message, imageUrl, urlParams, mcicidParams, deeplinkParams, hasScreenshot, lob, platform, siteId, pos, evaluatedBucketId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrowthShareLogData)) {
            return false;
        }
        GrowthShareLogData growthShareLogData = (GrowthShareLogData) other;
        return Intrinsics.m123810e(this.endpoint, growthShareLogData.endpoint) && Intrinsics.m123810e(this.screenType, growthShareLogData.screenType) && Intrinsics.m123810e(this.locale, growthShareLogData.locale) && Intrinsics.m123810e(this.title, growthShareLogData.title) && Intrinsics.m123810e(this.brand, growthShareLogData.brand) && Intrinsics.m123810e(this.message, growthShareLogData.message) && Intrinsics.m123810e(this.imageUrl, growthShareLogData.imageUrl) && Intrinsics.m123810e(this.urlParams, growthShareLogData.urlParams) && Intrinsics.m123810e(this.mcicidParams, growthShareLogData.mcicidParams) && Intrinsics.m123810e(this.deeplinkParams, growthShareLogData.deeplinkParams) && this.hasScreenshot == growthShareLogData.hasScreenshot && Intrinsics.m123810e(this.lob, growthShareLogData.lob) && Intrinsics.m123810e(this.platform, growthShareLogData.platform) && Intrinsics.m123810e(this.siteId, growthShareLogData.siteId) && Intrinsics.m123810e(this.pos, growthShareLogData.pos) && Intrinsics.m123810e(this.evaluatedBucketId, growthShareLogData.evaluatedBucketId);
    }

    @NotNull
    public final String getBrand() {
        return this.brand;
    }

    @NotNull
    public final Map<String, String> getDeeplinkParams() {
        return this.deeplinkParams;
    }

    @NotNull
    public final String getEndpoint() {
        return this.endpoint;
    }

    public final String getEvaluatedBucketId() {
        return this.evaluatedBucketId;
    }

    public final boolean getHasScreenshot() {
        return this.hasScreenshot;
    }

    @NotNull
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final String getLob() {
        return this.lob;
    }

    @NotNull
    public final String getLocale() {
        return this.locale;
    }

    public final String getMcicidParams() {
        return this.mcicidParams;
    }

    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getPlatform() {
        return this.platform;
    }

    @NotNull
    public final String getPos() {
        return this.pos;
    }

    @NotNull
    public final String getScreenType() {
        return this.screenType;
    }

    @NotNull
    public final String getSiteId() {
        return this.siteId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrlParams() {
        return this.urlParams;
    }

    public int hashCode() {
        int iHashCode = ((((this.endpoint.hashCode() * 31) + this.screenType.hashCode()) * 31) + this.locale.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.brand.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.imageUrl.hashCode()) * 31;
        String str3 = this.urlParams;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mcicidParams;
        int iHashCode5 = (((((((((((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.deeplinkParams.hashCode()) * 31) + Boolean.hashCode(this.hasScreenshot)) * 31) + this.lob.hashCode()) * 31) + this.platform.hashCode()) * 31) + this.siteId.hashCode()) * 31) + this.pos.hashCode()) * 31;
        String str5 = this.evaluatedBucketId;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GrowthShareLogData(endpoint=" + this.endpoint + ", screenType=" + this.screenType + ", locale=" + this.locale + ", title=" + this.title + ", brand=" + this.brand + ", message=" + this.message + ", imageUrl=" + this.imageUrl + ", urlParams=" + this.urlParams + ", mcicidParams=" + this.mcicidParams + ", deeplinkParams=" + this.deeplinkParams + ", hasScreenshot=" + this.hasScreenshot + ", lob=" + this.lob + ", platform=" + this.platform + ", siteId=" + this.siteId + ", pos=" + this.pos + ", evaluatedBucketId=" + this.evaluatedBucketId + ")";
    }
}

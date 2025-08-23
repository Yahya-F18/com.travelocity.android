package com.p063eg.clickstream;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Site.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B)\b\u0000\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ0\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m122960d2 = {"Lcom/eg/clickstream/Site;", "", "brand", "", "posId", "siteId", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getBrand", "()Ljava/lang/String;", "pointOfSale", "getPointOfSale", "getPosId", "getSiteId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/eg/clickstream/Site;", "equals", "", "other", "hashCode", "toString", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class Site {

    @NotNull
    private final String brand;
    private final String posId;
    private final Integer siteId;

    public Site() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ Site copy$default(Site site, String str, String str2, Integer num, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = site.brand;
        }
        if ((i14 & 2) != 0) {
            str2 = site.posId;
        }
        if ((i14 & 4) != 0) {
            num = site.siteId;
        }
        return site.copy(str, str2, num);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPosId() {
        return this.posId;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getSiteId() {
        return this.siteId;
    }

    @NotNull
    public final Site copy(@NotNull String brand, String posId, Integer siteId) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        return new Site(brand, posId, siteId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Site)) {
            return false;
        }
        Site site = (Site) other;
        return Intrinsics.m123810e(this.brand, site.brand) && Intrinsics.m123810e(this.posId, site.posId) && Intrinsics.m123810e(this.siteId, site.siteId);
    }

    @NotNull
    public final String getBrand() {
        return this.brand;
    }

    public final String getPointOfSale() {
        Site site$clickstream_sdk_android_release;
        String str;
        String str2 = this.posId;
        if (str2 != null) {
            return str2;
        }
        if (this.siteId == null || (site$clickstream_sdk_android_release = new ClickstreamSiteConfiguration().getSite$clickstream_sdk_android_release(this.siteId.intValue())) == null || (str = site$clickstream_sdk_android_release.posId) == null) {
            return null;
        }
        return str;
    }

    public final String getPosId() {
        return this.posId;
    }

    public final Integer getSiteId() {
        return this.siteId;
    }

    public int hashCode() {
        int iHashCode = this.brand.hashCode() * 31;
        String str = this.posId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.siteId;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Site(brand=" + this.brand + ", posId=" + this.posId + ", siteId=" + this.siteId + ")";
    }

    public Site(@NotNull String brand, String str, Integer num) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        this.brand = brand;
        this.posId = str;
        this.siteId = num;
    }

    public /* synthetic */ Site(String str, String str2, Integer num, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "Orbitz" : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : num);
    }
}

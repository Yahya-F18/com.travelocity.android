package com.p063eg.clickstream.api;

import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClickstreamEvent.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J7\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, m122960d2 = {"Lcom/eg/clickstream/api/PointOfSale;", "Ljava/io/Serializable;", "eg_pos_id", "", C20314k.a.f69542n, "site_currency_code", "eg_brand_name", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEg_brand_name", "()Ljava/lang/String;", "getEg_pos_id", "getLocale", "getSite_currency_code", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class PointOfSale implements Serializable {

    @NotNull
    private final String eg_brand_name;
    private final String eg_pos_id;
    private final String locale;
    private final String site_currency_code;

    public PointOfSale(String str, String str2, String str3, @NotNull String eg_brand_name) {
        Intrinsics.checkNotNullParameter(eg_brand_name, "eg_brand_name");
        this.eg_pos_id = str;
        this.locale = str2;
        this.site_currency_code = str3;
        this.eg_brand_name = eg_brand_name;
    }

    public static /* synthetic */ PointOfSale copy$default(PointOfSale pointOfSale, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = pointOfSale.eg_pos_id;
        }
        if ((i14 & 2) != 0) {
            str2 = pointOfSale.locale;
        }
        if ((i14 & 4) != 0) {
            str3 = pointOfSale.site_currency_code;
        }
        if ((i14 & 8) != 0) {
            str4 = pointOfSale.eg_brand_name;
        }
        return pointOfSale.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getEg_pos_id() {
        return this.eg_pos_id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSite_currency_code() {
        return this.site_currency_code;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getEg_brand_name() {
        return this.eg_brand_name;
    }

    @NotNull
    public final PointOfSale copy(String eg_pos_id, String locale, String site_currency_code, @NotNull String eg_brand_name) {
        Intrinsics.checkNotNullParameter(eg_brand_name, "eg_brand_name");
        return new PointOfSale(eg_pos_id, locale, site_currency_code, eg_brand_name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointOfSale)) {
            return false;
        }
        PointOfSale pointOfSale = (PointOfSale) other;
        return Intrinsics.m123810e(this.eg_pos_id, pointOfSale.eg_pos_id) && Intrinsics.m123810e(this.locale, pointOfSale.locale) && Intrinsics.m123810e(this.site_currency_code, pointOfSale.site_currency_code) && Intrinsics.m123810e(this.eg_brand_name, pointOfSale.eg_brand_name);
    }

    @NotNull
    public final String getEg_brand_name() {
        return this.eg_brand_name;
    }

    public final String getEg_pos_id() {
        return this.eg_pos_id;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final String getSite_currency_code() {
        return this.site_currency_code;
    }

    public int hashCode() {
        String str = this.eg_pos_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.locale;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.site_currency_code;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.eg_brand_name.hashCode();
    }

    @NotNull
    public String toString() {
        return "PointOfSale(eg_pos_id=" + this.eg_pos_id + ", locale=" + this.locale + ", site_currency_code=" + this.site_currency_code + ", eg_brand_name=" + this.eg_brand_name + ")";
    }
}

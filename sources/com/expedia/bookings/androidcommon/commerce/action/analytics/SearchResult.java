package com.expedia.bookings.androidcommon.commerce.action.analytics;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Analytics.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016JV\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/commerce/action/analytics/SearchResult;", "", "id", "", "name", AppsFlyerConstants.PRICE, "", "currency", "starRating", "distanceInMile", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Double;)V", "getId", "()Ljava/lang/String;", "getName", "getPrice", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getCurrency", "getStarRating", "getDistanceInMile", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Double;)Lcom/expedia/bookings/androidcommon/commerce/action/analytics/SearchResult;", "equals", "", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SearchResult {
    public static final int $stable = 0;
    private final String currency;
    private final Double distanceInMile;
    private final String id;
    private final String name;
    private final Float price;
    private final Float starRating;

    public SearchResult(String str, String str2, Float f14, String str3, Float f15, Double d14) {
        this.id = str;
        this.name = str2;
        this.price = f14;
        this.currency = str3;
        this.starRating = f15;
        this.distanceInMile = d14;
    }

    public static /* synthetic */ SearchResult copy$default(SearchResult searchResult, String str, String str2, Float f14, String str3, Float f15, Double d14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = searchResult.id;
        }
        if ((i14 & 2) != 0) {
            str2 = searchResult.name;
        }
        if ((i14 & 4) != 0) {
            f14 = searchResult.price;
        }
        if ((i14 & 8) != 0) {
            str3 = searchResult.currency;
        }
        if ((i14 & 16) != 0) {
            f15 = searchResult.starRating;
        }
        if ((i14 & 32) != 0) {
            d14 = searchResult.distanceInMile;
        }
        Float f16 = f15;
        Double d15 = d14;
        return searchResult.copy(str, str2, f14, str3, f16, d15);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final Float getPrice() {
        return this.price;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* renamed from: component5, reason: from getter */
    public final Float getStarRating() {
        return this.starRating;
    }

    /* renamed from: component6, reason: from getter */
    public final Double getDistanceInMile() {
        return this.distanceInMile;
    }

    @NotNull
    public final SearchResult copy(String id4, String name, Float price, String currency, Float starRating, Double distanceInMile) {
        return new SearchResult(id4, name, price, currency, starRating, distanceInMile);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchResult)) {
            return false;
        }
        SearchResult searchResult = (SearchResult) other;
        return Intrinsics.m123810e(this.id, searchResult.id) && Intrinsics.m123810e(this.name, searchResult.name) && Intrinsics.m123810e(this.price, searchResult.price) && Intrinsics.m123810e(this.currency, searchResult.currency) && Intrinsics.m123810e(this.starRating, searchResult.starRating) && Intrinsics.m123810e(this.distanceInMile, searchResult.distanceInMile);
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final Double getDistanceInMile() {
        return this.distanceInMile;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final Float getPrice() {
        return this.price;
    }

    public final Float getStarRating() {
        return this.starRating;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f14 = this.price;
        int iHashCode3 = (iHashCode2 + (f14 == null ? 0 : f14.hashCode())) * 31;
        String str3 = this.currency;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Float f15 = this.starRating;
        int iHashCode5 = (iHashCode4 + (f15 == null ? 0 : f15.hashCode())) * 31;
        Double d14 = this.distanceInMile;
        return iHashCode5 + (d14 != null ? d14.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SearchResult(id=" + this.id + ", name=" + this.name + ", price=" + this.price + ", currency=" + this.currency + ", starRating=" + this.starRating + ", distanceInMile=" + this.distanceInMile + ")";
    }
}

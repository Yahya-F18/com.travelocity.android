package com.expedia.bookings.androidcommon.commerce.action.analytics;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Analytics.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/commerce/action/analytics/SearchTrackingData;", "", "currency", "", "lowestPrice", "results", "", "Lcom/expedia/bookings/androidcommon/commerce/action/analytics/SearchResult;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getCurrency", "()Ljava/lang/String;", "getLowestPrice", "getResults", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SearchTrackingData {
    public static final int $stable = 8;
    private final String currency;
    private final String lowestPrice;

    @NotNull
    private final List<SearchResult> results;

    public SearchTrackingData(String str, String str2, @NotNull List<SearchResult> results) {
        Intrinsics.checkNotNullParameter(results, "results");
        this.currency = str;
        this.lowestPrice = str2;
        this.results = results;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchTrackingData copy$default(SearchTrackingData searchTrackingData, String str, String str2, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = searchTrackingData.currency;
        }
        if ((i14 & 2) != 0) {
            str2 = searchTrackingData.lowestPrice;
        }
        if ((i14 & 4) != 0) {
            list = searchTrackingData.results;
        }
        return searchTrackingData.copy(str, str2, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLowestPrice() {
        return this.lowestPrice;
    }

    @NotNull
    public final List<SearchResult> component3() {
        return this.results;
    }

    @NotNull
    public final SearchTrackingData copy(String currency, String lowestPrice, @NotNull List<SearchResult> results) {
        Intrinsics.checkNotNullParameter(results, "results");
        return new SearchTrackingData(currency, lowestPrice, results);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchTrackingData)) {
            return false;
        }
        SearchTrackingData searchTrackingData = (SearchTrackingData) other;
        return Intrinsics.m123810e(this.currency, searchTrackingData.currency) && Intrinsics.m123810e(this.lowestPrice, searchTrackingData.lowestPrice) && Intrinsics.m123810e(this.results, searchTrackingData.results);
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getLowestPrice() {
        return this.lowestPrice;
    }

    @NotNull
    public final List<SearchResult> getResults() {
        return this.results;
    }

    public int hashCode() {
        String str = this.currency;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.lowestPrice;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.results.hashCode();
    }

    @NotNull
    public String toString() {
        return "SearchTrackingData(currency=" + this.currency + ", lowestPrice=" + this.lowestPrice + ", results=" + this.results + ")";
    }

    public /* synthetic */ SearchTrackingData(String str, String str2, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? C41063f.m123527n() : list);
    }
}

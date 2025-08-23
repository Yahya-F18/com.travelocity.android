package com.expedia.bookings.p090vo;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchHistoryFilter.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/vo/SearchHistoryFilter;", "", "gaiaId", "", "startDate", "endDate", "regionType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGaiaId", "()Ljava/lang/String;", "getStartDate", "getEndDate", "getRegionType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SearchHistoryFilter {
    public static final int $stable = 0;

    @NotNull
    private final String endDate;

    @NotNull
    private final String gaiaId;
    private final String regionType;

    @NotNull
    private final String startDate;

    public SearchHistoryFilter(@NotNull String gaiaId, @NotNull String startDate, @NotNull String endDate, String str) {
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        this.gaiaId = gaiaId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.regionType = str;
    }

    public static /* synthetic */ SearchHistoryFilter copy$default(SearchHistoryFilter searchHistoryFilter, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = searchHistoryFilter.gaiaId;
        }
        if ((i14 & 2) != 0) {
            str2 = searchHistoryFilter.startDate;
        }
        if ((i14 & 4) != 0) {
            str3 = searchHistoryFilter.endDate;
        }
        if ((i14 & 8) != 0) {
            str4 = searchHistoryFilter.regionType;
        }
        return searchHistoryFilter.copy(str, str2, str3, str4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getGaiaId() {
        return this.gaiaId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    /* renamed from: component4, reason: from getter */
    public final String getRegionType() {
        return this.regionType;
    }

    @NotNull
    public final SearchHistoryFilter copy(@NotNull String gaiaId, @NotNull String startDate, @NotNull String endDate, String regionType) {
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return new SearchHistoryFilter(gaiaId, startDate, endDate, regionType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchHistoryFilter)) {
            return false;
        }
        SearchHistoryFilter searchHistoryFilter = (SearchHistoryFilter) other;
        return Intrinsics.m123810e(this.gaiaId, searchHistoryFilter.gaiaId) && Intrinsics.m123810e(this.startDate, searchHistoryFilter.startDate) && Intrinsics.m123810e(this.endDate, searchHistoryFilter.endDate) && Intrinsics.m123810e(this.regionType, searchHistoryFilter.regionType);
    }

    @NotNull
    public final String getEndDate() {
        return this.endDate;
    }

    @NotNull
    public final String getGaiaId() {
        return this.gaiaId;
    }

    public final String getRegionType() {
        return this.regionType;
    }

    @NotNull
    public final String getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        int iHashCode = ((((this.gaiaId.hashCode() * 31) + this.startDate.hashCode()) * 31) + this.endDate.hashCode()) * 31;
        String str = this.regionType;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "SearchHistoryFilter(gaiaId=" + this.gaiaId + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", regionType=" + this.regionType + ")";
    }
}

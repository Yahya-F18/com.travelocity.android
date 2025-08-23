package com.expedia.bookings.apollographql.type;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchHistoryFilterCriteriaInput.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0018\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ@\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/SearchHistoryFilterCriteriaInput;", "", "", "endDate", "regionId", "Lma/w0;", "regionType", "startDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lma/w0;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lma/w0;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Lma/w0;Ljava/lang/String;)Lcom/expedia/bookings/apollographql/type/SearchHistoryFilterCriteriaInput;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEndDate", "getRegionId", "Lma/w0;", "getRegionType", "getStartDate", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SearchHistoryFilterCriteriaInput {

    @NotNull
    private final String endDate;

    @NotNull
    private final String regionId;

    @NotNull
    private final AbstractC46506w0<String> regionType;

    @NotNull
    private final String startDate;

    public SearchHistoryFilterCriteriaInput(@NotNull String endDate, @NotNull String regionId, @NotNull AbstractC46506w0<String> regionType, @NotNull String startDate) {
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(regionType, "regionType");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        this.endDate = endDate;
        this.regionId = regionId;
        this.regionType = regionType;
        this.startDate = startDate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchHistoryFilterCriteriaInput copy$default(SearchHistoryFilterCriteriaInput searchHistoryFilterCriteriaInput, String str, String str2, AbstractC46506w0 abstractC46506w0, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = searchHistoryFilterCriteriaInput.endDate;
        }
        if ((i14 & 2) != 0) {
            str2 = searchHistoryFilterCriteriaInput.regionId;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w0 = searchHistoryFilterCriteriaInput.regionType;
        }
        if ((i14 & 8) != 0) {
            str3 = searchHistoryFilterCriteriaInput.startDate;
        }
        return searchHistoryFilterCriteriaInput.copy(str, str2, abstractC46506w0, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    public final AbstractC46506w0<String> component3() {
        return this.regionType;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    @NotNull
    public final SearchHistoryFilterCriteriaInput copy(@NotNull String endDate, @NotNull String regionId, @NotNull AbstractC46506w0<String> regionType, @NotNull String startDate) {
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(regionType, "regionType");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        return new SearchHistoryFilterCriteriaInput(endDate, regionId, regionType, startDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchHistoryFilterCriteriaInput)) {
            return false;
        }
        SearchHistoryFilterCriteriaInput searchHistoryFilterCriteriaInput = (SearchHistoryFilterCriteriaInput) other;
        return Intrinsics.m123810e(this.endDate, searchHistoryFilterCriteriaInput.endDate) && Intrinsics.m123810e(this.regionId, searchHistoryFilterCriteriaInput.regionId) && Intrinsics.m123810e(this.regionType, searchHistoryFilterCriteriaInput.regionType) && Intrinsics.m123810e(this.startDate, searchHistoryFilterCriteriaInput.startDate);
    }

    @NotNull
    public final String getEndDate() {
        return this.endDate;
    }

    @NotNull
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    public final AbstractC46506w0<String> getRegionType() {
        return this.regionType;
    }

    @NotNull
    public final String getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        return (((((this.endDate.hashCode() * 31) + this.regionId.hashCode()) * 31) + this.regionType.hashCode()) * 31) + this.startDate.hashCode();
    }

    @NotNull
    public String toString() {
        return "SearchHistoryFilterCriteriaInput(endDate=" + this.endDate + ", regionId=" + this.regionId + ", regionType=" + this.regionType + ", startDate=" + this.startDate + ")";
    }

    public /* synthetic */ SearchHistoryFilterCriteriaInput(String str, String str2, AbstractC46506w0 abstractC46506w0, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, str3);
    }
}

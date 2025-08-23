package com.expedia.bookings.data.p075lx;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: TripOverviewLxCategoriesParams.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\nHÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/data/lx/TripOverviewLxCategoriesParams;", "", "categoryType", "Lcom/expedia/bookings/data/lx/LxCategoryType;", "regionName", "", "startDate", "Lorg/joda/time/LocalDate;", "endDate", "maxAmount", "", "<init>", "(Lcom/expedia/bookings/data/lx/LxCategoryType;Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;I)V", "getCategoryType", "()Lcom/expedia/bookings/data/lx/LxCategoryType;", "getRegionName", "()Ljava/lang/String;", "getStartDate", "()Lorg/joda/time/LocalDate;", "getEndDate", "getMaxAmount", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TripOverviewLxCategoriesParams {

    @NotNull
    private final LxCategoryType categoryType;

    @NotNull
    private final LocalDate endDate;
    private final int maxAmount;

    @NotNull
    private final String regionName;

    @NotNull
    private final LocalDate startDate;

    public TripOverviewLxCategoriesParams(@NotNull LxCategoryType categoryType, @NotNull String regionName, @NotNull LocalDate startDate, @NotNull LocalDate endDate, int i14) {
        Intrinsics.checkNotNullParameter(categoryType, "categoryType");
        Intrinsics.checkNotNullParameter(regionName, "regionName");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        this.categoryType = categoryType;
        this.regionName = regionName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.maxAmount = i14;
    }

    public static /* synthetic */ TripOverviewLxCategoriesParams copy$default(TripOverviewLxCategoriesParams tripOverviewLxCategoriesParams, LxCategoryType lxCategoryType, String str, LocalDate localDate, LocalDate localDate2, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            lxCategoryType = tripOverviewLxCategoriesParams.categoryType;
        }
        if ((i15 & 2) != 0) {
            str = tripOverviewLxCategoriesParams.regionName;
        }
        if ((i15 & 4) != 0) {
            localDate = tripOverviewLxCategoriesParams.startDate;
        }
        if ((i15 & 8) != 0) {
            localDate2 = tripOverviewLxCategoriesParams.endDate;
        }
        if ((i15 & 16) != 0) {
            i14 = tripOverviewLxCategoriesParams.maxAmount;
        }
        int i16 = i14;
        LocalDate localDate3 = localDate;
        return tripOverviewLxCategoriesParams.copy(lxCategoryType, str, localDate3, localDate2, i16);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final LxCategoryType getCategoryType() {
        return this.categoryType;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getRegionName() {
        return this.regionName;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final LocalDate getStartDate() {
        return this.startDate;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final LocalDate getEndDate() {
        return this.endDate;
    }

    /* renamed from: component5, reason: from getter */
    public final int getMaxAmount() {
        return this.maxAmount;
    }

    @NotNull
    public final TripOverviewLxCategoriesParams copy(@NotNull LxCategoryType categoryType, @NotNull String regionName, @NotNull LocalDate startDate, @NotNull LocalDate endDate, int maxAmount) {
        Intrinsics.checkNotNullParameter(categoryType, "categoryType");
        Intrinsics.checkNotNullParameter(regionName, "regionName");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return new TripOverviewLxCategoriesParams(categoryType, regionName, startDate, endDate, maxAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripOverviewLxCategoriesParams)) {
            return false;
        }
        TripOverviewLxCategoriesParams tripOverviewLxCategoriesParams = (TripOverviewLxCategoriesParams) other;
        return this.categoryType == tripOverviewLxCategoriesParams.categoryType && Intrinsics.m123810e(this.regionName, tripOverviewLxCategoriesParams.regionName) && Intrinsics.m123810e(this.startDate, tripOverviewLxCategoriesParams.startDate) && Intrinsics.m123810e(this.endDate, tripOverviewLxCategoriesParams.endDate) && this.maxAmount == tripOverviewLxCategoriesParams.maxAmount;
    }

    @NotNull
    public final LxCategoryType getCategoryType() {
        return this.categoryType;
    }

    @NotNull
    public final LocalDate getEndDate() {
        return this.endDate;
    }

    public final int getMaxAmount() {
        return this.maxAmount;
    }

    @NotNull
    public final String getRegionName() {
        return this.regionName;
    }

    @NotNull
    public final LocalDate getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        return (((((((this.categoryType.hashCode() * 31) + this.regionName.hashCode()) * 31) + this.startDate.hashCode()) * 31) + this.endDate.hashCode()) * 31) + Integer.hashCode(this.maxAmount);
    }

    @NotNull
    public String toString() {
        return "TripOverviewLxCategoriesParams(categoryType=" + this.categoryType + ", regionName=" + this.regionName + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", maxAmount=" + this.maxAmount + ")";
    }

    public /* synthetic */ TripOverviewLxCategoriesParams(LxCategoryType lxCategoryType, String str, LocalDate localDate, LocalDate localDate2, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(lxCategoryType, str, localDate, localDate2, (i15 & 16) != 0 ? 3 : i14);
    }
}

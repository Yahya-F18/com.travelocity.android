package com.expedia.bookings.data.sdui.search;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUISearchForm.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/search/SDUILodgingSearchFormInputIds;", "", "dateRangeInputId", "", "destinationInputId", "travelerSelectorId", "shoppingSearchCriteriaIds", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getDateRangeInputId", "()Ljava/lang/String;", "getDestinationInputId", "getTravelerSelectorId", "getShoppingSearchCriteriaIds", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUILodgingSearchFormInputIds {

    @NotNull
    private final String dateRangeInputId;

    @NotNull
    private final String destinationInputId;

    @NotNull
    private final List<String> shoppingSearchCriteriaIds;

    @NotNull
    private final String travelerSelectorId;

    public SDUILodgingSearchFormInputIds(@NotNull String dateRangeInputId, @NotNull String destinationInputId, @NotNull String travelerSelectorId, @NotNull List<String> shoppingSearchCriteriaIds) {
        Intrinsics.checkNotNullParameter(dateRangeInputId, "dateRangeInputId");
        Intrinsics.checkNotNullParameter(destinationInputId, "destinationInputId");
        Intrinsics.checkNotNullParameter(travelerSelectorId, "travelerSelectorId");
        Intrinsics.checkNotNullParameter(shoppingSearchCriteriaIds, "shoppingSearchCriteriaIds");
        this.dateRangeInputId = dateRangeInputId;
        this.destinationInputId = destinationInputId;
        this.travelerSelectorId = travelerSelectorId;
        this.shoppingSearchCriteriaIds = shoppingSearchCriteriaIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUILodgingSearchFormInputIds copy$default(SDUILodgingSearchFormInputIds sDUILodgingSearchFormInputIds, String str, String str2, String str3, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUILodgingSearchFormInputIds.dateRangeInputId;
        }
        if ((i14 & 2) != 0) {
            str2 = sDUILodgingSearchFormInputIds.destinationInputId;
        }
        if ((i14 & 4) != 0) {
            str3 = sDUILodgingSearchFormInputIds.travelerSelectorId;
        }
        if ((i14 & 8) != 0) {
            list = sDUILodgingSearchFormInputIds.shoppingSearchCriteriaIds;
        }
        return sDUILodgingSearchFormInputIds.copy(str, str2, str3, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getDateRangeInputId() {
        return this.dateRangeInputId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDestinationInputId() {
        return this.destinationInputId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getTravelerSelectorId() {
        return this.travelerSelectorId;
    }

    @NotNull
    public final List<String> component4() {
        return this.shoppingSearchCriteriaIds;
    }

    @NotNull
    public final SDUILodgingSearchFormInputIds copy(@NotNull String dateRangeInputId, @NotNull String destinationInputId, @NotNull String travelerSelectorId, @NotNull List<String> shoppingSearchCriteriaIds) {
        Intrinsics.checkNotNullParameter(dateRangeInputId, "dateRangeInputId");
        Intrinsics.checkNotNullParameter(destinationInputId, "destinationInputId");
        Intrinsics.checkNotNullParameter(travelerSelectorId, "travelerSelectorId");
        Intrinsics.checkNotNullParameter(shoppingSearchCriteriaIds, "shoppingSearchCriteriaIds");
        return new SDUILodgingSearchFormInputIds(dateRangeInputId, destinationInputId, travelerSelectorId, shoppingSearchCriteriaIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUILodgingSearchFormInputIds)) {
            return false;
        }
        SDUILodgingSearchFormInputIds sDUILodgingSearchFormInputIds = (SDUILodgingSearchFormInputIds) other;
        return Intrinsics.m123810e(this.dateRangeInputId, sDUILodgingSearchFormInputIds.dateRangeInputId) && Intrinsics.m123810e(this.destinationInputId, sDUILodgingSearchFormInputIds.destinationInputId) && Intrinsics.m123810e(this.travelerSelectorId, sDUILodgingSearchFormInputIds.travelerSelectorId) && Intrinsics.m123810e(this.shoppingSearchCriteriaIds, sDUILodgingSearchFormInputIds.shoppingSearchCriteriaIds);
    }

    @NotNull
    public final String getDateRangeInputId() {
        return this.dateRangeInputId;
    }

    @NotNull
    public final String getDestinationInputId() {
        return this.destinationInputId;
    }

    @NotNull
    public final List<String> getShoppingSearchCriteriaIds() {
        return this.shoppingSearchCriteriaIds;
    }

    @NotNull
    public final String getTravelerSelectorId() {
        return this.travelerSelectorId;
    }

    public int hashCode() {
        return (((((this.dateRangeInputId.hashCode() * 31) + this.destinationInputId.hashCode()) * 31) + this.travelerSelectorId.hashCode()) * 31) + this.shoppingSearchCriteriaIds.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUILodgingSearchFormInputIds(dateRangeInputId=" + this.dateRangeInputId + ", destinationInputId=" + this.destinationInputId + ", travelerSelectorId=" + this.travelerSelectorId + ", shoppingSearchCriteriaIds=" + this.shoppingSearchCriteriaIds + ")";
    }
}

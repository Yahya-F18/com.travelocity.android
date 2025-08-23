package db0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ScheduleTripItem.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u0018\u0010(¨\u0006)"}, m122960d2 = {"Ldb0/a;", "Lma/m0;", "", "__typename", "Ldb0/l;", "tripsUISchedulableItemsListContent", "Ldb0/l0;", "tripsUIScheduleItemContent", "Ldb0/u0;", "tripsUIScheduleItemEmptyStateResponse", "Ldb0/y0;", "tripsUIScheduleItemErrorStateResponse", "<init>", "(Ljava/lang/String;Ldb0/l;Ldb0/l0;Ldb0/u0;Ldb0/y0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Ldb0/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ldb0/l;", PhoneLaunchActivity.TAG, "Ldb0/l0;", "b", "()Ldb0/l0;", "g", "Ldb0/u0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ldb0/u0;", "h", "Ldb0/y0;", "()Ldb0/y0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: db0.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ScheduleTripItem implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final TripsUISchedulableItemsListContent tripsUISchedulableItemsListContent;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TripsUIScheduleItemContent tripsUIScheduleItemContent;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final TripsUIScheduleItemEmptyStateResponse tripsUIScheduleItemEmptyStateResponse;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final TripsUIScheduleItemErrorStateResponse tripsUIScheduleItemErrorStateResponse;

    public ScheduleTripItem(@NotNull String __typename, TripsUISchedulableItemsListContent tripsUISchedulableItemsListContent, TripsUIScheduleItemContent tripsUIScheduleItemContent, TripsUIScheduleItemEmptyStateResponse tripsUIScheduleItemEmptyStateResponse, TripsUIScheduleItemErrorStateResponse tripsUIScheduleItemErrorStateResponse) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.tripsUISchedulableItemsListContent = tripsUISchedulableItemsListContent;
        this.tripsUIScheduleItemContent = tripsUIScheduleItemContent;
        this.tripsUIScheduleItemEmptyStateResponse = tripsUIScheduleItemEmptyStateResponse;
        this.tripsUIScheduleItemErrorStateResponse = tripsUIScheduleItemErrorStateResponse;
    }

    /* renamed from: a, reason: from getter */
    public final TripsUISchedulableItemsListContent getTripsUISchedulableItemsListContent() {
        return this.tripsUISchedulableItemsListContent;
    }

    /* renamed from: b, reason: from getter */
    public final TripsUIScheduleItemContent getTripsUIScheduleItemContent() {
        return this.tripsUIScheduleItemContent;
    }

    /* renamed from: c, reason: from getter */
    public final TripsUIScheduleItemEmptyStateResponse getTripsUIScheduleItemEmptyStateResponse() {
        return this.tripsUIScheduleItemEmptyStateResponse;
    }

    /* renamed from: d, reason: from getter */
    public final TripsUIScheduleItemErrorStateResponse getTripsUIScheduleItemErrorStateResponse() {
        return this.tripsUIScheduleItemErrorStateResponse;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScheduleTripItem)) {
            return false;
        }
        ScheduleTripItem scheduleTripItem = (ScheduleTripItem) other;
        return Intrinsics.m123810e(this.__typename, scheduleTripItem.__typename) && Intrinsics.m123810e(this.tripsUISchedulableItemsListContent, scheduleTripItem.tripsUISchedulableItemsListContent) && Intrinsics.m123810e(this.tripsUIScheduleItemContent, scheduleTripItem.tripsUIScheduleItemContent) && Intrinsics.m123810e(this.tripsUIScheduleItemEmptyStateResponse, scheduleTripItem.tripsUIScheduleItemEmptyStateResponse) && Intrinsics.m123810e(this.tripsUIScheduleItemErrorStateResponse, scheduleTripItem.tripsUIScheduleItemErrorStateResponse);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        TripsUISchedulableItemsListContent tripsUISchedulableItemsListContent = this.tripsUISchedulableItemsListContent;
        int iHashCode2 = (iHashCode + (tripsUISchedulableItemsListContent == null ? 0 : tripsUISchedulableItemsListContent.hashCode())) * 31;
        TripsUIScheduleItemContent tripsUIScheduleItemContent = this.tripsUIScheduleItemContent;
        int iHashCode3 = (iHashCode2 + (tripsUIScheduleItemContent == null ? 0 : tripsUIScheduleItemContent.hashCode())) * 31;
        TripsUIScheduleItemEmptyStateResponse tripsUIScheduleItemEmptyStateResponse = this.tripsUIScheduleItemEmptyStateResponse;
        int iHashCode4 = (iHashCode3 + (tripsUIScheduleItemEmptyStateResponse == null ? 0 : tripsUIScheduleItemEmptyStateResponse.hashCode())) * 31;
        TripsUIScheduleItemErrorStateResponse tripsUIScheduleItemErrorStateResponse = this.tripsUIScheduleItemErrorStateResponse;
        return iHashCode4 + (tripsUIScheduleItemErrorStateResponse != null ? tripsUIScheduleItemErrorStateResponse.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ScheduleTripItem(__typename=" + this.__typename + ", tripsUISchedulableItemsListContent=" + this.tripsUISchedulableItemsListContent + ", tripsUIScheduleItemContent=" + this.tripsUIScheduleItemContent + ", tripsUIScheduleItemEmptyStateResponse=" + this.tripsUIScheduleItemEmptyStateResponse + ", tripsUIScheduleItemErrorStateResponse=" + this.tripsUIScheduleItemErrorStateResponse + ")";
    }
}

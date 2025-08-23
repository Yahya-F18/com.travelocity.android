package db0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUITripScheduleItemResponse.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Ldb0/q1;", "Lma/m0;", "", "__typename", "Ldb0/l0;", "tripsUIScheduleItemContent", "Ldb0/u0;", "tripsUIScheduleItemEmptyStateResponse", "Ldb0/y0;", "tripsUIScheduleItemErrorStateResponse", "<init>", "(Ljava/lang/String;Ldb0/l0;Ldb0/u0;Ldb0/y0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Ldb0/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ldb0/l0;", PhoneLaunchActivity.TAG, "Ldb0/u0;", "b", "()Ldb0/u0;", "g", "Ldb0/y0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ldb0/y0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: db0.q1, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUITripScheduleItemResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final TripsUIScheduleItemContent tripsUIScheduleItemContent;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TripsUIScheduleItemEmptyStateResponse tripsUIScheduleItemEmptyStateResponse;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final TripsUIScheduleItemErrorStateResponse tripsUIScheduleItemErrorStateResponse;

    public TripsUITripScheduleItemResponse(@NotNull String __typename, TripsUIScheduleItemContent tripsUIScheduleItemContent, TripsUIScheduleItemEmptyStateResponse tripsUIScheduleItemEmptyStateResponse, TripsUIScheduleItemErrorStateResponse tripsUIScheduleItemErrorStateResponse) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.tripsUIScheduleItemContent = tripsUIScheduleItemContent;
        this.tripsUIScheduleItemEmptyStateResponse = tripsUIScheduleItemEmptyStateResponse;
        this.tripsUIScheduleItemErrorStateResponse = tripsUIScheduleItemErrorStateResponse;
    }

    /* renamed from: a, reason: from getter */
    public final TripsUIScheduleItemContent getTripsUIScheduleItemContent() {
        return this.tripsUIScheduleItemContent;
    }

    /* renamed from: b, reason: from getter */
    public final TripsUIScheduleItemEmptyStateResponse getTripsUIScheduleItemEmptyStateResponse() {
        return this.tripsUIScheduleItemEmptyStateResponse;
    }

    /* renamed from: c, reason: from getter */
    public final TripsUIScheduleItemErrorStateResponse getTripsUIScheduleItemErrorStateResponse() {
        return this.tripsUIScheduleItemErrorStateResponse;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUITripScheduleItemResponse)) {
            return false;
        }
        TripsUITripScheduleItemResponse tripsUITripScheduleItemResponse = (TripsUITripScheduleItemResponse) other;
        return Intrinsics.m123810e(this.__typename, tripsUITripScheduleItemResponse.__typename) && Intrinsics.m123810e(this.tripsUIScheduleItemContent, tripsUITripScheduleItemResponse.tripsUIScheduleItemContent) && Intrinsics.m123810e(this.tripsUIScheduleItemEmptyStateResponse, tripsUITripScheduleItemResponse.tripsUIScheduleItemEmptyStateResponse) && Intrinsics.m123810e(this.tripsUIScheduleItemErrorStateResponse, tripsUITripScheduleItemResponse.tripsUIScheduleItemErrorStateResponse);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        TripsUIScheduleItemContent tripsUIScheduleItemContent = this.tripsUIScheduleItemContent;
        int iHashCode2 = (iHashCode + (tripsUIScheduleItemContent == null ? 0 : tripsUIScheduleItemContent.hashCode())) * 31;
        TripsUIScheduleItemEmptyStateResponse tripsUIScheduleItemEmptyStateResponse = this.tripsUIScheduleItemEmptyStateResponse;
        int iHashCode3 = (iHashCode2 + (tripsUIScheduleItemEmptyStateResponse == null ? 0 : tripsUIScheduleItemEmptyStateResponse.hashCode())) * 31;
        TripsUIScheduleItemErrorStateResponse tripsUIScheduleItemErrorStateResponse = this.tripsUIScheduleItemErrorStateResponse;
        return iHashCode3 + (tripsUIScheduleItemErrorStateResponse != null ? tripsUIScheduleItemErrorStateResponse.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsUITripScheduleItemResponse(__typename=" + this.__typename + ", tripsUIScheduleItemContent=" + this.tripsUIScheduleItemContent + ", tripsUIScheduleItemEmptyStateResponse=" + this.tripsUIScheduleItemEmptyStateResponse + ", tripsUIScheduleItemErrorStateResponse=" + this.tripsUIScheduleItemErrorStateResponse + ")";
    }
}

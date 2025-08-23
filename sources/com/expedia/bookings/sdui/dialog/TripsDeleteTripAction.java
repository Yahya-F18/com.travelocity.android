package com.expedia.bookings.sdui.dialog;

import com.expedia.bookings.data.sdui.trips.SDUITripOverviewItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDialogButtonAction.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/sdui/dialog/TripsDeleteTripAction;", "Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonAction;", "overview", "Lcom/expedia/bookings/data/sdui/trips/SDUITripOverviewItem;", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripOverviewItem;)V", "getOverview", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripOverviewItem;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsDeleteTripAction extends TripsDialogButtonAction {
    public static final int $stable = 8;

    @NotNull
    private final SDUITripOverviewItem overview;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripsDeleteTripAction(@NotNull SDUITripOverviewItem overview) {
        super(null);
        Intrinsics.checkNotNullParameter(overview, "overview");
        this.overview = overview;
    }

    public static /* synthetic */ TripsDeleteTripAction copy$default(TripsDeleteTripAction tripsDeleteTripAction, SDUITripOverviewItem sDUITripOverviewItem, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUITripOverviewItem = tripsDeleteTripAction.overview;
        }
        return tripsDeleteTripAction.copy(sDUITripOverviewItem);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SDUITripOverviewItem getOverview() {
        return this.overview;
    }

    @NotNull
    public final TripsDeleteTripAction copy(@NotNull SDUITripOverviewItem overview) {
        Intrinsics.checkNotNullParameter(overview, "overview");
        return new TripsDeleteTripAction(overview);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TripsDeleteTripAction) && Intrinsics.m123810e(this.overview, ((TripsDeleteTripAction) other).overview);
    }

    @NotNull
    public final SDUITripOverviewItem getOverview() {
        return this.overview;
    }

    public int hashCode() {
        return this.overview.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsDeleteTripAction(overview=" + this.overview + ")";
    }
}

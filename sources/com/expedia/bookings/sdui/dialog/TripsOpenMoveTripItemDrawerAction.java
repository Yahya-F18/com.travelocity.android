package com.expedia.bookings.sdui.dialog;

import com.expedia.bookings.data.sdui.trips.SDUITripItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDialogButtonAction.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/sdui/dialog/TripsOpenMoveTripItemDrawerAction;", "Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonAction;", "item", "Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;)V", "getItem", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsOpenMoveTripItemDrawerAction extends TripsDialogButtonAction {
    public static final int $stable = 8;

    @NotNull
    private final SDUITripItem item;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripsOpenMoveTripItemDrawerAction(@NotNull SDUITripItem item) {
        super(null);
        Intrinsics.checkNotNullParameter(item, "item");
        this.item = item;
    }

    public static /* synthetic */ TripsOpenMoveTripItemDrawerAction copy$default(TripsOpenMoveTripItemDrawerAction tripsOpenMoveTripItemDrawerAction, SDUITripItem sDUITripItem, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUITripItem = tripsOpenMoveTripItemDrawerAction.item;
        }
        return tripsOpenMoveTripItemDrawerAction.copy(sDUITripItem);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SDUITripItem getItem() {
        return this.item;
    }

    @NotNull
    public final TripsOpenMoveTripItemDrawerAction copy(@NotNull SDUITripItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return new TripsOpenMoveTripItemDrawerAction(item);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TripsOpenMoveTripItemDrawerAction) && Intrinsics.m123810e(this.item, ((TripsOpenMoveTripItemDrawerAction) other).item);
    }

    @NotNull
    public final SDUITripItem getItem() {
        return this.item;
    }

    public int hashCode() {
        return this.item.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsOpenMoveTripItemDrawerAction(item=" + this.item + ")";
    }
}

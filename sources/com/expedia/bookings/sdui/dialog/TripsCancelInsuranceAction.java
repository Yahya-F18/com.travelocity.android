package com.expedia.bookings.sdui.dialog;

import com.expedia.bookings.data.sdui.trips.SDUITripItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDialogButtonAction.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/sdui/dialog/TripsCancelInsuranceAction;", "Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonAction;", "item", "Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "orderLineNumber", "", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;Ljava/lang/String;)V", "getItem", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "getOrderLineNumber", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsCancelInsuranceAction extends TripsDialogButtonAction {
    public static final int $stable = 8;

    @NotNull
    private final SDUITripItem item;

    @NotNull
    private final String orderLineNumber;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripsCancelInsuranceAction(@NotNull SDUITripItem item, @NotNull String orderLineNumber) {
        super(null);
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(orderLineNumber, "orderLineNumber");
        this.item = item;
        this.orderLineNumber = orderLineNumber;
    }

    public static /* synthetic */ TripsCancelInsuranceAction copy$default(TripsCancelInsuranceAction tripsCancelInsuranceAction, SDUITripItem sDUITripItem, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUITripItem = tripsCancelInsuranceAction.item;
        }
        if ((i14 & 2) != 0) {
            str = tripsCancelInsuranceAction.orderLineNumber;
        }
        return tripsCancelInsuranceAction.copy(sDUITripItem, str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SDUITripItem getItem() {
        return this.item;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getOrderLineNumber() {
        return this.orderLineNumber;
    }

    @NotNull
    public final TripsCancelInsuranceAction copy(@NotNull SDUITripItem item, @NotNull String orderLineNumber) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(orderLineNumber, "orderLineNumber");
        return new TripsCancelInsuranceAction(item, orderLineNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsCancelInsuranceAction)) {
            return false;
        }
        TripsCancelInsuranceAction tripsCancelInsuranceAction = (TripsCancelInsuranceAction) other;
        return Intrinsics.m123810e(this.item, tripsCancelInsuranceAction.item) && Intrinsics.m123810e(this.orderLineNumber, tripsCancelInsuranceAction.orderLineNumber);
    }

    @NotNull
    public final SDUITripItem getItem() {
        return this.item;
    }

    @NotNull
    public final String getOrderLineNumber() {
        return this.orderLineNumber;
    }

    public int hashCode() {
        return (this.item.hashCode() * 31) + this.orderLineNumber.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsCancelInsuranceAction(item=" + this.item + ", orderLineNumber=" + this.orderLineNumber + ")";
    }
}

package com.expedia.bookings.sdui.dialog;

import com.expedia.bookings.data.sdui.trips.SDUITripItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDialogButtonAction.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/sdui/dialog/TripsCancelCarAction;", "Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonAction;", "item", "Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "orderLineNumbers", "", "", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;Ljava/util/List;)V", "getItem", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "getOrderLineNumbers", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsCancelCarAction extends TripsDialogButtonAction {
    public static final int $stable = 8;

    @NotNull
    private final SDUITripItem item;

    @NotNull
    private final List<String> orderLineNumbers;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripsCancelCarAction(@NotNull SDUITripItem item, @NotNull List<String> orderLineNumbers) {
        super(null);
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(orderLineNumbers, "orderLineNumbers");
        this.item = item;
        this.orderLineNumbers = orderLineNumbers;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TripsCancelCarAction copy$default(TripsCancelCarAction tripsCancelCarAction, SDUITripItem sDUITripItem, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUITripItem = tripsCancelCarAction.item;
        }
        if ((i14 & 2) != 0) {
            list = tripsCancelCarAction.orderLineNumbers;
        }
        return tripsCancelCarAction.copy(sDUITripItem, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SDUITripItem getItem() {
        return this.item;
    }

    @NotNull
    public final List<String> component2() {
        return this.orderLineNumbers;
    }

    @NotNull
    public final TripsCancelCarAction copy(@NotNull SDUITripItem item, @NotNull List<String> orderLineNumbers) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(orderLineNumbers, "orderLineNumbers");
        return new TripsCancelCarAction(item, orderLineNumbers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsCancelCarAction)) {
            return false;
        }
        TripsCancelCarAction tripsCancelCarAction = (TripsCancelCarAction) other;
        return Intrinsics.m123810e(this.item, tripsCancelCarAction.item) && Intrinsics.m123810e(this.orderLineNumbers, tripsCancelCarAction.orderLineNumbers);
    }

    @NotNull
    public final SDUITripItem getItem() {
        return this.item;
    }

    @NotNull
    public final List<String> getOrderLineNumbers() {
        return this.orderLineNumbers;
    }

    public int hashCode() {
        return (this.item.hashCode() * 31) + this.orderLineNumbers.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsCancelCarAction(item=" + this.item + ", orderLineNumbers=" + this.orderLineNumbers + ")";
    }
}

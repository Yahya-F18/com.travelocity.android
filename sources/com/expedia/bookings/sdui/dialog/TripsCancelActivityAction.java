package com.expedia.bookings.sdui.dialog;

import com.expedia.bookings.data.sdui.trips.SDUITripItem;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDialogButtonAction.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/sdui/dialog/TripsCancelActivityAction;", "Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonAction;", "item", "Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "orderLineNumbers", "", "", CancelUrlParams.orderNumber, "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;Ljava/util/List;Ljava/lang/String;)V", "getItem", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "getOrderLineNumbers", "()Ljava/util/List;", "getOrderNumber", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsCancelActivityAction extends TripsDialogButtonAction {
    public static final int $stable = 8;

    @NotNull
    private final SDUITripItem item;

    @NotNull
    private final List<String> orderLineNumbers;

    @NotNull
    private final String orderNumber;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripsCancelActivityAction(@NotNull SDUITripItem item, @NotNull List<String> orderLineNumbers, @NotNull String orderNumber) {
        super(null);
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(orderLineNumbers, "orderLineNumbers");
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        this.item = item;
        this.orderLineNumbers = orderLineNumbers;
        this.orderNumber = orderNumber;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TripsCancelActivityAction copy$default(TripsCancelActivityAction tripsCancelActivityAction, SDUITripItem sDUITripItem, List list, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUITripItem = tripsCancelActivityAction.item;
        }
        if ((i14 & 2) != 0) {
            list = tripsCancelActivityAction.orderLineNumbers;
        }
        if ((i14 & 4) != 0) {
            str = tripsCancelActivityAction.orderNumber;
        }
        return tripsCancelActivityAction.copy(sDUITripItem, list, str);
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
    /* renamed from: component3, reason: from getter */
    public final String getOrderNumber() {
        return this.orderNumber;
    }

    @NotNull
    public final TripsCancelActivityAction copy(@NotNull SDUITripItem item, @NotNull List<String> orderLineNumbers, @NotNull String orderNumber) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(orderLineNumbers, "orderLineNumbers");
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        return new TripsCancelActivityAction(item, orderLineNumbers, orderNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsCancelActivityAction)) {
            return false;
        }
        TripsCancelActivityAction tripsCancelActivityAction = (TripsCancelActivityAction) other;
        return Intrinsics.m123810e(this.item, tripsCancelActivityAction.item) && Intrinsics.m123810e(this.orderLineNumbers, tripsCancelActivityAction.orderLineNumbers) && Intrinsics.m123810e(this.orderNumber, tripsCancelActivityAction.orderNumber);
    }

    @NotNull
    public final SDUITripItem getItem() {
        return this.item;
    }

    @NotNull
    public final List<String> getOrderLineNumbers() {
        return this.orderLineNumbers;
    }

    @NotNull
    public final String getOrderNumber() {
        return this.orderNumber;
    }

    public int hashCode() {
        return (((this.item.hashCode() * 31) + this.orderLineNumbers.hashCode()) * 31) + this.orderNumber.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsCancelActivityAction(item=" + this.item + ", orderLineNumbers=" + this.orderLineNumbers + ", orderNumber=" + this.orderNumber + ")";
    }
}

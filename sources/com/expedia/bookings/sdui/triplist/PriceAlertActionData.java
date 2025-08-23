package com.expedia.bookings.sdui.triplist;

import com.expedia.bookings.data.sdui.SDUIToast;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripsOpenRequestSystemNotificationDialogAction;

/* compiled from: SDUIRequestNotificationPermissionViewModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/sdui/triplist/PriceAlertActionData;", "", "Lcom/expedia/bookings/data/sdui/SDUIToast;", "toast", "Ls30/rh;", "dialogAction", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIToast;Ls30/rh;)V", "component1", "()Lcom/expedia/bookings/data/sdui/SDUIToast;", "component2", "()Ls30/rh;", "copy", "(Lcom/expedia/bookings/data/sdui/SDUIToast;Ls30/rh;)Lcom/expedia/bookings/sdui/triplist/PriceAlertActionData;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/SDUIToast;", "getToast", "Ls30/rh;", "getDialogAction", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PriceAlertActionData {
    public static final int $stable = 8;
    private final TripsOpenRequestSystemNotificationDialogAction dialogAction;
    private final SDUIToast toast;

    public PriceAlertActionData(SDUIToast sDUIToast, TripsOpenRequestSystemNotificationDialogAction tripsOpenRequestSystemNotificationDialogAction) {
        this.toast = sDUIToast;
        this.dialogAction = tripsOpenRequestSystemNotificationDialogAction;
    }

    public static /* synthetic */ PriceAlertActionData copy$default(PriceAlertActionData priceAlertActionData, SDUIToast sDUIToast, TripsOpenRequestSystemNotificationDialogAction tripsOpenRequestSystemNotificationDialogAction, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUIToast = priceAlertActionData.toast;
        }
        if ((i14 & 2) != 0) {
            tripsOpenRequestSystemNotificationDialogAction = priceAlertActionData.dialogAction;
        }
        return priceAlertActionData.copy(sDUIToast, tripsOpenRequestSystemNotificationDialogAction);
    }

    /* renamed from: component1, reason: from getter */
    public final SDUIToast getToast() {
        return this.toast;
    }

    /* renamed from: component2, reason: from getter */
    public final TripsOpenRequestSystemNotificationDialogAction getDialogAction() {
        return this.dialogAction;
    }

    @NotNull
    public final PriceAlertActionData copy(SDUIToast toast, TripsOpenRequestSystemNotificationDialogAction dialogAction) {
        return new PriceAlertActionData(toast, dialogAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceAlertActionData)) {
            return false;
        }
        PriceAlertActionData priceAlertActionData = (PriceAlertActionData) other;
        return Intrinsics.m123810e(this.toast, priceAlertActionData.toast) && Intrinsics.m123810e(this.dialogAction, priceAlertActionData.dialogAction);
    }

    public final TripsOpenRequestSystemNotificationDialogAction getDialogAction() {
        return this.dialogAction;
    }

    public final SDUIToast getToast() {
        return this.toast;
    }

    public int hashCode() {
        SDUIToast sDUIToast = this.toast;
        int iHashCode = (sDUIToast == null ? 0 : sDUIToast.hashCode()) * 31;
        TripsOpenRequestSystemNotificationDialogAction tripsOpenRequestSystemNotificationDialogAction = this.dialogAction;
        return iHashCode + (tripsOpenRequestSystemNotificationDialogAction != null ? tripsOpenRequestSystemNotificationDialogAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceAlertActionData(toast=" + this.toast + ", dialogAction=" + this.dialogAction + ")";
    }

    public /* synthetic */ PriceAlertActionData(SDUIToast sDUIToast, TripsOpenRequestSystemNotificationDialogAction tripsOpenRequestSystemNotificationDialogAction, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(sDUIToast, (i14 & 2) != 0 ? null : tripsOpenRequestSystemNotificationDialogAction);
    }
}

package com.expedia.bookings.data.sdui;

import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import com.expedia.bookings.data.sdui.trips.SDUITripsChangeSaveItemState;
import com.expedia.bookings.data.sdui.trips.SDUITripsChangeSaveItemState$$serializer;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66281s2;

/* compiled from: SDUITripsSideEffect.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u00020/B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ4\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b.\u0010\u001d¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUITripsSideEffect;", "", "Lcom/expedia/bookings/data/sdui/SDUIToast;", "toast", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "action", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsChangeSaveItemState;", "changeSaveItemState", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIToast;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/trips/SDUITripsChangeSaveItemState;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/SDUIToast;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/trips/SDUITripsChangeSaveItemState;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/SDUITripsSideEffect;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/SDUIToast;", "component2", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "component3", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsChangeSaveItemState;", "copy", "(Lcom/expedia/bookings/data/sdui/SDUIToast;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/trips/SDUITripsChangeSaveItemState;)Lcom/expedia/bookings/data/sdui/SDUITripsSideEffect;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/SDUIToast;", "getToast", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "getAction", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsChangeSaveItemState;", "getChangeSaveItemState", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsSideEffect {
    private final SDUITripsAction action;
    private final SDUITripsChangeSaveItemState changeSaveItemState;
    private final SDUIToast toast;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {SDUIToast.INSTANCE.serializer(), SDUITripsAction.INSTANCE.serializer(), null};

    /* compiled from: SDUITripsSideEffect.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUITripsSideEffect$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/SDUITripsSideEffect;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsSideEffect> serializer() {
            return SDUITripsSideEffect$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsSideEffect(int i14, SDUIToast sDUIToast, SDUITripsAction sDUITripsAction, SDUITripsChangeSaveItemState sDUITripsChangeSaveItemState, C66281s2 c66281s2) {
        if (7 != (i14 & 7)) {
            C66206d2.m207664a(i14, 7, SDUITripsSideEffect$$serializer.INSTANCE.getDescriptor());
        }
        this.toast = sDUIToast;
        this.action = sDUITripsAction;
        this.changeSaveItemState = sDUITripsChangeSaveItemState;
    }

    public static /* synthetic */ SDUITripsSideEffect copy$default(SDUITripsSideEffect sDUITripsSideEffect, SDUIToast sDUIToast, SDUITripsAction sDUITripsAction, SDUITripsChangeSaveItemState sDUITripsChangeSaveItemState, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUIToast = sDUITripsSideEffect.toast;
        }
        if ((i14 & 2) != 0) {
            sDUITripsAction = sDUITripsSideEffect.action;
        }
        if ((i14 & 4) != 0) {
            sDUITripsChangeSaveItemState = sDUITripsSideEffect.changeSaveItemState;
        }
        return sDUITripsSideEffect.copy(sDUIToast, sDUITripsAction, sDUITripsChangeSaveItemState);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsSideEffect self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196987z(serialDesc, 0, interfaceC56343dArr[0], self.toast);
        output.mo196987z(serialDesc, 1, interfaceC56343dArr[1], self.action);
        output.mo196987z(serialDesc, 2, SDUITripsChangeSaveItemState$$serializer.INSTANCE, self.changeSaveItemState);
    }

    /* renamed from: component1, reason: from getter */
    public final SDUIToast getToast() {
        return this.toast;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUITripsAction getAction() {
        return this.action;
    }

    /* renamed from: component3, reason: from getter */
    public final SDUITripsChangeSaveItemState getChangeSaveItemState() {
        return this.changeSaveItemState;
    }

    @NotNull
    public final SDUITripsSideEffect copy(SDUIToast toast, SDUITripsAction action, SDUITripsChangeSaveItemState changeSaveItemState) {
        return new SDUITripsSideEffect(toast, action, changeSaveItemState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsSideEffect)) {
            return false;
        }
        SDUITripsSideEffect sDUITripsSideEffect = (SDUITripsSideEffect) other;
        return Intrinsics.m123810e(this.toast, sDUITripsSideEffect.toast) && Intrinsics.m123810e(this.action, sDUITripsSideEffect.action) && Intrinsics.m123810e(this.changeSaveItemState, sDUITripsSideEffect.changeSaveItemState);
    }

    public final SDUITripsAction getAction() {
        return this.action;
    }

    public final SDUITripsChangeSaveItemState getChangeSaveItemState() {
        return this.changeSaveItemState;
    }

    public final SDUIToast getToast() {
        return this.toast;
    }

    public int hashCode() {
        SDUIToast sDUIToast = this.toast;
        int iHashCode = (sDUIToast == null ? 0 : sDUIToast.hashCode()) * 31;
        SDUITripsAction sDUITripsAction = this.action;
        int iHashCode2 = (iHashCode + (sDUITripsAction == null ? 0 : sDUITripsAction.hashCode())) * 31;
        SDUITripsChangeSaveItemState sDUITripsChangeSaveItemState = this.changeSaveItemState;
        return iHashCode2 + (sDUITripsChangeSaveItemState != null ? sDUITripsChangeSaveItemState.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUITripsSideEffect(toast=" + this.toast + ", action=" + this.action + ", changeSaveItemState=" + this.changeSaveItemState + ")";
    }

    public SDUITripsSideEffect(SDUIToast sDUIToast, SDUITripsAction sDUITripsAction, SDUITripsChangeSaveItemState sDUITripsChangeSaveItemState) {
        this.toast = sDUIToast;
        this.action = sDUITripsAction;
        this.changeSaveItemState = sDUITripsChangeSaveItemState;
    }
}

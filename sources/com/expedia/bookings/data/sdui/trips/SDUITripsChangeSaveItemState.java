package com.expedia.bookings.data.sdui.trips;

import kotlin.Metadata;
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

/* compiled from: SDUITripsChangeSaveItemState.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002'&B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0019J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0019¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsChangeSaveItemState;", "", "", "toggleState", "", "saveItemId", "<init>", "(ZLjava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(IZLjava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsChangeSaveItemState;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Z", "component2", "()Ljava/lang/String;", "copy", "(ZLjava/lang/String;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsChangeSaveItemState;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getToggleState", "Ljava/lang/String;", "getSaveItemId", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsChangeSaveItemState {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String saveItemId;
    private final boolean toggleState;

    /* compiled from: SDUITripsChangeSaveItemState.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsChangeSaveItemState$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsChangeSaveItemState;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsChangeSaveItemState> serializer() {
            return SDUITripsChangeSaveItemState$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsChangeSaveItemState(int i14, boolean z14, String str, C66281s2 c66281s2) {
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, SDUITripsChangeSaveItemState$$serializer.INSTANCE.getDescriptor());
        }
        this.toggleState = z14;
        this.saveItemId = str;
    }

    public static /* synthetic */ SDUITripsChangeSaveItemState copy$default(SDUITripsChangeSaveItemState sDUITripsChangeSaveItemState, boolean z14, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = sDUITripsChangeSaveItemState.toggleState;
        }
        if ((i14 & 2) != 0) {
            str = sDUITripsChangeSaveItemState.saveItemId;
        }
        return sDUITripsChangeSaveItemState.copy(z14, str);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsChangeSaveItemState self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196970i(serialDesc, 0, self.toggleState);
        output.mo196984w(serialDesc, 1, self.saveItemId);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getToggleState() {
        return this.toggleState;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSaveItemId() {
        return this.saveItemId;
    }

    @NotNull
    public final SDUITripsChangeSaveItemState copy(boolean toggleState, @NotNull String saveItemId) {
        Intrinsics.checkNotNullParameter(saveItemId, "saveItemId");
        return new SDUITripsChangeSaveItemState(toggleState, saveItemId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsChangeSaveItemState)) {
            return false;
        }
        SDUITripsChangeSaveItemState sDUITripsChangeSaveItemState = (SDUITripsChangeSaveItemState) other;
        return this.toggleState == sDUITripsChangeSaveItemState.toggleState && Intrinsics.m123810e(this.saveItemId, sDUITripsChangeSaveItemState.saveItemId);
    }

    @NotNull
    public final String getSaveItemId() {
        return this.saveItemId;
    }

    public final boolean getToggleState() {
        return this.toggleState;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.toggleState) * 31) + this.saveItemId.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUITripsChangeSaveItemState(toggleState=" + this.toggleState + ", saveItemId=" + this.saveItemId + ")";
    }

    public SDUITripsChangeSaveItemState(boolean z14, @NotNull String saveItemId) {
        Intrinsics.checkNotNullParameter(saveItemId, "saveItemId");
        this.toggleState = z14;
        this.saveItemId = saveItemId;
    }
}

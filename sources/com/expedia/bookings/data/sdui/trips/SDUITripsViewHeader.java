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
import rw3.C66302x2;

/* compiled from: SDUITripsViewHeader.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000210B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nBC\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ@\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u001aJ\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u001aR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b+\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b-\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b/\u0010\u001f¨\u00062"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewHeader;", "", "", "primary", "secondary", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToolbar;", "toolbar", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;", "signal", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsToolbar;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsToolbar;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewHeader;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsToolbar;", "component4", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsToolbar;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewHeader;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimary", "getSecondary", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToolbar;", "getToolbar", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;", "getSignal", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsViewHeader {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String primary;
    private final String secondary;
    private final SDUITripsSignal signal;
    private final SDUITripsToolbar toolbar;

    /* compiled from: SDUITripsViewHeader.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewHeader$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewHeader;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsViewHeader> serializer() {
            return SDUITripsViewHeader$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsViewHeader(int i14, String str, String str2, SDUITripsToolbar sDUITripsToolbar, SDUITripsSignal sDUITripsSignal, C66281s2 c66281s2) {
        if (15 != (i14 & 15)) {
            C66206d2.m207664a(i14, 15, SDUITripsViewHeader$$serializer.INSTANCE.getDescriptor());
        }
        this.primary = str;
        this.secondary = str2;
        this.toolbar = sDUITripsToolbar;
        this.signal = sDUITripsSignal;
    }

    public static /* synthetic */ SDUITripsViewHeader copy$default(SDUITripsViewHeader sDUITripsViewHeader, String str, String str2, SDUITripsToolbar sDUITripsToolbar, SDUITripsSignal sDUITripsSignal, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUITripsViewHeader.primary;
        }
        if ((i14 & 2) != 0) {
            str2 = sDUITripsViewHeader.secondary;
        }
        if ((i14 & 4) != 0) {
            sDUITripsToolbar = sDUITripsViewHeader.toolbar;
        }
        if ((i14 & 8) != 0) {
            sDUITripsSignal = sDUITripsViewHeader.signal;
        }
        return sDUITripsViewHeader.copy(str, str2, sDUITripsToolbar, sDUITripsSignal);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsViewHeader self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        C66302x2 c66302x2 = C66302x2.f265857a;
        output.mo196987z(serialDesc, 0, c66302x2, self.primary);
        output.mo196987z(serialDesc, 1, c66302x2, self.secondary);
        output.mo196987z(serialDesc, 2, SDUITripsToolbar$$serializer.INSTANCE, self.toolbar);
        output.mo196987z(serialDesc, 3, SDUITripsSignal$$serializer.INSTANCE, self.signal);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSecondary() {
        return this.secondary;
    }

    /* renamed from: component3, reason: from getter */
    public final SDUITripsToolbar getToolbar() {
        return this.toolbar;
    }

    /* renamed from: component4, reason: from getter */
    public final SDUITripsSignal getSignal() {
        return this.signal;
    }

    @NotNull
    public final SDUITripsViewHeader copy(String primary, String secondary, SDUITripsToolbar toolbar, SDUITripsSignal signal) {
        return new SDUITripsViewHeader(primary, secondary, toolbar, signal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsViewHeader)) {
            return false;
        }
        SDUITripsViewHeader sDUITripsViewHeader = (SDUITripsViewHeader) other;
        return Intrinsics.m123810e(this.primary, sDUITripsViewHeader.primary) && Intrinsics.m123810e(this.secondary, sDUITripsViewHeader.secondary) && Intrinsics.m123810e(this.toolbar, sDUITripsViewHeader.toolbar) && Intrinsics.m123810e(this.signal, sDUITripsViewHeader.signal);
    }

    public final String getPrimary() {
        return this.primary;
    }

    public final String getSecondary() {
        return this.secondary;
    }

    public final SDUITripsSignal getSignal() {
        return this.signal;
    }

    public final SDUITripsToolbar getToolbar() {
        return this.toolbar;
    }

    public int hashCode() {
        String str = this.primary;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.secondary;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        SDUITripsToolbar sDUITripsToolbar = this.toolbar;
        int iHashCode3 = (iHashCode2 + (sDUITripsToolbar == null ? 0 : sDUITripsToolbar.hashCode())) * 31;
        SDUITripsSignal sDUITripsSignal = this.signal;
        return iHashCode3 + (sDUITripsSignal != null ? sDUITripsSignal.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUITripsViewHeader(primary=" + this.primary + ", secondary=" + this.secondary + ", toolbar=" + this.toolbar + ", signal=" + this.signal + ")";
    }

    public SDUITripsViewHeader(String str, String str2, SDUITripsToolbar sDUITripsToolbar, SDUITripsSignal sDUITripsSignal) {
        this.primary = str;
        this.secondary = str2;
        this.toolbar = sDUITripsToolbar;
        this.signal = sDUITripsSignal;
    }
}

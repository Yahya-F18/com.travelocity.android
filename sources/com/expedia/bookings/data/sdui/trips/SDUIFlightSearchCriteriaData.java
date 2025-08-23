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

/* compiled from: SDUIFlightSearchCriteriaData.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002*)B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J&\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0019¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIFlightSearchCriteriaData;", "", "Lcom/expedia/bookings/data/sdui/trips/SDUIPrimaryFlightCriteriaData;", "primary", "Lcom/expedia/bookings/data/sdui/trips/SDUISecondaryFlightCriteriaData;", "secondary", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUIPrimaryFlightCriteriaData;Lcom/expedia/bookings/data/sdui/trips/SDUISecondaryFlightCriteriaData;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/trips/SDUIPrimaryFlightCriteriaData;Lcom/expedia/bookings/data/sdui/trips/SDUISecondaryFlightCriteriaData;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUIFlightSearchCriteriaData;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/trips/SDUIPrimaryFlightCriteriaData;", "component2", "()Lcom/expedia/bookings/data/sdui/trips/SDUISecondaryFlightCriteriaData;", "copy", "(Lcom/expedia/bookings/data/sdui/trips/SDUIPrimaryFlightCriteriaData;Lcom/expedia/bookings/data/sdui/trips/SDUISecondaryFlightCriteriaData;)Lcom/expedia/bookings/data/sdui/trips/SDUIFlightSearchCriteriaData;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/trips/SDUIPrimaryFlightCriteriaData;", "getPrimary", "Lcom/expedia/bookings/data/sdui/trips/SDUISecondaryFlightCriteriaData;", "getSecondary", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUIFlightSearchCriteriaData {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final SDUIPrimaryFlightCriteriaData primary;
    private final SDUISecondaryFlightCriteriaData secondary;

    /* compiled from: SDUIFlightSearchCriteriaData.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIFlightSearchCriteriaData$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUIFlightSearchCriteriaData;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUIFlightSearchCriteriaData> serializer() {
            return SDUIFlightSearchCriteriaData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUIFlightSearchCriteriaData(int i14, SDUIPrimaryFlightCriteriaData sDUIPrimaryFlightCriteriaData, SDUISecondaryFlightCriteriaData sDUISecondaryFlightCriteriaData, C66281s2 c66281s2) {
        if (1 != (i14 & 1)) {
            C66206d2.m207664a(i14, 1, SDUIFlightSearchCriteriaData$$serializer.INSTANCE.getDescriptor());
        }
        this.primary = sDUIPrimaryFlightCriteriaData;
        if ((i14 & 2) == 0) {
            this.secondary = null;
        } else {
            this.secondary = sDUISecondaryFlightCriteriaData;
        }
    }

    public static /* synthetic */ SDUIFlightSearchCriteriaData copy$default(SDUIFlightSearchCriteriaData sDUIFlightSearchCriteriaData, SDUIPrimaryFlightCriteriaData sDUIPrimaryFlightCriteriaData, SDUISecondaryFlightCriteriaData sDUISecondaryFlightCriteriaData, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUIPrimaryFlightCriteriaData = sDUIFlightSearchCriteriaData.primary;
        }
        if ((i14 & 2) != 0) {
            sDUISecondaryFlightCriteriaData = sDUIFlightSearchCriteriaData.secondary;
        }
        return sDUIFlightSearchCriteriaData.copy(sDUIPrimaryFlightCriteriaData, sDUISecondaryFlightCriteriaData);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUIFlightSearchCriteriaData self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196976o(serialDesc, 0, SDUIPrimaryFlightCriteriaData$$serializer.INSTANCE, self.primary);
        if (!output.mo196960F(serialDesc, 1) && self.secondary == null) {
            return;
        }
        output.mo196987z(serialDesc, 1, SDUISecondaryFlightCriteriaData$$serializer.INSTANCE, self.secondary);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SDUIPrimaryFlightCriteriaData getPrimary() {
        return this.primary;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUISecondaryFlightCriteriaData getSecondary() {
        return this.secondary;
    }

    @NotNull
    public final SDUIFlightSearchCriteriaData copy(@NotNull SDUIPrimaryFlightCriteriaData primary, SDUISecondaryFlightCriteriaData secondary) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        return new SDUIFlightSearchCriteriaData(primary, secondary);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIFlightSearchCriteriaData)) {
            return false;
        }
        SDUIFlightSearchCriteriaData sDUIFlightSearchCriteriaData = (SDUIFlightSearchCriteriaData) other;
        return Intrinsics.m123810e(this.primary, sDUIFlightSearchCriteriaData.primary) && Intrinsics.m123810e(this.secondary, sDUIFlightSearchCriteriaData.secondary);
    }

    @NotNull
    public final SDUIPrimaryFlightCriteriaData getPrimary() {
        return this.primary;
    }

    public final SDUISecondaryFlightCriteriaData getSecondary() {
        return this.secondary;
    }

    public int hashCode() {
        int iHashCode = this.primary.hashCode() * 31;
        SDUISecondaryFlightCriteriaData sDUISecondaryFlightCriteriaData = this.secondary;
        return iHashCode + (sDUISecondaryFlightCriteriaData == null ? 0 : sDUISecondaryFlightCriteriaData.hashCode());
    }

    @NotNull
    public String toString() {
        return "SDUIFlightSearchCriteriaData(primary=" + this.primary + ", secondary=" + this.secondary + ")";
    }

    public SDUIFlightSearchCriteriaData(@NotNull SDUIPrimaryFlightCriteriaData primary, SDUISecondaryFlightCriteriaData sDUISecondaryFlightCriteriaData) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        this.primary = primary;
        this.secondary = sDUISecondaryFlightCriteriaData;
    }

    public /* synthetic */ SDUIFlightSearchCriteriaData(SDUIPrimaryFlightCriteriaData sDUIPrimaryFlightCriteriaData, SDUISecondaryFlightCriteriaData sDUISecondaryFlightCriteriaData, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(sDUIPrimaryFlightCriteriaData, (i14 & 2) != 0 ? null : sDUISecondaryFlightCriteriaData);
    }
}

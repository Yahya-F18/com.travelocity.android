package com.expedia.bookings.data.sdui.trips;

import java.util.List;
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
import rw3.C66213f;
import rw3.C66281s2;

/* compiled from: SDUITripsEmitSignal.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002+*B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ*\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\tHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010\u001a¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmitSignal;", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;", "signal", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalPair;", "values", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;Ljava/util/List;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;Ljava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmitSignal;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;", "component2", "()Ljava/util/List;", "copy", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;Ljava/util/List;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmitSignal;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;", "getSignal", "Ljava/util/List;", "getValues", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsEmitSignal {

    @NotNull
    private final SDUITripsSignal signal;

    @NotNull
    private final List<SDUITripsSignalPair> values;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, new C66213f(SDUITripsSignalPair$$serializer.INSTANCE)};

    /* compiled from: SDUITripsEmitSignal.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmitSignal$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmitSignal;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsEmitSignal> serializer() {
            return SDUITripsEmitSignal$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsEmitSignal(int i14, SDUITripsSignal sDUITripsSignal, List list, C66281s2 c66281s2) {
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, SDUITripsEmitSignal$$serializer.INSTANCE.getDescriptor());
        }
        this.signal = sDUITripsSignal;
        this.values = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUITripsEmitSignal copy$default(SDUITripsEmitSignal sDUITripsEmitSignal, SDUITripsSignal sDUITripsSignal, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUITripsSignal = sDUITripsEmitSignal.signal;
        }
        if ((i14 & 2) != 0) {
            list = sDUITripsEmitSignal.values;
        }
        return sDUITripsEmitSignal.copy(sDUITripsSignal, list);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsEmitSignal self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196976o(serialDesc, 0, SDUITripsSignal$$serializer.INSTANCE, self.signal);
        output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.values);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SDUITripsSignal getSignal() {
        return this.signal;
    }

    @NotNull
    public final List<SDUITripsSignalPair> component2() {
        return this.values;
    }

    @NotNull
    public final SDUITripsEmitSignal copy(@NotNull SDUITripsSignal signal, @NotNull List<SDUITripsSignalPair> values) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(values, "values");
        return new SDUITripsEmitSignal(signal, values);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsEmitSignal)) {
            return false;
        }
        SDUITripsEmitSignal sDUITripsEmitSignal = (SDUITripsEmitSignal) other;
        return Intrinsics.m123810e(this.signal, sDUITripsEmitSignal.signal) && Intrinsics.m123810e(this.values, sDUITripsEmitSignal.values);
    }

    @NotNull
    public final SDUITripsSignal getSignal() {
        return this.signal;
    }

    @NotNull
    public final List<SDUITripsSignalPair> getValues() {
        return this.values;
    }

    public int hashCode() {
        return (this.signal.hashCode() * 31) + this.values.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUITripsEmitSignal(signal=" + this.signal + ", values=" + this.values + ")";
    }

    public SDUITripsEmitSignal(@NotNull SDUITripsSignal signal, @NotNull List<SDUITripsSignalPair> values) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(values, "values");
        this.signal = signal;
        this.values = values;
    }
}

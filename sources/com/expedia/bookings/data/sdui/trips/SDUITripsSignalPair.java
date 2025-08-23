package com.expedia.bookings.data.sdui.trips;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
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
import rw3.C66234j0;
import rw3.C66281s2;

/* compiled from: SDUITripsEmitSignal.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002*)B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0019¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalPair;", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalPairKey;", Element.JSON_PROPERTY_KEY, "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalValue;", "value", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalPairKey;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalValue;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/trips/SDUITripsSignalPairKey;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalValue;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalPair;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalPairKey;", "component2", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalValue;", "copy", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalPairKey;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalValue;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalPair;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalPairKey;", "getKey", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalValue;", "getValue", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsSignalPair {

    @NotNull
    private final SDUITripsSignalPairKey key;

    @NotNull
    private final SDUITripsSignalValue value;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {C66234j0.m207739b("com.expedia.bookings.data.sdui.trips.SDUITripsSignalPairKey", SDUITripsSignalPairKey.values()), SDUITripsSignalValue.INSTANCE.serializer()};

    /* compiled from: SDUITripsEmitSignal.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalPair$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalPair;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsSignalPair> serializer() {
            return SDUITripsSignalPair$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsSignalPair(int i14, SDUITripsSignalPairKey sDUITripsSignalPairKey, SDUITripsSignalValue sDUITripsSignalValue, C66281s2 c66281s2) {
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, SDUITripsSignalPair$$serializer.INSTANCE.getDescriptor());
        }
        this.key = sDUITripsSignalPairKey;
        this.value = sDUITripsSignalValue;
    }

    public static /* synthetic */ SDUITripsSignalPair copy$default(SDUITripsSignalPair sDUITripsSignalPair, SDUITripsSignalPairKey sDUITripsSignalPairKey, SDUITripsSignalValue sDUITripsSignalValue, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUITripsSignalPairKey = sDUITripsSignalPair.key;
        }
        if ((i14 & 2) != 0) {
            sDUITripsSignalValue = sDUITripsSignalPair.value;
        }
        return sDUITripsSignalPair.copy(sDUITripsSignalPairKey, sDUITripsSignalValue);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsSignalPair self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196976o(serialDesc, 0, interfaceC56343dArr[0], self.key);
        output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.value);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SDUITripsSignalPairKey getKey() {
        return this.key;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final SDUITripsSignalValue getValue() {
        return this.value;
    }

    @NotNull
    public final SDUITripsSignalPair copy(@NotNull SDUITripsSignalPairKey key, @NotNull SDUITripsSignalValue value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return new SDUITripsSignalPair(key, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsSignalPair)) {
            return false;
        }
        SDUITripsSignalPair sDUITripsSignalPair = (SDUITripsSignalPair) other;
        return this.key == sDUITripsSignalPair.key && Intrinsics.m123810e(this.value, sDUITripsSignalPair.value);
    }

    @NotNull
    public final SDUITripsSignalPairKey getKey() {
        return this.key;
    }

    @NotNull
    public final SDUITripsSignalValue getValue() {
        return this.value;
    }

    public int hashCode() {
        return (this.key.hashCode() * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUITripsSignalPair(key=" + this.key + ", value=" + this.value + ")";
    }

    public SDUITripsSignalPair(@NotNull SDUITripsSignalPairKey key, @NotNull SDUITripsSignalValue value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.key = key;
        this.value = value;
    }
}

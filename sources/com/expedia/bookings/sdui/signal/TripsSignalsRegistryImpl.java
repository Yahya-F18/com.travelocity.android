package com.expedia.bookings.sdui.signal;

import com.expedia.bookings.data.sdui.trips.SDUITripsSignal;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Signal;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsSignalsRegistry.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bR'\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/sdui/signal/TripsSignalsRegistryImpl;", "Lcom/expedia/bookings/sdui/signal/TripsSignalsRegistry;", "<init>", "()V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;", "signal", "Lc53/x;", "add", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;)Lc53/x;", "get", "", "", "signalsRegistry$delegate", "Lkotlin/Lazy;", "getSignalsRegistry", "()Ljava/util/Map;", "signalsRegistry", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsSignalsRegistryImpl implements TripsSignalsRegistry {
    public static final int $stable = 8;

    /* renamed from: signalsRegistry$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy signalsRegistry = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.sdui.signal.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TripsSignalsRegistryImpl.signalsRegistry_delegate$lambda$0();
        }
    });

    private final Map<Integer, SDUITripsSignal> getSignalsRegistry() {
        return (Map) this.signalsRegistry.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map signalsRegistry_delegate$lambda$0() {
        return new LinkedHashMap();
    }

    @Override // com.expedia.bookings.sdui.signal.TripsSignalsRegistry
    @NotNull
    public Signal add(@NotNull SDUITripsSignal signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        int iHashCode = signal.hashCode();
        if (getSignalsRegistry().containsKey(Integer.valueOf(iHashCode))) {
            SDUITripsSignal sDUITripsSignal = getSignalsRegistry().get(Integer.valueOf(iHashCode));
            Intrinsics.m123812g(sDUITripsSignal);
            return SignalExtKt.toSignal(sDUITripsSignal);
        }
        getSignalsRegistry().put(Integer.valueOf(iHashCode), signal);
        return SignalExtKt.toSignal(signal);
    }

    @Override // com.expedia.bookings.sdui.signal.TripsSignalsRegistry
    public Signal get(@NotNull SDUITripsSignal signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        SDUITripsSignal sDUITripsSignal = getSignalsRegistry().get(Integer.valueOf(signal.hashCode()));
        if (sDUITripsSignal != null) {
            return SignalExtKt.toSignal(sDUITripsSignal);
        }
        return null;
    }
}

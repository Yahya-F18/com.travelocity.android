package com.expedia.util;

import com.expedia.flights.search.hydration.repository.FlightCacheHydrationDataStore;
import com.google.android.libraries.places.api.model.PlaceTypes;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.C84137w2;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsInitialisationManager.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/util/FlightsInitialisationManager;", "", "Lxv3/k0;", "dispatcher", "<init>", "(Lxv3/k0;)V", "Lcom/expedia/flights/search/hydration/repository/FlightCacheHydrationDataStore;", PlaceTypes.STORE, "", "invalidateFlightsHydrationAsync", "(Lcom/expedia/flights/search/hydration/repository/FlightCacheHydrationDataStore;)V", "Lxv3/o0;", "flightCoroutineScope", "Lxv3/o0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FlightsInitialisationManager {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC84103o0 flightCoroutineScope;

    /* compiled from: FlightsInitialisationManager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.util.FlightsInitialisationManager$invalidateFlightsHydrationAsync$1", m123675f = "FlightsInitialisationManager.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.util.FlightsInitialisationManager$invalidateFlightsHydrationAsync$1 */
    public static final class C183071 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ FlightCacheHydrationDataStore $store;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C183071(FlightCacheHydrationDataStore flightCacheHydrationDataStore, Continuation<? super C183071> continuation) {
            super(2, continuation);
            this.$store = flightCacheHydrationDataStore;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C183071(this.$store, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.$store.invalidateLastHydrationCall();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C183071) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public FlightsInitialisationManager(@NotNull AbstractC84087k0 dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.flightCoroutineScope = C84107p0.m264714a(dispatcher.plus(C84137w2.m264752b(null, 1, null)));
    }

    public final void invalidateFlightsHydrationAsync(@NotNull FlightCacheHydrationDataStore store) {
        Intrinsics.checkNotNullParameter(store, "store");
        C84086k.m264625d(this.flightCoroutineScope, null, null, new C183071(store, null), 3, null);
    }
}

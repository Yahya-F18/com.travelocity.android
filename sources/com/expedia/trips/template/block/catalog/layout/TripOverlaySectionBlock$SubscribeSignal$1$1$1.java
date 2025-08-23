package com.expedia.trips.template.block.catalog.layout;

import androidx.compose.material.C2749h3;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import tv2.C74247k0;
import tv2.TripsToastSignalPayload;
import tz2.InterfaceC74590v;
import wt2.InterfaceC80867b;
import xv3.InterfaceC84103o0;

/* compiled from: TripOverlaySectionBlock.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.trips.template.block.catalog.layout.TripOverlaySectionBlock$SubscribeSignal$1$1$1", m123675f = "TripOverlaySectionBlock.kt", m123676l = {83}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class TripOverlaySectionBlock$SubscribeSignal$1$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ C74247k0 $it;
    final /* synthetic */ InterfaceC80867b $navigator;
    final /* synthetic */ C2749h3 $snackBarHostState;
    final /* synthetic */ InterfaceC74590v $tracking;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripOverlaySectionBlock$SubscribeSignal$1$1$1(C74247k0 c74247k0, C2749h3 c2749h3, InterfaceC74590v interfaceC74590v, InterfaceC80867b interfaceC80867b, Continuation<? super TripOverlaySectionBlock$SubscribeSignal$1$1$1> continuation) {
        super(2, continuation);
        this.$it = c74247k0;
        this.$snackBarHostState = c2749h3;
        this.$tracking = interfaceC74590v;
        this.$navigator = interfaceC80867b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TripOverlaySectionBlock$SubscribeSignal$1$1$1(this.$it, this.$snackBarHostState, this.$tracking, this.$navigator, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            TripOverlaySectionBlock tripOverlaySectionBlock = TripOverlaySectionBlock.INSTANCE;
            TripsToastSignalPayload payload = this.$it.getPayload();
            C2749h3 c2749h3 = this.$snackBarHostState;
            InterfaceC74590v interfaceC74590v = this.$tracking;
            InterfaceC80867b interfaceC80867b = this.$navigator;
            this.label = 1;
            if (tripOverlaySectionBlock.onSignalPayloadReceived(payload, c2749h3, interfaceC74590v, interfaceC80867b, this) == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((TripOverlaySectionBlock$SubscribeSignal$1$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}

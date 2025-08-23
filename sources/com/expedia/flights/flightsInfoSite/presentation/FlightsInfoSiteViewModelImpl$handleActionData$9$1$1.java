package com.expedia.flights.flightsInfoSite.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p415lq.FlightsDialogFragment;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsInfoSiteViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$handleActionData$9$1$1", m123675f = "FlightsInfoSiteViewModelImpl.kt", m123676l = {385, 386}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class FlightsInfoSiteViewModelImpl$handleActionData$9$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ FlightsDialogFragment $it;
    int label;
    final /* synthetic */ FlightsInfoSiteViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsInfoSiteViewModelImpl$handleActionData$9$1$1(FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl, FlightsDialogFragment flightsDialogFragment, Continuation<? super FlightsInfoSiteViewModelImpl$handleActionData$9$1$1> continuation) {
        super(2, continuation);
        this.this$0 = flightsInfoSiteViewModelImpl;
        this.$it = flightsDialogFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlightsInfoSiteViewModelImpl$handleActionData$9$1$1(this.this$0, this.$it, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
    
        if (r5.emit(r1, r4) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.m122984b(r5)
            goto L4c
        L12:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L1a:
            kotlin.ResultKt.m122984b(r5)
            goto L2e
        L1e:
            kotlin.ResultKt.m122984b(r5)
            com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl r5 = r4.this$0
            lq.a5 r1 = r4.$it
            r4.label = r3
            java.lang.Object r5 = r5.addFlightDialogData(r1, r4)
            if (r5 != r0) goto L2e
            goto L4b
        L2e:
            com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl r5 = r4.this$0
            aw3.d0 r5 = com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.access$get_flightsNavigationActionFlow$p(r5)
            com.expedia.flights.flightsInfoSite.presentation.FlightsNavigationActions$ShowSkipToCheckoutDialog r1 = new com.expedia.flights.flightsInfoSite.presentation.FlightsNavigationActions$ShowSkipToCheckoutDialog
            lq.a5 r3 = r4.$it
            md0.j31 r3 = r3.getDialogId()
            java.lang.String r3 = r3.name()
            r1.<init>(r3)
            r4.label = r2
            java.lang.Object r4 = r5.emit(r1, r4)
            if (r4 != r0) goto L4c
        L4b:
            return r0
        L4c:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$handleActionData$9$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((FlightsInfoSiteViewModelImpl$handleActionData$9$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}

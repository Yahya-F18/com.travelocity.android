package com.expedia.flights.flightsInfoSite.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsInfoSiteViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$handleActionData$6$1$1", m123675f = "FlightsInfoSiteViewModelImpl.kt", m123676l = {293, 296}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class FlightsInfoSiteViewModelImpl$handleActionData$6$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $learnMoreDialogId;
    int label;
    final /* synthetic */ FlightsInfoSiteViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsInfoSiteViewModelImpl$handleActionData$6$1$1(FlightsInfoSiteViewModelImpl flightsInfoSiteViewModelImpl, String str, Continuation<? super FlightsInfoSiteViewModelImpl$handleActionData$6$1$1> continuation) {
        super(2, continuation);
        this.this$0 = flightsInfoSiteViewModelImpl;
        this.$learnMoreDialogId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlightsInfoSiteViewModelImpl$handleActionData$6$1$1(this.this$0, this.$learnMoreDialogId, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        if (r6.emit(r1, r5) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.m122984b(r6)
            goto L52
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1a:
            kotlin.ResultKt.m122984b(r6)
            goto L41
        L1e:
            kotlin.ResultKt.m122984b(r6)
            com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl r6 = r5.this$0
            aw3.d0 r6 = com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.access$get_flightsNavigationActionFlow$p(r6)
            r1 = 0
            aw3.C5608k.m25710w(r6, r1)
            com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl r6 = r5.this$0
            aw3.d0 r6 = com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.access$get_flightsNavigationActionFlow$p(r6)
            com.expedia.flights.flightsInfoSite.presentation.FlightsNavigationActions$NavigateToLearnMoreDialog r1 = new com.expedia.flights.flightsInfoSite.presentation.FlightsNavigationActions$NavigateToLearnMoreDialog
            java.lang.String r4 = r5.$learnMoreDialogId
            r1.<init>(r4)
            r5.label = r3
            java.lang.Object r6 = r6.emit(r1, r5)
            if (r6 != r0) goto L41
            goto L51
        L41:
            com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl r6 = r5.this$0
            aw3.e0 r6 = com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl.access$get_pdrpDialogId$p(r6)
            java.lang.String r1 = r5.$learnMoreDialogId
            r5.label = r2
            java.lang.Object r5 = r6.emit(r1, r5)
            if (r5 != r0) goto L52
        L51:
            return r0
        L52:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$handleActionData$6$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((FlightsInfoSiteViewModelImpl$handleActionData$6$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}

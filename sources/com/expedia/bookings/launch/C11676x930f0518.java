package com.expedia.bookings.launch;

import aw3.InterfaceC5606j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import ss.AbandonedCheckoutQuery;

/* compiled from: Merge.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0015\u0010\u0006\u001a\u00118\u0001¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n"}, m122960d2 = {"R", "T", "Law3/j;", "Lkotlin/ParameterName;", "name", "value", "it", "", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$flatMapLatest$3", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {189}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$special$$inlined$flatMapLatest$3 */
/* loaded from: classes4.dex */
public final class C11676x930f0518 extends SuspendLambda implements Function3<InterfaceC5606j<? super AbandonedCheckoutQuery.Data>, Boolean, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11676x930f0518(Continuation continuation, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl) {
        super(3, continuation);
        this.this$0 = phoneLaunchFragmentViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC5606j<? super AbandonedCheckoutQuery.Data> interfaceC5606j, Boolean bool, Continuation<? super Unit> continuation) {
        C11676x930f0518 c11676x930f0518 = new C11676x930f0518(continuation, this.this$0);
        c11676x930f0518.L$0 = interfaceC5606j;
        c11676x930f0518.L$1 = bool;
        return c11676x930f0518.invokeSuspend(Unit.f159932a);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0063  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.m122984b(r7)
            goto L70
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L17:
            kotlin.ResultKt.m122984b(r7)
            java.lang.Object r7 = r6.L$0
            aw3.j r7 = (aw3.InterfaceC5606j) r7
            java.lang.Object r1 = r6.L$1
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r3 = r6.this$0
            com.expedia.bookings.tnl.TnLEvaluator r3 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getTnLEvaluator$p(r3)
            com.expedia.bookings.data.tnl.TnLMVTValue r4 = com.expedia.bookings.data.tnl.TnLMVTValue.FINISH_YOUR_BOOKING
            boolean r3 = r3.isVariant(r4, r2)
            r4 = 0
            if (r3 != 0) goto L4f
            com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r3 = r6.this$0
            com.expedia.bookings.tnl.TnLEvaluator r3 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getTnLEvaluator$p(r3)
            com.expedia.bookings.data.tnl.TnLMVTValue r5 = com.expedia.bookings.data.tnl.TnLMVTValue.FINISH_YOUR_BOOKING_V2
            boolean r3 = r3.isVariantOne(r5, r2)
            if (r3 != 0) goto L4f
            com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r3 = r6.this$0
            com.expedia.bookings.tnl.TnLEvaluator r3 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getTnLEvaluator$p(r3)
            boolean r3 = r3.isVariantTwo(r5, r2)
            if (r3 == 0) goto L63
        L4f:
            if (r1 == 0) goto L63
            com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r1 = r6.this$0
            aw3.e0 r1 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getUserId$p(r1)
            com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$abandonedCheckout$lambda$8$$inlined$flatMapLatest$1 r3 = new com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$abandonedCheckout$lambda$8$$inlined$flatMapLatest$1
            com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r5 = r6.this$0
            r3.<init>(r4, r5)
            aw3.i r1 = aw3.C5608k.m25697k0(r1, r3)
            goto L67
        L63:
            aw3.i r1 = aw3.C5608k.m25661L(r4)
        L67:
            r6.label = r2
            java.lang.Object r6 = aw3.C5608k.m25712y(r7, r1, r6)
            if (r6 != r0) goto L70
            return r0
        L70:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.C11676x930f0518.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

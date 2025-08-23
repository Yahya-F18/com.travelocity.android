package com.expedia.bookings.launch;

import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.uilistitem.MojoItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Merge.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0015\u0010\u0006\u001a\u00118\u0001¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n"}, m122960d2 = {"R", "T", "Law3/j;", "Lkotlin/ParameterName;", "name", "value", "it", "", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$mojoNextUpcomingAndTripsData$$inlined$flatMapLatest$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {189}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$mojoNextUpcomingAndTripsData$$inlined$flatMapLatest$1 */
/* loaded from: classes4.dex */
public final class C11664xa015396 extends SuspendLambda implements Function3<InterfaceC5606j<? super MojoItem>, Boolean, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11664xa015396(Continuation continuation, PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl) {
        super(3, continuation);
        this.this$0 = phoneLaunchFragmentViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC5606j<? super MojoItem> interfaceC5606j, Boolean bool, Continuation<? super Unit> continuation) {
        C11664xa015396 c11664xa015396 = new C11664xa015396(continuation, this.this$0);
        c11664xa015396.L$0 = interfaceC5606j;
        c11664xa015396.L$1 = bool;
        return c11664xa015396.invokeSuspend(Unit.f159932a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0088 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r14.label
            r2 = 1
            if (r1 == 0) goto L18
            if (r1 != r2) goto L10
            kotlin.ResultKt.m122984b(r15)
            goto L89
        L10:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L18:
            kotlin.ResultKt.m122984b(r15)
            java.lang.Object r15 = r14.L$0
            aw3.j r15 = (aw3.InterfaceC5606j) r15
            java.lang.Object r1 = r14.L$1
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L5f
            com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r1 = r14.this$0
            com.expedia.bookings.data.tnl.TnLMVTValue r3 = com.expedia.bookings.data.tnl.TnLMVTValue.MOJO_NEXT_UPCOMING_AND_TRIP_ATTACH
            boolean r1 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$shouldLoadMojoData(r1, r3)
            if (r1 != 0) goto L50
            com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r1 = r14.this$0
            com.expedia.bookings.tnl.TnLEvaluator r1 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getTnLEvaluator$p(r1)
            com.expedia.bookings.data.tnl.TnLMVTValue r3 = com.expedia.bookings.data.tnl.TnLMVTValue.MOJO_ATTACH_LOB_ON_HOME
            r4 = 0
            r5 = 2
            r6 = 0
            boolean r1 = com.expedia.bookings.tnl.TnLEvaluator.DefaultImpls.isVariantOne$default(r1, r3, r4, r5, r6)
            if (r1 != 0) goto L50
            com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r1 = r14.this$0
            com.expedia.bookings.tnl.TnLEvaluator r1 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getTnLEvaluator$p(r1)
            boolean r1 = com.expedia.bookings.tnl.TnLEvaluator.DefaultImpls.isVariantTwo$default(r1, r3, r4, r5, r6)
            if (r1 == 0) goto L5f
        L50:
            com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r3 = r14.this$0
            com.expedia.bookings.services.mojo.MojoParams r4 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getMojoNextUpcomingAndTripParams$p(r3)
            r7 = 6
            r8 = 0
            r5 = 0
            r6 = 0
            aw3.s0 r1 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.getFlowForMojo$default(r3, r4, r5, r6, r7, r8)
            goto L80
        L5f:
            com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl r1 = r14.this$0
            com.expedia.bookings.services.mojo.MojoParams r1 = com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl.access$getMojoNextUpcomingAndTripParams$p(r1)
            md0.rc2 r1 = r1.getMojoContext()
            java.lang.String r5 = r1.getPlacementId()
            com.expedia.bookings.androidcommon.uilistitem.MojoItem r3 = new com.expedia.bookings.androidcommon.uilistitem.MojoItem
            r12 = 236(0xec, float:3.31E-43)
            r13 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            aw3.i r1 = aw3.C5608k.m25661L(r3)
        L80:
            r14.label = r2
            java.lang.Object r14 = aw3.C5608k.m25712y(r15, r1, r14)
            if (r14 != r0) goto L89
            return r0
        L89:
            kotlin.Unit r14 = kotlin.Unit.f159932a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.C11664xa015396.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

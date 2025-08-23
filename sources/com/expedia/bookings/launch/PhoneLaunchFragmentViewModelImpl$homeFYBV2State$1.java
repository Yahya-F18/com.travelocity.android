package com.expedia.bookings.launch;

import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import ss.AbandonedCheckoutPriceDetailsQuery;
import u62.PrepareCheckoutState;

/* compiled from: PhoneLaunchFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Lss/a$c;", "fybPriceDetails", "", "isFybPriceDetailedErrorState", "Lu62/j0;", "prepareCheckoutState", "Lcom/expedia/bookings/launch/HomeFYBState;", "<anonymous>", "(Lss/a$c;ZLu62/j0;)Lcom/expedia/bookings/launch/HomeFYBState;"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$homeFYBV2State$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes4.dex */
public final class PhoneLaunchFragmentViewModelImpl$homeFYBV2State$1 extends SuspendLambda implements Function4<AbandonedCheckoutPriceDetailsQuery.Data, Boolean, PrepareCheckoutState, Continuation<? super HomeFYBState>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    int label;

    public PhoneLaunchFragmentViewModelImpl$homeFYBV2State$1(Continuation<? super PhoneLaunchFragmentViewModelImpl$homeFYBV2State$1> continuation) {
        super(4, continuation);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(AbandonedCheckoutPriceDetailsQuery.Data data, Boolean bool, PrepareCheckoutState prepareCheckoutState, Continuation<? super HomeFYBState> continuation) {
        return invoke(data, bool.booleanValue(), prepareCheckoutState, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        return new HomeFYBState((AbandonedCheckoutPriceDetailsQuery.Data) this.L$0, this.Z$0, (PrepareCheckoutState) this.L$1);
    }

    public final Object invoke(AbandonedCheckoutPriceDetailsQuery.Data data, boolean z14, PrepareCheckoutState prepareCheckoutState, Continuation<? super HomeFYBState> continuation) {
        PhoneLaunchFragmentViewModelImpl$homeFYBV2State$1 phoneLaunchFragmentViewModelImpl$homeFYBV2State$1 = new PhoneLaunchFragmentViewModelImpl$homeFYBV2State$1(continuation);
        phoneLaunchFragmentViewModelImpl$homeFYBV2State$1.L$0 = data;
        phoneLaunchFragmentViewModelImpl$homeFYBV2State$1.Z$0 = z14;
        phoneLaunchFragmentViewModelImpl$homeFYBV2State$1.L$1 = prepareCheckoutState;
        return phoneLaunchFragmentViewModelImpl$homeFYBV2State$1.invokeSuspend(Unit.f159932a);
    }
}

package com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.view;

import com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.p095vm.CancelHeadsUpVm;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import md0.BookingServicingCancelCriteriaInput;
import xv3.InterfaceC84103o0;

/* compiled from: CancelHeadsUpScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.view.CancelHeadsUpScreenKt$CancelHeadsUpScreen$1$1", m123675f = "CancelHeadsUpScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class CancelHeadsUpScreenKt$CancelHeadsUpScreen$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ BookingServicingCancelCriteriaInput $cancelCriteriaInput;
    final /* synthetic */ String $url;
    final /* synthetic */ CancelHeadsUpVm $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CancelHeadsUpScreenKt$CancelHeadsUpScreen$1$1(CancelHeadsUpVm cancelHeadsUpVm, String str, BookingServicingCancelCriteriaInput bookingServicingCancelCriteriaInput, Continuation<? super CancelHeadsUpScreenKt$CancelHeadsUpScreen$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = cancelHeadsUpVm;
        this.$url = str;
        this.$cancelCriteriaInput = bookingServicingCancelCriteriaInput;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CancelHeadsUpScreenKt$CancelHeadsUpScreen$1$1(this.$viewModel, this.$url, this.$cancelCriteriaInput, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        this.$viewModel.createCriteriaInput(this.$url, this.$cancelCriteriaInput);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((CancelHeadsUpScreenKt$CancelHeadsUpScreen$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}

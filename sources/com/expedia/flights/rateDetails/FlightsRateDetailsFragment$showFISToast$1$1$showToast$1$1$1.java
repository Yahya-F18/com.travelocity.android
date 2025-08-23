package com.expedia.flights.rateDetails;

import androidx.compose.material.C2749h3;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsRateDetailsFragment.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.flights.rateDetails.FlightsRateDetailsFragment$showFISToast$1$1$showToast$1$1$1", m123675f = "FlightsRateDetailsFragment.kt", m123676l = {1304}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class FlightsRateDetailsFragment$showFISToast$1$1$showToast$1$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $message;
    final /* synthetic */ C2749h3 $snackbarHost;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsRateDetailsFragment$showFISToast$1$1$showToast$1$1$1(C2749h3 c2749h3, String str, Continuation<? super FlightsRateDetailsFragment$showFISToast$1$1$showToast$1$1$1> continuation) {
        super(2, continuation);
        this.$snackbarHost = c2749h3;
        this.$message = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlightsRateDetailsFragment$showFISToast$1$1$showToast$1$1$1(this.$snackbarHost, this.$message, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            C2749h3 c2749h3 = this.$snackbarHost;
            String str = this.$message;
            this.label = 1;
            if (C2749h3.m10859e(c2749h3, str, null, null, this, 6, null) == objM68194g) {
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
        return ((FlightsRateDetailsFragment$showFISToast$1$1$showToast$1$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}

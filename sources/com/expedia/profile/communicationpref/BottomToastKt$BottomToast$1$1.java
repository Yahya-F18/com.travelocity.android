package com.expedia.profile.communicationpref;

import androidx.compose.material.C2749h3;
import du3.C23268a;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: BottomToast.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.profile.communicationpref.BottomToastKt$BottomToast$1$1", m123675f = "BottomToast.kt", m123676l = {29}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class BottomToastKt$BottomToast$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC53449i1<String> $message;
    final /* synthetic */ C2749h3 $snackBarHost;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomToastKt$BottomToast$1$1(C2749h3 c2749h3, InterfaceC53449i1<String> interfaceC53449i1, Continuation<? super BottomToastKt$BottomToast$1$1> continuation) {
        super(2, continuation);
        this.$snackBarHost = c2749h3;
        this.$message = interfaceC53449i1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BottomToastKt$BottomToast$1$1(this.$snackBarHost, this.$message, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BottomToastKt$BottomToast$1$1 bottomToastKt$BottomToast$1$1;
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            C2749h3 c2749h3 = this.$snackBarHost;
            String value = this.$message.getValue();
            this.label = 1;
            bottomToastKt$BottomToast$1$1 = this;
            if (C2749h3.m10859e(c2749h3, value, null, null, bottomToastKt$BottomToast$1$1, 6, null) == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            bottomToastKt$BottomToast$1$1 = this;
        }
        bottomToastKt$BottomToast$1$1.$message.setValue("");
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((BottomToastKt$BottomToast$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}

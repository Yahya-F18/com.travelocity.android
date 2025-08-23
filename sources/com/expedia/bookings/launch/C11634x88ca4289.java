package com.expedia.bookings.launch;

import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: PhoneLaunchActivityViewModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$handleCommunicationCenterExternalBadging$1$1$1", m123675f = "PhoneLaunchActivityViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$handleCommunicationCenterExternalBadging$1$1$1 */
/* loaded from: classes4.dex */
public final class C11634x88ca4289 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Integer, Unit> $counter;
    /* synthetic */ int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C11634x88ca4289(Function1<? super Integer, Unit> function1, Continuation<? super C11634x88ca4289> continuation) {
        super(2, continuation);
        this.$counter = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C11634x88ca4289 c11634x88ca4289 = new C11634x88ca4289(this.$counter, continuation);
        c11634x88ca4289.I$0 = ((Number) obj).intValue();
        return c11634x88ca4289;
    }

    public final Object invoke(int i14, Continuation<? super Unit> continuation) {
        return ((C11634x88ca4289) create(Integer.valueOf(i14), continuation)).invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        this.$counter.invoke(Boxing.m123672d(this.I$0));
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Unit> continuation) {
        return invoke(num.intValue(), continuation);
    }
}

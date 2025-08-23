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
import kotlin.jvm.functions.Function3;

/* compiled from: PhoneLaunchActivityViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "unseenNotifications", "", "unreadMessages"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$handleCommunicationCenterExternalBadging$1$1$2$1", m123675f = "PhoneLaunchActivityViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.bookings.launch.PhoneLaunchActivityViewModelImpl$handleCommunicationCenterExternalBadging$1$1$2$1 */
/* loaded from: classes4.dex */
public final class C11635x7f43cc97 extends SuspendLambda implements Function3<Integer, Integer, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Integer, Unit> $counter;
    /* synthetic */ int I$0;
    /* synthetic */ int I$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C11635x7f43cc97(Function1<? super Integer, Unit> function1, Continuation<? super C11635x7f43cc97> continuation) {
        super(3, continuation);
        this.$counter = function1;
    }

    public final Object invoke(int i14, int i15, Continuation<? super Unit> continuation) {
        C11635x7f43cc97 c11635x7f43cc97 = new C11635x7f43cc97(this.$counter, continuation);
        c11635x7f43cc97.I$0 = i14;
        c11635x7f43cc97.I$1 = i15;
        return c11635x7f43cc97.invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        this.$counter.invoke(Boxing.m123672d(this.I$0 + this.I$1));
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Integer num, Integer num2, Continuation<? super Unit> continuation) {
        return invoke(num.intValue(), num2.intValue(), continuation);
    }
}

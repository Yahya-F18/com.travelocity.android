package com.expedia.bookings.loyalty;

import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneKeyUser.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.loyalty.OneKeyUserImpl", m123675f = "OneKeyUser.kt", m123676l = {39}, m123677m = "fetchOneKeyUserData-IoAF18A")
/* loaded from: classes4.dex */
public final class OneKeyUserImpl$fetchOneKeyUserData$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OneKeyUserImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneKeyUserImpl$fetchOneKeyUserData$1(OneKeyUserImpl oneKeyUserImpl, Continuation<? super OneKeyUserImpl$fetchOneKeyUserData$1> continuation) {
        super(continuation);
        this.this$0 = oneKeyUserImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo279880fetchOneKeyUserDataIoAF18A = this.this$0.mo279880fetchOneKeyUserDataIoAF18A(this);
        return objMo279880fetchOneKeyUserDataIoAF18A == C23268a.m68194g() ? objMo279880fetchOneKeyUserDataIoAF18A : Result.m122973a(objMo279880fetchOneKeyUserDataIoAF18A);
    }
}

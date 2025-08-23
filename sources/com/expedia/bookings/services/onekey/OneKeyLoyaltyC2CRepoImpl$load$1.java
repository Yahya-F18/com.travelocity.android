package com.expedia.bookings.services.onekey;

import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneKeyLoyaltyC2CRepo.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.services.onekey.OneKeyLoyaltyC2CRepoImpl", m123675f = "OneKeyLoyaltyC2CRepo.kt", m123676l = {21}, m123677m = "load-gIAlu-s")
/* loaded from: classes5.dex */
public final class OneKeyLoyaltyC2CRepoImpl$load$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OneKeyLoyaltyC2CRepoImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneKeyLoyaltyC2CRepoImpl$load$1(OneKeyLoyaltyC2CRepoImpl oneKeyLoyaltyC2CRepoImpl, Continuation<? super OneKeyLoyaltyC2CRepoImpl$load$1> continuation) {
        super(continuation);
        this.this$0 = oneKeyLoyaltyC2CRepoImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo279914loadgIAlus = this.this$0.mo279914loadgIAlus(null, this);
        return objMo279914loadgIAlus == C23268a.m68194g() ? objMo279914loadgIAlus : Result.m122973a(objMo279914loadgIAlus);
    }
}

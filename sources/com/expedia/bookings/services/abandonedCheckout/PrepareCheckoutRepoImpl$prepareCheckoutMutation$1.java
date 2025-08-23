package com.expedia.bookings.services.abandonedCheckout;

import com.google.android.gms.maps.model.PinConfig;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrepareCheckoutRepo.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.services.abandonedCheckout.PrepareCheckoutRepoImpl", m123675f = "PrepareCheckoutRepo.kt", m123676l = {PinConfig.BITMAP_LENGTH_DP}, m123677m = "prepareCheckoutMutation-gIAlu-s")
/* loaded from: classes5.dex */
public final class PrepareCheckoutRepoImpl$prepareCheckoutMutation$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PrepareCheckoutRepoImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrepareCheckoutRepoImpl$prepareCheckoutMutation$1(PrepareCheckoutRepoImpl prepareCheckoutRepoImpl, Continuation<? super PrepareCheckoutRepoImpl$prepareCheckoutMutation$1> continuation) {
        super(continuation);
        this.this$0 = prepareCheckoutRepoImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo279912prepareCheckoutMutationgIAlus = this.this$0.mo279912prepareCheckoutMutationgIAlus(null, this);
        return objMo279912prepareCheckoutMutationgIAlus == C23268a.m68194g() ? objMo279912prepareCheckoutMutationgIAlus : Result.m122973a(objMo279912prepareCheckoutMutationgIAlus);
    }
}

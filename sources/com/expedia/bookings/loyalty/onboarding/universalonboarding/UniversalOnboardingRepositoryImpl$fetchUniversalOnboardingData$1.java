package com.expedia.bookings.loyalty.onboarding.universalonboarding;

import com.google.android.gms.maps.model.PinConfig;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalOnboardingRepository.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepositoryImpl", m123675f = "UniversalOnboardingRepository.kt", m123676l = {PinConfig.BITMAP_LENGTH_DP}, m123677m = "fetchUniversalOnboardingData-IoAF18A")
/* loaded from: classes4.dex */
public final class UniversalOnboardingRepositoryImpl$fetchUniversalOnboardingData$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UniversalOnboardingRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UniversalOnboardingRepositoryImpl$fetchUniversalOnboardingData$1(UniversalOnboardingRepositoryImpl universalOnboardingRepositoryImpl, Continuation<? super UniversalOnboardingRepositoryImpl$fetchUniversalOnboardingData$1> continuation) {
        super(continuation);
        this.this$0 = universalOnboardingRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo279886fetchUniversalOnboardingDataIoAF18A = this.this$0.mo279886fetchUniversalOnboardingDataIoAF18A(this);
        return objMo279886fetchUniversalOnboardingDataIoAF18A == C23268a.m68194g() ? objMo279886fetchUniversalOnboardingDataIoAF18A : Result.m122973a(objMo279886fetchUniversalOnboardingDataIoAF18A);
    }
}

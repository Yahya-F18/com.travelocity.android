package com.expedia.bookings.loyalty.onboarding;

import com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: UniversalOnboardingPostSection.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection$prefetchData$2", m123675f = "UniversalOnboardingPostSection.kt", m123676l = {91}, m123677m = "emit")
/* loaded from: classes4.dex */
public final class UniversalOnboardingPostSection$prefetchData$2$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UniversalOnboardingPostSection.C119382<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UniversalOnboardingPostSection$prefetchData$2$emit$1(UniversalOnboardingPostSection.C119382<? super T> c119382, Continuation<? super UniversalOnboardingPostSection$prefetchData$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = c119382;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(false, (Continuation<? super Unit>) this);
    }
}

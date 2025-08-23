package com.expedia.bookings.loyalty.onboarding;

import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* compiled from: UniversalOnboardingPostSection.kt */
@Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", "", "onlineState", "loggedInState"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection$mergedPrerequisites$1", m123675f = "UniversalOnboardingPostSection.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes4.dex */
public final class UniversalOnboardingPostSection$mergedPrerequisites$1 extends SuspendLambda implements Function3<Boolean, Boolean, Continuation<? super Boolean>, Object> {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    public UniversalOnboardingPostSection$mergedPrerequisites$1(Continuation<? super UniversalOnboardingPostSection$mergedPrerequisites$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Boolean bool2, Continuation<? super Boolean> continuation) {
        return invoke(bool.booleanValue(), bool2.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        return Boxing.m123669a(this.Z$0 && this.Z$1);
    }

    public final Object invoke(boolean z14, boolean z15, Continuation<? super Boolean> continuation) {
        UniversalOnboardingPostSection$mergedPrerequisites$1 universalOnboardingPostSection$mergedPrerequisites$1 = new UniversalOnboardingPostSection$mergedPrerequisites$1(continuation);
        universalOnboardingPostSection$mergedPrerequisites$1.Z$0 = z14;
        universalOnboardingPostSection$mergedPrerequisites$1.Z$1 = z15;
        return universalOnboardingPostSection$mergedPrerequisites$1.invokeSuspend(Unit.f159932a);
    }
}

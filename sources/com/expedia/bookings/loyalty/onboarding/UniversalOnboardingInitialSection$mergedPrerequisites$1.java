package com.expedia.bookings.loyalty.onboarding;

import com.expedia.bookings.tnl.TnlSDKInitializationData;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* compiled from: UniversalOnboardingInitialSection.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, m122960d2 = {"<anonymous>", "", "hasSeenOnboarding", "isAuthenticated", "tnlState", "Lcom/expedia/bookings/tnl/TnlSDKInitializationData;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection$mergedPrerequisites$1", m123675f = "UniversalOnboardingInitialSection.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes4.dex */
public final class UniversalOnboardingInitialSection$mergedPrerequisites$1 extends SuspendLambda implements Function4<Boolean, Boolean, TnlSDKInitializationData, Continuation<? super Boolean>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    public UniversalOnboardingInitialSection$mergedPrerequisites$1(Continuation<? super UniversalOnboardingInitialSection$mergedPrerequisites$1> continuation) {
        super(4, continuation);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Boolean bool2, TnlSDKInitializationData tnlSDKInitializationData, Continuation<? super Boolean> continuation) {
        return invoke(bool.booleanValue(), bool2.booleanValue(), tnlSDKInitializationData, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        return Boxing.m123669a((this.Z$0 || this.Z$1 || !((TnlSDKInitializationData) this.L$0).isReady()) ? false : true);
    }

    public final Object invoke(boolean z14, boolean z15, TnlSDKInitializationData tnlSDKInitializationData, Continuation<? super Boolean> continuation) {
        UniversalOnboardingInitialSection$mergedPrerequisites$1 universalOnboardingInitialSection$mergedPrerequisites$1 = new UniversalOnboardingInitialSection$mergedPrerequisites$1(continuation);
        universalOnboardingInitialSection$mergedPrerequisites$1.Z$0 = z14;
        universalOnboardingInitialSection$mergedPrerequisites$1.Z$1 = z15;
        universalOnboardingInitialSection$mergedPrerequisites$1.L$0 = tnlSDKInitializationData;
        return universalOnboardingInitialSection$mergedPrerequisites$1.invokeSuspend(Unit.f159932a);
    }
}

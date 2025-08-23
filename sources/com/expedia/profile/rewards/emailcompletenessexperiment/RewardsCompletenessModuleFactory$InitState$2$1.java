package com.expedia.profile.rewards.emailcompletenessexperiment;

import cy.UniversalProfileCompletenessQuery;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import qw1.InterfaceC63274u;
import xv3.InterfaceC84103o0;

/* compiled from: RewardsCompletenessModuleFactory.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.profile.rewards.emailcompletenessexperiment.RewardsCompletenessModuleFactory$InitState$2$1", m123675f = "RewardsCompletenessModuleFactory.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class RewardsCompletenessModuleFactory$InitState$2$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ UniversalProfileCompletenessQuery $query;
    int label;
    final /* synthetic */ RewardsCompletenessModuleFactory this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardsCompletenessModuleFactory$InitState$2$1(RewardsCompletenessModuleFactory rewardsCompletenessModuleFactory, UniversalProfileCompletenessQuery universalProfileCompletenessQuery, Continuation<? super RewardsCompletenessModuleFactory$InitState$2$1> continuation) {
        super(2, continuation);
        this.this$0 = rewardsCompletenessModuleFactory;
        this.$query = universalProfileCompletenessQuery;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RewardsCompletenessModuleFactory$InitState$2$1(this.this$0, this.$query, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        InterfaceC63274u.a.m196744a(this.this$0.getProfileCompletenessViewModel$profile_release(), this.$query, null, null, false, 14, null);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((RewardsCompletenessModuleFactory$InitState$2$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}

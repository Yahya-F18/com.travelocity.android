package com.expedia.profile.rewards.hub;

import ji2.AbstractC36676d;
import ji2.ComponentStateUpdate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import uz2.EGErrorLocation;
import xv3.InterfaceC84103o0;

/* compiled from: RewardsHubScreenViewModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.profile.rewards.hub.RewardsHubScreenViewModel$2$1$1", m123675f = "RewardsHubScreenViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class RewardsHubScreenViewModel$2$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ AbstractC36676d $componentState;
    final /* synthetic */ ComponentStateUpdate $signal;
    int label;
    final /* synthetic */ RewardsHubScreenViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardsHubScreenViewModel$2$1$1(AbstractC36676d abstractC36676d, RewardsHubScreenViewModel rewardsHubScreenViewModel, ComponentStateUpdate componentStateUpdate, Continuation<? super RewardsHubScreenViewModel$2$1$1> continuation) {
        super(2, continuation);
        this.$componentState = abstractC36676d;
        this.this$0 = rewardsHubScreenViewModel;
        this.$signal = componentStateUpdate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$2$lambda$1$lambda$0(EGErrorLocation eGErrorLocation) {
        return "line=" + eGErrorLocation.getLine() + ",column=" + eGErrorLocation.getColumn();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RewardsHubScreenViewModel$2$1$1(this.$componentState, this.this$0, this.$signal, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00d1  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.profile.rewards.hub.RewardsHubScreenViewModel$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((RewardsHubScreenViewModel$2$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}

package com.expedia.bookings.launch;

import bg.InlineNotification;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import p353jl.SweepstakesBannerQuery;
import re.ReferAFriendTile;

/* compiled from: PhoneLaunchFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m122960d2 = {"", "Lbg/a$j;", "flowForRafUsingSurface", "Lre/cc0;", "flowForRaf", "Ljl/c$d;", "sweepstakesBannerQueryData", "Lcom/expedia/bookings/launch/ReferralCollectionState;", "<anonymous>", "(Ljava/util/List;Lre/cc0;Ljl/c$d;)Lcom/expedia/bookings/launch/ReferralCollectionState;"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$referralCollectionState$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes4.dex */
public final class PhoneLaunchFragmentViewModelImpl$referralCollectionState$1 extends SuspendLambda implements Function4<List<? extends InlineNotification.SubBody>, ReferAFriendTile, SweepstakesBannerQuery.Data, Continuation<? super ReferralCollectionState>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;

    public PhoneLaunchFragmentViewModelImpl$referralCollectionState$1(Continuation<? super PhoneLaunchFragmentViewModelImpl$referralCollectionState$1> continuation) {
        super(4, continuation);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(List<? extends InlineNotification.SubBody> list, ReferAFriendTile referAFriendTile, SweepstakesBannerQuery.Data data, Continuation<? super ReferralCollectionState> continuation) {
        return invoke2((List<InlineNotification.SubBody>) list, referAFriendTile, data, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        return new ReferralCollectionState((List) this.L$0, (ReferAFriendTile) this.L$1, (SweepstakesBannerQuery.Data) this.L$2);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(List<InlineNotification.SubBody> list, ReferAFriendTile referAFriendTile, SweepstakesBannerQuery.Data data, Continuation<? super ReferralCollectionState> continuation) {
        PhoneLaunchFragmentViewModelImpl$referralCollectionState$1 phoneLaunchFragmentViewModelImpl$referralCollectionState$1 = new PhoneLaunchFragmentViewModelImpl$referralCollectionState$1(continuation);
        phoneLaunchFragmentViewModelImpl$referralCollectionState$1.L$0 = list;
        phoneLaunchFragmentViewModelImpl$referralCollectionState$1.L$1 = referAFriendTile;
        phoneLaunchFragmentViewModelImpl$referralCollectionState$1.L$2 = data;
        return phoneLaunchFragmentViewModelImpl$referralCollectionState$1.invokeSuspend(Unit.f159932a);
    }
}

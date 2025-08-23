package com.expedia.profile.personalinfo;

import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.platformfeatures.result.EGResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import ma.InterfaceC46486m0;

/* compiled from: GQLFragmentCollector.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1$doCollect$2", m123675f = "GQLFragmentCollector.kt", m123676l = {PendingPointsDialogFragment.CRUISE_DAYS, 46, 51, 56}, m123677m = "emit")
/* loaded from: classes6.dex */
public final class GQLFragmentCollectorImpl$collect$1$1$doCollect$2$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GQLFragmentCollectorImpl$collect$1$1$doCollect$2<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GQLFragmentCollectorImpl$collect$1$1$doCollect$2$emit$1(GQLFragmentCollectorImpl$collect$1$1$doCollect$2<? super T> gQLFragmentCollectorImpl$collect$1$1$doCollect$2, Continuation<? super GQLFragmentCollectorImpl$collect$1$1$doCollect$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = gQLFragmentCollectorImpl$collect$1$1$doCollect$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((EGResult<? extends InterfaceC46486m0>) null, (Continuation<? super Unit>) this);
    }
}

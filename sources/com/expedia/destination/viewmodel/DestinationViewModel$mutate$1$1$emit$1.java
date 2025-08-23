package com.expedia.destination.viewmodel;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.destination.viewmodel.DestinationViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import p709wm.AddDestinationToWishlistMutation;

/* compiled from: DestinationViewModel.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.destination.viewmodel.DestinationViewModel$mutate$1$1", m123675f = "DestinationViewModel.kt", m123676l = {248}, m123677m = "emit")
/* loaded from: classes5.dex */
public final class DestinationViewModel$mutate$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DestinationViewModel.C143971.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DestinationViewModel$mutate$1$1$emit$1(DestinationViewModel.C143971.AnonymousClass1<? super T> anonymousClass1, Continuation<? super DestinationViewModel$mutate$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((EGResult<AddDestinationToWishlistMutation.Data>) null, (Continuation<? super Unit>) this);
    }
}

package com.expedia.offline.toast;

import com.expedia.offline.toast.TripsOfflineAppViewModelImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: TripsOfflineAppViewModel.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.offline.toast.TripsOfflineAppViewModelImpl$2$1", m123675f = "TripsOfflineAppViewModel.kt", m123676l = {55}, m123677m = "emit")
/* loaded from: classes6.dex */
public final class TripsOfflineAppViewModelImpl$2$1$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TripsOfflineAppViewModelImpl.C163862.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TripsOfflineAppViewModelImpl$2$1$emit$1(TripsOfflineAppViewModelImpl.C163862.AnonymousClass1<? super T> anonymousClass1, Continuation<? super TripsOfflineAppViewModelImpl$2$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((Unit) null, (Continuation<? super Unit>) this);
    }
}

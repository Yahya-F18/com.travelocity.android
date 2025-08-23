package com.expedia.performance.rum;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: RumPerformanceTrackerProvider.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.performance.rum.RumPerformanceTrackerProvider", m123675f = "RumPerformanceTrackerProvider.kt", m123676l = {201}, m123677m = "trackPerformanceEvent$PerformanceTracker_release")
/* loaded from: classes6.dex */
public final class RumPerformanceTrackerProvider$trackPerformanceEvent$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RumPerformanceTrackerProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RumPerformanceTrackerProvider$trackPerformanceEvent$1(RumPerformanceTrackerProvider rumPerformanceTrackerProvider, Continuation<? super RumPerformanceTrackerProvider$trackPerformanceEvent$1> continuation) {
        super(continuation);
        this.this$0 = rumPerformanceTrackerProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.trackPerformanceEvent$PerformanceTracker_release(null, null, this);
    }
}

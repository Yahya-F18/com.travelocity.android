package com.expedia.flights.results;

import com.expedia.flights.results.FlightResultsFragment;
import com.expedia.flights.search.FlightsSearchHandlerState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FlightResultsFragment.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$observeSearchHandlerStateForUSF$1$1$1", m123675f = "FlightResultsFragment.kt", m123676l = {1253, 1265}, m123677m = "emit")
/* renamed from: com.expedia.flights.results.FlightResultsFragment$observeSearchHandlerStateForUSF$1$1$1$emit$1 */
/* loaded from: classes5.dex */
public final class C14840x4a325c21 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FlightResultsFragment.C148391.AnonymousClass1.C894701<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C14840x4a325c21(FlightResultsFragment.C148391.AnonymousClass1.C894701<? super T> c894701, Continuation<? super C14840x4a325c21> continuation) {
        super(continuation);
        this.this$0 = c894701;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((FlightsSearchHandlerState) null, (Continuation<? super Unit>) this);
    }
}

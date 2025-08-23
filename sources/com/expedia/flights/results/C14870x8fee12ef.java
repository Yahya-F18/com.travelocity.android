package com.expedia.flights.results;

import com.expedia.flights.search.FlightsSearchHandlerState;
import com.expedia.flights.search.LoadedComplete;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: FlightsResultsFragmentViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", "Lcom/expedia/flights/search/FlightsSearchHandlerState;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.flights.results.FlightsResultsFragmentViewModelImpl$observeSearchHandlerState$1$1$1", m123675f = "FlightsResultsFragmentViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.flights.results.FlightsResultsFragmentViewModelImpl$observeSearchHandlerState$1$1$1 */
/* loaded from: classes5.dex */
public final class C14870x8fee12ef extends SuspendLambda implements Function2<FlightsSearchHandlerState, Continuation<? super Boolean>, Object> {
    /* synthetic */ Object L$0;
    int label;

    public C14870x8fee12ef(Continuation<? super C14870x8fee12ef> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C14870x8fee12ef c14870x8fee12ef = new C14870x8fee12ef(continuation);
        c14870x8fee12ef.L$0 = obj;
        return c14870x8fee12ef;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlightsSearchHandlerState flightsSearchHandlerState, Continuation<? super Boolean> continuation) {
        return ((C14870x8fee12ef) create(flightsSearchHandlerState, continuation)).invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        return Boxing.m123669a(((FlightsSearchHandlerState) this.L$0) instanceof LoadedComplete);
    }
}

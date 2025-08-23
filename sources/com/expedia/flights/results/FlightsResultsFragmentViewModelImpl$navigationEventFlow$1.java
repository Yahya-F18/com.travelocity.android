package com.expedia.flights.results;

import com.expedia.flights.results.navigation.NavigationEvent;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: FlightsResultsFragmentViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", "Lcom/expedia/flights/results/navigation/NavigationEvent;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.flights.results.FlightsResultsFragmentViewModelImpl$navigationEventFlow$1", m123675f = "FlightsResultsFragmentViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class FlightsResultsFragmentViewModelImpl$navigationEventFlow$1 extends SuspendLambda implements Function2<NavigationEvent, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ FlightsResultsFragmentViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsResultsFragmentViewModelImpl$navigationEventFlow$1(FlightsResultsFragmentViewModelImpl flightsResultsFragmentViewModelImpl, Continuation<? super FlightsResultsFragmentViewModelImpl$navigationEventFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = flightsResultsFragmentViewModelImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlightsResultsFragmentViewModelImpl$navigationEventFlow$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(NavigationEvent navigationEvent, Continuation<? super Unit> continuation) {
        return ((FlightsResultsFragmentViewModelImpl$navigationEventFlow$1) create(navigationEvent, continuation)).invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        this.this$0._navigationEventLiveData.setValue(null);
        return Unit.f159932a;
    }
}

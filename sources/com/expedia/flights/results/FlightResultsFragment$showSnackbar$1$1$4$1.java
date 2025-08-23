package com.expedia.flights.results;

import com.expedia.flights.results.priceInsights.presentation.viewmodel.PriceInsightsViewModel;
import com.p063eg.clickstream.schema_v5.Event;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ll2.PriceInsightsEGDSToastData;
import xv3.InterfaceC84103o0;

/* compiled from: FlightResultsFragment.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$showSnackbar$1$1$4$1", m123675f = "FlightResultsFragment.kt", m123676l = {}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightResultsFragment$showSnackbar$1$1$4$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ PriceInsightsEGDSToastData $data;
    int label;
    final /* synthetic */ FlightResultsFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightResultsFragment$showSnackbar$1$1$4$1(PriceInsightsEGDSToastData priceInsightsEGDSToastData, FlightResultsFragment flightResultsFragment, Continuation<? super FlightResultsFragment$showSnackbar$1$1$4$1> continuation) {
        super(2, continuation);
        this.$data = priceInsightsEGDSToastData;
        this.this$0 = flightResultsFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlightResultsFragment$showSnackbar$1$1$4$1(this.$data, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        Pair<Event, String> pairM139658g = this.$data.m139658g();
        if (pairM139658g != null) {
            PriceInsightsViewModel priceInsightsViewModel = this.this$0.priceInsightsViewModel;
            if (priceInsightsViewModel == null) {
                Intrinsics.m123828w("priceInsightsViewModel");
                priceInsightsViewModel = null;
            }
            priceInsightsViewModel.trackEvent(pairM139658g);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((FlightResultsFragment$showSnackbar$1$1$4$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}

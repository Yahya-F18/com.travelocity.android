package com.expedia.flights.results.recyclerView.viewHolders;

import aw3.InterfaceC5595d0;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p714wr.FlightsOfferSponsoredAirline;
import p714wr.FlightsStandardOffer;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsResultsListingViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder$SetFslComponent$1$1$1$1$1", m123675f = "FlightsResultsListingViewHolder.kt", m123676l = {576}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class FlightsResultsListingViewHolder$SetFslComponent$1$1$1$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ FlightsStandardOffer $data;
    int label;
    final /* synthetic */ FlightsResultsListingViewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsResultsListingViewHolder$SetFslComponent$1$1$1$1$1(FlightsResultsListingViewHolder flightsResultsListingViewHolder, FlightsStandardOffer flightsStandardOffer, Continuation<? super FlightsResultsListingViewHolder$SetFslComponent$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = flightsResultsListingViewHolder;
        this.$data = flightsStandardOffer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlightsResultsListingViewHolder$SetFslComponent$1$1$1$1$1(this.this$0, this.$data, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlightsOfferSponsoredAirline flightsOfferSponsoredAirline;
        FlightsOfferSponsoredAirline.SponsoredBeacons sponsoredBeacons;
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5595d0<List<String>> flightsFslViewSharedFlow = this.this$0.flightsSponsoredFlowProvider.getFlightsFslViewSharedFlow();
            FlightsStandardOffer.SponsoredAirline sponsoredAirline = this.$data.getSponsoredAirline();
            List<String> listM254233b = (sponsoredAirline == null || (flightsOfferSponsoredAirline = sponsoredAirline.getFlightsOfferSponsoredAirline()) == null || (sponsoredBeacons = flightsOfferSponsoredAirline.getSponsoredBeacons()) == null) ? null : sponsoredBeacons.m254233b();
            this.label = 1;
            if (flightsFslViewSharedFlow.emit(listM254233b, this) == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((FlightsResultsListingViewHolder$SetFslComponent$1$1$1$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}

package com.expedia.flights.flightsInfoSite.navigation;

import com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import md0.mc1;
import z32.AbstractC86722e;

/* compiled from: FlightsInfoSiteNavigation.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lz32/e;", "", "<anonymous>", "(Lz32/e;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.navigation.FlightsInfoSiteNavigationKt$seatDetailsScreen$1$2$1$1", m123675f = "FlightsInfoSiteNavigation.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class FlightsInfoSiteNavigationKt$seatDetailsScreen$1$2$1$1 extends SuspendLambda implements Function2<AbstractC86722e, Continuation<? super Unit>, Object> {
    final /* synthetic */ FlightsInfoSiteViewModel $flightsInfoSiteViewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsInfoSiteNavigationKt$seatDetailsScreen$1$2$1$1(FlightsInfoSiteViewModel flightsInfoSiteViewModel, Continuation<? super FlightsInfoSiteNavigationKt$seatDetailsScreen$1$2$1$1> continuation) {
        super(2, continuation);
        this.$flightsInfoSiteViewModel = flightsInfoSiteViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FlightsInfoSiteNavigationKt$seatDetailsScreen$1$2$1$1 flightsInfoSiteNavigationKt$seatDetailsScreen$1$2$1$1 = new FlightsInfoSiteNavigationKt$seatDetailsScreen$1$2$1$1(this.$flightsInfoSiteViewModel, continuation);
        flightsInfoSiteNavigationKt$seatDetailsScreen$1$2$1$1.L$0 = obj;
        return flightsInfoSiteNavigationKt$seatDetailsScreen$1$2$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        AbstractC86722e abstractC86722e = (AbstractC86722e) this.L$0;
        abstractC86722e.mo272219t3(this.$flightsInfoSiteViewModel.getJourneyContinuationId(), this.$flightsInfoSiteViewModel.getUpsellOfferToken());
        abstractC86722e.mo272225z3(this.$flightsInfoSiteViewModel.getTripType());
        abstractC86722e.mo272223x3();
        this.$flightsInfoSiteViewModel.updatePrefetchDone(mc1.f195660k);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC86722e abstractC86722e, Continuation<? super Unit> continuation) {
        return ((FlightsInfoSiteNavigationKt$seatDetailsScreen$1$2$1$1) create(abstractC86722e, continuation)).invokeSuspend(Unit.f159932a);
    }
}

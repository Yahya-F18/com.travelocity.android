package com.expedia.flights.flightsInfoSite.navigation;

import com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel;
import du3.C23268a;
import f42.AbstractC26353g0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import md0.mc1;

/* compiled from: FlightsInfoSiteNavigation.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf42/g0;", "", "<anonymous>", "(Lf42/g0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.navigation.FlightsInfoSiteNavigationKt$flightInfoScreen$1$1$1$1", m123675f = "FlightsInfoSiteNavigation.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class FlightsInfoSiteNavigationKt$flightInfoScreen$1$1$1$1 extends SuspendLambda implements Function2<AbstractC26353g0, Continuation<? super Unit>, Object> {
    final /* synthetic */ FlightsInfoSiteViewModel $flightsInfoSiteViewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsInfoSiteNavigationKt$flightInfoScreen$1$1$1$1(FlightsInfoSiteViewModel flightsInfoSiteViewModel, Continuation<? super FlightsInfoSiteNavigationKt$flightInfoScreen$1$1$1$1> continuation) {
        super(2, continuation);
        this.$flightsInfoSiteViewModel = flightsInfoSiteViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FlightsInfoSiteNavigationKt$flightInfoScreen$1$1$1$1 flightsInfoSiteNavigationKt$flightInfoScreen$1$1$1$1 = new FlightsInfoSiteNavigationKt$flightInfoScreen$1$1$1$1(this.$flightsInfoSiteViewModel, continuation);
        flightsInfoSiteNavigationKt$flightInfoScreen$1$1$1$1.L$0 = obj;
        return flightsInfoSiteNavigationKt$flightInfoScreen$1$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC26353g0 abstractC26353g0, Continuation<? super Unit> continuation) {
        return ((FlightsInfoSiteNavigationKt$flightInfoScreen$1$1$1$1) create(abstractC26353g0, continuation)).invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        AbstractC26353g0 abstractC26353g0 = (AbstractC26353g0) this.L$0;
        abstractC26353g0.mo78290A3(this.$flightsInfoSiteViewModel.getJourneyContinuationId(), this.$flightsInfoSiteViewModel.getUpsellOfferToken(), this.$flightsInfoSiteViewModel.getTripType());
        abstractC26353g0.mo78294E3();
        this.$flightsInfoSiteViewModel.updatePrefetchDone(mc1.f195660k);
        return Unit.f159932a;
    }
}

package com.expedia.flights.flightsInfoSite.presentation.flightInfoScreen;

import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import md0.FlightsDetailCriteriaInput;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsInfoScreenToolbar.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.flightInfoScreen.FlightsInfoScreenToolbarKt$FlightsInfoSiteToolbar$1$1", m123675f = "FlightsInfoScreenToolbar.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class FlightsInfoScreenToolbarKt$FlightsInfoSiteToolbar$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ FlightsDetailCriteriaInput $detailCriteriaInput;
    final /* synthetic */ String $displayName;
    final /* synthetic */ FlightsInfoSiteViewModel $flightsInfoSiteViewModel;
    final /* synthetic */ NewGrowthViewModel $growthViewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsInfoScreenToolbarKt$FlightsInfoSiteToolbar$1$1(FlightsDetailCriteriaInput flightsDetailCriteriaInput, NewGrowthViewModel newGrowthViewModel, FlightsInfoSiteViewModel flightsInfoSiteViewModel, String str, Continuation<? super FlightsInfoScreenToolbarKt$FlightsInfoSiteToolbar$1$1> continuation) {
        super(2, continuation);
        this.$detailCriteriaInput = flightsDetailCriteriaInput;
        this.$growthViewModel = newGrowthViewModel;
        this.$flightsInfoSiteViewModel = flightsInfoSiteViewModel;
        this.$displayName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlightsInfoScreenToolbarKt$FlightsInfoSiteToolbar$1$1(this.$detailCriteriaInput, this.$growthViewModel, this.$flightsInfoSiteViewModel, this.$displayName, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String journeyContinuationId;
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        FlightsDetailCriteriaInput flightsDetailCriteriaInput = this.$detailCriteriaInput;
        if (flightsDetailCriteriaInput != null && (journeyContinuationId = flightsDetailCriteriaInput.getJourneyContinuationId()) != null) {
            this.$growthViewModel.shareData(this.$flightsInfoSiteViewModel.getGrowthButtonData(this.$displayName, journeyContinuationId));
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((FlightsInfoScreenToolbarKt$FlightsInfoSiteToolbar$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}

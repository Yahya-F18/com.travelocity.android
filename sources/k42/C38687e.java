package k42;

import c32.EnumC7468c;
import c52.FlightDetailsSheetData;
import c52.FlightsJourneySummaryHeadingData;
import e52.AbstractC24049c;
import e52.C24064h;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import l62.OneClickFareUpgradeDataHelper;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.FlightsDetailCriteriaInput;
import md0.InsuranceCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p650uq.FlightsOneClickFareUpgradeLoadedFragment;
import x42.AbstractC81561a;

/* compiled from: FlightDetailsStepInputData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lk42/f;", "Le52/h;", "flightsActionHandler", "Lkotlin/Function1;", "Lx42/a;", "", "viewState", "Lkotlin/Function0;", "errorCallback", "Ll62/w;", "d", "(Lk42/f;Le52/h;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ll62/w;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k42.e */
/* loaded from: classes19.dex */
public final class C38687e {
    @NotNull
    /* renamed from: d */
    public static final OneClickFareUpgradeDataHelper m115659d(@NotNull FlightInfoSiteDetailsStepInputParams flightInfoSiteDetailsStepInputParams, @NotNull final C24064h flightsActionHandler, @NotNull final Function1<? super AbstractC81561a, Unit> viewState, @NotNull Function0<Unit> errorCallback) {
        Intrinsics.checkNotNullParameter(flightInfoSiteDetailsStepInputParams, "<this>");
        Intrinsics.checkNotNullParameter(flightsActionHandler, "flightsActionHandler");
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        AbstractC46506w0<FlightsDetailComponentsCriteriaInput> abstractC46506w0M115665c = flightInfoSiteDetailsStepInputParams.m115665c();
        AbstractC46506w0<FlightsDetailCriteriaInput> abstractC46506w0M115666d = flightInfoSiteDetailsStepInputParams.m115666d();
        AbstractC46506w0<InsuranceCriteriaInput> abstractC46506w0M115667e = flightInfoSiteDetailsStepInputParams.m115667e();
        List<FlightsJourneySummaryHeadingData> listM115668f = flightInfoSiteDetailsStepInputParams.m115668f();
        boolean raaoFareUpgradeEnabled = flightInfoSiteDetailsStepInputParams.getFlightDetailsStepFlags().getRaaoFareUpgradeEnabled();
        ContextInput contextInput = flightInfoSiteDetailsStepInputParams.getContextInput();
        return new OneClickFareUpgradeDataHelper(flightsActionHandler, abstractC46506w0M115665c, abstractC46506w0M115666d, null, abstractC46506w0M115667e, listM115668f, flightInfoSiteDetailsStepInputParams.getFlightDetailsStepFlags().m115654c(), flightInfoSiteDetailsStepInputParams.getFlightDetailsStepFlags().m115653b(), errorCallback, new Function1() { // from class: k42.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C38687e.m115660e(viewState, (EnumC7468c) obj);
            }
        }, contextInput, raaoFareUpgradeEnabled, flightInfoSiteDetailsStepInputParams.getFlightDetailsStepFlags().getIsFlightDetailsSheetEnabled(), new Function1() { // from class: k42.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C38687e.m115661f(flightsActionHandler, (FlightDetailsSheetData) obj);
            }
        }, new Function2() { // from class: k42.d
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C38687e.m115662g(flightsActionHandler, (List) obj, (FlightsOneClickFareUpgradeLoadedFragment.LastSelectedOfferTokensInformation) obj2);
            }
        }, null, 32776, null);
    }

    /* renamed from: e */
    public static final Unit m115660e(Function1 function1, EnumC7468c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new AbstractC81561a.FlightsKeyComponentsLoaded(it, null));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m115661f(C24064h c24064h, FlightDetailsSheetData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        c24064h.mo70884b(new AbstractC24049c.FlightsDetailsLinkClick(null, data));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m115662g(C24064h c24064h, List dnfData, FlightsOneClickFareUpgradeLoadedFragment.LastSelectedOfferTokensInformation lastSelectedOfferTokensInformation) {
        Intrinsics.checkNotNullParameter(dnfData, "dnfData");
        c24064h.mo70884b(new AbstractC24049c.FlightsDetailsAndFareData(null, dnfData, lastSelectedOfferTokensInformation));
        return Unit.f159932a;
    }
}

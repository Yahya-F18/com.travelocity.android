package com.expedia.flights.flightsInfoSite.data;

import com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteQueryInputKt;
import com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler;
import com.expedia.flights.search.params.FlightsRateDetailsMetaParams;
import com.expedia.flights.shared.ToolbarData;
import e52.AbstractC24049c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k42.FlightDetailsStepFlags;
import k42.FlightInfoSiteDetailsStepInputParams;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.collections.C41081x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.FlightsDetailCriteriaInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchContextInput;
import md0.GraphQLPairInput;
import md0.InsuranceCriteriaInput;
import md0.MoneyInput;
import md0.i91;
import md0.mc1;
import md0.ud1;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;
import p415lq.FlightsJourneySearchCriteria;
import p415lq.InsuranceCriteriaFragment;
import p43.EnumC59477f;
import p813zj.ShoppingContext;
import q42.FlightInfoSitePriceSummaryInputParams;

/* compiled from: FlightsInfoSiteQueryInput.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000b\u001a\u001b\u0010\u0012\u001a\u00020\u0011*\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0014\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015\u001a!\u0010\u001b\u001a\u00020\u001a*\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001c\u001a-\u0010!\u001a\u00020 *\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u001d¢\u0006\u0004\b!\u0010\"\u001a\u0011\u0010%\u001a\u00020$*\u00020#¢\u0006\u0004\b%\u0010&\u001a\u0011\u0010)\u001a\u00020(*\u00020'¢\u0006\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/FlightsRateDetailsDataHandler;", "Lcom/expedia/flights/shared/ToolbarData;", "toolbarData", "Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteQueryInputProvider;", "toFlightsInfoSiteQueryInputProvider", "(Lcom/expedia/flights/rateDetails/FlightsRateDetailsDataHandler;Lcom/expedia/flights/shared/ToolbarData;)Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteQueryInputProvider;", "Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;", "metaParams", "Lma/w0;", "Lmd0/uc2;", "createMoneyInput", "(Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;)Lma/w0;", "", "Lmd0/df1;", "getQueryParams", "Lmd0/i91;", "queryState", "Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteQueryInput;", "getFlightDetailsQueryInputs", "(Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteQueryInputProvider;Lmd0/i91;)Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteQueryInput;", "toFlightDetailsQueryInputs", "(Lcom/expedia/flights/rateDetails/FlightsRateDetailsDataHandler;Lmd0/i91;)Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteQueryInput;", "Lmd0/u40;", "contextInput", "Lmd0/mc1;", "currentStep", "Lq42/b;", "toFlightsPriceSummaryQueryInput", "(Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteQueryInput;Lmd0/u40;Lmd0/mc1;)Lq42/b;", "", "updateOCUCards", "isFlightsDetailedSheetEnabled", "Lk42/f;", "toFlightInfoSiteDetailsStepInputParams", "(Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteQueryInput;Lmd0/u40;ZZ)Lk42/f;", "Lmd0/hq1;", "Llq/bg$a;", "toInsuranceCriteria", "(Lmd0/hq1;)Llq/bg$a;", "Le52/c$h;", "Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions$PackagesStepIndicatorItemAction;", "toPackagesStepIndicatorItemAction", "(Le52/c$h;)Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions$PackagesStepIndicatorItemAction;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsInfoSiteQueryInputKt {
    private static final AbstractC46506w0<MoneyInput> createMoneyInput(FlightsRateDetailsMetaParams flightsRateDetailsMetaParams) {
        if (flightsRateDetailsMetaParams != null) {
            Double dValueOf = flightsRateDetailsMetaParams.getPrice() != null ? Double.valueOf(r0.floatValue()) : null;
            String currencyCode = flightsRateDetailsMetaParams.getCurrencyCode();
            AbstractC46506w0<MoneyInput> abstractC46506w0M146517a = (dValueOf == null || currencyCode == null) ? AbstractC46506w0.INSTANCE.m146517a() : new AbstractC46506w0.Present<>(new MoneyInput(dValueOf.doubleValue(), new AbstractC46506w0.Present(currencyCode)));
            if (abstractC46506w0M146517a != null) {
                return abstractC46506w0M146517a;
            }
        }
        return AbstractC46506w0.INSTANCE.m146517a();
    }

    @NotNull
    public static final FlightsInfoSiteQueryInput getFlightDetailsQueryInputs(@NotNull FlightsInfoSiteQueryInputProvider flightsInfoSiteQueryInputProvider, @NotNull i91 queryState) {
        ud1 tripType;
        Intrinsics.checkNotNullParameter(flightsInfoSiteQueryInputProvider, "<this>");
        Intrinsics.checkNotNullParameter(queryState, "queryState");
        FlightSearchParams flightSearchParams = flightsInfoSiteQueryInputProvider.getFlightSearchParams();
        FlightsRateDetailsMetaParams flightMetaParams = flightsInfoSiteQueryInputProvider.getFlightMetaParams();
        String detailsJCID = flightsInfoSiteQueryInputProvider.getDetailsJCID();
        String obid = flightsInfoSiteQueryInputProvider.getObid();
        if (flightSearchParams == null || flightMetaParams == null) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            return new FlightsInfoSiteQueryInput(new AbstractC46506w0.Present(queryState), new AbstractC46506w0.Present(new FlightsDetailCriteriaInput(companion.m146517a(), null, null, null, null, detailsJCID, null, companion.m146519c(flightsInfoSiteQueryInputProvider.getLastSelectedOfferToken()), companion.m146519c(obid), companion.m146519c(flightsInfoSiteQueryInputProvider.getUpsellOfferToken()), 94, null)), null, companion.m146519c(flightsInfoSiteQueryInputProvider.getInsuranceCriteriaInput()), 4, null);
        }
        FlightSearchParams.TripType tripType2 = flightSearchParams.getTripType();
        if (tripType2 == null || (tripType = tripType2.getTripType()) == null) {
            tripType = ud1.f202150h;
        }
        ud1 ud1Var = tripType;
        AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
        FlightsSearchContextInput flightsSearchContextInput = new FlightsSearchContextInput(null, null, companion2.m146519c(obid), null, null, null, ud1Var, 59, null);
        List<FlightsJourneyCriteriaInput> journeyCriteria = flightSearchParams.getJourneyCriteria();
        String journeyIdentifier = flightMetaParams.getJourneyIdentifier();
        if (journeyIdentifier == null) {
            journeyIdentifier = "";
        }
        FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput = new FlightsDetailComponentsCriteriaInput(flightsSearchContextInput, journeyCriteria, journeyIdentifier, createMoneyInput(flightMetaParams), getQueryParams(flightMetaParams), companion2.m146519c(flightSearchParams.getSearchPreferences()), flightSearchParams.getTravelerDetails(), null, 128, null);
        if (Intrinsics.m123810e(detailsJCID, flightMetaParams.getJourneyIdentifier())) {
            return new FlightsInfoSiteQueryInput(new AbstractC46506w0.Present(queryState), null, new AbstractC46506w0.Present(flightsDetailComponentsCriteriaInput), companion2.m146519c(flightsInfoSiteQueryInputProvider.getInsuranceCriteriaInput()), 2, null);
        }
        return new FlightsInfoSiteQueryInput(new AbstractC46506w0.Present(queryState), new AbstractC46506w0.Present(new FlightsDetailCriteriaInput(companion2.m146517a(), null, null, null, null, detailsJCID, null, companion2.m146519c(flightsInfoSiteQueryInputProvider.getLastSelectedOfferToken()), companion2.m146519c(obid), companion2.m146519c(flightsInfoSiteQueryInputProvider.getUpsellOfferToken()), 94, null)), new AbstractC46506w0.Present(flightsDetailComponentsCriteriaInput), companion2.m146519c(flightsInfoSiteQueryInputProvider.getInsuranceCriteriaInput()));
    }

    public static /* synthetic */ FlightsInfoSiteQueryInput getFlightDetailsQueryInputs$default(FlightsInfoSiteQueryInputProvider flightsInfoSiteQueryInputProvider, i91 i91Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i91Var = i91.f192829h;
        }
        return getFlightDetailsQueryInputs(flightsInfoSiteQueryInputProvider, i91Var);
    }

    private static final AbstractC46506w0<List<GraphQLPairInput>> getQueryParams(FlightsRateDetailsMetaParams flightsRateDetailsMetaParams) {
        List<Pair<String, String>> queryParams;
        ArrayList arrayList = new ArrayList();
        if (flightsRateDetailsMetaParams != null && (queryParams = flightsRateDetailsMetaParams.getQueryParams()) != null) {
            Iterator<T> it = queryParams.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                arrayList.add(new GraphQLPairInput((String) pair.m122970e(), (String) pair.m122971f()));
            }
        }
        return new AbstractC46506w0.Present(arrayList);
    }

    @NotNull
    public static final FlightsInfoSiteQueryInput toFlightDetailsQueryInputs(@NotNull FlightsRateDetailsDataHandler flightsRateDetailsDataHandler, @NotNull i91 queryState) {
        Intrinsics.checkNotNullParameter(flightsRateDetailsDataHandler, "<this>");
        Intrinsics.checkNotNullParameter(queryState, "queryState");
        return getFlightDetailsQueryInputs(new FlightsInfoSiteQueryInputProvider(flightsRateDetailsDataHandler.getFlightSearchParams(), flightsRateDetailsDataHandler.getFlightMetaParams(), flightsRateDetailsDataHandler.getDetailsJourneyContinuationId(), flightsRateDetailsDataHandler.getOriginalBookingId(), flightsRateDetailsDataHandler.getUpsellOfferToken(), flightsRateDetailsDataHandler.getLastSelectedOfferToken(), null, flightsRateDetailsDataHandler.getInsuranceCriteria(), 64, null), queryState);
    }

    @NotNull
    public static final FlightInfoSiteDetailsStepInputParams toFlightInfoSiteDetailsStepInputParams(@NotNull FlightsInfoSiteQueryInput flightsInfoSiteQueryInput, @NotNull ContextInput contextInput, final boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(flightsInfoSiteQueryInput, "<this>");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria = flightsInfoSiteQueryInput.getFlightsDetailCriteria();
        List listM123527n = C41063f.m123527n();
        return new FlightInfoSiteDetailsStepInputParams(flightsInfoSiteQueryInput.getFlightsDetailComponentsCriteria(), flightsDetailCriteria, flightsInfoSiteQueryInput.getInsuranceCriteriaInput(), listM123527n, contextInput, new FlightDetailsStepFlags(false, z15, new Function0() { // from class: k73.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightsInfoSiteQueryInputKt.toFlightInfoSiteDetailsStepInputParams$lambda$2(z14));
            }
        }, new Function0() { // from class: k73.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightsInfoSiteQueryInputKt.toFlightInfoSiteDetailsStepInputParams$lambda$3());
            }
        }));
    }

    public static /* synthetic */ FlightInfoSiteDetailsStepInputParams toFlightInfoSiteDetailsStepInputParams$default(FlightsInfoSiteQueryInput flightsInfoSiteQueryInput, ContextInput contextInput, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        if ((i14 & 4) != 0) {
            z15 = false;
        }
        return toFlightInfoSiteDetailsStepInputParams(flightsInfoSiteQueryInput, contextInput, z14, z15);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean toFlightInfoSiteDetailsStepInputParams$lambda$3() {
        return false;
    }

    @NotNull
    public static final FlightsInfoSiteQueryInputProvider toFlightsInfoSiteQueryInputProvider(@NotNull FlightsRateDetailsDataHandler flightsRateDetailsDataHandler, ToolbarData toolbarData) {
        Intrinsics.checkNotNullParameter(flightsRateDetailsDataHandler, "<this>");
        return new FlightsInfoSiteQueryInputProvider(flightsRateDetailsDataHandler.getFlightSearchParams(), flightsRateDetailsDataHandler.getFlightMetaParams(), flightsRateDetailsDataHandler.getDetailsJourneyContinuationId(), flightsRateDetailsDataHandler.getOriginalBookingId(), flightsRateDetailsDataHandler.getUpsellOfferToken(), flightsRateDetailsDataHandler.getLastSelectedOfferToken(), toolbarData, flightsRateDetailsDataHandler.getInsuranceCriteria());
    }

    public static /* synthetic */ FlightsInfoSiteQueryInputProvider toFlightsInfoSiteQueryInputProvider$default(FlightsRateDetailsDataHandler flightsRateDetailsDataHandler, ToolbarData toolbarData, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            toolbarData = null;
        }
        return toFlightsInfoSiteQueryInputProvider(flightsRateDetailsDataHandler, toolbarData);
    }

    @NotNull
    public static final FlightInfoSitePriceSummaryInputParams toFlightsPriceSummaryQueryInput(@NotNull FlightsInfoSiteQueryInput flightsInfoSiteQueryInput, @NotNull ContextInput contextInput, @NotNull mc1 currentStep) {
        Intrinsics.checkNotNullParameter(flightsInfoSiteQueryInput, "<this>");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(currentStep, "currentStep");
        return new FlightInfoSitePriceSummaryInputParams(flightsInfoSiteQueryInput.getFlightsDetailComponentsCriteria(), flightsInfoSiteQueryInput.getFlightsDetailCriteria(), flightsInfoSiteQueryInput.getInsuranceCriteriaInput(), currentStep, contextInput, null, 32, null);
    }

    @NotNull
    public static final InsuranceCriteriaFragment.InsuranceCriteria toInsuranceCriteria(@NotNull InsuranceCriteriaInput insuranceCriteriaInput) {
        Intrinsics.checkNotNullParameter(insuranceCriteriaInput, "<this>");
        String strM146515a = insuranceCriteriaInput.m151194d().m146515a();
        return new InsuranceCriteriaFragment.InsuranceCriteria(insuranceCriteriaInput.m151193c().m146515a(), insuranceCriteriaInput.m151196f().m146515a(), strM146515a, insuranceCriteriaInput.m151195e().m146515a());
    }

    @NotNull
    public static final ResultsTemplateActions.PackagesStepIndicatorItemAction toPackagesStepIndicatorItemAction(@NotNull AbstractC24049c.FlightsNavigateToSearchResults flightsNavigateToSearchResults) {
        FlightsAction.ShoppingContext shoppingContext;
        ShoppingContext shoppingContext2;
        ShoppingContext.MultiItem multiItem;
        FlightsAction.JourneySearchCriteria journeySearchCriteria;
        FlightsJourneySearchCriteria flightsJourneySearchCriteria;
        FlightsJourneySearchCriteria.FlightsSearchContext flightsSearchContext;
        Intrinsics.checkNotNullParameter(flightsNavigateToSearchResults, "<this>");
        int legIndex = flightsNavigateToSearchResults.getLegIndex();
        FlightsAction flightsNavigateToSearchResults2 = flightsNavigateToSearchResults.getFlightsNavigateToSearchResults();
        String id4 = null;
        String journeysContinuationId = (flightsNavigateToSearchResults2 == null || (journeySearchCriteria = flightsNavigateToSearchResults2.getJourneySearchCriteria()) == null || (flightsJourneySearchCriteria = journeySearchCriteria.getFlightsJourneySearchCriteria()) == null || (flightsSearchContext = flightsJourneySearchCriteria.getFlightsSearchContext()) == null) ? null : flightsSearchContext.getJourneysContinuationId();
        FlightsAction flightsNavigateToSearchResults3 = flightsNavigateToSearchResults.getFlightsNavigateToSearchResults();
        if (flightsNavigateToSearchResults3 != null && (shoppingContext = flightsNavigateToSearchResults3.getShoppingContext()) != null && (shoppingContext2 = shoppingContext.getShoppingContext()) != null && (multiItem = shoppingContext2.getMultiItem()) != null) {
            id4 = multiItem.getId();
        }
        return new ResultsTemplateActions.PackagesStepIndicatorItemAction(legIndex, journeysContinuationId, id4, null, EnumC59477f.f236303e, C41081x.m123629e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean toFlightInfoSiteDetailsStepInputParams$lambda$2(boolean z14) {
        return z14;
    }
}

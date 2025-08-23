package com.expedia.flights.network.search.builder;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.search.params.FlightSearchQueryParams;
import com.expedia.flights.search.params.converter.JourneySearchCriteriaConverter;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.mobile.egtnl.bucket.EvaluationData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ExposureInput;
import md0.ShoppingContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSearchQueryParamsBuilder.kt */
@FlightsSearchParamsBuilder(searchQueryParamsBuilder = SearchQueryParamsBuilderType.FlightsSearch)
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lcom/expedia/flights/network/search/builder/FlightsSearchQueryParamsBuilder;", "Lcom/expedia/flights/network/search/builder/SearchQueryParamsBuilder;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/flights/search/params/converter/JourneySearchCriteriaConverter;", "journeySearchCriteriaConverter", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "<init>", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/flights/search/params/converter/JourneySearchCriteriaConverter;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/platformfeatures/user/UserState;)V", "Lcom/expedia/flights/search/params/FlightSearchQueryParams;", "flightSearchQueryParams", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "", "Lmd0/lw0;", "getFDOExposureInputs", "(Lcom/expedia/flights/search/params/FlightSearchQueryParams;Lmd0/db3;)Ljava/util/List;", "", "shouldFaresOnSearchResultsEnabled", "(Lmd0/db3;)Z", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "getContextInputProvider", "()Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/flights/search/params/converter/JourneySearchCriteriaConverter;", "getJourneySearchCriteriaConverter", "()Lcom/expedia/flights/search/params/converter/JourneySearchCriteriaConverter;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "getUserState", "()Lcom/expedia/bookings/platformfeatures/user/UserState;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsSearchQueryParamsBuilder extends SearchQueryParamsBuilder {
    public static final int $stable = 8;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final JourneySearchCriteriaConverter journeySearchCriteriaConverter;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final UserState userState;

    public FlightsSearchQueryParamsBuilder(@NotNull BexApiContextInputProvider contextInputProvider, @NotNull JourneySearchCriteriaConverter journeySearchCriteriaConverter, @NotNull TnLEvaluator tnLEvaluator, @NotNull UserState userState) {
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(journeySearchCriteriaConverter, "journeySearchCriteriaConverter");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(userState, "userState");
        this.contextInputProvider = contextInputProvider;
        this.journeySearchCriteriaConverter = journeySearchCriteriaConverter;
        this.tnLEvaluator = tnLEvaluator;
        this.userState = userState;
    }

    @Override // com.expedia.flights.network.search.builder.SearchQueryParamsBuilder
    @NotNull
    public BexApiContextInputProvider getContextInputProvider() {
        return this.contextInputProvider;
    }

    @Override // com.expedia.flights.network.search.builder.SearchQueryParamsBuilder
    @NotNull
    public List<ExposureInput> getFDOExposureInputs(@NotNull FlightSearchQueryParams flightSearchQueryParams, ShoppingContextInput shoppingContext) {
        ExposureInput exposureInput;
        Intrinsics.checkNotNullParameter(flightSearchQueryParams, "flightSearchQueryParams");
        ArrayList arrayList = new ArrayList();
        if (!isPackagesFlow(shoppingContext)) {
            if (getUserState().isUserAuthenticated()) {
                EvaluationData evaluationData$default = TnLEvaluator.DefaultImpls.getEvaluationData$default(getTnLEvaluator(), TnLMVTValue.FLIGHTS_REPOSITION_ONE_KEY_AUTH_USERS, false, 2, null);
                exposureInput = new ExposureInput(evaluationData$default.getBucketValue(), String.valueOf(evaluationData$default.getExperimentId()));
            } else {
                EvaluationData evaluationData$default2 = TnLEvaluator.DefaultImpls.getEvaluationData$default(getTnLEvaluator(), TnLMVTValue.FLIGHTS_FSR_FLEX_GRID_OK_UNAUTH_GLOBAL, false, 2, null);
                exposureInput = new ExposureInput(evaluationData$default2.getBucketValue(), String.valueOf(evaluationData$default2.getExperimentId()));
            }
            arrayList.add(exposureInput);
            EvaluationData evaluationData$default3 = TnLEvaluator.DefaultImpls.getEvaluationData$default(getTnLEvaluator(), TnLMVTValue.FLIGHTS_FSR_NEW_FLIGHT_DETAILS_CARD_TEST, false, 2, null);
            arrayList.add(new ExposureInput(evaluationData$default3.getBucketValue(), String.valueOf(evaluationData$default3.getExperimentId())));
        }
        return arrayList;
    }

    @Override // com.expedia.flights.network.search.builder.SearchQueryParamsBuilder
    @NotNull
    public JourneySearchCriteriaConverter getJourneySearchCriteriaConverter() {
        return this.journeySearchCriteriaConverter;
    }

    @Override // com.expedia.flights.network.search.builder.SearchQueryParamsBuilder
    @NotNull
    public TnLEvaluator getTnLEvaluator() {
        return this.tnLEvaluator;
    }

    @Override // com.expedia.flights.network.search.builder.SearchQueryParamsBuilder
    @NotNull
    public UserState getUserState() {
        return this.userState;
    }

    @Override // com.expedia.flights.network.search.builder.SearchQueryParamsBuilder
    public boolean shouldFaresOnSearchResultsEnabled(ShoppingContextInput shoppingContext) {
        return !isPackagesFlow(shoppingContext) && getTnLEvaluator().isVariant(TnLMVTValue.FLIGHTS_FARES_ON_FSR, false);
    }
}

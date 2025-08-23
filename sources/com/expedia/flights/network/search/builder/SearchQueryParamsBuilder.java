package com.expedia.flights.network.search.builder;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.data.FlightsSearchQueryParams;
import com.expedia.flights.data.FlightsSearchQueryParamsKt;
import com.expedia.flights.search.params.FlightSearchQueryParams;
import com.expedia.flights.search.params.converter.JourneySearchCriteriaConverter;
import com.expedia.flights.shared.FlightsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ExposureInput;
import md0.FlightsSearchContextInput;
import md0.MultiItemContextInput;
import md0.PaginationInput;
import md0.ShoppingContextInput;
import md0.SideSheetQueryContextInput;
import md0.b41;
import md0.q91;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchQueryParamsBuilder.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\u000eJo\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00112\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00112\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00112\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0011¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8&X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, m122960d2 = {"Lcom/expedia/flights/network/search/builder/SearchQueryParamsBuilder;", "", "<init>", "()V", "Lcom/expedia/flights/search/params/FlightSearchQueryParams;", "flightSearchQueryParams", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "", "Lmd0/lw0;", "getFDOExposureInputs", "(Lcom/expedia/flights/search/params/FlightSearchQueryParams;Lmd0/db3;)Ljava/util/List;", "", "shouldFaresOnSearchResultsEnabled", "(Lmd0/db3;)Z", "shouldHideDetailsExpandoEnabled", "isPackagesFlow", "Lma/w0;", "Lmd0/fm2;", "searchPagination", "Lmd0/b41;", "faresSeparationType", "Lmd0/ff3;", "sideSheetQueryContext", "Lmd0/q91;", "flightsSearchExperienceType", "Lmd0/o91;", "flightsSearchContextInput", "Lcom/expedia/flights/data/FlightsSearchQueryParams;", "build", "(Lcom/expedia/flights/search/params/FlightSearchQueryParams;Lmd0/db3;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)Lcom/expedia/flights/data/FlightsSearchQueryParams;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "getUserState", "()Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "getContextInputProvider", "()Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/flights/search/params/converter/JourneySearchCriteriaConverter;", "getJourneySearchCriteriaConverter", "()Lcom/expedia/flights/search/params/converter/JourneySearchCriteriaConverter;", "journeySearchCriteriaConverter", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class SearchQueryParamsBuilder {
    public static final int $stable = 0;

    public static /* synthetic */ FlightsSearchQueryParams build$default(SearchQueryParamsBuilder searchQueryParamsBuilder, FlightSearchQueryParams flightSearchQueryParams, ShoppingContextInput shoppingContextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: build");
        }
        if ((i14 & 4) != 0) {
            abstractC46506w0 = AbstractC46506w0.INSTANCE.m146517a();
        }
        AbstractC46506w0 abstractC46506w06 = abstractC46506w0;
        if ((i14 & 8) != 0) {
            abstractC46506w02 = AbstractC46506w0.INSTANCE.m146517a();
        }
        AbstractC46506w0 abstractC46506w07 = abstractC46506w02;
        if ((i14 & 16) != 0) {
            abstractC46506w03 = AbstractC46506w0.a.f186573b;
        }
        AbstractC46506w0 abstractC46506w08 = abstractC46506w03;
        if ((i14 & 32) != 0) {
            abstractC46506w04 = AbstractC46506w0.a.f186573b;
        }
        return searchQueryParamsBuilder.build(flightSearchQueryParams, shoppingContextInput, abstractC46506w06, abstractC46506w07, abstractC46506w08, abstractC46506w04, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05);
    }

    @NotNull
    public final FlightsSearchQueryParams build(@NotNull FlightSearchQueryParams flightSearchQueryParams, ShoppingContextInput shoppingContext, @NotNull AbstractC46506w0<PaginationInput> searchPagination, @NotNull AbstractC46506w0<? extends b41> faresSeparationType, @NotNull AbstractC46506w0<SideSheetQueryContextInput> sideSheetQueryContext, @NotNull AbstractC46506w0<? extends q91> flightsSearchExperienceType, @NotNull AbstractC46506w0<FlightsSearchContextInput> flightsSearchContextInput) {
        Intrinsics.checkNotNullParameter(flightSearchQueryParams, "flightSearchQueryParams");
        Intrinsics.checkNotNullParameter(searchPagination, "searchPagination");
        Intrinsics.checkNotNullParameter(faresSeparationType, "faresSeparationType");
        Intrinsics.checkNotNullParameter(sideSheetQueryContext, "sideSheetQueryContext");
        Intrinsics.checkNotNullParameter(flightsSearchExperienceType, "flightsSearchExperienceType");
        Intrinsics.checkNotNullParameter(flightsSearchContextInput, "flightsSearchContextInput");
        return FlightsSearchQueryParamsKt.getLoadedSearchQuery(getContextInputProvider().createContextInput(getFDOExposureInputs(flightSearchQueryParams, shoppingContext)), flightSearchQueryParams, getJourneySearchCriteriaConverter(), shoppingContext, flightsSearchContextInput, shouldFaresOnSearchResultsEnabled(shoppingContext), searchPagination, faresSeparationType, sideSheetQueryContext, flightsSearchExperienceType, shouldHideDetailsExpandoEnabled(shoppingContext));
    }

    @NotNull
    public abstract BexApiContextInputProvider getContextInputProvider();

    @NotNull
    public abstract List<ExposureInput> getFDOExposureInputs(@NotNull FlightSearchQueryParams flightSearchQueryParams, ShoppingContextInput shoppingContext);

    @NotNull
    public abstract JourneySearchCriteriaConverter getJourneySearchCriteriaConverter();

    @NotNull
    public abstract TnLEvaluator getTnLEvaluator();

    @NotNull
    public abstract UserState getUserState();

    public final boolean isPackagesFlow(ShoppingContextInput shoppingContext) {
        AbstractC46506w0<MultiItemContextInput> abstractC46506w0M148775a;
        return ((shoppingContext == null || (abstractC46506w0M148775a = shoppingContext.m148775a()) == null) ? null : abstractC46506w0M148775a.m146515a()) != null;
    }

    public abstract boolean shouldFaresOnSearchResultsEnabled(ShoppingContextInput shoppingContext);

    public final boolean shouldHideDetailsExpandoEnabled(ShoppingContextInput shoppingContext) {
        if (isPackagesFlow(shoppingContext) || !TnLEvaluator.DefaultImpls.isVariant$default(getTnLEvaluator(), TnLMVTValue.FLIGHTS_FSR_NEW_FLIGHT_DETAILS_CARD_TEST, false, 2, null)) {
            return isPackagesFlow(shoppingContext) && TnLEvaluator.DefaultImpls.isVariant$default(getTnLEvaluator(), TnLMVTValue.PACKAGES_NEW_FLIGHTS_DETAILS_CARD_TEST, false, 2, null);
        }
        return true;
    }
}

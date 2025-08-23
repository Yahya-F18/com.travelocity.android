package com.expedia.flights.results.flexSearch.domain;

import com.expedia.bookings.androidcommon.utils.fetchresource.FetchResources;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.C14424R;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.search.params.FlightSearchTriggerSource;
import com.expedia.flights.search.params.FlightsMetaParams;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l32.Date;
import md0.InsuranceCriteriaInput;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: FlightsFlexSearchUseCaseImpl.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R(\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u0016¨\u0006!"}, m122960d2 = {"Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchUseCaseImpl;", "Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchUseCase;", "Lcom/expedia/flights/search/FlightsSearchHandler;", "flightsSearchHandler", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/FetchResources;", "fetchResources", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/flights/search/FlightsSearchHandler;Lcom/expedia/bookings/androidcommon/utils/fetchresource/FetchResources;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Ll32/a;", "departureDate", "returnDate", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "", "invokeFlexSearchForSelectedDate", "(Ll32/a;Ll32/a;I)V", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "navigationSource", "setNavigationSource", "(Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;)V", "Lcom/expedia/flights/search/FlightsSearchHandler;", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/FetchResources;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "flightsNavigationSource", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "getFlightsNavigationSource", "()Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "setFlightsNavigationSource", "getFlightsNavigationSource$annotations", "()V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsFlexSearchUseCaseImpl implements FlightsFlexSearchUseCase {
    public static final int $stable = 8;

    @NotNull
    private final FetchResources fetchResources;
    public FlightsNavigationSource flightsNavigationSource;

    @NotNull
    private final FlightsSearchHandler flightsSearchHandler;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public FlightsFlexSearchUseCaseImpl(@NotNull FlightsSearchHandler flightsSearchHandler, @NotNull FetchResources fetchResources, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(flightsSearchHandler, "flightsSearchHandler");
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.flightsSearchHandler = flightsSearchHandler;
        this.fetchResources = fetchResources;
        this.tnLEvaluator = tnLEvaluator;
    }

    @NotNull
    public final FlightsNavigationSource getFlightsNavigationSource() {
        FlightsNavigationSource flightsNavigationSource = this.flightsNavigationSource;
        if (flightsNavigationSource != null) {
            return flightsNavigationSource;
        }
        Intrinsics.m123828w("flightsNavigationSource");
        return null;
    }

    @Override // com.expedia.flights.results.flexSearch.domain.FlightsFlexSearchUseCase
    public void invokeFlexSearchForSelectedDate(@NotNull Date departureDate, Date returnDate, int legNumber) throws Throwable {
        Intrinsics.checkNotNullParameter(departureDate, "departureDate");
        int iMo279873int = this.fetchResources.mo279873int(C14424R.integer.calendar_max_duration_range_flight);
        int iMo279873int2 = this.fetchResources.mo279873int(C14424R.integer.calendar_max_duration_range_flight);
        FlightSearchParams searchParams = this.flightsSearchHandler.getSearchParams();
        FlightSearchParams flightSearchParamsBuildParamsWithUpdatedDateForFlex = null;
        if (searchParams != null) {
            flightSearchParamsBuildParamsWithUpdatedDateForFlex = searchParams.buildParamsWithUpdatedDateForFlex(iMo279873int, iMo279873int2, new LocalDate(departureDate.getYear(), departureDate.getMonth(), departureDate.getDay()), returnDate != null ? new LocalDate(returnDate.getYear(), returnDate.getMonth(), returnDate.getDay()) : null);
        }
        FlightSearchParams flightSearchParams = flightSearchParamsBuildParamsWithUpdatedDateForFlex;
        int i14 = this.tnLEvaluator.isVariant(TnLMVTValue.FLIGHTS_FSR_FLEX_RT_INBOUND, false) ? legNumber : 0;
        if (flightSearchParams != null) {
            FlightsSearchHandler.doFlightSearch$default(this.flightsSearchHandler, i14, flightSearchParams, FlightSearchTriggerSource.FLEX_SEARCH, false, (FlightsMetaParams) null, (InsuranceCriteriaInput) null, (String) null, true, Constants.SWIPE_MIN_DISTANCE, (Object) null);
            getFlightsNavigationSource().navigateFromResultsToResults();
        }
    }

    public final void setFlightsNavigationSource(@NotNull FlightsNavigationSource flightsNavigationSource) {
        Intrinsics.checkNotNullParameter(flightsNavigationSource, "<set-?>");
        this.flightsNavigationSource = flightsNavigationSource;
    }

    @Override // com.expedia.flights.results.flexSearch.domain.FlightsFlexSearchUseCase
    public void setNavigationSource(@NotNull FlightsNavigationSource navigationSource) {
        Intrinsics.checkNotNullParameter(navigationSource, "navigationSource");
        setFlightsNavigationSource(navigationSource);
    }

    public static /* synthetic */ void getFlightsNavigationSource$annotations() {
    }
}

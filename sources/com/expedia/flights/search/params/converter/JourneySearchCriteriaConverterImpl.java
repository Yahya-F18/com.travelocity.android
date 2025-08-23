package com.expedia.flights.search.params.converter;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.flights.data.FlightsSearchQueryParams;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.DateInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchContextInput;
import md0.FlightsSearchPreferencesInput;
import md0.FlightsTravelerDetailsInput;
import md0.InsuranceCriteriaInput;
import md0.JourneyFlightSelectionInput;
import md0.PaginationInput;
import md0.SideSheetQueryContextInput;
import md0.b41;
import md0.q91;
import md0.t11;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsJourneySearchCriteria;

/* compiled from: JourneySearchCriteriaConverterImpl.kt */
@Metadata(m122959d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u000bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0083\u0001\u00105\u001a\u0002042\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0%2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0%2\u0006\u0010-\u001a\u00020,2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020,0%2\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0%2\f\u00102\u001a\b\u0012\u0004\u0012\u0002010%2\u0006\u00103\u001a\u00020,H\u0016¢\u0006\u0004\b5\u00106J'\u00109\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00062\u000e\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010\u0006H\u0016¢\u0006\u0004\b9\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010:¨\u0006;"}, m122960d2 = {"Lcom/expedia/flights/search/params/converter/JourneySearchCriteriaConverterImpl;", "Lcom/expedia/flights/search/params/converter/JourneySearchCriteriaConverter;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "", "Llq/aa$f;", "travelerDetails", "Lmd0/qd1;", "toTravelerDetails", "(Ljava/util/List;)Ljava/util/List;", "Llq/aa$b;", "flightsSearchContext", "Lmd0/hx1;", "toPreviousFlightSelection", "Lmd0/o91;", "toFlightSearchContext", "(Llq/aa$b;Ljava/util/List;)Lmd0/o91;", "Llq/aa$e;", "searchPreferences", "Lmd0/v91;", "toSearchPreferences", "(Llq/aa$e;)Lmd0/v91;", "Llq/aa$c;", "journeyCriteria", "Lmd0/j51;", "toJourneyCriteria", "Llq/aa$a;", "departureDate", "Lmd0/fc0;", "toDateInput", "(Llq/aa$a;)Lmd0/fc0;", "Llq/aa;", "flightsJourneySearchCriteria", "", "regionId", "Lma/w0;", "Lmd0/fm2;", "searchPagination", "Lmd0/b41;", "faresSeparationType", "Lmd0/hq1;", "insuranceCriteriaInput", "", "includeCarryOverFilter", "faresOnSearchResultsEnabled", "Lmd0/ff3;", "sideSheetQueryContext", "Lmd0/q91;", "flightsSearchExperienceType", "hideDetailsExpando", "Lcom/expedia/flights/data/FlightsSearchQueryParams;", "toFlightSearchQuery", "(Llq/aa;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;ZLma/w0;Lma/w0;Lma/w0;Z)Lcom/expedia/flights/data/FlightsSearchQueryParams;", "Llq/aa$d;", "previousFlightSelections", "toPreviousFlightSelections", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class JourneySearchCriteriaConverterImpl implements JourneySearchCriteriaConverter {
    public static final int $stable = 8;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    public JourneySearchCriteriaConverterImpl(@NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.contextInputProvider = contextInputProvider;
    }

    private final DateInput toDateInput(FlightsJourneySearchCriteria.DepartureDate departureDate) {
        return new DateInput(departureDate.getDay(), departureDate.getMonth(), departureDate.getYear());
    }

    private final FlightsSearchContextInput toFlightSearchContext(FlightsJourneySearchCriteria.FlightsSearchContext flightsSearchContext, List<JourneyFlightSelectionInput> toPreviousFlightSelection) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new FlightsSearchContextInput(null, companion.m146519c(flightsSearchContext.getJourneysContinuationId()), null, companion.m146519c(toPreviousFlightSelection), null, null, flightsSearchContext.getTripType(), 53, null);
    }

    private final List<FlightsJourneyCriteriaInput> toJourneyCriteria(List<FlightsJourneySearchCriteria.JourneyCriterium> journeyCriteria) {
        List<FlightsJourneySearchCriteria.JourneyCriterium> list = journeyCriteria;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (FlightsJourneySearchCriteria.JourneyCriterium journeyCriterium : list) {
            String origin = journeyCriterium.getOrigin();
            arrayList.add(new FlightsJourneyCriteriaInput(null, toDateInput(journeyCriterium.getDepartureDate()), journeyCriterium.getDestination(), null, null, origin, null, 89, null));
        }
        return arrayList;
    }

    private final FlightsSearchPreferencesInput toSearchPreferences(FlightsJourneySearchCriteria.SearchPreferences searchPreferences) {
        t11 cabinClass;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(searchPreferences != null ? searchPreferences.m140258a() : null);
        if (searchPreferences == null || (cabinClass = searchPreferences.getCabinClass()) == null) {
            cabinClass = t11.f201226i;
        }
        return new FlightsSearchPreferencesInput(abstractC46506w0M146519c, companion.m146519c(searchPreferences != null ? searchPreferences.getAirline() : null), cabinClass);
    }

    private final List<FlightsTravelerDetailsInput> toTravelerDetails(List<FlightsJourneySearchCriteria.TravelerDetail> travelerDetails) {
        List<FlightsJourneySearchCriteria.TravelerDetail> list = travelerDetails;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (FlightsJourneySearchCriteria.TravelerDetail travelerDetail : list) {
            arrayList.add(new FlightsTravelerDetailsInput(AbstractC46506w0.INSTANCE.m146519c(travelerDetail.m140261a()), travelerDetail.getCount(), travelerDetail.getTravelerType()));
        }
        return arrayList;
    }

    @Override // com.expedia.flights.search.params.converter.JourneySearchCriteriaConverter
    @NotNull
    public FlightsSearchQueryParams toFlightSearchQuery(@NotNull FlightsJourneySearchCriteria flightsJourneySearchCriteria, @NotNull String regionId, @NotNull AbstractC46506w0<PaginationInput> searchPagination, @NotNull AbstractC46506w0<? extends b41> faresSeparationType, @NotNull AbstractC46506w0<InsuranceCriteriaInput> insuranceCriteriaInput, boolean includeCarryOverFilter, @NotNull AbstractC46506w0<Boolean> faresOnSearchResultsEnabled, @NotNull AbstractC46506w0<SideSheetQueryContextInput> sideSheetQueryContext, @NotNull AbstractC46506w0<? extends q91> flightsSearchExperienceType, boolean hideDetailsExpando) {
        Intrinsics.checkNotNullParameter(flightsJourneySearchCriteria, "flightsJourneySearchCriteria");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(searchPagination, "searchPagination");
        Intrinsics.checkNotNullParameter(faresSeparationType, "faresSeparationType");
        Intrinsics.checkNotNullParameter(insuranceCriteriaInput, "insuranceCriteriaInput");
        Intrinsics.checkNotNullParameter(faresOnSearchResultsEnabled, "faresOnSearchResultsEnabled");
        Intrinsics.checkNotNullParameter(sideSheetQueryContext, "sideSheetQueryContext");
        Intrinsics.checkNotNullParameter(flightsSearchExperienceType, "flightsSearchExperienceType");
        ContextInput contextInputCreateContextInput = this.contextInputProvider.createContextInput(C41063f.m123527n());
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(toFlightSearchContext(flightsJourneySearchCriteria.getFlightsSearchContext(), toPreviousFlightSelections(flightsJourneySearchCriteria.m140243c())));
        return new FlightsSearchQueryParams(contextInputCreateContextInput, null, toJourneyCriteria(flightsJourneySearchCriteria.m140242b()), null, null, companion.m146519c(toTravelerDetails(flightsJourneySearchCriteria.m140245e())), abstractC46506w0M146519c, null, companion.m146519c(toSearchPreferences(flightsJourneySearchCriteria.getSearchPreferences())), null, null, faresSeparationType, null, searchPagination, insuranceCriteriaInput, companion.m146517a(), sideSheetQueryContext, flightsSearchExperienceType, includeCarryOverFilter, faresOnSearchResultsEnabled, hideDetailsExpando, 5786, null);
    }

    @Override // com.expedia.flights.search.params.converter.JourneySearchCriteriaConverter
    public List<JourneyFlightSelectionInput> toPreviousFlightSelections(List<FlightsJourneySearchCriteria.PreviousFlightSelection> previousFlightSelections) {
        if (previousFlightSelections == null) {
            return null;
        }
        List<FlightsJourneySearchCriteria.PreviousFlightSelection> list = previousFlightSelections;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (FlightsJourneySearchCriteria.PreviousFlightSelection previousFlightSelection : list) {
            arrayList.add(new JourneyFlightSelectionInput(previousFlightSelection.getJourneyIndex(), previousFlightSelection.getOfferIdentifier()));
        }
        return arrayList;
    }
}

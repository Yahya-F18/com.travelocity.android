package com.expedia.flights.search;

import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.extensions.LocalDateGraphQLExtensionKt;
import com.expedia.cars.utils.Navigation;
import com.expedia.flights.shared.FlightsConstants;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.DateInput;
import md0.DateRangeInput;
import md0.NotificationOptionalContextJourneyCriteriaInput;
import md0.NotificationOptionalContextJourneyCriteriaLocationInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSearchParamsGraphQLParser.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/flights/search/FlightSearchParamsGraphQLParser;", "", "<init>", "()V", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", Navigation.CAR_SEARCH_PARAMS, "", FlightsConstants.LEG_NUMBER, "Lmd0/gf2;", "getJourneyCriteriaForFlightSearch", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;I)Lmd0/gf2;", "Lcom/expedia/bookings/data/SuggestionV4;", PlaceTypes.AIRPORT, "Lma/w0;", "Lmd0/hf2;", "getInput", "(Lcom/expedia/bookings/data/SuggestionV4;)Lma/w0;", "", "getJourneyCriteriaListForFlightResults", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;)Ljava/util/List;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightSearchParamsGraphQLParser {
    public static final int $stable = 0;

    @NotNull
    public final AbstractC46506w0<NotificationOptionalContextJourneyCriteriaLocationInput> getInput(@NotNull SuggestionV4 airport) {
        SuggestionV4.Airport airport2;
        Intrinsics.checkNotNullParameter(airport, "airport");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        SuggestionV4.HierarchyInfo hierarchyInfo = airport.hierarchyInfo;
        return companion.m146519c(new NotificationOptionalContextJourneyCriteriaLocationInput(companion.m146519c((hierarchyInfo == null || (airport2 = hierarchyInfo.airport) == null) ? null : airport2.airportCode), null, null, 6, null));
    }

    @NotNull
    public final NotificationOptionalContextJourneyCriteriaInput getJourneyCriteriaForFlightSearch(@NotNull FlightSearchParams params, int legNumber) {
        Intrinsics.checkNotNullParameter(params, "params");
        DateInput dateInput = LocalDateGraphQLExtensionKt.toDateInput(params.getTravelDate(legNumber));
        SuggestionV4 departureAirport = params.getDepartureAirport(legNumber);
        SuggestionV4 arrivalAirport = params.getArrivalAirport(legNumber);
        return new NotificationOptionalContextJourneyCriteriaInput(null, AbstractC46506w0.INSTANCE.m146519c(new DateRangeInput(dateInput, dateInput)), getInput(arrivalAirport), null, getInput(departureAirport), null, null, null, null, 489, null);
    }

    @NotNull
    public final List<NotificationOptionalContextJourneyCriteriaInput> getJourneyCriteriaListForFlightResults(@NotNull FlightSearchParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ArrayList arrayList = new ArrayList();
        int numberOfLegs = params.getNumberOfLegs();
        for (int i14 = 0; i14 < numberOfLegs; i14++) {
            String str = params.getArrivalAirport(i14).gaiaId;
            DateInput dateInput = LocalDateGraphQLExtensionKt.toDateInput(params.getTravelDate(i14));
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(new NotificationOptionalContextJourneyCriteriaLocationInput(null, null, companion.m146519c(str), 3, null));
            AbstractC46506w0 abstractC46506w0 = null;
            arrayList.add(new NotificationOptionalContextJourneyCriteriaInput(abstractC46506w0, companion.m146519c(new DateRangeInput(dateInput, dateInput)), abstractC46506w0M146519c, null, null, null, null, null, null, 505, null));
        }
        return arrayList;
    }
}

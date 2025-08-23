package com.expedia.bookings.services.flights;

import com.expedia.bookings.data.flights.FlightCreateTripParams;
import com.expedia.bookings.data.flights.FlightCreateTripResponse;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.flights.FlightSearchResponse;
import com.expedia.bookings.data.flights.FlightsCacheHydrateRequest;
import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: FlightServicesSource.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\n0\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\r2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0002H&¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0013\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00112\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00120\u0002H&¢\u0006\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u00058&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u00058&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/services/flights/FlightServicesSource;", "", "Lws3/x;", "Lorg/json/JSONObject;", "observer", "Lxs3/c;", "flightRoutesSearch", "(Lws3/x;)Lxs3/c;", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", Navigation.CAR_SEARCH_PARAMS, "Lcom/expedia/bookings/data/flights/FlightSearchResponse;", "flightSearch", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;Lws3/x;)Lxs3/c;", "Lcom/expedia/bookings/data/flights/FlightCreateTripParams;", "Lcom/expedia/bookings/data/flights/FlightCreateTripResponse;", "createTrip", "(Lcom/expedia/bookings/data/flights/FlightCreateTripParams;Lws3/x;)Lxs3/c;", "Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest;", "", "flightSearchHydrateCache", "(Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest;Lws3/x;)Lxs3/c;", "getCreateTripRequestSubscription", "()Lxs3/c;", "setCreateTripRequestSubscription", "(Lxs3/c;)V", "createTripRequestSubscription", "getFlightSearchSubscription", "setFlightSearchSubscription", "flightSearchSubscription", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightServicesSource {
    @NotNull
    InterfaceC83962c createTrip(@NotNull FlightCreateTripParams params, @NotNull InterfaceC80856x<FlightCreateTripResponse> observer);

    @NotNull
    InterfaceC83962c flightRoutesSearch(@NotNull InterfaceC80856x<JSONObject> observer);

    @NotNull
    InterfaceC83962c flightSearch(@NotNull FlightSearchParams params, @NotNull InterfaceC80856x<FlightSearchResponse> observer);

    @NotNull
    InterfaceC83962c flightSearchHydrateCache(@NotNull FlightsCacheHydrateRequest params, @NotNull InterfaceC80856x<Unit> observer);

    InterfaceC83962c getCreateTripRequestSubscription();

    InterfaceC83962c getFlightSearchSubscription();

    void setCreateTripRequestSubscription(InterfaceC83962c interfaceC83962c);

    void setFlightSearchSubscription(InterfaceC83962c interfaceC83962c);
}

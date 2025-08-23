package com.expedia.bookings.services.flights.graphql;

import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import la.C43323a;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p573rf.AndroidFlightsFlexOWFlightsSearchQuery;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: FlexSearchServicesSource.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rR$\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0018\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/services/flights/graphql/FlexSearchServicesSource;", "", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", Navigation.CAR_SEARCH_PARAMS, "Lws3/x;", "Lma/e;", "Lrf/a$c;", "observer", "Lxs3/c;", "flexOWSearch", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;Lws3/x;)Lxs3/c;", "", "terminateFlexOWSearch", "()V", "Lla/a;", "getFlexOWSearchCall", "()Lla/a;", "setFlexOWSearchCall", "(Lla/a;)V", "flexOWSearchCall", "getFlexOWSearchSubscription", "()Lxs3/c;", "setFlexOWSearchSubscription", "(Lxs3/c;)V", "flexOWSearchSubscription", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlexSearchServicesSource {
    @NotNull
    InterfaceC83962c flexOWSearch(@NotNull FlightSearchParams params, @NotNull InterfaceC80856x<C46469e<AndroidFlightsFlexOWFlightsSearchQuery.Data>> observer);

    C43323a<AndroidFlightsFlexOWFlightsSearchQuery.Data> getFlexOWSearchCall();

    InterfaceC83962c getFlexOWSearchSubscription();

    void setFlexOWSearchCall(C43323a<AndroidFlightsFlexOWFlightsSearchQuery.Data> c43323a);

    void setFlexOWSearchSubscription(InterfaceC83962c interfaceC83962c);

    void terminateFlexOWSearch();
}

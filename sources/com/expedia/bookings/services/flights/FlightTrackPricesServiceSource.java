package com.expedia.bookings.services.flights;

import com.expedia.bookings.data.flights.FlightTrackPriceSubscriptionResponse;
import com.expedia.bookings.data.flights.FlightTrackPricesStatusResponse;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: FlightTrackPricesServiceSource.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¢\u0006\u0004\b\t\u0010\nJ1\u0010\f\u001a\u00020\b2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005H&¢\u0006\u0004\b\f\u0010\nR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/services/flights/FlightTrackPricesServiceSource;", "", "", "", "postParams", "Lws3/x;", "Lcom/expedia/bookings/data/flights/FlightTrackPriceSubscriptionResponse;", "observer", "Lxs3/c;", "subscribe", "(Ljava/util/Map;Lws3/x;)Lxs3/c;", "Lcom/expedia/bookings/data/flights/FlightTrackPricesStatusResponse;", "status", "getSubscribeDisposableSubscription", "()Lxs3/c;", "setSubscribeDisposableSubscription", "(Lxs3/c;)V", "subscribeDisposableSubscription", "getStatusDisposableSubscription", "setStatusDisposableSubscription", "statusDisposableSubscription", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightTrackPricesServiceSource {
    InterfaceC83962c getStatusDisposableSubscription();

    InterfaceC83962c getSubscribeDisposableSubscription();

    void setStatusDisposableSubscription(InterfaceC83962c interfaceC83962c);

    void setSubscribeDisposableSubscription(InterfaceC83962c interfaceC83962c);

    @NotNull
    InterfaceC83962c status(@NotNull Map<String, ? extends Object> postParams, @NotNull InterfaceC80856x<FlightTrackPricesStatusResponse> observer);

    @NotNull
    InterfaceC83962c subscribe(@NotNull Map<String, ? extends Object> postParams, @NotNull InterfaceC80856x<FlightTrackPriceSubscriptionResponse> observer);
}

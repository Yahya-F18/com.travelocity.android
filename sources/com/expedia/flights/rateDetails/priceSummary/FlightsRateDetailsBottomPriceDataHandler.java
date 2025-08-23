package com.expedia.flights.rateDetails.priceSummary;

import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.flights.rateDetails.FlightsRateDetailsResponseListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsPriceSummary;
import vt3.C78332b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: FlightsRateDetailsBottomPriceDataHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/priceSummary/FlightsRateDetailsBottomPriceDataHandler;", "", "Lvt3/b;", "Llq/hd;", "flightPriceSummarySubject", "Lcom/expedia/flights/rateDetails/FlightsRateDetailsResponseListener;", "flightsRateDetailsResponseListener", "<init>", "(Lvt3/b;Lcom/expedia/flights/rateDetails/FlightsRateDetailsResponseListener;)V", "getPriceSummary", "()Llq/hd;", "priceSummary", "Llq/hd;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsRateDetailsBottomPriceDataHandler {
    public static final int $stable = 8;
    private FlightsPriceSummary priceSummary;

    public FlightsRateDetailsBottomPriceDataHandler(@NotNull C78332b<FlightsPriceSummary> flightPriceSummarySubject, @NotNull FlightsRateDetailsResponseListener flightsRateDetailsResponseListener) {
        Intrinsics.checkNotNullParameter(flightPriceSummarySubject, "flightPriceSummarySubject");
        Intrinsics.checkNotNullParameter(flightsRateDetailsResponseListener, "flightsRateDetailsResponseListener");
        InterfaceC83962c interfaceC83962cSubscribe = flightPriceSummarySubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceDataHandler.1
            @Override // zs3.InterfaceC88517g
            public final void accept(FlightsPriceSummary flightsPriceSummary) {
                FlightsRateDetailsBottomPriceDataHandler.this.priceSummary = flightsPriceSummary;
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, flightsRateDetailsResponseListener.getCompositeDisposable());
    }

    public final FlightsPriceSummary getPriceSummary() {
        FlightsPriceSummary flightsPriceSummary = this.priceSummary;
        if (flightsPriceSummary == null) {
            return null;
        }
        if (flightsPriceSummary != null) {
            return flightsPriceSummary;
        }
        Intrinsics.m123828w("priceSummary");
        return null;
    }
}

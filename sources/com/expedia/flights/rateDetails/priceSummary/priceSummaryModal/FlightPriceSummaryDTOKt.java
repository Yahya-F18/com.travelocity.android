package com.expedia.flights.rateDetails.priceSummary.priceSummaryModal;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsPriceSummary;

/* compiled from: FlightPriceSummaryDTO.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Llq/hd;", "Lcom/expedia/flights/rateDetails/priceSummary/priceSummaryModal/FlightPriceSummaryDTO;", "toFlightPriceSummaryDTO", "(Llq/hd;)Lcom/expedia/flights/rateDetails/priceSummary/priceSummaryModal/FlightPriceSummaryDTO;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightPriceSummaryDTOKt {
    public static final FlightPriceSummaryDTO toFlightPriceSummaryDTO(@NotNull FlightsPriceSummary flightsPriceSummary) {
        Intrinsics.checkNotNullParameter(flightsPriceSummary, "<this>");
        if (flightsPriceSummary.getOnFlightsLoadedPriceSummary() == null) {
            return null;
        }
        FlightsPriceSummary.ButtonAction buttonAction = flightsPriceSummary.getButtonAction();
        FlightsPriceSummary.OnFlightsLoadedPriceSummary onFlightsLoadedPriceSummary = flightsPriceSummary.getOnFlightsLoadedPriceSummary();
        String title = onFlightsLoadedPriceSummary != null ? onFlightsLoadedPriceSummary.getTitle() : null;
        if (title == null) {
            title = "";
        }
        FlightsPriceSummary.OnFlightsLoadedPriceSummary onFlightsLoadedPriceSummary2 = flightsPriceSummary.getOnFlightsLoadedPriceSummary();
        Intrinsics.m123812g(onFlightsLoadedPriceSummary2);
        FlightsPriceSummary.ViewPriceSummary viewPriceSummary = onFlightsLoadedPriceSummary2.getViewPriceSummary();
        FlightsPriceSummary.OnFlightsLoadedPriceSummary onFlightsLoadedPriceSummary3 = flightsPriceSummary.getOnFlightsLoadedPriceSummary();
        Intrinsics.m123812g(onFlightsLoadedPriceSummary3);
        FlightsPriceSummary.PricePresentation pricePresentation = onFlightsLoadedPriceSummary3.getPricePresentation();
        FlightsPriceSummary.OnFlightsLoadedPriceSummary onFlightsLoadedPriceSummary4 = flightsPriceSummary.getOnFlightsLoadedPriceSummary();
        Intrinsics.m123812g(onFlightsLoadedPriceSummary4);
        FlightsPriceSummary.Dismiss dismiss = onFlightsLoadedPriceSummary4.getDismiss();
        FlightsPriceSummary.OnFlightsLoadedPriceSummary onFlightsLoadedPriceSummary5 = flightsPriceSummary.getOnFlightsLoadedPriceSummary();
        Intrinsics.m123812g(onFlightsLoadedPriceSummary5);
        FlightsPriceSummary.TripTotalDetails tripTotalDetails = onFlightsLoadedPriceSummary5.getTripTotalDetails();
        FlightsPriceSummary.OnFlightsLoadedPriceSummary onFlightsLoadedPriceSummary6 = flightsPriceSummary.getOnFlightsLoadedPriceSummary();
        Intrinsics.m123812g(onFlightsLoadedPriceSummary6);
        List<FlightsPriceSummary.FlightsAncillaryAlertDialogList> listM140863f = onFlightsLoadedPriceSummary6.m140863f();
        FlightsPriceSummary.OnFlightsLoadedPriceSummary onFlightsLoadedPriceSummary7 = flightsPriceSummary.getOnFlightsLoadedPriceSummary();
        Intrinsics.m123812g(onFlightsLoadedPriceSummary7);
        FlightsPriceSummary.SignInMessagingCard signInMessagingCard = onFlightsLoadedPriceSummary7.getSignInMessagingCard();
        FlightsPriceSummary.OnFlightsLoadedPriceSummary onFlightsLoadedPriceSummary8 = flightsPriceSummary.getOnFlightsLoadedPriceSummary();
        Intrinsics.m123812g(onFlightsLoadedPriceSummary8);
        FlightsPriceSummary.BannerMessage bannerMessage = onFlightsLoadedPriceSummary8.getBannerMessage();
        FlightsPriceSummary.OnFlightsLoadedPriceSummary onFlightsLoadedPriceSummary9 = flightsPriceSummary.getOnFlightsLoadedPriceSummary();
        Intrinsics.m123812g(onFlightsLoadedPriceSummary9);
        List<FlightsPriceSummary.Breakdown> listM140859b = onFlightsLoadedPriceSummary9.m140859b();
        FlightsPriceSummary.OnFlightsLoadedPriceSummary onFlightsLoadedPriceSummary10 = flightsPriceSummary.getOnFlightsLoadedPriceSummary();
        Intrinsics.m123812g(onFlightsLoadedPriceSummary10);
        List<FlightsPriceSummary.Total> listM140868k = onFlightsLoadedPriceSummary10.m140868k();
        FlightsPriceSummary.OnFlightsLoadedPriceSummary onFlightsLoadedPriceSummary11 = flightsPriceSummary.getOnFlightsLoadedPriceSummary();
        Intrinsics.m123812g(onFlightsLoadedPriceSummary11);
        FlightsPriceSummary.TripTotalPriceDisplay tripTotalPriceDisplay = onFlightsLoadedPriceSummary11.getTripTotalPriceDisplay();
        FlightsPriceSummary.OnFlightsLoadedPriceSummary onFlightsLoadedPriceSummary12 = flightsPriceSummary.getOnFlightsLoadedPriceSummary();
        Intrinsics.m123812g(onFlightsLoadedPriceSummary12);
        return new FlightPriceSummaryDTO(buttonAction, title, viewPriceSummary, pricePresentation, dismiss, tripTotalDetails, listM140863f, signInMessagingCard, bannerMessage, listM140859b, listM140868k, tripTotalPriceDisplay, onFlightsLoadedPriceSummary12);
    }
}

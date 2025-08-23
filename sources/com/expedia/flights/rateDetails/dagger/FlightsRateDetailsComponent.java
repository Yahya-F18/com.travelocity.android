package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.pricedrop.view.PriceDropProtectionToggleCard;
import com.expedia.flights.rateDetails.FlightsRateDetailsFragment;
import com.expedia.flights.rateDetails.bag.FlightBagSelectionComponent;
import com.expedia.flights.rateDetails.banners.FlightRateDetailsBanners;
import com.expedia.flights.rateDetails.brandPolicies.FlightsBrandPoliciesWidget;
import com.expedia.flights.rateDetails.covid.FlightsRateDetailsCovidWidget;
import com.expedia.flights.rateDetails.cutomerNotificationBanner.CustomerNotificationBanner;
import com.expedia.flights.rateDetails.detailsView.ChangeFlight;
import com.expedia.flights.rateDetails.freecancellation.FreeCancellationCard;
import com.expedia.flights.rateDetails.messagingcard.FlightsRateDetailsMessagingCards;
import com.expedia.flights.rateDetails.messagingcard.SplitTicketMessagingCard;
import com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryWidget;
import com.expedia.flights.rateDetails.seatMap.dagger.FlightsSeatMapComponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsRateDetailsComponent.kt */
@FlightsRateDetailsScope
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u001eJ\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0017H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001dH&¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/dagger/FlightsRateDetailsComponent;", "", "flightsSeatMapComponent", "Lcom/expedia/flights/rateDetails/seatMap/dagger/FlightsSeatMapComponent$Factory;", "flightBaggageSelectionComponent", "Lcom/expedia/flights/rateDetails/bag/FlightBagSelectionComponent$Factory;", "inject", "", "flightsRateDetailsFragment", "Lcom/expedia/flights/rateDetails/FlightsRateDetailsFragment;", "flightRateDetailsBanners", "Lcom/expedia/flights/rateDetails/banners/FlightRateDetailsBanners;", "flightsRateDetailsMessagingCards", "Lcom/expedia/flights/rateDetails/messagingcard/FlightsRateDetailsMessagingCards;", "freeCancellationCard", "Lcom/expedia/flights/rateDetails/freecancellation/FreeCancellationCard;", "splitTicketMessagingCard", "Lcom/expedia/flights/rateDetails/messagingcard/SplitTicketMessagingCard;", "flightsRateDetailsBottomPriceSummaryWidget", "Lcom/expedia/flights/rateDetails/priceSummary/FlightsRateDetailsBottomPriceSummaryWidget;", "customerNotificationBanner", "Lcom/expedia/flights/rateDetails/cutomerNotificationBanner/CustomerNotificationBanner;", "flightsRateDetailsCovidWidget", "Lcom/expedia/flights/rateDetails/covid/FlightsRateDetailsCovidWidget;", "changeFlight", "Lcom/expedia/flights/rateDetails/detailsView/ChangeFlight;", "flightsBrandPoliciesWidget", "Lcom/expedia/flights/rateDetails/brandPolicies/FlightsBrandPoliciesWidget;", "priceDropProtectionToggleCard", "Lcom/expedia/flights/pricedrop/view/PriceDropProtectionToggleCard;", "Builder", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@FlightsRateDetailsCommonScope
/* loaded from: classes5.dex */
public interface FlightsRateDetailsComponent {

    /* compiled from: FlightsRateDetailsComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/dagger/FlightsRateDetailsComponent$Builder;", "", "build", "Lcom/expedia/flights/rateDetails/dagger/FlightsRateDetailsComponent;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Builder {
        @NotNull
        FlightsRateDetailsComponent build();
    }

    @NotNull
    FlightBagSelectionComponent.Factory flightBaggageSelectionComponent();

    @NotNull
    FlightsSeatMapComponent.Factory flightsSeatMapComponent();

    void inject(@NotNull PriceDropProtectionToggleCard priceDropProtectionToggleCard);

    void inject(@NotNull FlightsRateDetailsFragment flightsRateDetailsFragment);

    void inject(@NotNull FlightRateDetailsBanners flightRateDetailsBanners);

    void inject(@NotNull FlightsBrandPoliciesWidget flightsBrandPoliciesWidget);

    void inject(@NotNull FlightsRateDetailsCovidWidget flightsRateDetailsCovidWidget);

    void inject(@NotNull CustomerNotificationBanner customerNotificationBanner);

    void inject(@NotNull ChangeFlight changeFlight);

    void inject(@NotNull FreeCancellationCard freeCancellationCard);

    void inject(@NotNull FlightsRateDetailsMessagingCards flightsRateDetailsMessagingCards);

    void inject(@NotNull SplitTicketMessagingCard splitTicketMessagingCard);

    void inject(@NotNull FlightsRateDetailsBottomPriceSummaryWidget flightsRateDetailsBottomPriceSummaryWidget);
}

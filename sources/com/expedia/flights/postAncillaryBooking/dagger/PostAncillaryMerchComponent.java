package com.expedia.flights.postAncillaryBooking.dagger;

import com.expedia.flights.postAncillaryBooking.FlightPostAncillaryMerchFragment;
import com.expedia.flights.rateDetails.bag.FlightBagSelectionComponent;
import com.expedia.flights.rateDetails.seatMap.dagger.FlightsSeatMapComponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PostAncillaryMerchComponent.kt */
@FlightPostAncillaryMerchHubScope
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\nJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/flights/postAncillaryBooking/dagger/PostAncillaryMerchComponent;", "", "inject", "", "postAncillaryMerchFragment", "Lcom/expedia/flights/postAncillaryBooking/FlightPostAncillaryMerchFragment;", "flightsSeatMapComponent", "Lcom/expedia/flights/rateDetails/seatMap/dagger/FlightsSeatMapComponent$Factory;", "flightBaggageSelectionComponent", "Lcom/expedia/flights/rateDetails/bag/FlightBagSelectionComponent$Factory;", "Builder", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface PostAncillaryMerchComponent {

    /* compiled from: PostAncillaryMerchComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/flights/postAncillaryBooking/dagger/PostAncillaryMerchComponent$Builder;", "", "build", "Lcom/expedia/flights/postAncillaryBooking/dagger/PostAncillaryMerchComponent;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Builder {
        @NotNull
        PostAncillaryMerchComponent build();
    }

    @NotNull
    FlightBagSelectionComponent.Factory flightBaggageSelectionComponent();

    @NotNull
    FlightsSeatMapComponent.Factory flightsSeatMapComponent();

    void inject(@NotNull FlightPostAncillaryMerchFragment postAncillaryMerchFragment);
}

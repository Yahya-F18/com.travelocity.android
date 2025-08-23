package com.expedia.bookings.data.flights;

import com.expedia.bookings.data.FlightTripResponse;
import com.expedia.bookings.data.flights.FlightTripDetails;
import com.expedia.bookings.platformfeatures.Money;
import java.util.Map;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public class FlightCreateTripResponse extends FlightTripResponse {

    @InterfaceC55851c("rules")
    public FlightRules flightRules;
    public String tealeafTransactionId;
    public Money totalPrice;

    public class FlightRules {

        @InterfaceC55851c("RuleToTextMap")
        public Map<String, String> rulesToText;

        @InterfaceC55851c("RuleToUrlMap")
        public Map<String, String> rulesToUrl;

        public FlightRules() {
        }
    }

    @Override // com.expedia.bookings.data.FlightTripResponse
    public FlightTripDetails.FlightOffer getOffer() {
        return this.details.offer;
    }

    @Override // com.expedia.bookings.data.TripResponse
    @NotNull
    public Money tripTotalPayableIncludingFeeIfZeroPayableByPoints() {
        if (getTotalPriceIncludingFees() != null) {
            return getTotalPriceIncludingFees();
        }
        Money moneyCopy = getDetails().offer.totalPrice.copy();
        moneyCopy.add(getSelectedCardFees());
        return moneyCopy;
    }
}

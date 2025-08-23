package com.expedia.flights.rateDetails.priceSummary;

import com.expedia.android.foundation.remotelogger.model.Configuration;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.flights.C14424R;
import com.expedia.flights.rateDetails.priceSummary.priceSummaryModal.FlightPriceSummaryDTO;
import com.expedia.flights.rateDetails.priceSummary.priceSummaryModal.FlightPriceSummaryDTOKt;
import com.expedia.shopping.flights.utils.FlightUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsPriceSummary;
import vt3.C78332b;

/* compiled from: FlightsRateDetailsBottomPriceSummaryManagerImpl.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u000fJ\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR \u0010!\u001a\b\u0012\u0004\u0012\u00020\n0 8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/priceSummary/FlightsRateDetailsBottomPriceSummaryManagerImpl;", "Lcom/expedia/flights/rateDetails/priceSummary/FlightsRateDetailsBottomPriceSummaryManager;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProviderInterface", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Llq/hd;", "priceSummary", "", "getAndUpdatePrice", "(Llq/hd;)V", "", "getPriceSummaryLabel", "()Ljava/lang/String;", "getTripTotalLabel", "getTotalPrice", "getCheckoutButtonText", "getButtonActionUri", "Llq/hd$q;", "getFlightsLoadedPriceSummary", "()Llq/hd$q;", "getPreLoadedTripTotalLabel", "Llq/hd$z;", "getPriceDisplayLabel", "()Llq/hd$z;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/flights/rateDetails/priceSummary/priceSummaryModal/FlightPriceSummaryDTO;", "priceSummaryResponse", "Lcom/expedia/flights/rateDetails/priceSummary/priceSummaryModal/FlightPriceSummaryDTO;", "Lvt3/b;", "priceSummaryAvailable", "Lvt3/b;", "getPriceSummaryAvailable", "()Lvt3/b;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsRateDetailsBottomPriceSummaryManagerImpl implements FlightsRateDetailsBottomPriceSummaryManager {
    public static final int $stable = 8;

    @NotNull
    private final EndpointProviderInterface endpointProviderInterface;

    @NotNull
    private final C78332b<Unit> priceSummaryAvailable;
    private FlightPriceSummaryDTO priceSummaryResponse;

    @NotNull
    private final StringSource stringSource;

    public FlightsRateDetailsBottomPriceSummaryManagerImpl(@NotNull EndpointProviderInterface endpointProviderInterface, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(endpointProviderInterface, "endpointProviderInterface");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.endpointProviderInterface = endpointProviderInterface;
        this.stringSource = stringSource;
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.priceSummaryAvailable = c78332bM246056c;
    }

    @Override // com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryManager
    public void getAndUpdatePrice(FlightsPriceSummary priceSummary) {
        FlightPriceSummaryDTO flightPriceSummaryDTO = priceSummary != null ? FlightPriceSummaryDTOKt.toFlightPriceSummaryDTO(priceSummary) : null;
        if (flightPriceSummaryDTO != null) {
            this.priceSummaryResponse = flightPriceSummaryDTO;
            getPriceSummaryAvailable().onNext(Unit.f159932a);
        }
    }

    @Override // com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryManager
    @NotNull
    public String getButtonActionUri() {
        String value;
        if (FlightUtils.INSTANCE.getEnvironment(this.endpointProviderInterface.getEndPoint()) == Configuration.Environment.PRODUCTION) {
            FlightPriceSummaryDTO flightPriceSummaryDTO = this.priceSummaryResponse;
            if (flightPriceSummaryDTO == null) {
                Intrinsics.m123828w("priceSummaryResponse");
                flightPriceSummaryDTO = null;
            }
            FlightsPriceSummary.RelativeURI relativeURI = flightPriceSummaryDTO.getButtonAction().getRelativeURI();
            value = relativeURI != null ? relativeURI.getValue() : null;
            return value == null ? "" : value;
        }
        String e3EndpointUrl = this.endpointProviderInterface.getE3EndpointUrl();
        FlightPriceSummaryDTO flightPriceSummaryDTO2 = this.priceSummaryResponse;
        if (flightPriceSummaryDTO2 == null) {
            Intrinsics.m123828w("priceSummaryResponse");
            flightPriceSummaryDTO2 = null;
        }
        FlightsPriceSummary.RelativeURI relativeURI2 = flightPriceSummaryDTO2.getButtonAction().getRelativeURI();
        value = relativeURI2 != null ? relativeURI2.getRelativePath() : null;
        return e3EndpointUrl + (value != null ? value : "");
    }

    @Override // com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryManager
    @NotNull
    public String getCheckoutButtonText() {
        FlightPriceSummaryDTO flightPriceSummaryDTO = this.priceSummaryResponse;
        if (flightPriceSummaryDTO == null) {
            Intrinsics.m123828w("priceSummaryResponse");
            flightPriceSummaryDTO = null;
        }
        return flightPriceSummaryDTO.getButtonAction().getDisplayAction();
    }

    @Override // com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryManager
    @NotNull
    public FlightsPriceSummary.OnFlightsLoadedPriceSummary getFlightsLoadedPriceSummary() {
        FlightPriceSummaryDTO flightPriceSummaryDTO = this.priceSummaryResponse;
        if (flightPriceSummaryDTO == null) {
            Intrinsics.m123828w("priceSummaryResponse");
            flightPriceSummaryDTO = null;
        }
        return flightPriceSummaryDTO.getOnFlightsLoadedPriceSummary();
    }

    @Override // com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryManager
    @NotNull
    public String getPreLoadedTripTotalLabel() {
        return this.stringSource.fetch(C14424R.string.upsell_trip_total);
    }

    @Override // com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryManager
    public FlightsPriceSummary.TripTotalPriceDisplay getPriceDisplayLabel() {
        FlightPriceSummaryDTO flightPriceSummaryDTO = this.priceSummaryResponse;
        if (flightPriceSummaryDTO == null) {
            Intrinsics.m123828w("priceSummaryResponse");
            flightPriceSummaryDTO = null;
        }
        return flightPriceSummaryDTO.getPriceDisplay();
    }

    @Override // com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryManager
    @NotNull
    public C78332b<Unit> getPriceSummaryAvailable() {
        return this.priceSummaryAvailable;
    }

    @Override // com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryManager
    @NotNull
    public String getPriceSummaryLabel() {
        FlightPriceSummaryDTO flightPriceSummaryDTO = this.priceSummaryResponse;
        if (flightPriceSummaryDTO == null) {
            Intrinsics.m123828w("priceSummaryResponse");
            flightPriceSummaryDTO = null;
        }
        return flightPriceSummaryDTO.getViewPriceSummary().getFlightsAction().getDisplayAction();
    }

    @Override // com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryManager
    @NotNull
    public String getTotalPrice() {
        FlightPriceSummaryDTO flightPriceSummaryDTO = this.priceSummaryResponse;
        if (flightPriceSummaryDTO == null) {
            Intrinsics.m123828w("priceSummaryResponse");
            flightPriceSummaryDTO = null;
        }
        String roundedPrice = flightPriceSummaryDTO.getTripTotalDetails().getTripTotal().getRoundedPrice();
        return roundedPrice == null ? "" : roundedPrice;
    }

    @Override // com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryManager
    @NotNull
    public String getTripTotalLabel() {
        FlightPriceSummaryDTO flightPriceSummaryDTO = this.priceSummaryResponse;
        if (flightPriceSummaryDTO == null) {
            Intrinsics.m123828w("priceSummaryResponse");
            flightPriceSummaryDTO = null;
        }
        return flightPriceSummaryDTO.getTripTotalDetails().getTripTotal().getLabel();
    }
}

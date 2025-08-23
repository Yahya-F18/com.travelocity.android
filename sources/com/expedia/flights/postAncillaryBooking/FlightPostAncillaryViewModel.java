package com.expedia.flights.postAncillaryBooking;

import androidx.view.AbstractC4088e0;
import aw3.InterfaceC5597e0;
import com.expedia.flights.rateDetails.ancillary.FlightsAncillaryDataHandler;
import com.expedia.flights.shared.FlightsConstants;
import kotlin.Metadata;
import md0.FlightTripInfoDataInput;
import md0.FlightsAncillaryCriteriaInput;
import md0.p01;
import org.jetbrains.annotations.NotNull;
import p356jr.FlightsPostPriceSummary;
import p415lq.FlightsDialogFragment;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;

/* compiled from: FlightPostAncillaryViewModel.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H&¢\u0006\u0004\b\u001c\u0010\u001bJ-\u0010\u001f\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H&¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020\u0002H&¢\u0006\u0004\b#\u0010$R\u001c\u0010\r\u001a\u00020%8&@&X¦\u000e¢\u0006\f\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0*8&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u001c\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0*8&X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010,R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\b0\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\nR\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\b0\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\n¨\u00064"}, m122960d2 = {"Lcom/expedia/flights/postAncillaryBooking/FlightPostAncillaryViewModel;", "", "", "tripId", "Lmd0/b01;", "ancillaryCriteriaInputData", "(Ljava/lang/String;)Lmd0/b01;", "Landroidx/lifecycle/e0;", "Llq/a5;", "getSeatAncillaryCheckOutDialogData", "()Landroidx/lifecycle/e0;", "getBaggageAncillaryCheckOutDialogData", "", "refreshAncillaryDataType", "()V", "Ljr/h1;", "priceSummary", "updateSeatAncillaryCheckOutDialogData", "(Ljr/h1;)V", "Lro/b$e;", "ancillaryDetails", "Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;", "type", "setAncillaryDetails", "(Lro/b$e;Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;)V", "Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryDataHandler;", "getFlightsBaggageDataHandler", "()Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryDataHandler;", "getFlightsSeatDataHandler", "id", "error", "setAncillaryResult", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;)V", FlightPostAncillaryMerchFragmentKt.FLIGHTS_TRIP_INFO_INPUT, "Lmd0/jz0;", "getTripsInfoDataInput", "(Ljava/lang/String;)Lmd0/jz0;", "Lmd0/p01;", "getRefreshAncillaryDataType", "()Lmd0/p01;", "setRefreshAncillaryDataType", "(Lmd0/p01;)V", "Law3/e0;", "getSeatDialogStateFlow", "()Law3/e0;", "seatDialogStateFlow", "getBagDialogStateFlow", "bagDialogStateFlow", "getSeatsAncillaryFlightsDialogFragment", "seatsAncillaryFlightsDialogFragment", "getBaggageAncillaryFlightsDialogFragment", "baggageAncillaryFlightsDialogFragment", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightPostAncillaryViewModel {
    @NotNull
    FlightsAncillaryCriteriaInput ancillaryCriteriaInputData(@NotNull String tripId);

    @NotNull
    InterfaceC5597e0<FlightsDialogFragment> getBagDialogStateFlow();

    @NotNull
    AbstractC4088e0<FlightsDialogFragment> getBaggageAncillaryCheckOutDialogData();

    @NotNull
    AbstractC4088e0<FlightsDialogFragment> getBaggageAncillaryFlightsDialogFragment();

    @NotNull
    FlightsAncillaryDataHandler getFlightsBaggageDataHandler();

    @NotNull
    FlightsAncillaryDataHandler getFlightsSeatDataHandler();

    @NotNull
    p01 getRefreshAncillaryDataType();

    @NotNull
    AbstractC4088e0<FlightsDialogFragment> getSeatAncillaryCheckOutDialogData();

    @NotNull
    InterfaceC5597e0<FlightsDialogFragment> getSeatDialogStateFlow();

    @NotNull
    AbstractC4088e0<FlightsDialogFragment> getSeatsAncillaryFlightsDialogFragment();

    FlightTripInfoDataInput getTripsInfoDataInput(@NotNull String flightsTripInfoInput);

    void refreshAncillaryDataType();

    void setAncillaryDetails(@NotNull AndroidFlightsAncillarySummaryLoadingQuery.Data ancillaryDetails, @NotNull FlightsConstants.FlightsAncillaryType type);

    void setAncillaryResult(String id4, String error, FlightsConstants.FlightsAncillaryType type);

    void setRefreshAncillaryDataType(@NotNull p01 p01Var);

    void updateSeatAncillaryCheckOutDialogData(FlightsPostPriceSummary priceSummary);
}

package com.expedia.flights.rateDetails.seatMap.viewmodel;

import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4088e0;
import androidx.view.C4103j0;
import com.expedia.flights.rateDetails.ancillary.FlightsAncillaryDataHandler;
import com.expedia.flights.rateDetails.ancillary.tracking.FlightsAncillaryTracking;
import com.expedia.flights.rateDetails.seatMap.FlightsSeatMapData;
import ge.EgdsDialogToolbar;
import ge.EgdsFullScreenDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.ShoppingContextInput;
import org.jetbrains.annotations.NotNull;
import p415lq.EGDSDialogFragment;
import p415lq.FlightsDialogFragment;
import p714wr.FlightsDialogSheetFragment;
import p786yr.AndroidSeatMapDetailsLoadedQuery;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import uz2.AbstractC76863d;

/* compiled from: FlightsSeatMapViewModel.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R!\u0010)\u001a\b\u0012\u0004\u0012\u00020!0$8FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\b%\u0010&*\u0004\b'\u0010(¨\u0006*"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/seatMap/viewmodel/FlightsSeatMapViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/flights/rateDetails/ancillary/tracking/FlightsAncillaryTracking;", "trackingProvider", "Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryDataHandler;", "flightsAncillaryDataHandler", "<init>", "(Lcom/expedia/flights/rateDetails/ancillary/tracking/FlightsAncillaryTracking;Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryDataHandler;)V", "", "getToolbarTitle", "()Ljava/lang/String;", "Lro/b$e;", "getAncillaryDetails", "()Lro/b$e;", "Luz2/d;", "Lyr/b$c;", "getAncillaryLoadedPrefetchedData", "()Luz2/d;", "Lmd0/v21;", "getFlightsDetailComponentCriteria", "()Lmd0/v21;", "", "isTripIdPresent", "()Z", "isPackageAncillaryPath", "Lmd0/db3;", "getShoppingContext", "()Lmd0/db3;", "Lcom/expedia/flights/rateDetails/ancillary/tracking/FlightsAncillaryTracking;", "getTrackingProvider", "()Lcom/expedia/flights/rateDetails/ancillary/tracking/FlightsAncillaryTracking;", "Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryDataHandler;", "Landroidx/lifecycle/j0;", "Lcom/expedia/flights/rateDetails/seatMap/FlightsSeatMapData;", "_flightsSeatMapData", "Landroidx/lifecycle/j0;", "Landroidx/lifecycle/e0;", "getFlightsSeatMapData", "()Landroidx/lifecycle/e0;", "getFlightsSeatMapData$delegate", "(Lcom/expedia/flights/rateDetails/seatMap/viewmodel/FlightsSeatMapViewModel;)Ljava/lang/Object;", "flightsSeatMapData", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsSeatMapViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final C4103j0<FlightsSeatMapData> _flightsSeatMapData;

    @NotNull
    private final FlightsAncillaryDataHandler flightsAncillaryDataHandler;

    @NotNull
    private final FlightsAncillaryTracking trackingProvider;

    public FlightsSeatMapViewModel(@NotNull FlightsAncillaryTracking trackingProvider, @NotNull FlightsAncillaryDataHandler flightsAncillaryDataHandler) {
        AndroidFlightsAncillarySummaryLoadingQuery.FlightsAncillary flightsAncillary;
        AndroidFlightsAncillarySummaryLoadingQuery.FlightsAncillary flightsAncillary2;
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(flightsAncillaryDataHandler, "flightsAncillaryDataHandler");
        this.trackingProvider = trackingProvider;
        this.flightsAncillaryDataHandler = flightsAncillaryDataHandler;
        String toolbarTitle = getToolbarTitle();
        String journeyContinuationId = flightsAncillaryDataHandler.getJourneyContinuationId();
        String selectedOfferToken = flightsAncillaryDataHandler.getSelectedOfferToken();
        String ancillaryId = flightsAncillaryDataHandler.getAncillaryId();
        AndroidFlightsAncillarySummaryLoadingQuery.Data ancillaryDetails = flightsAncillaryDataHandler.getAncillaryDetails();
        AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails seatCellDetails = null;
        AndroidFlightsAncillarySummaryLoadingQuery.SeatAncillaryDetails seatAncillaryDetails = (ancillaryDetails == null || (flightsAncillary2 = ancillaryDetails.getFlightsAncillary()) == null) ? null : flightsAncillary2.getSeatAncillaryDetails();
        AndroidFlightsAncillarySummaryLoadingQuery.Data ancillaryDetails2 = flightsAncillaryDataHandler.getAncillaryDetails();
        if (ancillaryDetails2 != null && (flightsAncillary = ancillaryDetails2.getFlightsAncillary()) != null) {
            seatCellDetails = flightsAncillary.getSeatCellDetails();
        }
        this._flightsSeatMapData = new C4103j0<>(new FlightsSeatMapData(toolbarTitle, journeyContinuationId, selectedOfferToken, ancillaryId, seatAncillaryDetails, seatCellDetails));
    }

    private final AndroidFlightsAncillarySummaryLoadingQuery.Data getAncillaryDetails() {
        return this.flightsAncillaryDataHandler.getAncillaryDetails();
    }

    private final String getToolbarTitle() {
        AndroidFlightsAncillarySummaryLoadingQuery.FlightsAncillary flightsAncillary;
        AndroidFlightsAncillarySummaryLoadingQuery.SeatAncillaryDetails seatAncillaryDetails;
        AndroidFlightsAncillarySummaryLoadingQuery.OnFlightsSeatAncillaryDetailsLoading onFlightsSeatAncillaryDetailsLoading;
        AndroidFlightsAncillarySummaryLoadingQuery.SeatDetailsWrapper seatDetailsWrapper;
        FlightsDialogSheetFragment flightsDialogSheetFragment;
        FlightsDialogSheetFragment.Dialog dialog;
        FlightsDialogFragment flightsDialogFragment;
        FlightsDialogFragment.Dialog dialog2;
        EGDSDialogFragment eGDSDialogFragment;
        EgdsFullScreenDialog egdsFullScreenDialog;
        EgdsFullScreenDialog.Toolbar toolbar;
        EgdsDialogToolbar egdsDialogToolbar;
        String title;
        AndroidFlightsAncillarySummaryLoadingQuery.Data ancillaryDetails = getAncillaryDetails();
        return (ancillaryDetails == null || (flightsAncillary = ancillaryDetails.getFlightsAncillary()) == null || (seatAncillaryDetails = flightsAncillary.getSeatAncillaryDetails()) == null || (onFlightsSeatAncillaryDetailsLoading = seatAncillaryDetails.getOnFlightsSeatAncillaryDetailsLoading()) == null || (seatDetailsWrapper = onFlightsSeatAncillaryDetailsLoading.getSeatDetailsWrapper()) == null || (flightsDialogSheetFragment = seatDetailsWrapper.getFlightsDialogSheetFragment()) == null || (dialog = flightsDialogSheetFragment.getDialog()) == null || (flightsDialogFragment = dialog.getFlightsDialogFragment()) == null || (dialog2 = flightsDialogFragment.getDialog()) == null || (eGDSDialogFragment = dialog2.getEGDSDialogFragment()) == null || (egdsFullScreenDialog = eGDSDialogFragment.getEgdsFullScreenDialog()) == null || (toolbar = egdsFullScreenDialog.getToolbar()) == null || (egdsDialogToolbar = toolbar.getEgdsDialogToolbar()) == null || (title = egdsDialogToolbar.getTitle()) == null) ? "" : title;
    }

    public final AbstractC76863d<AndroidSeatMapDetailsLoadedQuery.Data> getAncillaryLoadedPrefetchedData() {
        return this.flightsAncillaryDataHandler.getSeatMapDetailsLoadedQueryData();
    }

    public final FlightsDetailComponentsCriteriaInput getFlightsDetailComponentCriteria() {
        return this.flightsAncillaryDataHandler.getFlightsDetailComponentCriteria();
    }

    @NotNull
    public final AbstractC4088e0<FlightsSeatMapData> getFlightsSeatMapData() {
        return this._flightsSeatMapData;
    }

    public final ShoppingContextInput getShoppingContext() {
        return this.flightsAncillaryDataHandler.getShoppingContextInput();
    }

    @NotNull
    public final FlightsAncillaryTracking getTrackingProvider() {
        return this.trackingProvider;
    }

    public final boolean isPackageAncillaryPath() {
        return this.flightsAncillaryDataHandler.getIsPackageAncillaryPath();
    }

    public final boolean isTripIdPresent() {
        String tripId = this.flightsAncillaryDataHandler.getTripId();
        return !(tripId == null || tripId.length() == 0);
    }
}

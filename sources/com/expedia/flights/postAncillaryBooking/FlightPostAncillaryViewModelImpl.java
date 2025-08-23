package com.expedia.flights.postAncillaryBooking;

import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4088e0;
import androidx.view.C4103j0;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.flights.rateDetails.ancillary.FlightsAncillaryDataHandler;
import com.expedia.flights.search.params.FlightTripInfoData;
import com.expedia.flights.search.params.FlightTripInfoDataKt;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.legacy.utils.FlightsDataUtil;
import com.google.gson.C19427e;
import com.google.gson.JsonSyntaxException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.EnumC51946zk;
import md0.FlightTripInfoDataInput;
import md0.FlightsAncillaryCriteriaInput;
import md0.j31;
import md0.p01;
import org.jetbrains.annotations.NotNull;
import p356jr.FlightsPostPriceSummary;
import p415lq.FlightsDialogFragment;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;

/* compiled from: FlightPostAncillaryViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010 \u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J-\u0010$\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010\u000b2\b\u0010#\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010&\u001a\u00020\u000bH\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010*R\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*R\"\u0010\u0016\u001a\u00020+8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0011018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\"\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0011018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b7\u00105R \u00109\u001a\b\u0012\u0004\u0012\u00020\u0011088\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R \u0010=\u001a\b\u0012\u0004\u0012\u00020\u0011088\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010:\u001a\u0004\b>\u0010<¨\u0006?"}, m122960d2 = {"Lcom/expedia/flights/postAncillaryBooking/FlightPostAncillaryViewModelImpl;", "Landroidx/lifecycle/d1;", "Lcom/expedia/flights/postAncillaryBooking/FlightPostAncillaryViewModel;", "Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryDataHandler;", "flightsSeatDataHandler", "flightsBaggageDataHandler", "<init>", "(Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryDataHandler;Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryDataHandler;)V", "getFlightsSeatDataHandler", "()Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryDataHandler;", "getFlightsBaggageDataHandler", "", "tripId", "Lmd0/b01;", "ancillaryCriteriaInputData", "(Ljava/lang/String;)Lmd0/b01;", "Landroidx/lifecycle/e0;", "Llq/a5;", "getSeatAncillaryCheckOutDialogData", "()Landroidx/lifecycle/e0;", "getBaggageAncillaryCheckOutDialogData", "", "refreshAncillaryDataType", "()V", "Ljr/h1;", "priceSummary", "updateSeatAncillaryCheckOutDialogData", "(Ljr/h1;)V", "Lro/b$e;", "ancillaryDetails", "Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;", "type", "setAncillaryDetails", "(Lro/b$e;Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;)V", "id", "error", "setAncillaryResult", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;)V", FlightPostAncillaryMerchFragmentKt.FLIGHTS_TRIP_INFO_INPUT, "Lmd0/jz0;", "getTripsInfoDataInput", "(Ljava/lang/String;)Lmd0/jz0;", "Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryDataHandler;", "Lmd0/p01;", "Lmd0/p01;", "getRefreshAncillaryDataType", "()Lmd0/p01;", "setRefreshAncillaryDataType", "(Lmd0/p01;)V", "Law3/e0;", "seatDialogStateFlow", "Law3/e0;", "getSeatDialogStateFlow", "()Law3/e0;", "bagDialogStateFlow", "getBagDialogStateFlow", "Landroidx/lifecycle/j0;", "seatsAncillaryFlightsDialogFragment", "Landroidx/lifecycle/j0;", "getSeatsAncillaryFlightsDialogFragment", "()Landroidx/lifecycle/j0;", "baggageAncillaryFlightsDialogFragment", "getBaggageAncillaryFlightsDialogFragment", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightPostAncillaryViewModelImpl extends AbstractC4086d1 implements FlightPostAncillaryViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<FlightsDialogFragment> bagDialogStateFlow;

    @NotNull
    private final C4103j0<FlightsDialogFragment> baggageAncillaryFlightsDialogFragment;

    @NotNull
    private final FlightsAncillaryDataHandler flightsBaggageDataHandler;

    @NotNull
    private final FlightsAncillaryDataHandler flightsSeatDataHandler;

    @NotNull
    private p01 refreshAncillaryDataType;

    @NotNull
    private final InterfaceC5597e0<FlightsDialogFragment> seatDialogStateFlow;

    @NotNull
    private final C4103j0<FlightsDialogFragment> seatsAncillaryFlightsDialogFragment;

    /* compiled from: FlightPostAncillaryViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FlightsConstants.FlightsAncillaryType.values().length];
            try {
                iArr[FlightsConstants.FlightsAncillaryType.SEAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlightsConstants.FlightsAncillaryType.BAG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public FlightPostAncillaryViewModelImpl(@NotNull FlightsAncillaryDataHandler flightsSeatDataHandler, @NotNull FlightsAncillaryDataHandler flightsBaggageDataHandler) {
        Intrinsics.checkNotNullParameter(flightsSeatDataHandler, "flightsSeatDataHandler");
        Intrinsics.checkNotNullParameter(flightsBaggageDataHandler, "flightsBaggageDataHandler");
        this.flightsSeatDataHandler = flightsSeatDataHandler;
        this.flightsBaggageDataHandler = flightsBaggageDataHandler;
        this.refreshAncillaryDataType = p01.f197417j;
        this.seatDialogStateFlow = C5629u0.m25784a(null);
        this.bagDialogStateFlow = C5629u0.m25784a(null);
        this.seatsAncillaryFlightsDialogFragment = new C4103j0<>();
        this.baggageAncillaryFlightsDialogFragment = new C4103j0<>();
    }

    @Override // com.expedia.flights.postAncillaryBooking.FlightPostAncillaryViewModel
    @NotNull
    public FlightsAncillaryCriteriaInput ancillaryCriteriaInputData(@NotNull String tripId) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        return new FlightsAncillaryCriteriaInput(null, null, null, AbstractC46506w0.INSTANCE.m146518b(EnumC51946zk.f207681j), getRefreshAncillaryDataType(), null, null, tripId, null, 359, null);
    }

    @Override // com.expedia.flights.postAncillaryBooking.FlightPostAncillaryViewModel
    @NotNull
    public InterfaceC5597e0<FlightsDialogFragment> getBagDialogStateFlow() {
        return this.bagDialogStateFlow;
    }

    @Override // com.expedia.flights.postAncillaryBooking.FlightPostAncillaryViewModel
    @NotNull
    public AbstractC4088e0<FlightsDialogFragment> getBaggageAncillaryCheckOutDialogData() {
        return getBaggageAncillaryFlightsDialogFragment();
    }

    @Override // com.expedia.flights.postAncillaryBooking.FlightPostAncillaryViewModel
    @NotNull
    public FlightsAncillaryDataHandler getFlightsBaggageDataHandler() {
        return this.flightsBaggageDataHandler;
    }

    @Override // com.expedia.flights.postAncillaryBooking.FlightPostAncillaryViewModel
    @NotNull
    public FlightsAncillaryDataHandler getFlightsSeatDataHandler() {
        return this.flightsSeatDataHandler;
    }

    @Override // com.expedia.flights.postAncillaryBooking.FlightPostAncillaryViewModel
    @NotNull
    public p01 getRefreshAncillaryDataType() {
        return this.refreshAncillaryDataType;
    }

    @Override // com.expedia.flights.postAncillaryBooking.FlightPostAncillaryViewModel
    @NotNull
    public AbstractC4088e0<FlightsDialogFragment> getSeatAncillaryCheckOutDialogData() {
        return getSeatsAncillaryFlightsDialogFragment();
    }

    @Override // com.expedia.flights.postAncillaryBooking.FlightPostAncillaryViewModel
    @NotNull
    public InterfaceC5597e0<FlightsDialogFragment> getSeatDialogStateFlow() {
        return this.seatDialogStateFlow;
    }

    @Override // com.expedia.flights.postAncillaryBooking.FlightPostAncillaryViewModel
    public FlightTripInfoDataInput getTripsInfoDataInput(@NotNull String flightsTripInfoInput) {
        Intrinsics.checkNotNullParameter(flightsTripInfoInput, "flightsTripInfoInput");
        C19427e c19427eGenerateGson = FlightsDataUtil.INSTANCE.generateGson();
        if (flightsTripInfoInput.length() > 0) {
            try {
                FlightTripInfoData flightTripInfoData = (FlightTripInfoData) c19427eGenerateGson.m53906l(flightsTripInfoInput, FlightTripInfoData.class);
                Intrinsics.m123812g(flightTripInfoData);
                return FlightTripInfoDataKt.toFlightTripInfoDataInput(flightTripInfoData);
            } catch (JsonSyntaxException e14) {
                Log.m40552d("GetTripsInfoDataInput", "error: " + e14.getMessage());
            }
        }
        return null;
    }

    @Override // com.expedia.flights.postAncillaryBooking.FlightPostAncillaryViewModel
    public void refreshAncillaryDataType() {
        p01 refreshAncillaryDataType = getRefreshAncillaryDataType();
        p01 p01Var = p01.f197417j;
        if (refreshAncillaryDataType == p01Var) {
            p01Var = p01.f197415h;
        }
        setRefreshAncillaryDataType(p01Var);
    }

    @Override // com.expedia.flights.postAncillaryBooking.FlightPostAncillaryViewModel
    public void setAncillaryDetails(@NotNull AndroidFlightsAncillarySummaryLoadingQuery.Data ancillaryDetails, @NotNull FlightsConstants.FlightsAncillaryType type) {
        Intrinsics.checkNotNullParameter(ancillaryDetails, "ancillaryDetails");
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == FlightsConstants.FlightsAncillaryType.SEAT) {
            this.flightsSeatDataHandler.setAncillaryDetails(ancillaryDetails);
        } else if (type == FlightsConstants.FlightsAncillaryType.BAG) {
            this.flightsBaggageDataHandler.setAncillaryDetails(ancillaryDetails);
        }
    }

    @Override // com.expedia.flights.postAncillaryBooking.FlightPostAncillaryViewModel
    public void setAncillaryResult(String id4, String error, FlightsConstants.FlightsAncillaryType type) {
        int i14 = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i14 == 1) {
            this.flightsSeatDataHandler.setAncillaryId(id4);
            this.flightsSeatDataHandler.setInlineErrorMessage(error);
        } else {
            if (i14 != 2) {
                return;
            }
            this.flightsBaggageDataHandler.setAncillaryId(id4);
            this.flightsBaggageDataHandler.setInlineErrorMessage(error);
        }
    }

    @Override // com.expedia.flights.postAncillaryBooking.FlightPostAncillaryViewModel
    public void setRefreshAncillaryDataType(@NotNull p01 p01Var) {
        Intrinsics.checkNotNullParameter(p01Var, "<set-?>");
        this.refreshAncillaryDataType = p01Var;
    }

    @Override // com.expedia.flights.postAncillaryBooking.FlightPostAncillaryViewModel
    public void updateSeatAncillaryCheckOutDialogData(FlightsPostPriceSummary priceSummary) {
        ArrayList arrayList;
        ArrayList arrayList2 = null;
        List<FlightsPostPriceSummary.FlightsAncillaryAlertDialogList> listM113346f = priceSummary != null ? priceSummary.m113346f() : null;
        if (listM113346f != null) {
            arrayList = new ArrayList();
            for (Object obj : listM113346f) {
                if (((FlightsPostPriceSummary.FlightsAncillaryAlertDialogList) obj).getFlightsDialogFragment().getDialogId() == j31.f193352M) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            getSeatsAncillaryFlightsDialogFragment().mo18675p(((FlightsPostPriceSummary.FlightsAncillaryAlertDialogList) CollectionsKt.m123361v0(arrayList)).getFlightsDialogFragment());
        }
        if (listM113346f != null) {
            arrayList2 = new ArrayList();
            for (Object obj2 : listM113346f) {
                if (((FlightsPostPriceSummary.FlightsAncillaryAlertDialogList) obj2).getFlightsDialogFragment().getDialogId() == j31.f193374m) {
                    arrayList2.add(obj2);
                }
            }
        }
        if (arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        getBaggageAncillaryFlightsDialogFragment().mo18675p(((FlightsPostPriceSummary.FlightsAncillaryAlertDialogList) CollectionsKt.m123361v0(arrayList2)).getFlightsDialogFragment());
    }

    @Override // com.expedia.flights.postAncillaryBooking.FlightPostAncillaryViewModel
    @NotNull
    public C4103j0<FlightsDialogFragment> getBaggageAncillaryFlightsDialogFragment() {
        return this.baggageAncillaryFlightsDialogFragment;
    }

    @Override // com.expedia.flights.postAncillaryBooking.FlightPostAncillaryViewModel
    @NotNull
    public C4103j0<FlightsDialogFragment> getSeatsAncillaryFlightsDialogFragment() {
        return this.seatsAncillaryFlightsDialogFragment;
    }
}

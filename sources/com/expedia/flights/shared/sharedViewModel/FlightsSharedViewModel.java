package com.expedia.flights.shared.sharedViewModel;

import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.repository.Result;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.flights.details.FlightsDetailsFragmentDataHandler;
import com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.search.params.FlightSearchResponse;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.PkgLoadingScreen;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsData;
import com.expedia.util.Optional;
import e30.AndroidMultiItemStepIndicatorQuery;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import md0.ak2;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsBoundNavigationAction;
import vt3.C78331a;
import ws3.AbstractC80849q;

/* compiled from: FlightsSharedViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\r\u001a\u001e\u0012\u001a\u0012\u0018\u0012\b\u0012\u00060\tj\u0002`\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\b0\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0013\u001a$\u0012 \u0012\u001e\u0012\b\u0012\u00060\tj\u0002`\n\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00100\b0\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0018\u001a&\u0012\"\u0012 \u0012\u001c\u0012\u001a\u0012\b\u0012\u00060\tj\u0002`\n\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00100\b0\u00160\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u000eJ\u001b\u0010\u001e\u001a\u00020\u001d2\n\u0010\u001c\u001a\u00060\tj\u0002`\nH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001dH&¢\u0006\u0004\b#\u0010\u0003J\u001f\u0010'\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\tH&¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u001aH\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u001aH\u0016¢\u0006\u0004\b+\u0010*J\u000f\u0010-\u001a\u00020,H&¢\u0006\u0004\b-\u0010.R\"\u0010/\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b/\u0010*\"\u0004\b1\u00102R\"\u00104\u001a\u0002038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001c\u0010<\u001a\u00020\u001a8&@&X¦\u000e¢\u0006\f\u001a\u0004\b:\u0010*\"\u0004\b;\u00102R\u001e\u0010@\u001a\u0004\u0018\u00010 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b=\u0010\"\"\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8&X¦\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8&X¦\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8&X¦\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\bM\u0010*¨\u0006N"}, m122960d2 = {"Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "getSearchParams", "()Lcom/expedia/bookings/data/flights/FlightSearchParams;", "Lws3/q;", "Lkotlin/Pair;", "", "Lcom/expedia/flights/results/LegNumber;", "Lcom/expedia/bookings/androidcommon/repository/Result;", "Lcom/expedia/flights/search/params/FlightSearchResponse;", "getFlightSearchResultSubscription", "()Lws3/q;", "Lvt3/a;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lma/e;", "Le30/a$e;", "getFlightStepIndicatorResultSubscription", "()Lvt3/a;", "Law3/s0;", "Lcom/expedia/util/Optional;", "Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsData;", "getCustomerNotificationsResultSubscription", "()Law3/s0;", "", "getFlightSearchSuccessfulResultSubscription", FlightsConstants.LEG_NUMBER, "", "resetStepIndicatorJCIDForPreviousLeg", "(I)V", "", "getTripType", "()Ljava/lang/String;", "initFlightSearch", "Lwr/h4;", "flightsAction", "currentLegNumber", "triggerGreedySearchForNextLeg", "(Lwr/h4;I)V", "isFlightsStandalone", "()Z", "isPackagesFlow", "Lmd0/ak2;", "getPackageType", "()Lmd0/ak2;", "isProgressLoading", "Z", "setProgressLoading", "(Z)V", "Lcom/expedia/flights/shared/PkgLoadingScreen;", "packageLoadingScreenTracker", "Lcom/expedia/flights/shared/PkgLoadingScreen;", "getPackageLoadingScreenTracker", "()Lcom/expedia/flights/shared/PkgLoadingScreen;", "setPackageLoadingScreenTracker", "(Lcom/expedia/flights/shared/PkgLoadingScreen;)V", "getAlreadyShownChangeFlightPopUp", "setAlreadyShownChangeFlightPopUp", "alreadyShownChangeFlightPopUp", "getTripId", "setTripId", "(Ljava/lang/String;)V", "tripId", "Lcom/expedia/flights/details/FlightsDetailsFragmentDataHandler;", "getFlightsDetailsFragmentDataHandler", "()Lcom/expedia/flights/details/FlightsDetailsFragmentDataHandler;", "flightsDetailsFragmentDataHandler", "Lcom/expedia/flights/search/FlightsSearchHandler;", "getSearchHandler", "()Lcom/expedia/flights/search/FlightsSearchHandler;", "searchHandler", "Lcom/expedia/flights/rateDetails/FlightsRateDetailsDataHandler;", "getFlightsRateDetailsFragmentDataHandler", "()Lcom/expedia/flights/rateDetails/FlightsRateDetailsDataHandler;", "flightsRateDetailsFragmentDataHandler", "isPackageUDPBackButtonEnabled", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class FlightsSharedViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;
    private boolean isProgressLoading;

    @NotNull
    private PkgLoadingScreen packageLoadingScreenTracker = PkgLoadingScreen.UNKNOWN;

    public abstract boolean getAlreadyShownChangeFlightPopUp();

    @NotNull
    public InterfaceC5625s0<Optional<Pair<Integer, EGResult<CustomerNotificationsData>>>> getCustomerNotificationsResultSubscription() {
        return C5608k.m25678b(getSearchHandler().getCustomerNotificationsResponseSubject());
    }

    @NotNull
    public AbstractC80849q<Pair<Integer, Result<FlightSearchResponse>>> getFlightSearchResultSubscription() {
        return getSearchHandler().getSearchResponseSubject();
    }

    @NotNull
    public AbstractC80849q<Boolean> getFlightSearchSuccessfulResultSubscription() {
        return getSearchHandler().getSearchSuccessful();
    }

    @NotNull
    public C78331a<Pair<Integer, EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>>>> getFlightStepIndicatorResultSubscription() {
        return getSearchHandler().getStepIndicatorResponseSubject();
    }

    @NotNull
    public abstract FlightsDetailsFragmentDataHandler getFlightsDetailsFragmentDataHandler();

    @NotNull
    public abstract FlightsRateDetailsDataHandler getFlightsRateDetailsFragmentDataHandler();

    @NotNull
    public PkgLoadingScreen getPackageLoadingScreenTracker() {
        return this.packageLoadingScreenTracker;
    }

    @NotNull
    public abstract ak2 getPackageType();

    @NotNull
    public abstract FlightsSearchHandler getSearchHandler();

    public abstract FlightSearchParams getSearchParams();

    public abstract String getTripId();

    @NotNull
    public final String getTripType() {
        FlightSearchParams.TripType tripType;
        String strName;
        FlightSearchParams searchParams = getSearchParams();
        return (searchParams == null || (tripType = searchParams.getTripType()) == null || (strName = tripType.name()) == null) ? "UNKNOWN" : strName;
    }

    public abstract void initFlightSearch();

    public boolean isFlightsStandalone() {
        return !getSearchHandler().isPackagesFlow(0);
    }

    public abstract boolean isPackageUDPBackButtonEnabled();

    public boolean isPackagesFlow() {
        return getSearchHandler().isPackagesFlow(0);
    }

    /* renamed from: isProgressLoading, reason: from getter */
    public final boolean getIsProgressLoading() {
        return this.isProgressLoading;
    }

    public void resetStepIndicatorJCIDForPreviousLeg(int legNumber) {
        if (legNumber > 0) {
            getSearchHandler().setStepIndicatorJCID(legNumber - 1, null);
        }
    }

    public abstract void setAlreadyShownChangeFlightPopUp(boolean z14);

    public void setPackageLoadingScreenTracker(@NotNull PkgLoadingScreen pkgLoadingScreen) {
        Intrinsics.checkNotNullParameter(pkgLoadingScreen, "<set-?>");
        this.packageLoadingScreenTracker = pkgLoadingScreen;
    }

    public final void setProgressLoading(boolean z14) {
        this.isProgressLoading = z14;
    }

    public abstract void setTripId(String str);

    public abstract void triggerGreedySearchForNextLeg(@NotNull FlightsBoundNavigationAction flightsAction, int currentLegNumber);
}

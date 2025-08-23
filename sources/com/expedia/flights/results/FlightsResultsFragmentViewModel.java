package com.expedia.flights.results;

import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4088e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import bq1.FooterLoaderData;
import com.expedia.bookings.androidcommon.filters.pill.FilterPillViewModel;
import com.expedia.bookings.androidcommon.repository.Result;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.flights.fdo.domain.FlightsDetailSearchParams;
import com.expedia.flights.results.navigation.NavigationEvent;
import com.expedia.flights.results.tracking.FlightsResultsTracking;
import com.expedia.flights.search.FlightsSearchHandlerState;
import com.expedia.flights.search.params.FlightSearchResponse;
import com.expedia.flights.search.params.FlightsSearchResult;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.ToolbarData;
import com.expedia.flights.shared.accessibility.AccessibilityProvider;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsData;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expedia.performance.tracker.model.ScreenId;
import e30.AndroidMultiItemStepIndicatorQuery;
import j62.NearbyAirportsCardData;
import java.util.List;
import java.util.Optional;
import k62.NearbyAirportsSheetData;
import kotlin.Metadata;
import kotlin.Pair;
import l32.Date;
import ma.C46469e;
import md0.ShoppingContextInput;
import org.jetbrains.annotations.NotNull;
import p43.StepIndicatorData;
import p714wr.FlightsStandardOffer;
import p749xq.PackagesNearbyAirportsQuery;
import uz2.AbstractC76863d;
import vt3.C78331a;
import vt3.C78332b;
import xs3.C83961b;

/* compiled from: FlightsResultsFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000º\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\u00072\n\u0010\f\u001a\u00060\nj\u0002`\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0018\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00150\u00140\u0013H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH&¢\u0006\u0004\b\u001d\u0010\u001cJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH&¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u001aH&¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H&¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u0004\u0018\u00010%2\u0006\u0010(\u001a\u00020\u001aH&¢\u0006\u0004\b)\u0010*J\u0011\u0010+\u001a\u0004\u0018\u00010%H&¢\u0006\u0004\b+\u0010'J\u0011\u0010,\u001a\u0004\u0018\u00010%H&¢\u0006\u0004\b,\u0010'J\u0011\u0010-\u001a\u0004\u0018\u00010%H&¢\u0006\u0004\b-\u0010'J\u000f\u0010.\u001a\u00020\u0007H&¢\u0006\u0004\b.\u0010\u0004J\u000f\u00100\u001a\u00020/H&¢\u0006\u0004\b0\u00101J\u0011\u00103\u001a\u0004\u0018\u000102H&¢\u0006\u0004\b3\u00104J\u0011\u00106\u001a\u0004\u0018\u000105H&¢\u0006\u0004\b6\u00107J\u0011\u00108\u001a\u0004\u0018\u00010%H&¢\u0006\u0004\b8\u0010'J\u0011\u00109\u001a\u0004\u0018\u00010%H&¢\u0006\u0004\b9\u0010'J!\u0010=\u001a\u00020\u00072\u0006\u0010;\u001a\u00020:2\b\u0010<\u001a\u0004\u0018\u00010:H&¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0007H&¢\u0006\u0004\b?\u0010\u0004J\u0017\u0010B\u001a\u00020\u00072\u0006\u0010A\u001a\u00020@H&¢\u0006\u0004\bB\u0010CJ\u000f\u0010E\u001a\u00020DH&¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u001aH&¢\u0006\u0004\bG\u0010\u001cJ\u000f\u0010H\u001a\u00020\u001aH&¢\u0006\u0004\bH\u0010\u001cJ\u000f\u0010I\u001a\u00020\u001aH&¢\u0006\u0004\bI\u0010\u001cJ\u001b\u0010L\u001a\u00020K2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010%H&¢\u0006\u0004\bL\u0010MJ\u0017\u0010P\u001a\u00020\u00072\u0006\u0010O\u001a\u00020NH&¢\u0006\u0004\bP\u0010QJ/\u0010Y\u001a\u00020\u00072\f\u0010T\u001a\b\u0012\u0004\u0012\u00020S0R2\b\u0010V\u001a\u0004\u0018\u00010U2\u0006\u0010X\u001a\u00020WH&¢\u0006\u0004\bY\u0010ZJ\u001f\u0010]\u001a\u00020\u00072\u000e\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010[0\u0014H&¢\u0006\u0004\b]\u0010^J\u001f\u0010_\u001a\u00020\u00072\u000e\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050\u0014H&¢\u0006\u0004\b_\u0010^J)\u0010c\u001a\b\u0012\u0004\u0012\u0002020b2\u0012\u0010\\\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020a0`0\u0014H&¢\u0006\u0004\bc\u0010dJ\u001d\u0010f\u001a\u00020\u00072\f\u0010e\u001a\b\u0012\u0004\u0012\u0002020bH&¢\u0006\u0004\bf\u0010gJ\u001d\u0010i\u001a\b\u0012\u0004\u0012\u00020%0h2\u0006\u0010V\u001a\u00020UH&¢\u0006\u0004\bi\u0010jJ\u0017\u0010l\u001a\u00020\u00072\u0006\u0010k\u001a\u00020\u001aH&¢\u0006\u0004\bl\u0010mR\u001a\u0010q\u001a\b\u0012\u0004\u0012\u00020\u001a0n8&X¦\u0004¢\u0006\u0006\u001a\u0004\bo\u0010pR\u0014\u0010u\u001a\u00020r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bs\u0010tR\u001a\u0010z\u001a\b\u0012\u0004\u0012\u00020w0v8&X¦\u0004¢\u0006\u0006\u001a\u0004\bx\u0010yR \u0010|\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020\u00140v8&X¦\u0004¢\u0006\u0006\u001a\u0004\b{\u0010yR\u001c\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020~0}8&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u007f\u0010\u0080\u0001R\u0018\u0010\u0085\u0001\u001a\u00030\u0082\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001e\u0010\u0089\u0001\u001a\t\u0012\u0004\u0012\u00020%0\u0086\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R%\u0010\u008d\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u008b\u00010\u008a\u00010}8&X¦\u0004¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u0080\u0001R\u001f\u0010\u0092\u0001\u001a\n\u0012\u0005\u0012\u00030\u008f\u00010\u008e\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001f\u0010\u0095\u0001\u001a\n\u0012\u0005\u0012\u00030\u0093\u00010\u0086\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0094\u0001\u0010\u0088\u0001¨\u0006\u0096\u0001"}, m122960d2 = {"Lcom/expedia/flights/results/FlightsResultsFragmentViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/androidcommon/filters/pill/FilterPillViewModel;", "<init>", "()V", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "flightSearchParam", "", "setFlightSearchParam", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;)V", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "setLegNumber", "(I)V", "Lmd0/db3;", "shoppingContextInput", "setShoppingContextInput", "(Lmd0/db3;)V", "Landroidx/lifecycle/e0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lkotlin/Pair;", "Lj62/a;", "Lk62/b;", "getPackagesNearbyAirportsLiveData", "()Landroidx/lifecycle/e0;", "", "shouldShowShare", "()Z", "shouldUseSSSButton", "Lcom/expedia/flights/results/FlightsResultsShareData;", "getShareData", "()Lcom/expedia/flights/results/FlightsResultsShareData;", "forcePackageFormatting", "Lcom/expedia/flights/shared/ToolbarData;", "getToolBarData", "(Z)Lcom/expedia/flights/shared/ToolbarData;", "", "getLoadingLocationString", "()Ljava/lang/String;", "isLoading", "getFlightResultsLoadingAccessibilityString", "(Z)Ljava/lang/String;", "getAccessibilityStringOnResultsReceived", "getAccessibilityStringForSortedBy", "getAccessibilityStringForFilteredBy", "navigateToSortAndFilter", "Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "getAccessibilityProvider", "()Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "Lp43/c;", "getStepIndicatorSteps", "()Lp43/c;", "Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsData;", "getCustomerNotificationsData", "()Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsData;", "getPinnedFlightUnavailableMessaging", "getCheapestListingPrice", "Ll32/a;", "departureDate", "returnDate", "invokeFlexibleSearchForDate", "(Ll32/a;Ll32/a;)V", "closeFlightBottomSheet", "Lwr/cf$b0;", "sheetData", "openFlightsBottomSheet", "(Lwr/cf$b0;)V", "Lbq1/e;", "getPackageNewLoadingFooterData", "()Lbq1/e;", "isFlexGridV2AuthEnabled", "isFlexGridV2UnauthEnabled", "getIsFirstSliceSuccessReceived", "journeyIdentifier", "Lcom/expedia/flights/fdo/domain/FlightsDetailSearchParams;", "getFlightsDetailParams", "(Ljava/lang/String;)Lcom/expedia/flights/fdo/domain/FlightsDetailSearchParams;", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "navigationSource", "setNavigationSource", "(Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;)V", "Lcom/expedia/bookings/androidcommon/repository/Result;", "Lcom/expedia/flights/search/params/FlightSearchResponse;", ReqResponseLog.KEY_RESPONSE, "Lcom/expedia/performance/tracker/model/ScreenId;", "screenId", "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "flightsResultsTracking", "processFlightsSearchResultResponse", "(Lcom/expedia/bookings/androidcommon/repository/Result;Lcom/expedia/performance/tracker/model/ScreenId;Lcom/expedia/flights/results/tracking/FlightsResultsTracking;)V", "Lxq/a$c;", "result", "processPackagesNearbyAirportsResponse", "(Lcom/expedia/bookings/platformfeatures/result/EGResult;)V", "processCustomerNotificationsResponse", "Lma/e;", "Le30/a$e;", "Ljava/util/Optional;", "mapToStepIndicatorData", "(Lcom/expedia/bookings/platformfeatures/result/EGResult;)Ljava/util/Optional;", "data", "processFlightStepIndicatorResult", "(Ljava/util/Optional;)V", "", "getKeyComponentIDs", "(Lcom/expedia/performance/tracker/model/ScreenId;)Ljava/util/List;", "isFromPackage", "setIsFromPackage", "(Z)V", "Lvt3/b;", "getFloatingLoaderSubject", "()Lvt3/b;", "floatingLoaderSubject", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "compositeDisposable", "Lvt3/a;", "Lcom/expedia/flights/search/params/FlightsSearchResult;", "getResultReceived", "()Lvt3/a;", "resultReceived", "getStepIndicatorObservable", "stepIndicatorObservable", "Law3/s0;", "Lcom/expedia/flights/results/FlightsResultBottomSheetState;", "getSheetFlow", "()Law3/s0;", "sheetFlow", "", "getOnResultAnimDuration", "()J", "onResultAnimDuration", "Law3/i;", "getToastState", "()Law3/i;", "toastState", "Luz2/d;", "", "getPackageNewLoaderProgress", "packageNewLoaderProgress", "Law3/i0;", "Lcom/expedia/flights/search/FlightsSearchHandlerState;", "getSearchHandlerSharedFlow", "()Law3/i0;", "searchHandlerSharedFlow", "Lcom/expedia/flights/results/navigation/NavigationEvent;", "getNavigationEventFlow", "navigationEventFlow", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class FlightsResultsFragmentViewModel extends AbstractC4086d1 implements FilterPillViewModel {
    public static final int $stable = 0;

    public static /* synthetic */ FlightsDetailSearchParams getFlightsDetailParams$default(FlightsResultsFragmentViewModel flightsResultsFragmentViewModel, String str, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFlightsDetailParams");
        }
        if ((i14 & 1) != 0) {
            str = null;
        }
        return flightsResultsFragmentViewModel.getFlightsDetailParams(str);
    }

    public abstract void closeFlightBottomSheet();

    @NotNull
    public abstract AccessibilityProvider getAccessibilityProvider();

    public abstract String getAccessibilityStringForFilteredBy();

    public abstract String getAccessibilityStringForSortedBy();

    public abstract String getAccessibilityStringOnResultsReceived();

    public abstract String getCheapestListingPrice();

    @NotNull
    public abstract C83961b getCompositeDisposable();

    public abstract CustomerNotificationsData getCustomerNotificationsData();

    public abstract String getFlightResultsLoadingAccessibilityString(boolean isLoading);

    @NotNull
    public abstract FlightsDetailSearchParams getFlightsDetailParams(String journeyIdentifier);

    @NotNull
    public abstract C78332b<Boolean> getFloatingLoaderSubject();

    public abstract boolean getIsFirstSliceSuccessReceived();

    @NotNull
    public abstract List<String> getKeyComponentIDs(@NotNull ScreenId screenId);

    @NotNull
    public abstract String getLoadingLocationString();

    @NotNull
    public abstract InterfaceC5604i<NavigationEvent> getNavigationEventFlow();

    public abstract long getOnResultAnimDuration();

    @NotNull
    public abstract InterfaceC5625s0<AbstractC76863d<Object>> getPackageNewLoaderProgress();

    @NotNull
    public abstract FooterLoaderData getPackageNewLoadingFooterData();

    @NotNull
    public abstract AbstractC4088e0<EGResult<Pair<NearbyAirportsCardData, NearbyAirportsSheetData>>> getPackagesNearbyAirportsLiveData();

    public abstract String getPinnedFlightUnavailableMessaging();

    @NotNull
    public abstract C78331a<FlightsSearchResult> getResultReceived();

    @NotNull
    public abstract InterfaceC5605i0<FlightsSearchHandlerState> getSearchHandlerSharedFlow();

    public abstract FlightsResultsShareData getShareData();

    @NotNull
    public abstract InterfaceC5625s0<FlightsResultBottomSheetState> getSheetFlow();

    @NotNull
    public abstract C78331a<EGResult<StepIndicatorData>> getStepIndicatorObservable();

    public abstract StepIndicatorData getStepIndicatorSteps();

    @NotNull
    public abstract InterfaceC5604i<String> getToastState();

    @NotNull
    public abstract ToolbarData getToolBarData(boolean forcePackageFormatting);

    public abstract void invokeFlexibleSearchForDate(@NotNull Date departureDate, Date returnDate);

    public abstract boolean isFlexGridV2AuthEnabled();

    public abstract boolean isFlexGridV2UnauthEnabled();

    @NotNull
    public abstract Optional<StepIndicatorData> mapToStepIndicatorData(@NotNull EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>> result);

    public abstract void navigateToSortAndFilter();

    public abstract void openFlightsBottomSheet(@NotNull FlightsStandardOffer.Sheet sheetData);

    public abstract void processCustomerNotificationsResponse(@NotNull EGResult<CustomerNotificationsData> result);

    public abstract void processFlightStepIndicatorResult(@NotNull Optional<StepIndicatorData> data);

    public abstract void processFlightsSearchResultResponse(@NotNull Result<FlightSearchResponse> response, ScreenId screenId, @NotNull FlightsResultsTracking flightsResultsTracking);

    public abstract void processPackagesNearbyAirportsResponse(@NotNull EGResult<PackagesNearbyAirportsQuery.Data> result);

    public abstract void setFlightSearchParam(FlightSearchParams flightSearchParam);

    public abstract void setIsFromPackage(boolean isFromPackage);

    public abstract void setLegNumber(int legNumber);

    public abstract void setNavigationSource(@NotNull FlightsNavigationSource navigationSource);

    public abstract void setShoppingContextInput(ShoppingContextInput shoppingContextInput);

    public abstract boolean shouldShowShare();

    public abstract boolean shouldUseSSSButton();
}

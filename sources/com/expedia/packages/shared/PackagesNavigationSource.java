package com.expedia.packages.shared;

import com.expedia.bookings.data.hotels.HotelFeeType;
import com.expedia.bookings.data.hotels.HotelTrackingInfo;
import com.expedia.bookings.data.hotels.SearchOfferData;
import com.expedia.bookings.data.packages.MultiItemSearchContext;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.data.packages.PackagesErrorData;
import com.expedia.bookings.deeplink.PackageDeepLink;
import com.expedia.bookings.packages.deeplink.PackageExtras;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.flights.fdo.domain.SelectedFareData;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expedia.packages.data.PricePresentationDialogData;
import com.expedia.packages.shared.data.SelectedProducts;
import com.p063eg.shareduicomponents.flights.flightDetails.mapper.Toolbar;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;

/* compiled from: PackagesNavigationSource.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u000f\u0010\u0010JA\u0010\u0013\u001a\u00020\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0013\u0010\u0014J9\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u001b\u0010\u0006J=\u0010#\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H&¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%H&¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0004H&¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0004H&¢\u0006\u0004\b+\u0010*J7\u00100\u001a\u00020\u00042\b\u0010,\u001a\u0004\u0018\u00010\u00022\b\u0010-\u001a\u0004\u0018\u00010\u00022\b\u0010/\u001a\u0004\u0018\u00010.2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u00020\u00042\b\u00103\u001a\u0004\u0018\u000102H&¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0004H&¢\u0006\u0004\b6\u0010*J\u000f\u00107\u001a\u00020\u0004H&¢\u0006\u0004\b7\u0010*J\u000f\u00108\u001a\u00020\u0004H&¢\u0006\u0004\b8\u0010*J\u0017\u0010:\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u0002H&¢\u0006\u0004\b:\u0010\u0006J\u0017\u0010;\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u0002H&¢\u0006\u0004\b;\u0010\u0006J\u000f\u0010<\u001a\u00020\u0004H&¢\u0006\u0004\b<\u0010*J\u001f\u0010?\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010>\u001a\u00020=H&¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H&¢\u0006\u0004\bA\u0010\u0006J\u001f\u0010C\u001a\u00020\u00042\u0006\u0010B\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H&¢\u0006\u0004\bC\u0010DJ'\u0010I\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010F\u001a\u00020E2\u0006\u0010H\u001a\u00020GH&¢\u0006\u0004\bI\u0010JJ\u001f\u0010K\u001a\u00020\u00042\u0006\u0010B\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H&¢\u0006\u0004\bK\u0010DJ!\u0010P\u001a\u00020\u00042\u0006\u0010M\u001a\u00020L2\b\u0010O\u001a\u0004\u0018\u00010NH&¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020GH&¢\u0006\u0004\bR\u0010SJ)\u0010Y\u001a\u00020\u00042\u0006\u0010U\u001a\u00020T2\b\u0010V\u001a\u0004\u0018\u00010\u00022\u0006\u0010X\u001a\u00020WH&¢\u0006\u0004\bY\u0010Z¨\u0006["}, m122960d2 = {"Lcom/expedia/packages/shared/PackagesNavigationSource;", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "", "hotelId", "", "searchAndNavigateToHotelResults", "(Ljava/lang/String;)V", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS, "navigateToHotelResultsFromErrorScreen", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;)V", "sessionId", "priceToken", "Lcom/expedia/packages/shared/data/SelectedProducts;", "selectedProducts", "navigateToFlightResultsFromErrorScreen", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/packages/shared/data/SelectedProducts;)V", "dealMarker", "packageOfferID", "navigateToNextScreen", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/packages/shared/data/SelectedProducts;)V", "", FlightsConstants.LEG_NUMBER, UrlParamsAndKeys.jcidParam, "searchAndNavigateToFlightResults", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "sessionIdFromRetryAction", "navigateToRateDetailsFromErrorScreen", Constants.HOTEL_FILTER_HOTEL_NAME, "Lcom/expedia/bookings/data/hotels/HotelFeeType;", "hotelFeeType", "Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;", "travelAdTrackingInfo", "Lcom/expedia/bookings/data/hotels/SearchOfferData;", "searchOfferData", "navigateToHotelDetails", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/hotels/HotelFeeType;Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;Lcom/expedia/bookings/data/hotels/SearchOfferData;)V", "Lcom/expedia/packages/data/PricePresentationDialogData;", "pricePresentationDialogData", "navigateToPriceSummary", "(Lcom/expedia/packages/data/PricePresentationDialogData;)V", "navigateFromHotelResultsToErrorScreen", "()V", "navigateFromHotelDetailsToErrorScreen", "ancillaryId", "errorString", "Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;", "type", "navigateToUDPForPriceSummaryRefresh", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;Ljava/lang/String;)V", "Lcom/expedia/bookings/data/packages/PackagesErrorData;", "errorData", "navigateToErrorScreenForSelectProductsFailure", "(Lcom/expedia/bookings/data/packages/PackagesErrorData;)V", "navigateToErrorScreenFromDeeplink", "navigateToErrorScreenForPrepareCKoFailure", "navigateToUDPFromErrorScreenForPrimersFailure", "checkoutButtonURI", "navigateToWebCKO", "navigateToWebCKOFromDetailsPage", "navigateToSearch", "Lcom/expedia/bookings/deeplink/PackageDeepLink;", "packageDeepLink", "navigateFromPackageSearchToPackageDetails", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;Lcom/expedia/bookings/deeplink/PackageDeepLink;)V", "navigateFromPackageSearchResultsToHotelResults", "propertyId", "navigateFromPackageSearchResultsToHotelDetails", "(Ljava/lang/String;Ljava/lang/String;)V", "Llq/p1;", "flightsAction", "", "isInbound", "navigateFromPackageSearchResultsToFlightResults", "(Ljava/lang/String;Llq/p1;Z)V", "navigateFromUdpToPdp", "Lcom/expedia/bookings/data/packages/MultiItemSearchContext;", "searchContext", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "sessionInfo", "navigateFromHotelDetailsToCarResults", "(Lcom/expedia/bookings/data/packages/MultiItemSearchContext;Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;)V", "isPackagesSearchResultsFragmentPresent", "()Z", "Lcom/expedia/flights/fdo/domain/SelectedFareData;", "selectedFareData", "selectedId", "Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;", "toolbar", "navigateFromUDPToFlightJourneySummaryDetailsFragment", "(Lcom/expedia/flights/fdo/domain/SelectedFareData;Ljava/lang/String;Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;)V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackagesNavigationSource extends FlightsNavigationSource {

    /* compiled from: PackagesNavigationSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void navigateToNextScreen$default(PackagesNavigationSource packagesNavigationSource, String str, String str2, String str3, String str4, SelectedProducts selectedProducts, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateToNextScreen");
            }
            if ((i14 & 1) != 0) {
                str = null;
            }
            if ((i14 & 8) != 0) {
                str4 = null;
            }
            packagesNavigationSource.navigateToNextScreen(str, str2, str3, str4, selectedProducts);
        }

        public static /* synthetic */ void searchAndNavigateToFlightResults$default(PackagesNavigationSource packagesNavigationSource, String str, int i14, String str2, String str3, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: searchAndNavigateToFlightResults");
            }
            if ((i15 & 2) != 0) {
                i14 = 0;
            }
            if ((i15 & 4) != 0) {
                str2 = null;
            }
            if ((i15 & 8) != 0) {
                str3 = null;
            }
            packagesNavigationSource.searchAndNavigateToFlightResults(str, i14, str2, str3);
        }

        public static /* synthetic */ void searchAndNavigateToHotelResults$default(PackagesNavigationSource packagesNavigationSource, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: searchAndNavigateToHotelResults");
            }
            if ((i14 & 1) != 0) {
                str = null;
            }
            packagesNavigationSource.searchAndNavigateToHotelResults(str);
        }
    }

    boolean isPackagesSearchResultsFragmentPresent();

    void navigateFromHotelDetailsToCarResults(@NotNull MultiItemSearchContext searchContext, MultiItemSessionInfo sessionInfo);

    void navigateFromHotelDetailsToErrorScreen();

    void navigateFromHotelResultsToErrorScreen();

    void navigateFromPackageSearchResultsToFlightResults(@NotNull String sessionId, @NotNull FlightsAction flightsAction, boolean isInbound);

    void navigateFromPackageSearchResultsToHotelDetails(@NotNull String propertyId, @NotNull String sessionId);

    void navigateFromPackageSearchResultsToHotelResults(@NotNull String sessionId);

    void navigateFromPackageSearchToPackageDetails(@NotNull PackageSearchParams packageSearchParams, @NotNull PackageDeepLink packageDeepLink);

    void navigateFromUDPToFlightJourneySummaryDetailsFragment(@NotNull SelectedFareData selectedFareData, String selectedId, @NotNull Toolbar toolbar);

    void navigateFromUdpToPdp(@NotNull String propertyId, @NotNull String sessionId);

    void navigateToErrorScreenForPrepareCKoFailure();

    void navigateToErrorScreenForSelectProductsFailure(PackagesErrorData errorData);

    void navigateToErrorScreenFromDeeplink();

    void navigateToFlightResultsFromErrorScreen(@NotNull String sessionId, String priceToken, SelectedProducts selectedProducts);

    void navigateToHotelDetails(@NotNull String hotelId, @NotNull String hotelName, HotelFeeType hotelFeeType, HotelTrackingInfo travelAdTrackingInfo, SearchOfferData searchOfferData);

    void navigateToHotelResultsFromErrorScreen(@NotNull PackageSearchParams packageSearchParams);

    void navigateToNextScreen(String dealMarker, @NotNull String sessionId, String priceToken, String packageOfferID, @NotNull SelectedProducts selectedProducts);

    void navigateToPriceSummary(@NotNull PricePresentationDialogData pricePresentationDialogData);

    void navigateToRateDetailsFromErrorScreen(String sessionIdFromRetryAction);

    void navigateToSearch();

    void navigateToUDPForPriceSummaryRefresh(String ancillaryId, String errorString, FlightsConstants.FlightsAncillaryType type, String sessionId);

    void navigateToUDPFromErrorScreenForPrimersFailure();

    void navigateToWebCKO(@NotNull String checkoutButtonURI);

    void navigateToWebCKOFromDetailsPage(@NotNull String checkoutButtonURI);

    void searchAndNavigateToFlightResults(@NotNull String sessionId, int legNumber, String journeysContinuationId, String priceToken);

    void searchAndNavigateToHotelResults(String hotelId);
}

package com.expedia.flights.shared.navigation;

import com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions;
import com.expedia.bookings.androidcommon.navigation.NavigationSource;
import com.expedia.flights.fdo.domain.SelectedFareData;
import com.expedia.flights.pricedrop.data.PriceDropProtectionInfoDialog;
import com.expedia.flights.shared.FlightsConstants;
import com.p063eg.shareduicomponents.flights.flightDetails.mapper.Toolbar;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;

/* compiled from: FlightsNavigationSource.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0004J\u001b\u0010\f\u001a\u00020\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\u0004J\u001b\u0010\u001c\u001a\u00020\u00022\n\u0010\u001b\u001a\u00060\u0014j\u0002`\u001aH&¢\u0006\u0004\b\u001c\u0010\u0017J\u001b\u0010\u001d\u001a\u00020\u00022\n\u0010\u001b\u001a\u00060\u0014j\u0002`\u001aH&¢\u0006\u0004\b\u001d\u0010\u0017J\u000f\u0010\u001e\u001a\u00020\u0002H&¢\u0006\u0004\b\u001e\u0010\u0004J\u001b\u0010!\u001a\u00020\u00022\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001fH&¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0002H&¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0002H&¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0002H&¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0002H&¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0002H&¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0002H&¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0002H&¢\u0006\u0004\b)\u0010\u0004J\u0017\u0010*\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b*\u0010\u0017J\u001b\u0010+\u001a\u00020\u00022\n\u0010\u001b\u001a\u00060\u0014j\u0002`\u001aH&¢\u0006\u0004\b+\u0010\u0017J\u001b\u0010,\u001a\u00020\u00022\n\u0010\u0015\u001a\u00060\u0014j\u0002`\u001aH&¢\u0006\u0004\b,\u0010\u0017J\u0017\u0010.\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\u0006H&¢\u0006\u0004\b.\u0010\tJ\u0017\u0010/\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\u0006H&¢\u0006\u0004\b/\u0010\tJ\u0017\u00102\u001a\u00020\u00022\u0006\u00101\u001a\u000200H&¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0011H&¢\u0006\u0004\b4\u0010\u0013J\u000f\u00105\u001a\u00020\u0002H&¢\u0006\u0004\b5\u0010\u0004J1\u0010;\u001a\u00020\u00022\b\u00106\u001a\u0004\u0018\u00010\u00062\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u00062\u0006\u0010:\u001a\u00020\u0014H&¢\u0006\u0004\b;\u0010<J1\u0010@\u001a\u00020\u00022\u0006\u0010>\u001a\u00020=2\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u00062\b\u0010?\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b@\u0010AJ1\u0010B\u001a\u00020\u00022\u0006\u0010>\u001a\u00020=2\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u00062\b\u0010?\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\bB\u0010AJ\u000f\u0010C\u001a\u00020\u0002H&¢\u0006\u0004\bC\u0010\u0004J\u0017\u0010E\u001a\u00020\u00022\u0006\u0010D\u001a\u00020\u0006H&¢\u0006\u0004\bE\u0010\tJ\u0017\u0010H\u001a\u00020\u00022\u0006\u0010G\u001a\u00020FH&¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0002H&¢\u0006\u0004\bJ\u0010\u0004¨\u0006K"}, m122960d2 = {"Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "Lcom/expedia/bookings/androidcommon/navigation/NavigationSource;", "", "navigateToSearchFragment", "()V", "navigateFromResultsToResults", "", "tripId", "navigateFromPostAncillaryToSelf", "(Ljava/lang/String;)V", "navigateFromResultsToSortAndFilter", "sessionIdFromRetryAction", "navigateFromResultsToRateDetails", "navigateFromResultsToError", "navigateFromResultsToErrorSafe", "navigateFromQuickFilterToResultsFiltersApplied", "navigateFromSortAndFilterToResultsFiltersApplied", "", "navigateUp", "()Z", "", FlightsConstants.LEG_NUMBER, "navigateFromDetailsDialogToResults", "(I)V", "navigateFromErrorToResults", "navigateFromErrorOnRateDetailsToResults", "Lcom/expedia/flights/results/LegNumber;", "changeFlightLegNumber", "handleChangeFlightForFISMetaDeepLink", "handleChangeFlightForNFISMetaDeepLink", "navigateFromErrorToRateDetails", "Llq/p1;", "flightsAction", "navigateFromRateDetailsToResults", "(Llq/p1;)V", "navigateFromRateDetailsToError", "navigateFromRateDetailsToSeatMap", "navigateFromRateDetailsToBagSelection", "navigateFromPackageToSeatSelection", "navigateFromPackageToBagSelection", "navigateFromPostAncillaryToSeatMap", "navigateFromPostAncillaryToBagSelection", "navigateToFSRWithLegNumber", "handleChangeFlight", "handleNearbyAirportChange", "url", "navigateToPriceDropProtectionTerms", "navigateToPriceDropProtectionTermsFromFlightResults", "Lcom/expedia/flights/pricedrop/data/PriceDropProtectionInfoDialog;", "dialog", "navigateFromRateDetailsToPdrpInfo", "(Lcom/expedia/flights/pricedrop/data/PriceDropProtectionInfoDialog;)V", "isFlightsSearchFragmentPresent", "navigateToFlightsInfoSiteFragment", "journeyCriteria", "Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;", "toolbar", "tripType", "position", "navigateToFlightDetailSideSheet", "(Ljava/lang/String;Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;Ljava/lang/String;I)V", "Lcom/expedia/flights/fdo/domain/SelectedFareData;", "selectedFareData", "selectedId", "navigateToJourneySummaryDetailFragment", "(Lcom/expedia/flights/fdo/domain/SelectedFareData;Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;Ljava/lang/String;Ljava/lang/String;)V", "navigateFromFlightsInfoSiteToDetailFragment", "navigateToSearch", "checkoutButtonURI", "navigateToWebCKO", "Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;", "action", "handleChangeAction", "(Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;)V", "finishNavControllerActivity", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsNavigationSource extends NavigationSource {

    /* compiled from: FlightsNavigationSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void navigateFromRateDetailsToResults$default(FlightsNavigationSource flightsNavigationSource, FlightsAction c44848p1, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateFromRateDetailsToResults");
            }
            if ((i14 & 1) != 0) {
                c44848p1 = null;
            }
            flightsNavigationSource.navigateFromRateDetailsToResults(c44848p1);
        }

        public static /* synthetic */ void navigateFromResultsToRateDetails$default(FlightsNavigationSource flightsNavigationSource, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateFromResultsToRateDetails");
            }
            if ((i14 & 1) != 0) {
                str = null;
            }
            flightsNavigationSource.navigateFromResultsToRateDetails(str);
        }
    }

    void finishNavControllerActivity();

    void handleChangeAction(@NotNull ResultsTemplateActions action);

    void handleChangeFlight(int changeFlightLegNumber);

    void handleChangeFlightForFISMetaDeepLink(int changeFlightLegNumber);

    void handleChangeFlightForNFISMetaDeepLink(int changeFlightLegNumber);

    void handleNearbyAirportChange(int legNumber);

    boolean isFlightsSearchFragmentPresent();

    void navigateFromDetailsDialogToResults(int legNumber);

    void navigateFromErrorOnRateDetailsToResults();

    void navigateFromErrorToRateDetails();

    void navigateFromErrorToResults();

    void navigateFromFlightsInfoSiteToDetailFragment(@NotNull SelectedFareData selectedFareData, @NotNull Toolbar toolbar, @NotNull String tripType, String selectedId);

    void navigateFromPackageToBagSelection();

    void navigateFromPackageToSeatSelection();

    void navigateFromPostAncillaryToBagSelection();

    void navigateFromPostAncillaryToSeatMap();

    void navigateFromPostAncillaryToSelf(@NotNull String tripId);

    void navigateFromQuickFilterToResultsFiltersApplied();

    void navigateFromRateDetailsToBagSelection();

    void navigateFromRateDetailsToError();

    void navigateFromRateDetailsToPdrpInfo(@NotNull PriceDropProtectionInfoDialog dialog);

    void navigateFromRateDetailsToResults(FlightsAction flightsAction);

    void navigateFromRateDetailsToSeatMap();

    void navigateFromResultsToError();

    void navigateFromResultsToErrorSafe();

    void navigateFromResultsToRateDetails(String sessionIdFromRetryAction);

    void navigateFromResultsToResults();

    void navigateFromResultsToSortAndFilter();

    void navigateFromSortAndFilterToResultsFiltersApplied();

    void navigateToFSRWithLegNumber(int legNumber);

    void navigateToFlightDetailSideSheet(String journeyCriteria, @NotNull Toolbar toolbar, @NotNull String tripType, int position);

    void navigateToFlightsInfoSiteFragment();

    void navigateToJourneySummaryDetailFragment(@NotNull SelectedFareData selectedFareData, @NotNull Toolbar toolbar, @NotNull String tripType, String selectedId);

    void navigateToPriceDropProtectionTerms(@NotNull String url);

    void navigateToPriceDropProtectionTermsFromFlightResults(@NotNull String url);

    void navigateToSearch();

    void navigateToSearchFragment();

    void navigateToWebCKO(@NotNull String checkoutButtonURI);

    boolean navigateUp();
}

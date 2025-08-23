package com.expedia.bookings.packages.tracking;

import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.data.multiitem.BundleSearchResponse;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.enums.BundleWidgetStep;
import com.expedia.bookings.platformfeatures.Money;
import com.expedia.bookings.tracking.ApiCallFailing;
import com.expedia.cars.utils.ReqResponseLog;
import java.math.BigDecimal;
import kotlin.Metadata;
import md0.p92;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageTrackingInterface.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H&¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0004H&¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u0004H&¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u0004H&¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u0004H&¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u0004H&¢\u0006\u0004\b\u0013\u0010\rJ\u000f\u0010\u0014\u001a\u00020\u0004H&¢\u0006\u0004\b\u0014\u0010\rJ'\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0004H&¢\u0006\u0004\b\u001f\u0010\rJ\u000f\u0010 \u001a\u00020\u0004H&¢\u0006\u0004\b \u0010\rJ\u000f\u0010!\u001a\u00020\u0004H&¢\u0006\u0004\b!\u0010\rJ\u000f\u0010\"\u001a\u00020\u0004H&¢\u0006\u0004\b\"\u0010\rJ\u000f\u0010#\u001a\u00020\u0004H&¢\u0006\u0004\b#\u0010\rJ\u000f\u0010$\u001a\u00020\u0004H&¢\u0006\u0004\b$\u0010\rJ\u000f\u0010%\u001a\u00020\u0004H&¢\u0006\u0004\b%\u0010\rJ\u000f\u0010&\u001a\u00020\u0004H&¢\u0006\u0004\b&\u0010\rJ!\u0010*\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'2\b\b\u0002\u0010)\u001a\u00020\u0015H&¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0004H&¢\u0006\u0004\b,\u0010\rJ\u0017\u0010.\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u0015H&¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0004H&¢\u0006\u0004\b0\u0010\rJK\u00108\u001a\u00020\u00042\b\u00102\u001a\u0004\u0018\u0001012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00104\u001a\u0002032\b\b\u0002\u00105\u001a\u00020\u00152\n\b\u0002\u00106\u001a\u0004\u0018\u0001032\n\b\u0002\u00107\u001a\u0004\u0018\u000103H&¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u00042\u0006\u0010:\u001a\u00020\u0015H&¢\u0006\u0004\b;\u0010/J\u001f\u0010=\u001a\u00020\u00042\u0006\u0010:\u001a\u00020\u00152\u0006\u0010<\u001a\u00020\u0015H&¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0004H&¢\u0006\u0004\b?\u0010\rJ\u000f\u0010@\u001a\u00020\u0004H&¢\u0006\u0004\b@\u0010\rJ\u0017\u0010B\u001a\u00020\u00042\u0006\u0010A\u001a\u000203H&¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0004H&¢\u0006\u0004\bD\u0010\rJ\u000f\u0010E\u001a\u00020\u0004H&¢\u0006\u0004\bE\u0010\rJ\u000f\u0010F\u001a\u00020\u0004H&¢\u0006\u0004\bF\u0010\rJ\u0017\u0010H\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\u0015H&¢\u0006\u0004\bH\u0010/J\u000f\u0010I\u001a\u00020\u0004H&¢\u0006\u0004\bI\u0010\rJ\u000f\u0010J\u001a\u00020\u0004H&¢\u0006\u0004\bJ\u0010\rJ\u0017\u0010M\u001a\u00020\u00042\u0006\u0010L\u001a\u00020KH&¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0004H&¢\u0006\u0004\bO\u0010\rJ\u0017\u0010Q\u001a\u00020\u00042\u0006\u0010P\u001a\u000203H&¢\u0006\u0004\bQ\u0010CJ\u000f\u0010R\u001a\u00020\u0004H&¢\u0006\u0004\bR\u0010\rJ\u000f\u0010S\u001a\u00020\u0004H&¢\u0006\u0004\bS\u0010\rJ\u000f\u0010T\u001a\u00020\u0004H&¢\u0006\u0004\bT\u0010\rJ\u000f\u0010U\u001a\u00020\u0004H&¢\u0006\u0004\bU\u0010\rJ\u0017\u0010X\u001a\u00020\u00042\u0006\u0010W\u001a\u00020VH&¢\u0006\u0004\bX\u0010YJ\u0017\u0010\\\u001a\u00020\u00042\u0006\u0010[\u001a\u00020ZH&¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\u0004H&¢\u0006\u0004\b^\u0010\rJ\u0017\u0010`\u001a\u00020\u00042\u0006\u0010_\u001a\u00020KH&¢\u0006\u0004\b`\u0010NJ\u0017\u0010a\u001a\u00020\u00042\u0006\u0010[\u001a\u000203H&¢\u0006\u0004\ba\u0010CJ\u000f\u0010b\u001a\u00020\u0004H&¢\u0006\u0004\bb\u0010\rJ\u000f\u0010c\u001a\u00020\u0004H&¢\u0006\u0004\bc\u0010\rJ\u0017\u0010e\u001a\u00020\u00042\u0006\u0010d\u001a\u000203H&¢\u0006\u0004\be\u0010CJ\u000f\u0010f\u001a\u00020\u0004H&¢\u0006\u0004\bf\u0010\rJ\u000f\u0010g\u001a\u00020\u0004H&¢\u0006\u0004\bg\u0010\rJ\u001f\u0010k\u001a\u00020\u00042\u0006\u0010i\u001a\u00020h2\u0006\u0010j\u001a\u00020hH&¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020\u0004H&¢\u0006\u0004\bm\u0010\rJ1\u0010r\u001a\u00020\u00042\u0006\u0010n\u001a\u00020\u00152\u0006\u0010o\u001a\u00020K2\u0006\u0010p\u001a\u00020K2\b\b\u0002\u0010q\u001a\u00020KH&¢\u0006\u0004\br\u0010sJ\u0017\u0010u\u001a\u00020\u00042\u0006\u0010t\u001a\u00020KH&¢\u0006\u0004\bu\u0010NJ\u0017\u0010v\u001a\u00020\u00042\u0006\u0010t\u001a\u00020KH&¢\u0006\u0004\bv\u0010NJ\u0017\u0010x\u001a\u00020\u00042\u0006\u0010w\u001a\u00020\u0015H&¢\u0006\u0004\bx\u0010/J'\u0010{\u001a\u00020\u00042\u0006\u0010w\u001a\u00020\u00152\u0006\u0010y\u001a\u00020K2\u0006\u0010z\u001a\u00020KH&¢\u0006\u0004\b{\u0010|J\u0017\u0010}\u001a\u00020\u00042\u0006\u0010w\u001a\u00020\u0015H&¢\u0006\u0004\b}\u0010/J\u000f\u0010~\u001a\u00020\u0004H&¢\u0006\u0004\b~\u0010\rJ\u0019\u0010\u0080\u0001\u001a\u00020\u00042\u0006\u0010\u007f\u001a\u000203H&¢\u0006\u0005\b\u0080\u0001\u0010CJ\u001a\u0010\u0082\u0001\u001a\u00020\u00042\u0007\u0010\u0081\u0001\u001a\u000203H&¢\u0006\u0005\b\u0082\u0001\u0010CJ-\u0010\u0086\u0001\u001a\u00020\u00042\u0007\u0010\u0083\u0001\u001a\u00020\u00152\u0007\u0010\u0084\u0001\u001a\u0002032\u0007\u0010\u0085\u0001\u001a\u00020\u0015H&¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001e\u0010\u008a\u0001\u001a\u00020\u00042\n\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u0001H&¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0011\u0010\u008c\u0001\u001a\u00020\u0004H&¢\u0006\u0005\b\u008c\u0001\u0010\rJ\u0011\u0010\u008d\u0001\u001a\u00020\u0004H&¢\u0006\u0005\b\u008d\u0001\u0010\rJ\u0011\u0010\u008e\u0001\u001a\u00020\u0004H&¢\u0006\u0005\b\u008e\u0001\u0010\rJ\u001c\u0010\u0090\u0001\u001a\u00020\u00042\t\u0010\u008f\u0001\u001a\u0004\u0018\u000103H&¢\u0006\u0005\b\u0090\u0001\u0010CJ\u0011\u0010\u0091\u0001\u001a\u00020\u0004H&¢\u0006\u0005\b\u0091\u0001\u0010\rJ\u0011\u0010\u0092\u0001\u001a\u00020\u0004H&¢\u0006\u0005\b\u0092\u0001\u0010\r¨\u0006\u0093\u0001"}, m122960d2 = {"Lcom/expedia/bookings/packages/tracking/PackageTrackingInterface;", "", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "", "trackDestinationSearchInit", "(Lcom/expedia/bookings/androidcommon/utils/PageUsableData;)V", "Lcom/expedia/bookings/data/multiitem/BundleSearchResponse;", ReqResponseLog.KEY_RESPONSE, "trackHotelSearchResultLoad", "(Lcom/expedia/bookings/data/multiitem/BundleSearchResponse;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;)V", "trackHotelFilterSearchLoad", "trackHotelMapLoad", "()V", "trackHotelMapToList", "trackHotelMapPinTap", "trackHotelMapCarouselPropertyClick", "trackHotelMapSearchThisAreaClick", "trackHotelFilterLoad", "trackFreeCancellationLinkClicked", "trackMessagingCardOnPHSR", "", "isOutBound", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", "packageParams", "trackFlightRoundTripLoad", "(ZLcom/expedia/bookings/data/packages/PackageSearchParams;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;)V", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse;", "hotelOffersResponse", "trackHotelDetailLoad", "(Lcom/expedia/bookings/data/hotels/HotelOffersResponse;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;)V", "trackAllAmenitiesClick", "trackCleanlinessSeeAllClick", "trackHotelDetailBookPhoneClick", "trackHotelDetailSelectRoomClick", "trackHotelDetailGalleryClick", "trackHotelDetailRoomGalleryClick", "trackHotelResortFeeInfoClick", "trackHotelRenovationInfoClick", "Lcom/expedia/bookings/enums/BundleWidgetStep;", "step", "isFirstBundleLaunch", "trackViewBundlePageLoad", "(Lcom/expedia/bookings/enums/BundleWidgetStep;Z)V", "trackBundleWidgetTap", "hasClassUpgraded", "trackUpsellWidgetTap", "(Z)V", "trackUpsellWidgetVisibility", "Lcom/expedia/bookings/platformfeatures/Money;", "packageTotal", "", "tripId", "isFareFamilyAvailable", "oldSelectedFareFamily", "newlySelectedFareClass", "trackBundleOverviewPageLoad", "(Lcom/expedia/bookings/platformfeatures/Money;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "isExpanding", "trackBundleOverviewHotelExpandClick", "isInbound", "trackBundleOverviewFlightExpandClick", "(ZZ)V", "trackFlightBaggageFeeClick", "trackFlightSortFilterLoad", "selectedAirlineTag", "trackFlightFilterAirlines", "(Ljava/lang/String;)V", "trackFlightFilterDuration", "trackHotelRoomBookClick", "trackHotelViewBookClick", "isThreePI", "trackHotelRoomMoreInfoClick", "trackHotelDetailMapViewClick", "trackHotelMapViewSelectRoomClick", "", "count", "trackPOIAddedOnHISMap", "(I)V", "trackClearHISMapPOIS", "errorReason", "trackPOIDetailError", "trackSearchLandMarkClickedOnHIS", "trackSearchLandMarkClickedOnHISMap", "trackPOIMarkerClick", "trackHotelMapSelectPOI", "Lcom/expedia/bookings/tracking/ApiCallFailing;", "apiCallFailing", "trackShoppingError", "(Lcom/expedia/bookings/tracking/ApiCallFailing;)V", "Lcom/expedia/bookings/data/ApiError;", "error", "trackCheckoutError", "(Lcom/expedia/bookings/data/ApiError;)V", "trackCheckoutErrorRetry", "priceDiff", "trackCreateTripPriceChange", "trackMidCreateTripError", "trackCheckoutWebViewLoaded", "trackBundleEditClick", "itemType", "trackBundleEditItemClick", "trackDormantUserHomeRedirect", "trackPackagesSavingsOnRD", "Ljava/math/BigDecimal;", "tripSavings", "tripTotal", "trackPackagesSavingsPercentageOnRD", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "trackBundleOverviewCostBreakdownLoad", "hasUserScrolled", "resultsShown", "resultsViewed", "resultClicked", "trackPackagesScrollDepth", "(ZIII)V", "counter", "trackGuideScreenShown", "trackGuideScreenClosed", "isOutboundFlight", "trackRouteHappyEmptyResults", "routeHappyCount", "totalCount", "trackRouteHappyResultCountRatio", "(ZII)V", "trackRouteHappyNotDisplayed", "trackStartOverDialogShown", "action", "trackStartOverAction", "status", "trackCheckoutButtonClick", "isDepartureTimeFilter", "filterRange", "isFilterSelected", "trackFlightTimeFilter", "(ZLjava/lang/String;Z)V", "Lmd0/p92;", "messageType", "trackGenericSlimCardOnHSR", "(Lmd0/p92;)V", "trackPackagesMapOpenPill", "trackPackagesMapOpenSwipe", "trackPackagesMapOpenWidget", "downloadTimeInSec", "trackImageLoadLatency", "trackAppCarWebViewClose", "trackAppCarWebViewBack", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface PackageTrackingInterface {

    /* compiled from: PackageTrackingInterface.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void trackBundleOverviewPageLoad$default(PackageTrackingInterface packageTrackingInterface, Money money, PageUsableData pageUsableData, String str, boolean z14, String str2, String str3, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackBundleOverviewPageLoad");
            }
            if ((i14 & 8) != 0) {
                z14 = false;
            }
            packageTrackingInterface.trackBundleOverviewPageLoad(money, pageUsableData, str, z14, (i14 & 16) != 0 ? null : str2, (i14 & 32) != 0 ? null : str3);
        }

        public static /* synthetic */ void trackPackagesScrollDepth$default(PackageTrackingInterface packageTrackingInterface, boolean z14, int i14, int i15, int i16, int i17, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackPackagesScrollDepth");
            }
            if ((i17 & 8) != 0) {
                i16 = -1;
            }
            packageTrackingInterface.trackPackagesScrollDepth(z14, i14, i15, i16);
        }

        public static /* synthetic */ void trackViewBundlePageLoad$default(PackageTrackingInterface packageTrackingInterface, BundleWidgetStep bundleWidgetStep, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackViewBundlePageLoad");
            }
            if ((i14 & 2) != 0) {
                z14 = false;
            }
            packageTrackingInterface.trackViewBundlePageLoad(bundleWidgetStep, z14);
        }
    }

    void trackAllAmenitiesClick();

    void trackAppCarWebViewBack();

    void trackAppCarWebViewClose();

    void trackBundleEditClick();

    void trackBundleEditItemClick(@NotNull String itemType);

    void trackBundleOverviewCostBreakdownLoad();

    void trackBundleOverviewFlightExpandClick(boolean isExpanding, boolean isInbound);

    void trackBundleOverviewHotelExpandClick(boolean isExpanding);

    void trackBundleOverviewPageLoad(Money packageTotal, @NotNull PageUsableData pageUsableData, @NotNull String tripId, boolean isFareFamilyAvailable, String oldSelectedFareFamily, String newlySelectedFareClass);

    void trackBundleWidgetTap();

    void trackCheckoutButtonClick(@NotNull String status);

    void trackCheckoutError(@NotNull ApiError error);

    void trackCheckoutErrorRetry();

    void trackCheckoutWebViewLoaded();

    void trackCleanlinessSeeAllClick();

    void trackClearHISMapPOIS();

    void trackCreateTripPriceChange(int priceDiff);

    void trackDestinationSearchInit(@NotNull PageUsableData pageUsableData);

    void trackDormantUserHomeRedirect();

    void trackFlightBaggageFeeClick();

    void trackFlightFilterAirlines(@NotNull String selectedAirlineTag);

    void trackFlightFilterDuration();

    void trackFlightRoundTripLoad(boolean isOutBound, @NotNull PackageSearchParams packageParams, @NotNull PageUsableData pageUsableData);

    void trackFlightSortFilterLoad();

    void trackFlightTimeFilter(boolean isDepartureTimeFilter, @NotNull String filterRange, boolean isFilterSelected);

    void trackFreeCancellationLinkClicked();

    void trackGenericSlimCardOnHSR(p92 messageType);

    void trackGuideScreenClosed(int counter);

    void trackGuideScreenShown(int counter);

    void trackHotelDetailBookPhoneClick();

    void trackHotelDetailGalleryClick();

    void trackHotelDetailLoad(@NotNull HotelOffersResponse hotelOffersResponse, @NotNull PageUsableData pageUsableData);

    void trackHotelDetailMapViewClick();

    void trackHotelDetailRoomGalleryClick();

    void trackHotelDetailSelectRoomClick();

    void trackHotelFilterLoad();

    void trackHotelFilterSearchLoad(@NotNull BundleSearchResponse response, @NotNull PageUsableData pageUsableData);

    void trackHotelMapCarouselPropertyClick();

    void trackHotelMapLoad();

    void trackHotelMapPinTap();

    void trackHotelMapSearchThisAreaClick();

    void trackHotelMapSelectPOI();

    void trackHotelMapToList();

    void trackHotelMapViewSelectRoomClick();

    void trackHotelRenovationInfoClick();

    void trackHotelResortFeeInfoClick();

    void trackHotelRoomBookClick();

    void trackHotelRoomMoreInfoClick(boolean isThreePI);

    void trackHotelSearchResultLoad(@NotNull BundleSearchResponse response, @NotNull PageUsableData pageUsableData);

    void trackHotelViewBookClick();

    void trackImageLoadLatency(String downloadTimeInSec);

    void trackMessagingCardOnPHSR();

    void trackMidCreateTripError(@NotNull String error);

    void trackPOIAddedOnHISMap(int count);

    void trackPOIDetailError(@NotNull String errorReason);

    void trackPOIMarkerClick();

    void trackPackagesMapOpenPill();

    void trackPackagesMapOpenSwipe();

    void trackPackagesMapOpenWidget();

    void trackPackagesSavingsOnRD();

    void trackPackagesSavingsPercentageOnRD(@NotNull BigDecimal tripSavings, @NotNull BigDecimal tripTotal);

    void trackPackagesScrollDepth(boolean hasUserScrolled, int resultsShown, int resultsViewed, int resultClicked);

    void trackRouteHappyEmptyResults(boolean isOutboundFlight);

    void trackRouteHappyNotDisplayed(boolean isOutboundFlight);

    void trackRouteHappyResultCountRatio(boolean isOutboundFlight, int routeHappyCount, int totalCount);

    void trackSearchLandMarkClickedOnHIS();

    void trackSearchLandMarkClickedOnHISMap();

    void trackShoppingError(@NotNull ApiCallFailing apiCallFailing);

    void trackStartOverAction(@NotNull String action);

    void trackStartOverDialogShown();

    void trackUpsellWidgetTap(boolean hasClassUpgraded);

    void trackUpsellWidgetVisibility();

    void trackViewBundlePageLoad(@NotNull BundleWidgetStep step, boolean isFirstBundleLaunch);
}

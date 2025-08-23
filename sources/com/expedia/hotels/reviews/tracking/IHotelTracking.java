package com.expedia.hotels.reviews.tracking;

import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.bookings.androidcommon.utils.suggestion.SuggestionTrackingData;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: IHotelTracking.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0005H&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0019H&J\b\u0010\u001c\u001a\u00020\u0003H&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001fH&J\b\u0010 \u001a\u00020\u0003H&J\b\u0010!\u001a\u00020\u0003H&J\b\u0010\"\u001a\u00020\u0003H&J\b\u0010#\u001a\u00020\u0003H&J\b\u0010$\u001a\u00020\u0019H&J\u0018\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u0014H&J\u0018\u0010(\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u0014H&J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0014H&¨\u0006*"}, m122960d2 = {"Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "", "trackLink", "", "rffr", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, ProductTemplateFailureEventKeys.EVENT_TYPE, "Lcom/expedia/analytics/tracking/uisPrime/EventType;", "trackDeepLinkReferral", "rfrrString", "trackLinkHotelAirAttachEligible", "hotelRoomResponse", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "hotelId", "trackLinkHotelRoomSelected", "trackHotelEtp", "trackPriceBreakDownBookNowClicked", "trackHotelFavoritesPageListSize", "listSize", "", "trackSignInOnShorlistClick", "trackPinnedHsrShown", "trackSearchFormSwPToggle", "swpToggleState", "", "trackHotelRoomAddOrRemove", "isAdded", "trackHotelDestSearch", "trackHotelSuggestionBehavior", "trackingData", "Lcom/expedia/bookings/androidcommon/utils/suggestion/SuggestionTrackingData;", "trackHotelRecentSearchClick", "trackHotelFilterApplied", "trackHotelFilter", "trackHotelSharedUIFilter", "isHotelsLob", "trackFullScreenGalleryNextImage", "previousIndex", ListElement.JSON_PROPERTY_ORIENTATION, "trackFullScreenGalleryPreviousImage", "trackFullScreenGalleryOrientationChange", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface IHotelTracking {

    /* compiled from: IHotelTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void trackLink$default(IHotelTracking iHotelTracking, String str, String str2, EventType eventType, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackLink");
            }
            if ((i14 & 4) != 0) {
                eventType = null;
            }
            iHotelTracking.trackLink(str, str2, eventType);
        }
    }

    boolean isHotelsLob();

    void trackDeepLinkReferral(@NotNull String rfrrString);

    void trackFullScreenGalleryNextImage(int previousIndex, int orientation);

    void trackFullScreenGalleryOrientationChange(int orientation);

    void trackFullScreenGalleryPreviousImage(int previousIndex, int orientation);

    void trackHotelDestSearch();

    void trackHotelEtp();

    void trackHotelFavoritesPageListSize(int listSize);

    void trackHotelFilter();

    void trackHotelFilterApplied();

    void trackHotelRecentSearchClick();

    void trackHotelRoomAddOrRemove(boolean isAdded);

    void trackHotelSharedUIFilter();

    void trackHotelSuggestionBehavior(@NotNull SuggestionTrackingData trackingData);

    void trackLink(@NotNull String rffr, String linkName, EventType eventType);

    void trackLinkHotelAirAttachEligible(@NotNull HotelOffersResponse.HotelRoomResponse hotelRoomResponse, @NotNull String hotelId);

    void trackLinkHotelRoomSelected();

    void trackPinnedHsrShown();

    void trackPriceBreakDownBookNowClicked();

    void trackSearchFormSwPToggle(boolean swpToggleState);

    void trackSignInOnShorlistClick();
}

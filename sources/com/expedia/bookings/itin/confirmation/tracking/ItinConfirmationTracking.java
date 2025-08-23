package com.expedia.bookings.itin.confirmation.tracking;

import com.expedia.bookings.itin.confirmation.utils.CheckoutHotelUpsellData;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinConfirmationTracking.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J.\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\fH&J\u001c\u0010\r\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J&\u0010\u000e\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u001a\u0010\u000f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001fH&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001fH&J\u0018\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005H&J\u0018\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005H&J\u0018\u0010&\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005H&J\b\u0010'\u001a\u00020\u0003H&J\b\u0010(\u001a\u00020\u0003H&J\b\u0010)\u001a\u00020\u0003H&¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "", "trackSlimConfirmationPageLoad", "", "loadTime", "", "trackHotelConfirmationPageLoad", "folder", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "itin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "checkoutHotelUpsellData", "Lcom/expedia/bookings/itin/confirmation/utils/CheckoutHotelUpsellData;", "trackLxConfirmationPageLoad", "trackFlightConfirmationPageLoad", "trackBundleConfirmationPageLoad", "trackViewItineraryClick", "trackAirAttachClick", "trackAirAttachEligible", "trackAirAttachShown", "trackExploreYourTripClick", "trackViewPricingAndRewardsClick", "trackCarsCrossSellCardClick", "trackCarsCrossSellShown", "trackCollisionProtectionClick", "trackLxCrossSellClick", "trackGoToCarItinerary", "trackCarOnlineCheckinConfirmationPageImpression", "trackEarnedMessagingConfirmationPageImpression", "trackFriendReferralCardViewLoading", "indexPosition", "", "trackFriendReferralCardViewClick", "trackTripAttachSavingsSheetDismiss", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "trackTripsLodgingAttachBannerImpression", "event", "trackTripsLodgingAttachBannerLinkClick", "trackAddToWalletShown", "trackAddToWalletClick", "trackShareItineraryButtonClick", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ItinConfirmationTracking {
    void trackAddToWalletClick();

    void trackAddToWalletShown();

    void trackAirAttachClick();

    void trackAirAttachEligible();

    void trackAirAttachShown();

    void trackBundleConfirmationPageLoad(@NotNull Itin itin, String loadTime);

    void trackCarOnlineCheckinConfirmationPageImpression();

    void trackCarsCrossSellCardClick();

    void trackCarsCrossSellShown();

    void trackCollisionProtectionClick();

    void trackEarnedMessagingConfirmationPageImpression();

    void trackExploreYourTripClick();

    void trackFlightConfirmationPageLoad(TripFolder folder, Itin itin, String loadTime);

    void trackFriendReferralCardViewClick(int indexPosition);

    void trackFriendReferralCardViewLoading(int indexPosition);

    void trackGoToCarItinerary();

    void trackHotelConfirmationPageLoad(TripFolder folder, Itin itin, String loadTime, @NotNull CheckoutHotelUpsellData checkoutHotelUpsellData);

    void trackLxConfirmationPageLoad(Itin itin, String loadTime);

    void trackLxCrossSellClick();

    void trackShareItineraryButtonClick();

    void trackSlimConfirmationPageLoad(String loadTime);

    void trackTripAttachSavingsSheetDismiss(@NotNull String linkName, @NotNull String referrerId);

    void trackTripsLodgingAttachBannerImpression(@NotNull String event, @NotNull String referrerId);

    void trackTripsLodgingAttachBannerLinkClick(@NotNull String linkName, @NotNull String referrerId);

    void trackViewItineraryClick();

    void trackViewPricingAndRewardsClick();
}

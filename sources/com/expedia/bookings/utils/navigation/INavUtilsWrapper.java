package com.expedia.bookings.utils.navigation;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.expedia.bookings.data.bookingservicing.BookingServicingDestination;
import com.expedia.bookings.deeplink.ChatGPTDeepLink;
import com.expedia.bookings.deeplink.CommunicationCenterDeepLink;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.destination.navigation.ScreenKt;
import com.expedia.flights.shared.FlightsConstants;
import kotlin.Metadata;
import md0.cy0;
import md0.hy0;
import md0.q33;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: INavUtilsWrapper.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u0010\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\fH&¢\u0006\u0004\b\u0016\u0010\u000fJ\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0017\u0010\u0011J\u001f\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u001c\u001a\u00020\u0007H&¢\u0006\u0004\b\u001d\u0010\u000bJ)\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\u001c\u001a\u00020\u0007H&¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010\"\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\f2\b\u0010!\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\"\u0010\u0014J\u001f\u0010%\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\fH&¢\u0006\u0004\b'\u0010\u000fJ\u0017\u0010(\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b(\u0010\u0011J\u001f\u0010+\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)H&¢\u0006\u0004\b+\u0010,J3\u00100\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\f2\b\u0010.\u001a\u0004\u0018\u00010\f2\b\u0010/\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b0\u00101J/\u00106\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\u00072\u0006\u00105\u001a\u000204H&¢\u0006\u0004\b6\u00107J#\u0010:\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u00109\u001a\u0004\u0018\u000108H&¢\u0006\u0004\b:\u0010;J!\u0010<\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\u00109\u001a\u0004\u0018\u000108H&¢\u0006\u0004\b<\u0010;J#\u0010=\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u00109\u001a\u0004\u0018\u000108H&¢\u0006\u0004\b=\u0010;J\u0017\u0010>\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b>\u0010\u0011J\u0017\u0010?\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b?\u0010\u0011J\u0017\u0010@\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b@\u0010\u0011J\u001f\u0010B\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010A\u001a\u00020\fH&¢\u0006\u0004\bB\u0010\u000fJ\u001f\u0010C\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010A\u001a\u00020\fH&¢\u0006\u0004\bC\u0010\u000fJ\u0017\u0010D\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\bD\u0010\u0011J5\u0010G\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\f2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010F\u001a\u00020\u0007H&¢\u0006\u0004\bG\u0010HJ/\u0010K\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010I\u001a\u00020\f2\u0006\u0010J\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fH&¢\u0006\u0004\bK\u00101J'\u0010N\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010M\u001a\u00020LH&¢\u0006\u0004\bN\u0010OJ'\u0010S\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010P\u001a\u00020\f2\u0006\u0010R\u001a\u00020QH&¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\bU\u0010\u0011JS\u0010\\\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010V\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010W\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010X2\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010Y2\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\\\u0010]¨\u0006^"}, m122960d2 = {"Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "getLaunchIntent", "(Landroid/content/Context;)Landroid/content/Intent;", "", "forceShopScreen", "", "goToLaunchScreen", "(Landroid/content/Context;Z)V", "", "sharableUrl", "goToSharedItin", "(Landroid/content/Context;Ljava/lang/String;)V", "goToItinFromConfirmation", "(Landroid/content/Context;)V", "itinNum", "tripId", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "campaignId", "goToMerchandisingOffersScreen", "showAccountSignIn", "Lokhttp3/HttpUrl;", "url", "showHelpCenterScreen", "(Landroid/content/Context;Lokhttp3/HttpUrl;)V", FlightsConstants.SHOW_CLOSE_BUTTON, "showAccountRewardsScreen", "startWebViewActivity", "(Landroid/content/Context;Ljava/lang/String;Z)V", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "categoryId", "goToDestination", "Lcom/expedia/bookings/deeplink/ChatGPTDeepLink;", "deepLink", "goToChatGptVacActivity", "(Landroid/content/Context;Lcom/expedia/bookings/deeplink/ChatGPTDeepLink;)V", "navigateToDealDiscovery", "goToOneIdentityAccountMerge", "Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink;", "link", "goToCommunicationCenterScreen", "(Landroid/content/Context;Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink;)V", "itineraryNumber", CancelUrlParams.orderNumber, "orderLineId", "goToCommunicationCenterScreenFullTakeOver", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "videoId", "isWatchAll", "Lcom/expedia/bookings/utils/intent/EGIntentFactory;", "intentFactory", "goToStoriesActivity", "(Landroid/content/Context;Ljava/lang/String;ZLcom/expedia/bookings/utils/intent/EGIntentFactory;)V", "Landroid/net/Uri;", "uri", "goToIncentivesConfirmation", "(Landroid/content/Context;Landroid/net/Uri;)V", "goToIncentivesLanding", "goToShortJourneyConfirmation", "navigateToTravellerWalletLandingPage", "goToInboxScreen", "goToHybridLogin", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "goToVrboConversationDetail", "navigateToConversationActivity", "goToOnboardingV2", "campaignName", "goToHomeScreenOnBack", "goToMerchandisingActivity", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)V", "lob", "source", "navigateToInsurtechPostPurchase", "Lcom/expedia/bookings/data/bookingservicing/BookingServicingDestination;", "destination", "navigateToBookingServicing", "(Landroid/content/Context;Ljava/lang/String;Lcom/expedia/bookings/data/bookingservicing/BookingServicingDestination;)V", "propertyTypeId", "Lmd0/q33;", "viewVariant", "goToNextClickExperience", "(Landroid/content/Context;Ljava/lang/String;Lmd0/q33;)V", "goToPushNotificationsPermissionsSettings", "flightRegistrationId", "orderId", "Lmd0/cy0;", "Lmd0/hy0;", "pageOrigin", "redirectUrl", "goToFlightDelayBenefit", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lmd0/cy0;Lmd0/hy0;Ljava/lang/String;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface INavUtilsWrapper {

    /* compiled from: INavUtilsWrapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void goToFlightDelayBenefit$default(INavUtilsWrapper iNavUtilsWrapper, Context context, String str, String str2, cy0 cy0Var, hy0 hy0Var, String str3, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToFlightDelayBenefit");
            }
            if ((i14 & 2) != 0) {
                str = null;
            }
            if ((i14 & 4) != 0) {
                str2 = null;
            }
            if ((i14 & 8) != 0) {
                cy0Var = null;
            }
            if ((i14 & 16) != 0) {
                hy0Var = null;
            }
            if ((i14 & 32) != 0) {
                str3 = null;
            }
            iNavUtilsWrapper.goToFlightDelayBenefit(context, str, str2, cy0Var, hy0Var, str3);
        }

        public static /* synthetic */ void goToIncentivesConfirmation$default(INavUtilsWrapper iNavUtilsWrapper, Context context, Uri uri, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToIncentivesConfirmation");
            }
            if ((i14 & 2) != 0) {
                uri = null;
            }
            iNavUtilsWrapper.goToIncentivesConfirmation(context, uri);
        }

        public static /* synthetic */ void goToMerchandisingActivity$default(INavUtilsWrapper iNavUtilsWrapper, Context context, String str, String str2, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToMerchandisingActivity");
            }
            if ((i14 & 4) != 0) {
                str2 = null;
            }
            if ((i14 & 8) != 0) {
                z14 = true;
            }
            iNavUtilsWrapper.goToMerchandisingActivity(context, str, str2, z14);
        }

        public static /* synthetic */ void goToShortJourneyConfirmation$default(INavUtilsWrapper iNavUtilsWrapper, Context context, Uri uri, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToShortJourneyConfirmation");
            }
            if ((i14 & 2) != 0) {
                uri = null;
            }
            iNavUtilsWrapper.goToShortJourneyConfirmation(context, uri);
        }

        public static /* synthetic */ void showAccountRewardsScreen$default(INavUtilsWrapper iNavUtilsWrapper, Context context, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showAccountRewardsScreen");
            }
            if ((i14 & 2) != 0) {
                z14 = false;
            }
            iNavUtilsWrapper.showAccountRewardsScreen(context, z14);
        }

        public static /* synthetic */ void startWebViewActivity$default(INavUtilsWrapper iNavUtilsWrapper, Context context, String str, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startWebViewActivity");
            }
            if ((i14 & 4) != 0) {
                z14 = false;
            }
            iNavUtilsWrapper.startWebViewActivity(context, str, z14);
        }
    }

    @NotNull
    Intent getLaunchIntent(@NotNull Context context);

    void goToChatGptVacActivity(@NotNull Context context, @NotNull ChatGPTDeepLink deepLink);

    void goToCommunicationCenterScreen(@NotNull Context context, @NotNull CommunicationCenterDeepLink link);

    void goToCommunicationCenterScreenFullTakeOver(@NotNull Context context, @NotNull String itineraryNumber, String orderNumber, String orderLineId);

    void goToDestination(@NotNull Context context, String placeId, String categoryId);

    void goToFlightDelayBenefit(@NotNull Context context, String flightRegistrationId, String orderId, cy0 source, hy0 pageOrigin, String redirectUrl);

    void goToHybridLogin(@NotNull Context context);

    void goToInboxScreen(@NotNull Context context);

    void goToIncentivesConfirmation(@NotNull Context context, Uri uri);

    void goToIncentivesLanding(@NotNull Context context, Uri uri);

    void goToItinFromConfirmation(@NotNull Context context);

    void goToItinFromConfirmation(@NotNull Context context, String itinNum, String tripId);

    void goToLaunchScreen(@NotNull Context context, boolean forceShopScreen);

    void goToMerchandisingActivity(@NotNull Context context, @NotNull String url, String campaignName, boolean goToHomeScreenOnBack);

    void goToMerchandisingOffersScreen(@NotNull Context context, @NotNull String campaignId);

    void goToNextClickExperience(@NotNull Context context, @NotNull String propertyTypeId, @NotNull q33 viewVariant);

    void goToOnboardingV2(@NotNull Context context);

    void goToOneIdentityAccountMerge(@NotNull Context context);

    void goToPushNotificationsPermissionsSettings(@NotNull Context context);

    void goToSharedItin(@NotNull Context context, String sharableUrl);

    void goToShortJourneyConfirmation(@NotNull Context context, Uri uri);

    void goToStoriesActivity(@NotNull Context context, @NotNull String videoId, boolean isWatchAll, @NotNull EGIntentFactory intentFactory);

    void goToVrboConversationDetail(@NotNull Context context, @NotNull String conversationId);

    void navigateToBookingServicing(@NotNull Context context, @NotNull String url, @NotNull BookingServicingDestination destination);

    void navigateToConversationActivity(@NotNull Context context, @NotNull String conversationId);

    void navigateToDealDiscovery(@NotNull Context context, @NotNull String deepLink);

    void navigateToInsurtechPostPurchase(@NotNull Context context, @NotNull String lob, @NotNull String source, @NotNull String tripId);

    void navigateToTravellerWalletLandingPage(@NotNull Context context);

    void showAccountRewardsScreen(@NotNull Context context, boolean showCloseButton);

    void showAccountSignIn(@NotNull Context context);

    void showHelpCenterScreen(@NotNull Context context, @NotNull HttpUrl url);

    void startWebViewActivity(@NotNull Context context, @NotNull String url, boolean showCloseButton);
}

package com.expedia.bookings.launch;

import android.content.Context;
import android.location.Location;
import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4088e0;
import androidx.view.result.ActivityResult;
import androidx.view.result.IntentSenderRequest;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.affiliate.AffiliateUserState;
import com.expedia.bookings.androidcommon.navigation.ProfileAction;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.snackbar.SnackbarEventProducer;
import com.expedia.bookings.androidcommon.tab.HomeScreenBottomNavItem;
import com.expedia.bookings.androidcommon.tab.TabLayoutEventProducer;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.deeplink.AffiliateDeepLink;
import com.expedia.bookings.deeplink.AffiliateShopDeeplinkHandler;
import com.expedia.bookings.deeplink.CommunicationCenterDeepLink;
import com.expedia.bookings.launch.page.HomeScreenTabbedPageProvider;
import com.expedia.bookings.launch.widget.LaunchTabView;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.bookings.utils.ActivityTelemetryEvent;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import e12.SDUIAppUpgradeData;
import java.util.List;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import p224f.AbstractC26144b;

/* compiled from: PhoneLaunchActivityViewModel.kt */
@Metadata(m122959d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0014H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0014H&¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\nH&¢\u0006\u0004\b\u001b\u0010\u0007J\u000f\u0010\u001c\u001a\u00020\nH&¢\u0006\u0004\b\u001c\u0010\u0007J\u000f\u0010\u001d\u001a\u00020\nH&¢\u0006\u0004\b\u001d\u0010\u0007J\u000f\u0010\u001e\u001a\u00020\nH&¢\u0006\u0004\b\u001e\u0010\u0007J\u001f\u0010!\u001a\u00020\n2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u001fH&¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010#H&¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\n2\u0006\u0010'\u001a\u00020#H&¢\u0006\u0004\b(\u0010&J\u000f\u0010)\u001a\u00020\nH&¢\u0006\u0004\b)\u0010\u0007J!\u0010-\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u00142\b\u0010,\u001a\u0004\u0018\u00010+H&¢\u0006\u0004\b-\u0010.J\u001d\u00102\u001a\u00020\n2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000/H&¢\u0006\u0004\b2\u00103J\u001d\u00104\u001a\u00020\n2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000/H&¢\u0006\u0004\b4\u00103J\u0017\u00107\u001a\u00020\n2\u0006\u00106\u001a\u000205H&¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0014H&¢\u0006\u0004\b9\u0010\u0019J\u000f\u0010:\u001a\u00020\nH&¢\u0006\u0004\b:\u0010\u0007J#\u0010>\u001a\u00020\n2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\n0;H&¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0014H&¢\u0006\u0004\b@\u0010\u0019J\u000f\u0010A\u001a\u00020\nH&¢\u0006\u0004\bA\u0010\u0007J\u000f\u0010B\u001a\u00020\nH&¢\u0006\u0004\bB\u0010\u0007J\u000f\u0010C\u001a\u00020\nH&¢\u0006\u0004\bC\u0010\u0007J\u0017\u0010E\u001a\u00020\n2\u0006\u0010D\u001a\u00020\u0014H&¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\nH&¢\u0006\u0004\bG\u0010\u0007J\u000f\u0010H\u001a\u00020\u0014H&¢\u0006\u0004\bH\u0010\u0019J#\u0010J\u001a\u00020\n2\u0012\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n0;H&¢\u0006\u0004\bJ\u0010?J\u000f\u0010K\u001a\u00020\u0014H&¢\u0006\u0004\bK\u0010\u0019J\u000f\u0010L\u001a\u00020\u0014H&¢\u0006\u0004\bL\u0010\u0019J\u0017\u0010N\u001a\u00020\n2\u0006\u0010M\u001a\u00020#H&¢\u0006\u0004\bN\u0010&J\u000f\u0010O\u001a\u00020\nH&¢\u0006\u0004\bO\u0010\u0007J\u000f\u0010P\u001a\u00020\u0014H&¢\u0006\u0004\bP\u0010\u0019J\u000f\u0010Q\u001a\u00020\u0014H&¢\u0006\u0004\bQ\u0010\u0019J\u000f\u0010R\u001a\u00020\u0014H&¢\u0006\u0004\bR\u0010\u0019J\u000f\u0010S\u001a\u00020\u0014H&¢\u0006\u0004\bS\u0010\u0019J\u000f\u0010T\u001a\u00020\u0014H&¢\u0006\u0004\bT\u0010\u0019J\u000f\u0010U\u001a\u00020\u0014H&¢\u0006\u0004\bU\u0010\u0019J\u0017\u0010W\u001a\u00020\n2\u0006\u0010V\u001a\u00020#H&¢\u0006\u0004\bW\u0010&J\u000f\u0010X\u001a\u00020\nH&¢\u0006\u0004\bX\u0010\u0007J\u000f\u0010Y\u001a\u00020\nH&¢\u0006\u0004\bY\u0010\u0007J\u000f\u0010Z\u001a\u00020\nH&¢\u0006\u0004\bZ\u0010\u0007J\u001f\u0010]\u001a\u00020\n2\u0006\u0010\\\u001a\u00020[2\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b]\u0010^J\u0017\u0010`\u001a\u00020\n2\u0006\u0010_\u001a\u00020\u0014H&¢\u0006\u0004\b`\u0010FJ\u0017\u0010c\u001a\u00020\n2\u0006\u0010b\u001a\u00020aH&¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020\u0014H&¢\u0006\u0004\be\u0010\u0019J\u000f\u0010f\u001a\u00020\u0014H&¢\u0006\u0004\bf\u0010\u0019J\u000f\u0010g\u001a\u00020\u0014H&¢\u0006\u0004\bg\u0010\u0019J\u000f\u0010h\u001a\u00020\nH&¢\u0006\u0004\bh\u0010\u0007J\u000f\u0010i\u001a\u00020\u0014H&¢\u0006\u0004\bi\u0010\u0019J\u0017\u0010j\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\bj\u0010kJ\u0017\u0010m\u001a\u00020\n2\u0006\u0010l\u001a\u00020\u0014H&¢\u0006\u0004\bm\u0010FJ\u000f\u0010n\u001a\u00020\nH&¢\u0006\u0004\bn\u0010\u0007J\u000f\u0010o\u001a\u00020\nH&¢\u0006\u0004\bo\u0010\u0007J\u000f\u0010p\u001a\u00020\u0014H&¢\u0006\u0004\bp\u0010\u0019J\u000f\u0010q\u001a\u00020\nH&¢\u0006\u0004\bq\u0010\u0007J\u0015\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00140rH&¢\u0006\u0004\bs\u0010tJ\u0017\u0010v\u001a\u00020\n2\u0006\u0010u\u001a\u00020<H&¢\u0006\u0004\bv\u0010wJ\u0017\u0010x\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\bx\u0010yJ\u0017\u0010z\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\bz\u0010yJ\u0017\u0010{\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b{\u0010yJ\u000f\u0010|\u001a\u00020\nH&¢\u0006\u0004\b|\u0010\u0007J\u000f\u0010~\u001a\u00020}H&¢\u0006\u0004\b~\u0010\u007fJ\u0011\u0010\u0080\u0001\u001a\u00020\nH&¢\u0006\u0005\b\u0080\u0001\u0010\u0007J\u0011\u0010\u0081\u0001\u001a\u00020\nH&¢\u0006\u0005\b\u0081\u0001\u0010\u0007J\u0011\u0010\u0082\u0001\u001a\u00020\u0014H&¢\u0006\u0005\b\u0082\u0001\u0010\u0019R#\u0010\u0084\u0001\u001a\t\u0012\u0004\u0012\u00020#0\u0083\u00018\u0006¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001f\u0010\u0088\u0001\u001a\u00020#8\u0006X\u0086D¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R%\u0010\u0090\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\b0\u008d\u00010\u008c\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R&\u0010\u0093\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0091\u00010\u008d\u00010\u008c\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0092\u0001\u0010\u008f\u0001R\u001e\u0010\u0097\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0094\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R%\u0010\u0099\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\n0\u008d\u00010\u008c\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0098\u0001\u0010\u008f\u0001R%\u0010\u009b\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020#0\u008d\u00010\u008c\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u009a\u0001\u0010\u008f\u0001R(\u0010\u009e\u0001\u001a\u0013\u0012\u000e\u0012\f\u0012\u0007\u0012\u0005\u0018\u00010\u009c\u00010\u008d\u00010\u008c\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u009d\u0001\u0010\u008f\u0001R\u0018\u0010¢\u0001\u001a\u00030\u009f\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b \u0001\u0010¡\u0001R\u0018\u0010¦\u0001\u001a\u00030£\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b¤\u0001\u0010¥\u0001R\u001e\u0010ª\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140§\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b¨\u0001\u0010©\u0001R\u001e\u0010¬\u0001\u001a\t\u0012\u0004\u0012\u00020<0§\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b«\u0001\u0010©\u0001¨\u0006\u00ad\u0001"}, m122960d2 = {"Lcom/expedia/bookings/launch/PhoneLaunchActivityViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/androidcommon/tab/TabLayoutEventProducer;", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarEventProducer;", "Lcom/expedia/bookings/launch/page/HomeScreenTabbedPageProvider;", "Lcom/expedia/bookings/affiliate/AffiliateUserState;", "<init>", "()V", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "action", "", "handleTripsAction", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction;)V", "Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;", "item", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/launch/widget/LaunchTabView;", "getTabCustomViewByPosition", "(Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;Landroid/content/Context;)Lcom/expedia/bookings/launch/widget/LaunchTabView;", "", "isAppLaunch", "shouldShowReviewDialog", "(Z)Z", "isInAppReviewFeatureOn", "()Z", "isRedirectNegativeFeedbackFeatureOn", "trackRedirectNegativeFeedbackDialogImpression", "trackRedirectNegativeFeedbackNoClick", "trackRedirectNegativeFeedbackYesClick", "trackRedirectNegativeFeedbackInAppReviewImpression", "Lkotlin/Function0;", "launchUniversalOnboarding", "showOnboardingIfEligible", "(Lkotlin/jvm/functions/Function0;)V", "", "tripId", "navigateAfterItinConfirmation", "(Ljava/lang/String;)V", "itinNumber", "navigateToTripsWithItinNumber", "getUserTraceId", "isLocationEnabled", "Landroid/location/Location;", "lastLocation", "trackLaunch", "(ZLandroid/location/Location;)V", "Lf/b;", "Landroidx/activity/result/IntentSenderRequest;", "launcher", "showAppUpdateDialogIfEligible", "(Lf/b;)V", "resumeAppUpdateIfInProgress", "Landroidx/activity/result/ActivityResult;", "result", "handleAppUpdateResult", "(Landroidx/activity/result/ActivityResult;)V", "shouldShowBlockingBanner", "fetchMessages", "Lkotlin/Function1;", "", "counter", "handleNotificationInfo", "(Lkotlin/jvm/functions/Function1;)V", "shouldDisplayBadgeNotification", "resetBadgeNotifications", "initializeTripsOfflineWorker", "handleNotificationsClicked", "permissionGranted", "onLocationPermissionResponse", "(Z)V", "clearUnseenMessages", "showSoftPrompt", "callBack", "showSoftPromptAfterOnboarding", "isGeoSoftPromptFeatureOn", "requestLocationAccess", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "proceedC2CCode", "trackAppBadgeIndicator", "checkPostNotificationsPermission", "checkLocationPermission", "userHasDeniedOrAllowedPushNotifications", "shouldRequestPushNotificationsPermissionFromSoftPrompt", "shouldRequestPushNotificationsPermissionFromSystemPrompt", "isPushPermissionSoftPromptFeatureOn", "trackingReferrerId", "trackPushPermissionEvent", "onAcceptPushNotificationsSoftPrompt", "onDeclinePushNotificationsSoftPrompt", "startHomePerformanceTracker", "Lcom/expedia/bookings/deeplink/AffiliateDeepLink;", "affiliateDeepLink", "saveAffiliateToken", "(Lcom/expedia/bookings/deeplink/AffiliateDeepLink;Landroid/content/Context;)V", "isEnabled", "reactToPushPermissionDecision", "Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink;", "deepLink", "handleCommunicationCenterDeepLink", "(Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink;)V", "isTripsMultiPaneSupportApplicable", "isTemplateTripListEnabled", "isAffiliateShopEGTnlEnabled", "trackInviteToYourTripError", "shouldShowWarmStartGeoLocation", "shouldHandleNotificationsClicked", "(Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;)Z", "isTokenPresent", "fetchAffiliateToken", "refreshDiscoverTab", "refreshTravelShopCollections", "isBottomNavComposeEnabled", "setDiscoverAnimationOnFinish", "Law3/s0;", "shouldDiscoverAnimationPlay", "()Law3/s0;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "setTabIndex", "(I)V", "setSelectedTab", "(Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;)V", "setReselectTab", "setUnselectTab", "stopAppStartupTracking", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "provideTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "showRecommendedUpdateBanner", "onRecommendedUpdateBannerDismiss", "shouldPerformAccountRefresh", "", "HOMEAWAY_LOCALES", "Ljava/util/List;", "getHOMEAWAY_LOCALES", "()Ljava/util/List;", "tripsUniqueWorkName", "Ljava/lang/String;", "getTripsUniqueWorkName", "()Ljava/lang/String;", "Landroidx/lifecycle/e0;", "Lcom/expedia/bookings/androidcommon/utils/Event;", "getNavigateToTripsTab", "()Landroidx/lifecycle/e0;", "navigateToTripsTab", "Lcom/expedia/bookings/androidcommon/navigation/ProfileAction;", "getNavigateToProfileTab", "navigateToProfileTab", "Law3/i0;", "getGoToItin", "()Law3/i0;", "goToItin", "getGoToSignIn", "goToSignIn", "getShowC2CToast", "showC2CToast", "Le12/d;", "getAppUpgradeData", "appUpgradeData", "Lcom/expedia/bookings/deeplink/AffiliateShopDeeplinkHandler;", "getAffiliateShopDeepLinkHandler", "()Lcom/expedia/bookings/deeplink/AffiliateShopDeeplinkHandler;", "affiliateShopDeepLinkHandler", "Lcom/expedia/bookings/utils/ActivityTelemetryEvent;", "getTelemetryEvent", "()Lcom/expedia/bookings/utils/ActivityTelemetryEvent;", "telemetryEvent", "Ln0/i1;", "getShouldShowBottomNav", "()Ln0/i1;", "shouldShowBottomNav", "getViewPagerTabIndex", "viewPagerTabIndex", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class PhoneLaunchActivityViewModel extends AbstractC4086d1 implements TabLayoutEventProducer, SnackbarEventProducer, HomeScreenTabbedPageProvider, AffiliateUserState {
    public static final int $stable = 8;

    @NotNull
    private final List<String> HOMEAWAY_LOCALES = C41063f.m123530q("en_NZ", "en_AU", "de_DE", "fr_FR");

    @NotNull
    private final String tripsUniqueWorkName = "TRIPS_OFFLINE_DATA_FETCH_WORK";

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showOnboardingIfEligible$default(PhoneLaunchActivityViewModel phoneLaunchActivityViewModel, Function0 function0, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showOnboardingIfEligible");
        }
        if ((i14 & 1) != 0) {
            function0 = new Function0() { // from class: com.expedia.bookings.launch.u
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.f159932a;
                }
            };
        }
        phoneLaunchActivityViewModel.showOnboardingIfEligible(function0);
    }

    public abstract boolean checkLocationPermission();

    public abstract boolean checkPostNotificationsPermission();

    public abstract void clearUnseenMessages();

    public abstract void fetchAffiliateToken(boolean isTokenPresent);

    public abstract void fetchMessages();

    @NotNull
    public abstract AffiliateShopDeeplinkHandler getAffiliateShopDeepLinkHandler();

    @NotNull
    public abstract AbstractC4088e0<Event<SDUIAppUpgradeData>> getAppUpgradeData();

    @NotNull
    public abstract InterfaceC5605i0<Unit> getGoToItin();

    @NotNull
    public abstract AbstractC4088e0<Event<Unit>> getGoToSignIn();

    @NotNull
    public final List<String> getHOMEAWAY_LOCALES() {
        return this.HOMEAWAY_LOCALES;
    }

    @NotNull
    public abstract AbstractC4088e0<Event<ProfileAction>> getNavigateToProfileTab();

    @NotNull
    public abstract AbstractC4088e0<Event<TripsAction>> getNavigateToTripsTab();

    @NotNull
    public abstract InterfaceC53449i1<Boolean> getShouldShowBottomNav();

    @NotNull
    public abstract AbstractC4088e0<Event<String>> getShowC2CToast();

    @NotNull
    public abstract LaunchTabView getTabCustomViewByPosition(@NotNull HomeScreenBottomNavItem item, @NotNull Context context);

    @NotNull
    public abstract ActivityTelemetryEvent getTelemetryEvent();

    @NotNull
    public final String getTripsUniqueWorkName() {
        return this.tripsUniqueWorkName;
    }

    public abstract void getUserTraceId();

    @NotNull
    public abstract InterfaceC53449i1<Integer> getViewPagerTabIndex();

    public abstract void handleAppUpdateResult(@NotNull ActivityResult result);

    public abstract void handleCommunicationCenterDeepLink(@NotNull CommunicationCenterDeepLink deepLink);

    public abstract void handleNotificationInfo(@NotNull Function1<? super Integer, Unit> counter);

    public abstract void handleNotificationsClicked();

    public abstract void handleTripsAction(@NotNull TripsAction action);

    public abstract void initializeTripsOfflineWorker();

    public abstract boolean isAffiliateShopEGTnlEnabled();

    public abstract boolean isBottomNavComposeEnabled();

    public abstract boolean isGeoSoftPromptFeatureOn();

    public abstract boolean isInAppReviewFeatureOn();

    public abstract boolean isPushPermissionSoftPromptFeatureOn();

    public abstract boolean isRedirectNegativeFeedbackFeatureOn();

    public abstract boolean isTemplateTripListEnabled();

    public abstract boolean isTripsMultiPaneSupportApplicable();

    public abstract void navigateAfterItinConfirmation(String tripId);

    public abstract void navigateToTripsWithItinNumber(@NotNull String itinNumber);

    public abstract void onAcceptPushNotificationsSoftPrompt();

    public abstract void onDeclinePushNotificationsSoftPrompt();

    public abstract void onLocationPermissionResponse(boolean permissionGranted);

    public abstract void onRecommendedUpdateBannerDismiss();

    public abstract void proceedC2CCode(@NotNull String code);

    @NotNull
    public abstract TnLEvaluator provideTnLEvaluator();

    public abstract void reactToPushPermissionDecision(boolean isEnabled);

    public abstract void refreshDiscoverTab();

    public abstract void refreshTravelShopCollections();

    public abstract boolean requestLocationAccess();

    public abstract void resetBadgeNotifications();

    public abstract void resumeAppUpdateIfInProgress(@NotNull AbstractC26144b<IntentSenderRequest> launcher);

    public abstract void saveAffiliateToken(@NotNull AffiliateDeepLink affiliateDeepLink, @NotNull Context context);

    public abstract void setDiscoverAnimationOnFinish();

    public abstract void setReselectTab(@NotNull HomeScreenBottomNavItem item);

    public abstract void setSelectedTab(@NotNull HomeScreenBottomNavItem item);

    public abstract void setTabIndex(int index);

    public abstract void setUnselectTab(@NotNull HomeScreenBottomNavItem item);

    @NotNull
    public abstract InterfaceC5625s0<Boolean> shouldDiscoverAnimationPlay();

    public abstract boolean shouldDisplayBadgeNotification();

    public abstract boolean shouldHandleNotificationsClicked(@NotNull HomeScreenBottomNavItem item);

    public abstract boolean shouldPerformAccountRefresh();

    public abstract boolean shouldRequestPushNotificationsPermissionFromSoftPrompt();

    public abstract boolean shouldRequestPushNotificationsPermissionFromSystemPrompt();

    public abstract boolean shouldShowBlockingBanner();

    public abstract boolean shouldShowReviewDialog(boolean isAppLaunch);

    public abstract boolean shouldShowWarmStartGeoLocation();

    public abstract void showAppUpdateDialogIfEligible(@NotNull AbstractC26144b<IntentSenderRequest> launcher);

    public abstract void showOnboardingIfEligible(@NotNull Function0<Unit> launchUniversalOnboarding);

    public abstract void showRecommendedUpdateBanner();

    public abstract boolean showSoftPrompt();

    public abstract void showSoftPromptAfterOnboarding(@NotNull Function1<? super Boolean, Unit> callBack);

    public abstract void startHomePerformanceTracker();

    public abstract void stopAppStartupTracking();

    public abstract void trackAppBadgeIndicator();

    public abstract void trackInviteToYourTripError();

    public abstract void trackLaunch(boolean isLocationEnabled, Location lastLocation);

    public abstract void trackPushPermissionEvent(@NotNull String trackingReferrerId);

    public abstract void trackRedirectNegativeFeedbackDialogImpression();

    public abstract void trackRedirectNegativeFeedbackInAppReviewImpression();

    public abstract void trackRedirectNegativeFeedbackNoClick();

    public abstract void trackRedirectNegativeFeedbackYesClick();

    public abstract boolean userHasDeniedOrAllowedPushNotifications();
}

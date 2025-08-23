package com.expedia.bookings.platformfeatures.featureconfig;

import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseFeatureConfigurationInterface.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0011\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0017\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&J\u0017\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u001aH&¢\u0006\u0002\u0010\u001bJ\u0017\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u001aH&¢\u0006\u0002\u0010\u001bJ\b\u0010\u001e\u001a\u00020\u0003H&J\b\u0010\u001f\u001a\u00020\u0003H&J\b\u0010 \u001a\u00020\u0003H&J\b\u0010!\u001a\u00020\u0003H&J\b\u0010\"\u001a\u00020\u0003H&J\b\u0010#\u001a\u00020\u0003H&J\b\u0010$\u001a\u00020\u0003H&J\b\u0010&\u001a\u00020\u0003H&J\b\u0010'\u001a\u00020\u0003H&J\n\u0010(\u001a\u0004\u0018\u00010\u000bH&J\b\u0010)\u001a\u00020\u0003H&J\b\u0010*\u001a\u00020\u0003H&J\b\u0010+\u001a\u00020\u0003H&J\b\u0010,\u001a\u00020\u0003H&J\n\u0010-\u001a\u0004\u0018\u00010\u000bH&J\n\u0010.\u001a\u0004\u0018\u00010\u000bH&J\b\u0010/\u001a\u00020\u000bH&J\b\u00100\u001a\u00020\u000bH&J\b\u00101\u001a\u000202H&J\n\u00103\u001a\u0004\u0018\u00010\u000bH&J\b\u00104\u001a\u00020\u0003H&J\b\u00105\u001a\u00020\u0003H&J\b\u00106\u001a\u00020\u0003H&J\b\u00107\u001a\u00020\u0003H&J\b\u00108\u001a\u00020\u0003H&J\b\u00109\u001a\u00020\u0003H&J\b\u0010B\u001a\u00020\u0003H&J\b\u0010C\u001a\u00020\u0003H&J\b\u0010D\u001a\u00020\u0003H&J\b\u0010E\u001a\u00020\u000bH&J\b\u0010F\u001a\u00020\u0003H&J\b\u0010G\u001a\u00020\u0003H&J\b\u0010H\u001a\u00020\u0003H&R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\u0018\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\tR\u0012\u0010\u001d\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\tR\u0012\u0010%\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\tR\u0012\u0010:\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\tR\u0012\u0010;\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0012\u0010>\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b?\u0010\tR\u0012\u0010@\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bA\u0010\t¨\u0006I"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", "Ljava/io/Serializable;", "wantsCustomHandlingForLocaleConfiguration", "", "shouldHandleApplicationLocales", "isFacebookLoginIntegrationEnabled", "isGoogleSignInEnabled", "isUniversalLoginEnabled", "isGoogleOneTapEnabled", "()Z", "getDeeplinkScheme", "", "isAbacusTestEnabled", "isInboxEnabledForBottomNav", "enableLongTermStays", "shouldRemoveOIPCookie", "shouldSendAppLaunchFacebookEvent", "shouldAddStatusBarToPDP", "shouldNotLoadNativeAppCookieToCookieManager", "shouldRemoveRoomsTexts", "shouldChangeSchema", "shouldMakeOnboardingStatusBarTransparent", "shouldAllowDateless", "shouldDisableNightMode", "isRewardProgramPointsType", "getRewardTierAPINames", "", "()[Ljava/lang/String;", "getRewardTierSupportNumberConfigNames", "isCommunicateSectionEnabled", "shouldUseSalesforceMarketingCloud", "shouldUseFirebaseCloudMessaging", "isCommunicationCenterEnabled", "shouldShowMemberTier", "shouldDisplayItinTrackAppLink", "shouldSetExistingUserForBranch", "shouldShowItinShare", "isRateOurAppEnabled", "shouldShowJoinRewardsCard", "shouldShowRewardsLaunchCard", "getRewardsTrackingBrandName", "showUserRewardsEnrollmentCheck", "sendEapidToBranchTracking", "shouldShowPackageIncludesView", "showHotelLoyaltyEarnMessage", "getCopyrightLogoUrl", "getServerEndpointsConfigurationPath", "getPOSConfigurationPath", "getSiteConfigurationPath", "getNotificationIndicatorLEDColor", "", "getClientShortName", "shouldShowItinPendingPoints", "shouldShowItinRewardsBasePoints", "shouldShowMarketingOptInByDefault", "shouldShowMarketingOptInBasedOnPOS", "shouldShowAccountCoupons", "shouldShowCelebratoryIllustrationForItinConfirmation", "isButtonSdkEnabled", "hostnameForShortUrl", "getHostnameForShortUrl", "()Ljava/lang/String;", "shouldShowMIPIcon", "getShouldShowMIPIcon", "shouldHideShareItinForCars", "getShouldHideShareItinForCars", "shouldHandleForCarRentals", "shouldShowSingleLobSimplifiedEntryPoint", "shouldShowClassicAccountPagesInSettings", "getDebugPOSConfigurationPath", "isRegionSwitchingEnabled", "shouldShowSignInPrompt", "isOfflineAppFeatureEnabled", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface BaseFeatureConfigurationInterface extends Serializable {
    boolean enableLongTermStays();

    String getClientShortName();

    String getCopyrightLogoUrl();

    @NotNull
    String getDebugPOSConfigurationPath();

    @NotNull
    String getDeeplinkScheme();

    @NotNull
    String getHostnameForShortUrl();

    int getNotificationIndicatorLEDColor();

    @NotNull
    String getPOSConfigurationPath();

    String[] getRewardTierAPINames();

    String[] getRewardTierSupportNumberConfigNames();

    String getRewardsTrackingBrandName();

    String getServerEndpointsConfigurationPath();

    boolean getShouldHideShareItinForCars();

    boolean getShouldShowMIPIcon();

    @NotNull
    String getSiteConfigurationPath();

    boolean isAbacusTestEnabled();

    boolean isButtonSdkEnabled();

    boolean isCommunicateSectionEnabled();

    boolean isCommunicationCenterEnabled();

    boolean isFacebookLoginIntegrationEnabled();

    boolean isGoogleOneTapEnabled();

    boolean isGoogleSignInEnabled();

    boolean isInboxEnabledForBottomNav();

    boolean isOfflineAppFeatureEnabled();

    boolean isRateOurAppEnabled();

    boolean isRegionSwitchingEnabled();

    boolean isRewardProgramPointsType();

    boolean isUniversalLoginEnabled();

    boolean sendEapidToBranchTracking();

    boolean shouldAddStatusBarToPDP();

    boolean shouldAllowDateless();

    boolean shouldChangeSchema();

    boolean shouldDisableNightMode();

    boolean shouldDisplayItinTrackAppLink();

    boolean shouldHandleApplicationLocales();

    boolean shouldHandleForCarRentals();

    boolean shouldMakeOnboardingStatusBarTransparent();

    boolean shouldNotLoadNativeAppCookieToCookieManager();

    boolean shouldRemoveOIPCookie();

    boolean shouldRemoveRoomsTexts();

    boolean shouldSendAppLaunchFacebookEvent();

    boolean shouldSetExistingUserForBranch();

    boolean shouldShowAccountCoupons();

    boolean shouldShowCelebratoryIllustrationForItinConfirmation();

    boolean shouldShowClassicAccountPagesInSettings();

    boolean shouldShowItinPendingPoints();

    boolean shouldShowItinRewardsBasePoints();

    boolean shouldShowItinShare();

    boolean shouldShowJoinRewardsCard();

    boolean shouldShowMarketingOptInBasedOnPOS();

    boolean shouldShowMarketingOptInByDefault();

    boolean shouldShowMemberTier();

    boolean shouldShowPackageIncludesView();

    boolean shouldShowRewardsLaunchCard();

    boolean shouldShowSignInPrompt();

    boolean shouldShowSingleLobSimplifiedEntryPoint();

    boolean shouldUseFirebaseCloudMessaging();

    boolean shouldUseSalesforceMarketingCloud();

    boolean showHotelLoyaltyEarnMessage();

    boolean showUserRewardsEnrollmentCheck();

    @Deprecated
    boolean wantsCustomHandlingForLocaleConfiguration();
}

package com.expedia.bookings.featureconfig;

import android.content.Context;
import androidx.annotation.NonNull;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.data.lodging.PdpNTTIComponentListTypes;
import com.expedia.bookings.androidcommon.performance.KeyComponentValidator;
import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.androidcommon.uilistitem.LaunchRewardItem;
import com.expedia.bookings.androidcommon.utils.DeviceTypeProvider;
import com.expedia.bookings.androidcommon.utils.HotelSettingsProvider;
import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import com.expedia.bookings.androidcommon.utils.MapSettings;
import com.expedia.bookings.androidcommon.utils.PreFetchPageSizeConfig;
import com.expedia.bookings.androidcommon.utils.SettingUtils;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.pos.PointOfSale;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.itin.analytics.FacebookGBVMultiplier;
import com.expedia.bookings.launch.reward.LaunchJoinRewardsDataItem;
import com.expedia.bookings.platformfeatures.pos.PointOfSaleId;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tnl.TnLProvider;
import com.expedia.bookings.utils.time.BaseJodaUtils;
import com.expedia.hotels.infosite.performance.PdpComponentId;
import com.expedia.hotels.infosite.performance.PdpComponentRequest;
import com.expedia.hotels.searchresults.performance.LodgingSRPKeyComponents;
import com.expedia.performance.tracker.model.KeyComponent;
import com.expedia.performance.tracker.model.ScreenId;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.joda.time.DateTime;

/* loaded from: classes4.dex */
public abstract class BaseFeatureConfiguration implements ProductFlavourFeatureConfig {
    public KeyComponent createKeyComponent(ScreenId screenId, PdpComponentId pdpComponentId, PdpComponentRequest pdpComponentRequest) {
        return createKeyComponent(screenId, pdpComponentId, pdpComponentRequest, null);
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean enableLongTermStays() {
        return false;
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    public String formatDateTimeForHotelUserReviews(Context context, DateTime dateTime) {
        return BaseJodaUtils.formatDateTime(context, dateTime, 131072);
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public abstract String getClientShortName();

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public String getCopyrightLogoUrl() {
        IPointOfSale pointOfSale = PointOfSale.getPointOfSale();
        if (pointOfSale == null) {
            return null;
        }
        return pointOfSale.getWebsiteUrl();
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public abstract String getDebugPOSConfigurationPath();

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public String getDeeplinkScheme() {
        return "tvly";
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    public abstract PointOfSaleId getDefaultPOS();

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public abstract String getHostnameForShortUrl();

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    public String getHotelInterceptId(@NonNull String str) {
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    public LaunchDataItem getLaunchJoinRewardsDataItem(String str) {
        return LaunchJoinRewardsDataItem.INSTANCE;
    }

    public FacebookGBVMultiplier getMultiplierForFBGBV() {
        return new FacebookGBVMultiplier(1.0d, 1.0d, 1.0d, 1.0d, 1.0d, 1.0d, 1.0d, 1.0d);
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public abstract int getNotificationIndicatorLEDColor();

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public abstract String getPOSConfigurationPath();

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    public int getPOSSpecificBrandLogo(PointOfSaleId pointOfSaleId) {
        return C9869R.drawable.app_logo_small;
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    public String getPOSSpecificBrandName(StringSource stringSource, PointOfSaleId pointOfSaleId) {
        return stringSource.fetch(C9869R.string.brand_name);
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    @NonNull
    public Set<ScreenKeyComponent> getPdpKeyComponents(boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, @NonNull PdpNTTIComponentListTypes pdpNTTIComponentListTypes) {
        ScreenId screenId = z14 ? ScreenId.UNIVERSAL_LODGING_PDP : ScreenId.HOTEL_PDP;
        if (z14 && z15) {
            if (pdpNTTIComponentListTypes == PdpNTTIComponentListTypes.NTTI_LEGACY) {
                return new HashSet<ScreenKeyComponent>(screenId, z17) { // from class: com.expedia.bookings.featureconfig.BaseFeatureConfiguration.1
                    final /* synthetic */ boolean val$isTopPdpRedesignEnabled;
                    final /* synthetic */ ScreenId val$screenId;

                    {
                        this.val$screenId = screenId;
                        this.val$isTopPdpRedesignEnabled = z17;
                        add(BaseFeatureConfiguration.this.createKeyComponent(screenId, PdpComponentId.PRODUCT_PAGE_LAYOUT, PdpComponentRequest.PRODUCT_PAGE_LAYOUT));
                        add(BaseFeatureConfiguration.this.createKeyComponent(screenId, PdpComponentId.PRODUCT_HIGHLIGHTS, PdpComponentRequest.PRODUCT_HIGHLIGHTS));
                        if (z17) {
                            return;
                        }
                        add(BaseFeatureConfiguration.this.createKeyComponent(screenId, PdpComponentId.HIGHLIGHT_BENEFITS, PdpComponentRequest.HIGHLIGHT_BENEFITS));
                    }
                };
            }
            if (pdpNTTIComponentListTypes == PdpNTTIComponentListTypes.APP_LAUNCH) {
                return new HashSet<ScreenKeyComponent>(screenId, z17, z18) { // from class: com.expedia.bookings.featureconfig.BaseFeatureConfiguration.2
                    final /* synthetic */ boolean val$isTablet;
                    final /* synthetic */ boolean val$isTopPdpRedesignEnabled;
                    final /* synthetic */ ScreenId val$screenId;

                    {
                        this.val$screenId = screenId;
                        this.val$isTopPdpRedesignEnabled = z17;
                        this.val$isTablet = z18;
                        add(BaseFeatureConfiguration.this.createKeyComponent(screenId, PdpComponentId.PRODUCT_PAGE_LAYOUT, PdpComponentRequest.PRODUCT_PAGE_LAYOUT));
                        add(BaseFeatureConfiguration.this.createKeyComponent(screenId, PdpComponentId.PRODUCT_GALLERY, PdpComponentRequest.PRODUCT_GALLERY));
                        add(BaseFeatureConfiguration.this.createKeyComponent(screenId, PdpComponentId.PRODUCT_HEADLINE, PdpComponentRequest.PRODUCT_HEADLINE));
                        add(BaseFeatureConfiguration.this.createKeyComponent(screenId, PdpComponentId.PRODUCT_RATING, PdpComponentRequest.PRODUCT_RATING));
                        add(BaseFeatureConfiguration.this.createKeyComponent(screenId, PdpComponentId.PRODUCT_HIGHLIGHTS, PdpComponentRequest.PRODUCT_HIGHLIGHTS));
                        add(BaseFeatureConfiguration.this.createKeyComponent(screenId, PdpComponentId.PRODUCT_AMENITIES, PdpComponentRequest.PRODUCT_AMENITIES));
                        if (z17 && !z18) {
                            add(BaseFeatureConfiguration.this.createKeyComponent(screenId, PdpComponentId.PRODUCT_LOCATION_REDESIGN, PdpComponentRequest.PRODUCT_LOCATION_REDESIGN));
                        }
                        if (z17) {
                            return;
                        }
                        add(BaseFeatureConfiguration.this.createKeyComponent(screenId, PdpComponentId.HIGHLIGHT_BENEFITS, PdpComponentRequest.HIGHLIGHT_BENEFITS));
                    }
                };
            }
        }
        return new HashSet<ScreenKeyComponent>(screenId, z17, z18) { // from class: com.expedia.bookings.featureconfig.BaseFeatureConfiguration.3
            final /* synthetic */ boolean val$isTablet;
            final /* synthetic */ boolean val$isTopPdpRedesignEnabled;
            final /* synthetic */ ScreenId val$screenId;

            {
                this.val$screenId = screenId;
                this.val$isTopPdpRedesignEnabled = z17;
                this.val$isTablet = z18;
                add(BaseFeatureConfiguration.this.createKeyComponent(screenId, PdpComponentId.PRODUCT_GALLERY, PdpComponentRequest.PRODUCT_GALLERY));
                add(BaseFeatureConfiguration.this.createKeyComponent(screenId, PdpComponentId.PRODUCT_HEADLINE, PdpComponentRequest.PRODUCT_HEADLINE));
                add(BaseFeatureConfiguration.this.createKeyComponent(screenId, PdpComponentId.PRODUCT_RATING, PdpComponentRequest.PRODUCT_RATING));
                add(BaseFeatureConfiguration.this.createKeyComponent(screenId, PdpComponentId.PRODUCT_AMENITIES, PdpComponentRequest.PRODUCT_AMENITIES));
                add(BaseFeatureConfiguration.this.createKeyComponent(screenId, PdpComponentId.PRODUCT_HIGHLIGHTS, PdpComponentRequest.PRODUCT_HIGHLIGHTS));
                if (z17 && !z18) {
                    add(BaseFeatureConfiguration.this.createKeyComponent(screenId, PdpComponentId.PRODUCT_LOCATION_REDESIGN, PdpComponentRequest.PRODUCT_LOCATION_REDESIGN));
                }
                if (z17) {
                    return;
                }
                add(BaseFeatureConfiguration.this.createKeyComponent(screenId, PdpComponentId.HIGHLIGHT_BENEFITS, PdpComponentRequest.HIGHLIGHT_BENEFITS));
            }
        };
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    public String getPointOfSaleId(Context context) {
        return SettingUtils.get(context, context.getString(C9869R.string.PointOfSaleKey), (String) null);
    }

    public int getPreFetchingPageSize(PreFetchPageSizeConfig preFetchPageSizeConfig, int i14) {
        return i14 == 0 ? preFetchPageSizeConfig.getFirstPageFirstInstallment() : i14 == preFetchPageSizeConfig.getFirstPageFirstInstallment() ? preFetchPageSizeConfig.getTotalPageSize() - preFetchPageSizeConfig.getFirstPageFirstInstallment() : preFetchPageSizeConfig.getTotalPageSize();
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public String[] getRewardTierAPINames() {
        return null;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public String[] getRewardTierSupportNumberConfigNames() {
        return null;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public String getRewardsTrackingBrandName() {
        return "";
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public abstract String getServerEndpointsConfigurationPath();

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean getShouldHideShareItinForCars() {
        return shouldHandleForCarRentals();
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean getShouldShowMIPIcon() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public abstract String getSiteConfigurationPath();

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    @NonNull
    public Set<ScreenKeyComponent> getSrpKeyComponents(boolean z14) {
        return LodgingSRPKeyComponents.INSTANCE.createSrpKeyComponents(z14 ? ScreenId.UNIVERSAL_LODGING_SRP : ScreenId.HOTELS_SRP);
    }

    public LaunchRewardItem getStoreFrontLaunchRewardItem(StringSource stringSource, String str) {
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    public List<String> getSupportedBranchHostList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("tvly.app.link");
        arrayList.add("tvly-alternate.app.link");
        arrayList.add("open");
        return arrayList;
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    @NonNull
    public String getSurveyIdForPropertyDetail() {
        return "";
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    @NonNull
    public String getSurveyInterceptIdForPropertyDetail() {
        return "";
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    @NonNull
    public HotelSettingsProvider hotelSettingsProvider(@NonNull TnLProvider tnLProvider, @NonNull final DeviceTypeProvider deviceTypeProvider) {
        final TnLEvaluator tnLEvaluator = (TnLEvaluator) tnLProvider;
        return new HotelSettingsProvider() { // from class: com.expedia.bookings.featureconfig.BaseFeatureConfiguration.4
            @Override // com.expedia.bookings.androidcommon.utils.HotelSettingsProvider
            @NonNull
            public MapSettings getPdpMapSettings() {
                return new MapSettings(false, true);
            }

            @Override // com.expedia.bookings.androidcommon.utils.HotelSettingsProvider
            @NonNull
            public PreFetchPageSizeConfig getPrefetchPageSizeConfig() {
                return new PreFetchPageSizeConfig(deviceTypeProvider.isTablet() ? 5 : 3, 100);
            }

            @Override // com.expedia.bookings.androidcommon.utils.HotelSettingsProvider
            public int getSearchPageSize(int i14, boolean z14) {
                if (!tnLEvaluator.isVariant(TnLMVTValue.LODGING_SRP_PRE_FETCHING, true) || z14) {
                    return 100;
                }
                return BaseFeatureConfiguration.this.getPreFetchingPageSize(getPrefetchPageSizeConfig(), i14);
            }

            @Override // com.expedia.bookings.androidcommon.utils.HotelSettingsProvider
            @NonNull
            public MapSettings getSerpMapSettings() {
                return new MapSettings(true, true);
            }
        };
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    public boolean includeSortAndFilterSignals() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean isAbacusTestEnabled() {
        return true;
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    public boolean isBrandMigrationRequired() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean isButtonSdkEnabled() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean isCommunicateSectionEnabled() {
        return true;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean isCommunicationCenterEnabled() {
        return false;
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    public boolean isEbookersBrand() {
        return false;
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    public boolean isExpediaBrand() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean isFacebookLoginIntegrationEnabled() {
        return true;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean isGoogleOneTapEnabled() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean isGoogleSignInEnabled() {
        return false;
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    public boolean isHcomBrand() {
        return false;
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    public boolean isHomeAwayBrand() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean isInboxEnabledForBottomNav() {
        return false;
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    public boolean isLoyaltyInfoEnabled() {
        return false;
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    public boolean isMrJetBrand() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean isOfflineAppFeatureEnabled() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean isRateOurAppEnabled() {
        return true;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean isRegionSwitchingEnabled() {
        return true;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean isRewardProgramPointsType() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean isUniversalLoginEnabled() {
        return false;
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    public boolean isVrBrand() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean sendEapidToBranchTracking() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldAddStatusBarToPDP() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldAllowDateless() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldChangeSchema() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldDisableNightMode() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldDisplayItinTrackAppLink() {
        return true;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldHandleApplicationLocales() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldHandleForCarRentals() {
        return false;
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    public boolean shouldInitGuidCookie() {
        return false;
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    public boolean shouldInitHavAndHaDeviceID() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldMakeOnboardingStatusBarTransparent() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldNotLoadNativeAppCookieToCookieManager() {
        return false;
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    public boolean shouldRefreshHomeAwaySession() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldRemoveOIPCookie() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldRemoveRoomsTexts() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldSendAppLaunchFacebookEvent() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldSetExistingUserForBranch() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldShowAccountCoupons() {
        return true;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldShowCelebratoryIllustrationForItinConfirmation() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldShowClassicAccountPagesInSettings() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldShowItinPendingPoints() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldShowItinRewardsBasePoints() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldShowItinShare() {
        return true;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldShowJoinRewardsCard() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldShowMarketingOptInBasedOnPOS() {
        return true;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldShowMarketingOptInByDefault() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldShowMemberTier() {
        return true;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldShowPackageIncludesView() {
        return true;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldShowRewardsLaunchCard() {
        return false;
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    public boolean shouldShowShortcuts() {
        return true;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldShowSingleLobSimplifiedEntryPoint() {
        return false;
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    public boolean shouldShowTravelGuidesFilters() {
        return false;
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    public boolean shouldShowWarmStartGeoLocation() {
        return false;
    }

    @Override // com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig
    public boolean shouldShowWarmStartName() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldUseFirebaseCloudMessaging() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean shouldUseSalesforceMarketingCloud() {
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean showHotelLoyaltyEarnMessage() {
        return true;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    public boolean showUserRewardsEnrollmentCheck() {
        return true;
    }

    @Override // com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
    @Deprecated
    public boolean wantsCustomHandlingForLocaleConfiguration() {
        return true;
    }

    public KeyComponent createKeyComponent(ScreenId screenId, PdpComponentId pdpComponentId, PdpComponentRequest pdpComponentRequest, KeyComponentValidator keyComponentValidator) {
        return new KeyComponent(screenId, pdpComponentId, C11257b.m41003a(new Object[]{pdpComponentRequest.getRequestName()}), keyComponentValidator);
    }
}

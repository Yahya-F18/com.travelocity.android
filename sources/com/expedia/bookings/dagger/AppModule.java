package com.expedia.bookings.dagger;

import android.app.Application;
import android.app.UiModeManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.view.C4095g1;
import bg.InlineNotification;
import com.expedia.account.tracking.SignInTracking;
import com.expedia.account.user.IUserStateManager;
import com.expedia.account.user.ProductFlavourUserConfig;
import com.expedia.analytics.legacy.AdImpressionTracking;
import com.expedia.analytics.legacy.omnitureData.AppAnalyticsFactory;
import com.expedia.analytics.platformentry.PlatformEntryDataCollector;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTrackingImpl;
import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.appstatus.AppStatusProvider;
import com.expedia.appstatus.AppStatusProviderImpl;
import com.expedia.bookings.BuildConfig;
import com.expedia.bookings.activity.BaseExpediaBookingApp;
import com.expedia.bookings.activity.SatelliteRemoteFeatureResolver;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.analytics.tracking.helpers.ParentViewProviderImpl;
import com.expedia.bookings.androidcommon.ads.AdvertisingIdInitHelper;
import com.expedia.bookings.androidcommon.aiagent.chatgpt.ChatGptTracking;
import com.expedia.bookings.androidcommon.aiagent.chatgpt.NavigateToChatGptActionHandler;
import com.expedia.bookings.androidcommon.banner.UDSBannerForProhibitionNotificationViewModel;
import com.expedia.bookings.androidcommon.banner.UDSBannerWidgetViewModel;
import com.expedia.bookings.androidcommon.calendar.CalendarDateSource;
import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.calendar.CalendarRulesProvider;
import com.expedia.bookings.androidcommon.calendar.UDSDatePickerFactory;
import com.expedia.bookings.androidcommon.calendar.UDSDatePickerFactoryImpl;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController;
import com.expedia.bookings.androidcommon.globalnav.GlobalNavHeaderFactory;
import com.expedia.bookings.androidcommon.growth.ShareLogHelper;
import com.expedia.bookings.androidcommon.inappreview.InAppReviewFactory;
import com.expedia.bookings.androidcommon.inappreview.InAppReviewFactoryImpl;
import com.expedia.bookings.androidcommon.inappreview.RedirectNegativeFeedbackDirectWordLauncher;
import com.expedia.bookings.androidcommon.merch.MerchItemFactory;
import com.expedia.bookings.androidcommon.merch.MerchItemFactoryImpl;
import com.expedia.bookings.androidcommon.merch.MerchStorefrontHelper;
import com.expedia.bookings.androidcommon.navigation.CruiseLauncher;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.presenter.PresenterStateListener;
import com.expedia.bookings.androidcommon.reviews.ReviewSheetControllerFactory;
import com.expedia.bookings.androidcommon.reviews.ReviewSheetControllerFactoryImpl;
import com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel;
import com.expedia.bookings.androidcommon.search.suggestion.FlightSuggestionVMProvider;
import com.expedia.bookings.androidcommon.searchentry.AppGlobalNavItemFactory;
import com.expedia.bookings.androidcommon.searchentry.GlobalNavActionHandler;
import com.expedia.bookings.androidcommon.searchentry.GlobalNavLobProvider;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInPromptItemFactory;
import com.expedia.bookings.androidcommon.stories.StoriesCache;
import com.expedia.bookings.androidcommon.stories.StoriesCacheImpl;
import com.expedia.bookings.androidcommon.tracking.AppReviewTracking;
import com.expedia.bookings.androidcommon.tracking.BlockingBannerTracking;
import com.expedia.bookings.androidcommon.tracking.InAppReviewTracking;
import com.expedia.bookings.androidcommon.tracking.RedirectNegativeFeedbackTracking;
import com.expedia.bookings.androidcommon.tracking.ReferAFriendTracking;
import com.expedia.bookings.androidcommon.tracking.TravelStoryTracking;
import com.expedia.bookings.androidcommon.trips.TripPlanningFeatureHandler;
import com.expedia.bookings.androidcommon.trips.TripPlanningFeatureHandlerImpl;
import com.expedia.bookings.androidcommon.trips.TripsClickStreamTracking;
import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.IGoogleSuggestionTracking;
import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import com.expedia.bookings.androidcommon.utils.AffiliateTokenSourceConstants;
import com.expedia.bookings.androidcommon.utils.AffiliateTokenSourceIml;
import com.expedia.bookings.androidcommon.utils.AnimationAnimatorSource;
import com.expedia.bookings.androidcommon.utils.AppLifecycleMutator;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.BrandSpecificImages;
import com.expedia.bookings.androidcommon.utils.ChatBotWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.FileCipher;
import com.expedia.bookings.androidcommon.utils.IoUtilsWrapper;
import com.expedia.bookings.androidcommon.utils.IoUtilsWrapperImpl;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.androidcommon.utils.retrofitPostCall.BaseUrlUpdater;
import com.expedia.bookings.androidcommon.utils.retrofitPostCall.DynamicBaseUrlInterceptor;
import com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileService;
import com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceApi;
import com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceImpl;
import com.expedia.bookings.androidcommon.utils.stringFetcher.SpannableStringBuilderProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactoryImpl;
import com.expedia.bookings.authrefresh.AuthRefreshErrorEvent;
import com.expedia.bookings.authrefresh.SignOutBannerDisplayedEvent;
import com.expedia.bookings.chatgpt.NavigateToChatGptActionHandlerImpl;
import com.expedia.bookings.cookiecleanup.CookieCleanupManager;
import com.expedia.bookings.cookiecleanup.CookieCleanupManagerImpl;
import com.expedia.bookings.cookiemanagement.AuthCookieCleanupManager;
import com.expedia.bookings.cookiemanagement.AuthCookieCleanupManagerImpl;
import com.expedia.bookings.cookiemanagement.CookieManagementRefactorFeatureControllerImpl;
import com.expedia.bookings.creditcard.utils.OKCCApplicationWebViewLauncherImpl;
import com.expedia.bookings.cruise.common.CruiseLauncherImpl;
import com.expedia.bookings.data.HotelMediaProvider;
import com.expedia.bookings.data.HotelMediaSource;
import com.expedia.bookings.data.abacus.AbacusUtils;
import com.expedia.bookings.data.pos.PointOfSaleProvider;
import com.expedia.bookings.data.sdui.SDUIPageInfoFactory;
import com.expedia.bookings.data.sdui.SDUIPageInfoFactoryImpl;
import com.expedia.bookings.data.sdui.SDUIPageLoadAnalyticsFactory;
import com.expedia.bookings.data.sdui.SDUIPageLoadAnalyticsFactoryImpl;
import com.expedia.bookings.data.sdui.trips.RecentSearchesCarouselDataParser;
import com.expedia.bookings.data.sdui.trips.RecentSearchesCarouselDataParserImpl;
import com.expedia.bookings.data.template.TemplateContextProvider;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.data.utils.DefaultLocaleProvider;
import com.expedia.bookings.dates.AndroidDateRangeFormatter;
import com.expedia.bookings.dates.DateRangeFormatter;
import com.expedia.bookings.deeplink.CommunicationCenterDeepLinkParserHelper;
import com.expedia.bookings.deeplink.CommunicationCenterDeepLinkParserHelperImpl;
import com.expedia.bookings.deeplink.DeepLinkIntentFactoryImpl;
import com.expedia.bookings.deeplink.MarketingDeepLinkData;
import com.expedia.bookings.deeplink.ProfileDeeplinkIntentFactoryImpl;
import com.expedia.bookings.deviceRegistry.DeviceRegistryApi;
import com.expedia.bookings.deviceRegistry.DeviceRegistryService;
import com.expedia.bookings.deviceRegistry.DeviceRegistryServiceImpl;
import com.expedia.bookings.deviceRegistry.FirebasePushTokenService;
import com.expedia.bookings.deviceRegistry.PushTokenService;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import com.expedia.bookings.featureconfig.BaseProductFlavourUserConfig;
import com.expedia.bookings.featureconfig.BuildConfigProviderImpl;
import com.expedia.bookings.featureconfig.FeatureConfiguration;
import com.expedia.bookings.featureconfig.ProductFlavorFeatureConfiguration;
import com.expedia.bookings.featureconfig.ProductFlavorUserConfiguration;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.growth.utils.ShareLogHelperImpl;
import com.expedia.bookings.hotel.HotelInfositeSharePreviewHelper;
import com.expedia.bookings.hotel.HotelInfositeSharePreviewHelperImpl;
import com.expedia.bookings.interfaces.ButtonMerchantProvider;
import com.expedia.bookings.interfaces.helpers.ButtonMerchantImpl;
import com.expedia.bookings.itin.analytics.AnalyticsLoggerImpl;
import com.expedia.bookings.itin.confirmation.common.ReferFriendLauncherImpl;
import com.expedia.bookings.itin.confirmation.common.wallet.WalletApi;
import com.expedia.bookings.itin.confirmation.common.wallet.WalletRepo;
import com.expedia.bookings.itin.confirmation.common.wallet.WalletRepoImpl;
import com.expedia.bookings.itin.helpers.FindTripFolderHelper;
import com.expedia.bookings.itin.helpers.FindTripFolderHelperImpl;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.itin.tripstore.data.TripFolderLOBTypeAdapterFactory;
import com.expedia.bookings.itin.tripstore.utils.ITripsJsonFileUtils;
import com.expedia.bookings.itin.tripstore.utils.TripFolderOfflineDataSource;
import com.expedia.bookings.itin.tripstore.utils.TripFolderOfflineDataSourceImpl;
import com.expedia.bookings.itin.tripstore.utils.TripSyncStateModel;
import com.expedia.bookings.itin.tripstore.utils.TripSyncStateModelImpl;
import com.expedia.bookings.itin.tripstore.utils.TripsFeatureEligibilityCheckerImpl;
import com.expedia.bookings.itin.tripstore.utils.TripsHasher;
import com.expedia.bookings.itin.tripstore.utils.TripsJsonFileUtils;
import com.expedia.bookings.itin.utils.ChatBotWebViewLauncherImpl;
import com.expedia.bookings.itin.utils.EGWebViewLauncherImpl;
import com.expedia.bookings.itin.utils.IUserLoginStateProvider;
import com.expedia.bookings.itin.utils.POSInfoProvider;
import com.expedia.bookings.itin.utils.PrivateDataUtil;
import com.expedia.bookings.itin.utils.PrivateDataUtilImpl;
import com.expedia.bookings.itin.utils.Toaster;
import com.expedia.bookings.itin.utils.UserLoginStateProvider;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifierGsonParser;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifierGsonParserInterface;
import com.expedia.bookings.launch.BadgeHelper;
import com.expedia.bookings.launch.BadgeHelperImpl;
import com.expedia.bookings.launch.OneKeyEnabledSource;
import com.expedia.bookings.launch.OneKeyEnabledSourceImpl;
import com.expedia.bookings.launch.coupon.CouponCardDataItemFactory;
import com.expedia.bookings.launch.coupon.CouponCardDataItemFactoryImpl;
import com.expedia.bookings.launch.directword.DirectWordLauncher;
import com.expedia.bookings.launch.incentives.IncentivesProvider;
import com.expedia.bookings.launch.referral.FriendReferralLauncher;
import com.expedia.bookings.launch.referral.FriendReferralLauncherImpl;
import com.expedia.bookings.launch.referral.RAFProvider;
import com.expedia.bookings.launch.signin.SignInLauncherImpl;
import com.expedia.bookings.launch.warmstartname.WarmStartNameTracking;
import com.expedia.bookings.legacy.LegacyCurrentDomainSource;
import com.expedia.bookings.notification.NotificationBuilder;
import com.expedia.bookings.p076di.IncentiveProviderSource;
import com.expedia.bookings.p076di.RAFProviderSource;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.data.utils.LocaleProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentRefreshHelper;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.AuthRefreshStatus;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.INoOpAccountRefresher;
import com.expedia.bookings.platformfeatures.user.UserSignOutManager;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.presenter.PresenterStateListenerImp;
import com.expedia.bookings.profile.ProfileAccountSettingsUtil;
import com.expedia.bookings.profile.ProfileAccountSettingsUtilImpl;
import com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource;
import com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl;
import com.expedia.bookings.sdui.repo.SDUITripsViewProvider;
import com.expedia.bookings.sdui.repo.SDUITripsViewProviderImpl;
import com.expedia.bookings.server.BexUrl;
import com.expedia.bookings.server.BexUrls;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.DateTimeTypeAdapterRetainTimezone;
import com.expedia.bookings.services.LocalDateTypeAdapter;
import com.expedia.bookings.services.NotificationSpinnerService;
import com.expedia.bookings.services.chatbot.ChatBotAvailabilityChecker;
import com.expedia.bookings.services.chatbot.ChatBotAvailabilityCheckerImpl;
import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataParser;
import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataParserImpl;
import com.expedia.bookings.sharedui.BEXExperienceApiProvider;
import com.expedia.bookings.storefront.categoricalrecommendations.CategoricalRecommendationsItemFactory;
import com.expedia.bookings.storefront.categoricalrecommendations.CategoricalRecommendationsItemFactoryImpl;
import com.expedia.bookings.storefront.collections.CollectionsBucketingHelper;
import com.expedia.bookings.storefront.collections.CollectionsBucketingHelperImpl;
import com.expedia.bookings.storefront.collections.FlightsCollectionCarouselAnalyticsActionHandlerImpl;
import com.expedia.bookings.storefront.collections.PackagesCollectionCarouselAnalyticsActionHandlerImpl;
import com.expedia.bookings.storefront.common.RecommendationsPlacementIdProvider;
import com.expedia.bookings.storefront.common.RecommendationsPlacementIdProviderImpl;
import com.expedia.bookings.storefront.destinationtravelguide.DestinationTravelGuideItemHelper;
import com.expedia.bookings.storefront.destinationtravelguide.DestinationTravelGuideItemHelperImpl;
import com.expedia.bookings.storefront.globalnav.GlobalNavHeaderFactoryImpl;
import com.expedia.bookings.storefront.lxactivityrecommendations.LxActivityRecommendationsBucketingHelper;
import com.expedia.bookings.storefront.lxactivityrecommendations.LxActivityRecommendationsBucketingHelperImpl;
import com.expedia.bookings.storefront.merch.MerchStorefrontHelperImpl;
import com.expedia.bookings.storefront.mojo.MojoCustomDeserializer;
import com.expedia.bookings.storefront.mojo.MojoQueryDataParser;
import com.expedia.bookings.storefront.mojo.MojoQueryDataParserImpl;
import com.expedia.bookings.storefront.mojo.mojofactory.SDUIMojoDataFactory;
import com.expedia.bookings.storefront.mojo.mojofactory.SDUIMojoDataFactoryImpl;
import com.expedia.bookings.storefront.recommendations.PersonalizedOffersRecommendationBucketingHelper;
import com.expedia.bookings.storefront.recommendations.PersonalizedOffersRecommendationBucketingHelperImpl;
import com.expedia.bookings.storefront.rewards.LaunchRewardsDataItemFactory;
import com.expedia.bookings.storefront.rewards.LaunchRewardsDataItemFactoryImpl;
import com.expedia.bookings.storefront.searchentry.AppGlobalNavItemFactoryImpl;
import com.expedia.bookings.storefront.searchentry.GlobalNavActionHandlerImpl;
import com.expedia.bookings.storefront.searchentry.GlobalNavLobProviderImpl;
import com.expedia.bookings.storefront.signin.NavigateToSignInActionHandler;
import com.expedia.bookings.storefront.signin.NavigateToSignInActionHandlerImpl;
import com.expedia.bookings.storefront.signin.SignInPromptItemFactoryImpl;
import com.expedia.bookings.template.TemplateContextProviderImpl;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tracking.AdImpressionTrackingImpl;
import com.expedia.bookings.tracking.AppAnalyticsFactoryImpl;
import com.expedia.bookings.tracking.AppReviewTrackingImpl;
import com.expedia.bookings.tracking.AuthenticationTracking;
import com.expedia.bookings.tracking.AuthenticationTrackingImpl;
import com.expedia.bookings.tracking.BlockingBannerTrackingImpl;
import com.expedia.bookings.tracking.ChatGptTrackingImpl;
import com.expedia.bookings.tracking.FlightsCollectionCarouselAnalyticsActionHandler;
import com.expedia.bookings.tracking.IWarmStartNameTracking;
import com.expedia.bookings.tracking.InAppReviewTrackingImpl;
import com.expedia.bookings.tracking.PackagesCollectionCarouselAnalyticsActionHandler;
import com.expedia.bookings.tracking.RedirectNegativeFeedbackTrackingImpl;
import com.expedia.bookings.tracking.ReferAFriendTrackingImpl;
import com.expedia.bookings.tracking.ReviewCollectionTracking;
import com.expedia.bookings.tracking.ReviewCollectionTrackingImpl;
import com.expedia.bookings.tracking.ShoppingCustomerNotificationTracking;
import com.expedia.bookings.tracking.SignInTrackingImpl;
import com.expedia.bookings.tracking.TravelStoryTrackingImpl;
import com.expedia.bookings.tracking.TripsTrackingImpl;
import com.expedia.bookings.universallogin.ULCookieProviderImpl;
import com.expedia.bookings.universallogin.ULCookiesProvider;
import com.expedia.bookings.utils.AnimationAnimatorProvider;
import com.expedia.bookings.utils.AnimationProvider;
import com.expedia.bookings.utils.AnimationSource;
import com.expedia.bookings.utils.AppEvent;
import com.expedia.bookings.utils.AppLifecycleMutatorImpl;
import com.expedia.bookings.utils.AppLocaleProvider;
import com.expedia.bookings.utils.AppLocaleSource;
import com.expedia.bookings.utils.AppTestingStateProvider;
import com.expedia.bookings.utils.BrandNameProvider;
import com.expedia.bookings.utils.BrandSpecificImagesImpl;
import com.expedia.bookings.utils.CurrentDomainSource;
import com.expedia.bookings.utils.DateFormatSource;
import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.bookings.utils.DateTimeSourceImpl;
import com.expedia.bookings.utils.DefaultSystemPropertyReader;
import com.expedia.bookings.utils.DeviceUserAgentIdProviderImpl;
import com.expedia.bookings.utils.DeviceUserAgentRefreshHelperImpl;
import com.expedia.bookings.utils.EGAccountIDProvider;
import com.expedia.bookings.utils.EGAccountIDSource;
import com.expedia.bookings.utils.IToaster;
import com.expedia.bookings.utils.LocalDateTimeProvider;
import com.expedia.bookings.utils.LocalDateTimeSource;
import com.expedia.bookings.utils.NoOpAccountRefresher;
import com.expedia.bookings.utils.NotificationTrackingUtils;
import com.expedia.bookings.utils.NotifyTrackingInitialized;
import com.expedia.bookings.utils.PointOfSaleHelper;
import com.expedia.bookings.utils.PointOfSaleHelperImpl;
import com.expedia.bookings.utils.StringExtKt;
import com.expedia.bookings.utils.SystemPropertyDeviceUserAgentIdProvider;
import com.expedia.bookings.utils.SystemPropertyReader;
import com.expedia.bookings.utils.TrackingInitializedRepo;
import com.expedia.bookings.utils.WaitForTrackingInitialized;
import com.expedia.bookings.utils.intent.IntentFactory;
import com.expedia.bookings.utils.intent.IntentFactoryImpl;
import com.expedia.bookings.utils.navigation.CruiseNavUtils;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandlerImpl;
import com.expedia.bookings.utils.navigation.HotelNavUtils;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import com.expedia.bookings.utils.navigation.ReferFriendLauncher;
import com.expedia.bookings.utils.navigation.SDUISearchFormRouter;
import com.expedia.bookings.utils.navigation.SDUISearchFormRouterImpl;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatter;
import com.expedia.bookings.vac.AIAgentItemFactory;
import com.expedia.bookings.vac.AIAgentItemFactoryImpl;
import com.expedia.hotels.deeplink.HotelIntentBuilder;
import com.expedia.hotels.deeplink.HotelIntentBuilderImpl;
import com.expedia.hotels.infosite.pricebreakdown.PriceDetailData;
import com.expedia.hotels.search.suggestion.HotelSuggestionViewModel;
import com.expedia.hotels.tracking.GoogleSuggestionTracking;
import com.expedia.hotels.tracking.HotelCalendarTracking;
import com.expedia.hotels.utils.CameraUpdateSource;
import com.expedia.hotels.utils.HotelCalendarDirections;
import com.expedia.hotels.utils.HotelCalendarRulesProvider;
import com.expedia.hotels.utils.HotelFavoritesCache;
import com.expedia.hotels.utils.IHotelFavoritesCache;
import com.expedia.hotels.utils.IHotelSWPAvailabilityProvider;
import com.expedia.hotels.utils.PostMidnightBookingProvider;
import com.expedia.hotels.utils.PostMidnightBookingSource;
import com.expedia.offline.TripsInitiateOfflineResultRefreshHandler;
import com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl;
import com.expedia.offline.purge.TripsCachePurgeHandler;
import com.expedia.offline.purge.TripsCachePurgeHandlerImpl;
import com.expedia.profile.flightpreferences.TypeaheadViewModelImpl;
import com.expedia.profile.navigation.ProfileDeeplinkIntentFactory;
import com.expedia.search.suggestion.SearchSuggestionVMProvider;
import com.expedia.search.suggestion.SearchSuggestionVMProviderImpl;
import com.expedia.shopping.flights.search.flightSuggestion.p143vm.FlightSuggestionVMProviderImpl;
import com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSource;
import com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSourceImpl;
import com.expedia.util.CameraUpdateProvider;
import com.expedia.util.DateFormatProvider;
import com.expedia.util.HotelSWPAvailabilityProvider;
import com.expedia.util.SaveOnShareHelper;
import com.expedia.util.SaveOnShareHelperImpl;
import com.expedia.util.SocialShareSheetActionHelper;
import com.expedia.util.SocialShareSheetActionHelperImpl;
import com.expedia.util.SystemTimeProvider;
import com.expedia.util.SystemTimeSource;
import com.expedia.util.migration.BrandMigration;
import com.expedia.util.migration.VrboHomeAwayBrandMigration;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import com.salesforce.marketingcloud.config.C20116a;
import hy2.C33375v2;
import hz2.C33416e;
import i33.InterfaceC33619x0;
import ij3.AbstractC34814c;
import ij3.AbstractC34822k;
import ij3.C34817f;
import ij3.C34830s;
import ij3.EnumC34819h;
import java.io.File;
import java.util.List;
import kotlin.C36723b4;
import kotlin.C61262k;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import lj3.AbstractC44134g;
import md0.NotificationOptionalContextInput;
import nk0.C55360g;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.LocalDate;
import p199e4.InterfaceC23924e;
import p260g4.C28857a;
import p278h4.AbstractC31320d;
import r02.C63524e;
import r02.InterfaceC63523d;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
import tz2.InterfaceC74582n;
import tz2.InterfaceC74590v;
import uj3.C75818c;
import vt3.AbstractC78335e;
import vt3.C78331a;
import vt3.C78332b;
import x43.C81569h;
import x43.InterfaceC81566e;
import xj0.C83042e;
import xj0.InterfaceC83041d;
import xs3.C83961b;
import xv3.InterfaceC84103o0;
import yk0.InterfaceC85671k;

/* compiled from: AppModule.kt */
@Metadata(m122959d1 = {"\u0000ü\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020/2\u0006\u0010\u001e\u001a\u00020.H\u0007¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u0002032\u0006\u00102\u001a\u00020\u0006H\u0007¢\u0006\u0004\b4\u00105J\u0017\u00109\u001a\u0002082\u0006\u00107\u001a\u000206H\u0007¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020<2\u0006\u0010\u001e\u001a\u00020;H\u0007¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020@2\u0006\u0010\u001e\u001a\u00020?H\u0007¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020D2\u0006\u0010\u001e\u001a\u00020CH\u0007¢\u0006\u0004\bE\u0010FJ\u0017\u0010I\u001a\u00020H2\u0006\u0010\u001e\u001a\u00020GH\u0007¢\u0006\u0004\bI\u0010JJ\u0017\u0010M\u001a\u00020L2\u0006\u0010\u001e\u001a\u00020KH\u0007¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020P2\u0006\u0010\u001e\u001a\u00020OH\u0007¢\u0006\u0004\bQ\u0010RJ\u0017\u0010U\u001a\u00020T2\u0006\u0010\u001e\u001a\u00020SH\u0007¢\u0006\u0004\bU\u0010VJ\u0017\u0010Z\u001a\u00020Y2\u0006\u0010X\u001a\u00020WH\u0007¢\u0006\u0004\bZ\u0010[J\u000f\u0010]\u001a\u00020\\H\u0007¢\u0006\u0004\b]\u0010^J\u0017\u0010a\u001a\u00020`2\u0006\u0010\u001e\u001a\u00020_H\u0007¢\u0006\u0004\ba\u0010bJ\u000f\u0010d\u001a\u00020cH\u0007¢\u0006\u0004\bd\u0010eJ\u0017\u0010g\u001a\u00020f2\u0006\u00102\u001a\u00020\u0006H\u0007¢\u0006\u0004\bg\u0010hJ\u0017\u0010l\u001a\u00020k2\u0006\u0010j\u001a\u00020iH\u0007¢\u0006\u0004\bl\u0010mJ\u0017\u0010o\u001a\u00020n2\u0006\u00102\u001a\u00020\u0006H\u0007¢\u0006\u0004\bo\u0010pJ\u000f\u0010r\u001a\u00020qH\u0007¢\u0006\u0004\br\u0010sJ3\u0010|\u001a\u00020{2\u0006\u0010t\u001a\u00020q2\u0006\u0010v\u001a\u00020u2\b\b\u0001\u0010x\u001a\u00020w2\b\b\u0001\u0010z\u001a\u00020yH\u0007¢\u0006\u0004\b|\u0010}J\u001c\u0010\u0080\u0001\u001a\u00020u2\b\b\u0001\u0010\u007f\u001a\u00020~H\u0007¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\"\u0010\u0084\u0001\u001a\n\u0012\u0005\u0012\u00030\u0083\u00010\u0082\u00012\u0006\u00102\u001a\u00020\u0006H\u0007¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001c\u0010\u0088\u0001\u001a\u00030\u0087\u00012\u0007\u0010\u001e\u001a\u00030\u0086\u0001H\u0007¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0013\u0010\u008b\u0001\u001a\u00030\u008a\u0001H\u0007¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001d\u0010\u0090\u0001\u001a\u00030\u008f\u00012\b\u0010\u008e\u0001\u001a\u00030\u008d\u0001H\u0007¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u001d\u0010\u0095\u0001\u001a\u00030\u0094\u00012\b\u0010\u0093\u0001\u001a\u00030\u0092\u0001H\u0007¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u001c\u0010\u0099\u0001\u001a\u00030\u0098\u00012\u0007\u0010\u001e\u001a\u00030\u0097\u0001H\u0007¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u001c\u0010\u009d\u0001\u001a\u00030\u009c\u00012\u0007\u0010\u001e\u001a\u00030\u009b\u0001H\u0007¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u001c\u0010¡\u0001\u001a\u00030 \u00012\u0007\u0010\u001e\u001a\u00030\u009f\u0001H\u0007¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u001c\u0010¥\u0001\u001a\u00030¤\u00012\u0007\u0010\u001e\u001a\u00030£\u0001H\u0007¢\u0006\u0006\b¥\u0001\u0010¦\u0001J'\u0010¨\u0001\u001a\u00030§\u00012\b\u0010\u0093\u0001\u001a\u00030\u0092\u00012\b\u0010\u0090\u0001\u001a\u00030\u008f\u0001H\u0007¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0013\u0010«\u0001\u001a\u00030ª\u0001H\u0007¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001d\u0010¯\u0001\u001a\u00030®\u00012\b\u0010\u00ad\u0001\u001a\u00030ª\u0001H\u0007¢\u0006\u0006\b¯\u0001\u0010°\u0001J%\u0010³\u0001\u001a\u00030²\u00012\b\u0010±\u0001\u001a\u00030®\u00012\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0006\b³\u0001\u0010´\u0001J\u001d\u0010¸\u0001\u001a\u00030·\u00012\b\u0010¶\u0001\u001a\u00030µ\u0001H\u0007¢\u0006\u0006\b¸\u0001\u0010¹\u0001J\u001d\u0010½\u0001\u001a\u00030¼\u00012\b\u0010»\u0001\u001a\u00030º\u0001H\u0007¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u0013\u0010À\u0001\u001a\u00030¿\u0001H\u0007¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u0013\u0010Ã\u0001\u001a\u00030Â\u0001H\u0007¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J\u001d\u0010Ç\u0001\u001a\u00030Æ\u00012\b\u0010Å\u0001\u001a\u00030¿\u0001H\u0007¢\u0006\u0006\bÇ\u0001\u0010È\u0001J\u001c\u0010É\u0001\u001a\u00020\u00182\b\u0010Å\u0001\u001a\u00030¿\u0001H\u0007¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J\u0013\u0010Ì\u0001\u001a\u00030Ë\u0001H\u0007¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J&\u0010Ð\u0001\u001a\u00030Ï\u00012\u0006\u00102\u001a\u00020\u00062\t\b\u0001\u0010Î\u0001\u001a\u00020~H\u0007¢\u0006\u0006\bÐ\u0001\u0010Ñ\u0001J\u001d\u0010Õ\u0001\u001a\u00030Ô\u00012\b\u0010Ó\u0001\u001a\u00030Ò\u0001H\u0007¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001J\u001c\u0010Ù\u0001\u001a\u00030Ø\u00012\u0007\u0010\u001e\u001a\u00030×\u0001H\u0007¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J\u001c\u0010Ý\u0001\u001a\u00030Ü\u00012\u0007\u0010\u001e\u001a\u00030Û\u0001H\u0007¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001J\u001c\u0010á\u0001\u001a\u00030à\u00012\u0007\u0010\u001e\u001a\u00030ß\u0001H\u0007¢\u0006\u0006\bá\u0001\u0010â\u0001J\u001c\u0010å\u0001\u001a\u00030ä\u00012\u0007\u0010\u001e\u001a\u00030ã\u0001H\u0007¢\u0006\u0006\bå\u0001\u0010æ\u0001J\u0013\u0010è\u0001\u001a\u00030ç\u0001H\u0007¢\u0006\u0006\bè\u0001\u0010é\u0001J\u001d\u0010ì\u0001\u001a\u00030ë\u00012\b\u0010ê\u0001\u001a\u00030ç\u0001H\u0007¢\u0006\u0006\bì\u0001\u0010í\u0001J\u001d\u0010ï\u0001\u001a\u00030ç\u00012\b\u0010î\u0001\u001a\u00030ë\u0001H\u0007¢\u0006\u0006\bï\u0001\u0010ð\u0001J\u001c\u0010ó\u0001\u001a\u00030ò\u00012\u0007\u0010\u001e\u001a\u00030ñ\u0001H\u0007¢\u0006\u0006\bó\u0001\u0010ô\u0001J\u001c\u0010÷\u0001\u001a\u00030ö\u00012\u0007\u0010\u001e\u001a\u00030õ\u0001H\u0007¢\u0006\u0006\b÷\u0001\u0010ø\u0001J\u001c\u0010û\u0001\u001a\u00030ú\u00012\u0007\u0010\u001e\u001a\u00030ù\u0001H\u0007¢\u0006\u0006\bû\u0001\u0010ü\u0001J\u001c\u0010ÿ\u0001\u001a\u00030þ\u00012\u0007\u0010\u001e\u001a\u00030ý\u0001H\u0007¢\u0006\u0006\bÿ\u0001\u0010\u0080\u0002J\u001d\u0010\u0082\u0002\u001a\u00030\u0081\u00022\b\u0010\u0093\u0001\u001a\u00030\u0092\u0001H\u0007¢\u0006\u0006\b\u0082\u0002\u0010\u0083\u0002J\u001d\u0010\u0085\u0002\u001a\u00030\u0084\u00022\b\u0010\u0093\u0001\u001a\u00030\u0092\u0001H\u0007¢\u0006\u0006\b\u0085\u0002\u0010\u0086\u0002J\u001b\u0010\u0088\u0002\u001a\u00030\u0087\u00022\u0006\u00102\u001a\u00020\u0006H\u0007¢\u0006\u0006\b\u0088\u0002\u0010\u0089\u0002J\u0013\u0010\u008b\u0002\u001a\u00030\u008a\u0002H\u0007¢\u0006\u0006\b\u008b\u0002\u0010\u008c\u0002J\u0013\u0010\u008d\u0002\u001a\u00030\u008a\u0002H\u0007¢\u0006\u0006\b\u008d\u0002\u0010\u008c\u0002JA\u0010\u0091\u0002\u001a\u00030\u0090\u00022\u0006\u00102\u001a\u00020\u00062\b\u0010\u008e\u0002\u001a\u00030§\u00012\n\b\u0001\u0010\u008f\u0002\u001a\u00030²\u00012\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0006\b\u0091\u0002\u0010\u0092\u0002J\u001c\u0010\u0095\u0002\u001a\u00030\u0094\u00022\u0007\u0010\u001e\u001a\u00030\u0093\u0002H\u0007¢\u0006\u0006\b\u0095\u0002\u0010\u0096\u0002J\u001c\u0010\u0099\u0002\u001a\u00030\u0098\u00022\u0007\u0010\u001e\u001a\u00030\u0097\u0002H\u0007¢\u0006\u0006\b\u0099\u0002\u0010\u009a\u0002J\u001c\u0010\u009d\u0002\u001a\u00030\u009c\u00022\u0007\u0010\u001e\u001a\u00030\u009b\u0002H\u0007¢\u0006\u0006\b\u009d\u0002\u0010\u009e\u0002J\u0013\u0010 \u0002\u001a\u00030\u009f\u0002H\u0007¢\u0006\u0006\b \u0002\u0010¡\u0002J%\u0010£\u0002\u001a\u00030¢\u00022\u0006\u00102\u001a\u00020\u00062\b\u0010\u0090\u0001\u001a\u00030\u008f\u0001H\u0007¢\u0006\u0006\b£\u0002\u0010¤\u0002J\u001d\u0010¨\u0002\u001a\u00030§\u00022\b\u0010¦\u0002\u001a\u00030¥\u0002H\u0007¢\u0006\u0006\b¨\u0002\u0010©\u0002J%\u0010¬\u0002\u001a\u00030«\u00022\u0006\u00102\u001a\u00020\u00062\b\u0010ª\u0002\u001a\u00030Ï\u0001H\u0007¢\u0006\u0006\b¬\u0002\u0010\u00ad\u0002J\u001d\u0010±\u0002\u001a\u00030°\u00022\b\u0010¯\u0002\u001a\u00030®\u0002H\u0007¢\u0006\u0006\b±\u0002\u0010²\u0002J\u001b\u0010´\u0002\u001a\u00030³\u00022\u0006\u00102\u001a\u00020\u0006H\u0007¢\u0006\u0006\b´\u0002\u0010µ\u0002J\u0013\u0010·\u0002\u001a\u00030¶\u0002H\u0007¢\u0006\u0006\b·\u0002\u0010¸\u0002J\u0013\u0010º\u0002\u001a\u00030¹\u0002H\u0007¢\u0006\u0006\bº\u0002\u0010»\u0002J\u0013\u0010½\u0002\u001a\u00030¼\u0002H\u0007¢\u0006\u0006\b½\u0002\u0010¾\u0002J\u0013\u0010À\u0002\u001a\u00030¿\u0002H\u0007¢\u0006\u0006\bÀ\u0002\u0010Á\u0002J/\u0010Å\u0002\u001a\u00030Ä\u00022\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010Ã\u0002\u001a\u00030Â\u00022\b\u0010\u00ad\u0001\u001a\u00030ª\u0001H\u0007¢\u0006\u0006\bÅ\u0002\u0010Æ\u0002J\u001d\u0010Ê\u0002\u001a\u00030É\u00022\b\u0010È\u0002\u001a\u00030Ç\u0002H\u0007¢\u0006\u0006\bÊ\u0002\u0010Ë\u0002J\u001d\u0010Ï\u0002\u001a\u00030Î\u00022\b\u0010Í\u0002\u001a\u00030Ì\u0002H\u0007¢\u0006\u0006\bÏ\u0002\u0010Ð\u0002J\u001d\u0010Ô\u0002\u001a\u00030Ó\u00022\b\u0010Ò\u0002\u001a\u00030Ñ\u0002H\u0007¢\u0006\u0006\bÔ\u0002\u0010Õ\u0002J\u001d\u0010Ù\u0002\u001a\u00030Ø\u00022\b\u0010×\u0002\u001a\u00030Ö\u0002H\u0007¢\u0006\u0006\bÙ\u0002\u0010Ú\u0002J\u001d\u0010Þ\u0002\u001a\u00030Ý\u00022\b\u0010Ü\u0002\u001a\u00030Û\u0002H\u0007¢\u0006\u0006\bÞ\u0002\u0010ß\u0002J\u001d\u0010ã\u0002\u001a\u00030â\u00022\b\u0010á\u0002\u001a\u00030à\u0002H\u0007¢\u0006\u0006\bã\u0002\u0010ä\u0002J\u001c\u0010ç\u0002\u001a\u00030æ\u00022\u0007\u0010\u001e\u001a\u00030å\u0002H\u0007¢\u0006\u0006\bç\u0002\u0010è\u0002J\u001c\u0010é\u0002\u001a\u00030æ\u00022\u0007\u0010\u001e\u001a\u00030å\u0002H\u0007¢\u0006\u0006\bé\u0002\u0010è\u0002J\u001d\u0010í\u0002\u001a\u00030ì\u00022\b\u0010ë\u0002\u001a\u00030ê\u0002H\u0007¢\u0006\u0006\bí\u0002\u0010î\u0002J\u001d\u0010ò\u0002\u001a\u00030ñ\u00022\b\u0010ð\u0002\u001a\u00030ï\u0002H\u0007¢\u0006\u0006\bò\u0002\u0010ó\u0002J\u001d\u0010÷\u0002\u001a\u00030ö\u00022\b\u0010õ\u0002\u001a\u00030ô\u0002H\u0007¢\u0006\u0006\b÷\u0002\u0010ø\u0002J\u001d\u0010ü\u0002\u001a\u00030û\u00022\b\u0010ú\u0002\u001a\u00030ù\u0002H\u0007¢\u0006\u0006\bü\u0002\u0010ý\u0002J\u001d\u0010\u0081\u0003\u001a\u00030\u0080\u00032\b\u0010ÿ\u0002\u001a\u00030þ\u0002H\u0007¢\u0006\u0006\b\u0081\u0003\u0010\u0082\u0003J\u001d\u0010\u0086\u0003\u001a\u00030\u0085\u00032\b\u0010\u0084\u0003\u001a\u00030\u0083\u0003H\u0007¢\u0006\u0006\b\u0086\u0003\u0010\u0087\u0003J\u001b\u0010\u0088\u0003\u001a\u00030\u0083\u00032\u0006\u00102\u001a\u00020\u0006H\u0007¢\u0006\u0006\b\u0088\u0003\u0010\u0089\u0003J\u001b\u0010\u008b\u0003\u001a\u00030\u008a\u00032\u0006\u00102\u001a\u00020\u0006H\u0007¢\u0006\u0006\b\u008b\u0003\u0010\u008c\u0003J\u0012\u0010\u008d\u0003\u001a\u00020\u000fH\u0007¢\u0006\u0006\b\u008d\u0003\u0010\u008e\u0003J%\u0010\u0092\u0003\u001a\u00030\u0091\u00032\u0006\u00102\u001a\u00020\u00062\b\u0010\u0090\u0003\u001a\u00030\u008f\u0003H\u0007¢\u0006\u0006\b\u0092\u0003\u0010\u0093\u0003J\u001d\u0010\u0097\u0003\u001a\u00030\u0096\u00032\b\u0010\u0095\u0003\u001a\u00030\u0094\u0003H\u0007¢\u0006\u0006\b\u0097\u0003\u0010\u0098\u0003J\u001c\u0010\u009b\u0003\u001a\u00030\u009a\u00032\u0007\u0010\u001e\u001a\u00030\u0099\u0003H\u0007¢\u0006\u0006\b\u009b\u0003\u0010\u009c\u0003J\u001c\u0010\u009f\u0003\u001a\u00030\u009e\u00032\u0007\u0010\u001e\u001a\u00030\u009d\u0003H\u0007¢\u0006\u0006\b\u009f\u0003\u0010 \u0003J\u001d\u0010¤\u0003\u001a\u00030£\u00032\b\u0010¢\u0003\u001a\u00030¡\u0003H\u0007¢\u0006\u0006\b¤\u0003\u0010¥\u0003J\u001d\u0010§\u0003\u001a\u00030£\u00032\b\u0010¢\u0003\u001a\u00030¦\u0003H\u0007¢\u0006\u0006\b§\u0003\u0010¨\u0003J\u001b\u0010ª\u0003\u001a\u00030©\u00032\u0006\u00102\u001a\u00020\u0006H\u0007¢\u0006\u0006\bª\u0003\u0010«\u0003J\u0013\u0010\u00ad\u0003\u001a\u00030¬\u0003H\u0007¢\u0006\u0006\b\u00ad\u0003\u0010®\u0003J\u0018\u0010¯\u0003\u001a\b\u0012\u0004\u0012\u00020c0\u000eH\u0007¢\u0006\u0006\b¯\u0003\u0010°\u0003J\u0017\u0010±\u0003\u001a\b\u0012\u0004\u0012\u00020c0\tH\u0007¢\u0006\u0005\b±\u0003\u0010\fJ\u0018\u0010³\u0003\u001a\t\u0012\u0005\u0012\u00030²\u00030\tH\u0007¢\u0006\u0005\b³\u0003\u0010\fJ%\u0010·\u0003\u001a\u00030¶\u00032\u0006\u00102\u001a\u00020\u00062\b\u0010µ\u0003\u001a\u00030´\u0003H\u0007¢\u0006\u0006\b·\u0003\u0010¸\u0003J\u001d\u0010º\u0003\u001a\u00030¹\u00032\b\u0010\u0093\u0001\u001a\u00030\u0092\u0001H\u0007¢\u0006\u0006\bº\u0003\u0010»\u0003J\u001c\u0010¾\u0003\u001a\u00030½\u00032\u0007\u0010\u001e\u001a\u00030¼\u0003H\u0007¢\u0006\u0006\b¾\u0003\u0010¿\u0003J\u001d\u0010Â\u0003\u001a\u00030\u008a\u00022\b\u0010Á\u0003\u001a\u00030À\u0003H\u0007¢\u0006\u0006\bÂ\u0003\u0010Ã\u0003J\u001c\u0010Æ\u0003\u001a\u00030Å\u00032\u0007\u0010\u001e\u001a\u00030Ä\u0003H\u0007¢\u0006\u0006\bÆ\u0003\u0010Ç\u0003J\u001c\u0010Ê\u0003\u001a\u00030É\u00032\u0007\u0010\u001e\u001a\u00030È\u0003H\u0007¢\u0006\u0006\bÊ\u0003\u0010Ë\u0003J\u0013\u0010Í\u0003\u001a\u00030Ì\u0003H\u0007¢\u0006\u0006\bÍ\u0003\u0010Î\u0003J\u001d\u0010Ò\u0003\u001a\u00030Ñ\u00032\b\u0010Ð\u0003\u001a\u00030Ï\u0003H\u0007¢\u0006\u0006\bÒ\u0003\u0010Ó\u0003J\u001c\u0010Ö\u0003\u001a\u00030Õ\u00032\u0007\u0010\u001e\u001a\u00030Ô\u0003H\u0007¢\u0006\u0006\bÖ\u0003\u0010×\u0003J\u0013\u0010Ù\u0003\u001a\u00030Ø\u0003H\u0007¢\u0006\u0006\bÙ\u0003\u0010Ú\u0003J\u0013\u0010Ü\u0003\u001a\u00030Û\u0003H\u0007¢\u0006\u0006\bÜ\u0003\u0010Ý\u0003J\u0013\u0010ß\u0003\u001a\u00030Þ\u0003H\u0007¢\u0006\u0006\bß\u0003\u0010à\u0003J\u0013\u0010â\u0003\u001a\u00030á\u0003H\u0007¢\u0006\u0006\bâ\u0003\u0010ã\u0003J\u001c\u0010æ\u0003\u001a\u00030å\u00032\u0007\u0010\u001e\u001a\u00030ä\u0003H\u0007¢\u0006\u0006\bæ\u0003\u0010ç\u0003J\u001c\u0010é\u0003\u001a\u00030è\u00032\u0007\u0010\u001e\u001a\u00030ä\u0003H\u0007¢\u0006\u0006\bé\u0003\u0010ê\u0003J\u0018\u0010ì\u0003\u001a\t\u0012\u0005\u0012\u00030ë\u00030\rH\u0007¢\u0006\u0005\bì\u0003\u0010\u0011J\u001c\u0010ï\u0003\u001a\u00030î\u00032\u0007\u0010\u001e\u001a\u00030í\u0003H\u0007¢\u0006\u0006\bï\u0003\u0010ð\u0003J\u001c\u0010ó\u0003\u001a\u00030ò\u00032\u0007\u0010\u001e\u001a\u00030ñ\u0003H\u0007¢\u0006\u0006\bó\u0003\u0010ô\u0003J\u001c\u0010÷\u0003\u001a\u00030ö\u00032\u0007\u0010\u001e\u001a\u00030õ\u0003H\u0007¢\u0006\u0006\b÷\u0003\u0010ø\u0003J\u001d\u0010ü\u0003\u001a\u00030û\u00032\b\u0010ú\u0003\u001a\u00030ù\u0003H\u0007¢\u0006\u0006\bü\u0003\u0010ý\u0003J\u001a\u0010\u0080\u0004\u001a\n\u0012\u0005\u0012\u00030ÿ\u00030þ\u0003H\u0007¢\u0006\u0006\b\u0080\u0004\u0010\u0081\u0004JP\u0010\u008b\u0004\u001a\u0011\u0012\u0005\u0012\u00030\u0089\u0004\u0012\u0005\u0012\u00030\u008a\u00040\u0088\u00042\b\u0010\u0083\u0004\u001a\u00030\u0082\u00042\u000f\u0010\u0084\u0004\u001a\n\u0012\u0005\u0012\u00030ÿ\u00030þ\u00032\b\u0010\u0086\u0004\u001a\u00030\u0085\u00042\b\u0010\u0087\u0004\u001a\u00030\u008a\u0002H\u0007¢\u0006\u0006\b\u008b\u0004\u0010\u008c\u0004J\u001c\u0010\u008f\u0004\u001a\u00030\u008e\u00042\u0007\u0010\u001e\u001a\u00030\u008d\u0004H\u0007¢\u0006\u0006\b\u008f\u0004\u0010\u0090\u0004J\u001c\u0010\u0093\u0004\u001a\u00030\u0092\u00042\u0007\u0010\u001e\u001a\u00030\u0091\u0004H\u0007¢\u0006\u0006\b\u0093\u0004\u0010\u0094\u0004J\"\u0010\u0097\u0004\u001a\n\u0012\u0005\u0012\u00030\u0096\u00040\u0095\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0006\b\u0097\u0004\u0010\u0098\u0004J\u001c\u0010\u009b\u0004\u001a\u00030\u009a\u00042\u0007\u0010\u001e\u001a\u00030\u0099\u0004H\u0007¢\u0006\u0006\b\u009b\u0004\u0010\u009c\u0004J\u001c\u0010\u009f\u0004\u001a\u00030\u009e\u00042\u0007\u0010\u001e\u001a\u00030\u009d\u0004H\u0007¢\u0006\u0006\b\u009f\u0004\u0010 \u0004J/\u0010¤\u0004\u001a\u00030£\u00042\b\u0010¢\u0004\u001a\u00030¡\u00042\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0090\u0001\u001a\u00030\u008f\u0001H\u0007¢\u0006\u0006\b¤\u0004\u0010¥\u0004J\u001c\u0010¨\u0004\u001a\u00030§\u00042\u0007\u0010\u001e\u001a\u00030¦\u0004H\u0007¢\u0006\u0006\b¨\u0004\u0010©\u0004J\u001c\u0010¬\u0004\u001a\u00030«\u00042\u0007\u0010\u001e\u001a\u00030ª\u0004H\u0007¢\u0006\u0006\b¬\u0004\u0010\u00ad\u0004J\u001b\u0010¯\u0004\u001a\u00030®\u00042\u0006\u00102\u001a\u00020\u0006H\u0007¢\u0006\u0006\b¯\u0004\u0010°\u0004J\u001c\u0010³\u0004\u001a\u00030²\u00042\u0007\u0010\u001e\u001a\u00030±\u0004H\u0007¢\u0006\u0006\b³\u0004\u0010´\u0004J\u0013\u0010¶\u0004\u001a\u00030µ\u0004H\u0007¢\u0006\u0006\b¶\u0004\u0010·\u0004J\u001c\u0010º\u0004\u001a\u00030¹\u00042\u0007\u0010\u001e\u001a\u00030¸\u0004H\u0007¢\u0006\u0006\bº\u0004\u0010»\u0004J\u001d\u0010¿\u0004\u001a\u00030¾\u00042\b\u0010½\u0004\u001a\u00030¼\u0004H\u0007¢\u0006\u0006\b¿\u0004\u0010À\u0004J\u001c\u0010Ã\u0004\u001a\u00030Â\u00042\u0007\u0010\u001e\u001a\u00030Á\u0004H\u0007¢\u0006\u0006\bÃ\u0004\u0010Ä\u0004J\u001c\u0010Ç\u0004\u001a\u00030Æ\u00042\u0007\u0010\u001e\u001a\u00030Å\u0004H\u0007¢\u0006\u0006\bÇ\u0004\u0010È\u0004J\u001c\u0010Ë\u0004\u001a\u00030Ê\u00042\u0007\u0010\u001e\u001a\u00030É\u0004H\u0007¢\u0006\u0006\bË\u0004\u0010Ì\u0004J\u001c\u0010Ï\u0004\u001a\u00030Î\u00042\u0007\u0010\u001e\u001a\u00030Í\u0004H\u0007¢\u0006\u0006\bÏ\u0004\u0010Ð\u0004J\u0013\u0010Ò\u0004\u001a\u00030Ñ\u0004H\u0007¢\u0006\u0006\bÒ\u0004\u0010Ó\u0004J\u001b\u0010Õ\u0004\u001a\u00030Ô\u00042\u0006\u00102\u001a\u00020\u0006H\u0007¢\u0006\u0006\bÕ\u0004\u0010Ö\u0004J\u001b\u0010×\u0004\u001a\u00030¬\u00032\u0006\u00102\u001a\u00020\u0006H\u0007¢\u0006\u0006\b×\u0004\u0010Ø\u0004J\u001c\u0010Û\u0004\u001a\u00030Ú\u00042\u0007\u0010\u001e\u001a\u00030Ù\u0004H\u0007¢\u0006\u0006\bÛ\u0004\u0010Ü\u0004J\u001c\u0010ß\u0004\u001a\u00030Þ\u00042\u0007\u0010\u001e\u001a\u00030Ý\u0004H\u0007¢\u0006\u0006\bß\u0004\u0010à\u0004J\u001c\u0010ã\u0004\u001a\u00030â\u00042\u0007\u0010\u001e\u001a\u00030á\u0004H\u0007¢\u0006\u0006\bã\u0004\u0010ä\u0004J\u001c\u0010ç\u0004\u001a\u00030æ\u00042\u0007\u0010\u001e\u001a\u00030å\u0004H\u0007¢\u0006\u0006\bç\u0004\u0010è\u0004J\u001c\u0010ë\u0004\u001a\u00030ê\u00042\u0007\u0010\u001e\u001a\u00030é\u0004H\u0007¢\u0006\u0006\bë\u0004\u0010ì\u0004J\u001c\u0010ï\u0004\u001a\u00030î\u00042\u0007\u0010\u001e\u001a\u00030í\u0004H\u0007¢\u0006\u0006\bï\u0004\u0010ð\u0004J\u001b\u0010ò\u0004\u001a\u00020\u00122\u0007\u0010\u001e\u001a\u00030ñ\u0004H\u0007¢\u0006\u0006\bò\u0004\u0010ó\u0004J\u001c\u0010ö\u0004\u001a\u00030õ\u00042\u0007\u0010\u001e\u001a\u00030ô\u0004H\u0007¢\u0006\u0006\bö\u0004\u0010÷\u0004J\u001c\u0010ü\u0004\u001a\u00030ù\u00042\u0007\u0010\u001e\u001a\u00030ø\u0004H\u0001¢\u0006\u0006\bú\u0004\u0010û\u0004J\u001c\u0010\u0081\u0005\u001a\u00030þ\u00042\u0007\u0010\u001e\u001a\u00030ý\u0004H\u0001¢\u0006\u0006\bÿ\u0004\u0010\u0080\u0005J\u001c\u0010\u0084\u0005\u001a\u00030\u0083\u00052\u0007\u0010\u001e\u001a\u00030\u0082\u0005H\u0007¢\u0006\u0006\b\u0084\u0005\u0010\u0085\u0005J\u001d\u0010\u008b\u0005\u001a\u00030\u0088\u00052\b\u0010\u0087\u0005\u001a\u00030\u0086\u0005H\u0001¢\u0006\u0006\b\u0089\u0005\u0010\u008a\u0005J\u001c\u0010\u008e\u0005\u001a\u00030\u008d\u00052\u0007\u0010\u001e\u001a\u00030\u008c\u0005H\u0007¢\u0006\u0006\b\u008e\u0005\u0010\u008f\u0005J\u0013\u0010\u0091\u0005\u001a\u00030\u0090\u0005H\u0007¢\u0006\u0006\b\u0091\u0005\u0010\u0092\u0005J\u001d\u0010\u0096\u0005\u001a\u00030\u0095\u00052\b\u0010\u0094\u0005\u001a\u00030\u0093\u0005H\u0007¢\u0006\u0006\b\u0096\u0005\u0010\u0097\u0005J9\u0010\u009e\u0005\u001a\u00030\u0093\u00052\b\u0010\u0099\u0005\u001a\u00030\u0098\u00052\b\u0010\u009b\u0005\u001a\u00030\u009a\u00052\b\u0010\u009d\u0005\u001a\u00030\u009c\u00052\u0006\u00107\u001a\u000206H\u0007¢\u0006\u0006\b\u009e\u0005\u0010\u009f\u0005J\u001d\u0010£\u0005\u001a\u00030¢\u00052\b\u0010¡\u0005\u001a\u00030 \u0005H\u0007¢\u0006\u0006\b£\u0005\u0010¤\u0005J2\u0010§\u0005\u001a\u00030¦\u00052\b\u0010\u0099\u0005\u001a\u00030\u0098\u00052\b\u0010\u009b\u0005\u001a\u00030\u009a\u00052\t\b\u0001\u0010¥\u0005\u001a\u00020\u000fH\u0007¢\u0006\u0006\b§\u0005\u0010¨\u0005J\u001d\u0010¬\u0005\u001a\u00030«\u00052\b\u0010ª\u0005\u001a\u00030©\u0005H\u0007¢\u0006\u0006\b¬\u0005\u0010\u00ad\u0005J\u001c\u0010°\u0005\u001a\u00030¯\u00052\u0007\u0010\u001e\u001a\u00030®\u0005H\u0007¢\u0006\u0006\b°\u0005\u0010±\u0005J\u001c\u0010´\u0005\u001a\u00030³\u00052\u0007\u0010\u001e\u001a\u00030²\u0005H\u0007¢\u0006\u0006\b´\u0005\u0010µ\u0005J\u0013\u0010·\u0005\u001a\u00030¶\u0005H\u0007¢\u0006\u0006\b·\u0005\u0010¸\u0005J\u0013\u0010º\u0005\u001a\u00030¹\u0005H\u0007¢\u0006\u0006\bº\u0005\u0010»\u0005J\u001c\u0010¾\u0005\u001a\u00030½\u00052\u0007\u0010\u001e\u001a\u00030¼\u0005H\u0007¢\u0006\u0006\b¾\u0005\u0010¿\u0005J\u0013\u0010Á\u0005\u001a\u00030À\u0005H\u0007¢\u0006\u0006\bÁ\u0005\u0010Â\u0005J\u001d\u0010Æ\u0005\u001a\u00030Å\u00052\b\u0010Ä\u0005\u001a\u00030Ã\u0005H\u0007¢\u0006\u0006\bÆ\u0005\u0010Ç\u0005J\u0013\u0010É\u0005\u001a\u00030È\u0005H\u0007¢\u0006\u0006\bÉ\u0005\u0010Ê\u0005J\u001c\u0010Í\u0005\u001a\u00030Ì\u00052\u0007\u0010\u001e\u001a\u00030Ë\u0005H\u0007¢\u0006\u0006\bÍ\u0005\u0010Î\u0005J\u001c\u0010Ñ\u0005\u001a\u00030Ð\u00052\u0007\u0010\u001e\u001a\u00030Ï\u0005H\u0007¢\u0006\u0006\bÑ\u0005\u0010Ò\u0005J\u001c\u0010Õ\u0005\u001a\u00030Ô\u00052\u0007\u0010\u001e\u001a\u00030Ó\u0005H\u0007¢\u0006\u0006\bÕ\u0005\u0010Ö\u0005J\u001d\u0010Ú\u0005\u001a\u00030Ù\u00052\b\u0010Ø\u0005\u001a\u00030×\u0005H\u0007¢\u0006\u0006\bÚ\u0005\u0010Û\u0005J\u001c\u0010Þ\u0005\u001a\u00030Ý\u00052\u0007\u0010\u001e\u001a\u00030Ü\u0005H\u0007¢\u0006\u0006\bÞ\u0005\u0010ß\u0005J\u001c\u0010â\u0005\u001a\u00030á\u00052\u0007\u0010\u001e\u001a\u00030à\u0005H\u0007¢\u0006\u0006\bâ\u0005\u0010ã\u0005J\u001c\u0010æ\u0005\u001a\u00030å\u00052\u0007\u0010\u001e\u001a\u00030ä\u0005H\u0007¢\u0006\u0006\bæ\u0005\u0010ç\u0005J\u001d\u0010ë\u0005\u001a\u00030ê\u00052\b\u0010é\u0005\u001a\u00030è\u0005H\u0007¢\u0006\u0006\bë\u0005\u0010ì\u0005J\u001d\u0010ð\u0005\u001a\u00030ï\u00052\b\u0010î\u0005\u001a\u00030í\u0005H\u0007¢\u0006\u0006\bð\u0005\u0010ñ\u0005J&\u0010ô\u0005\u001a\u00030ó\u00052\u0007\u0010ò\u0005\u001a\u00020\u00142\b\u0010\u0093\u0001\u001a\u00030\u0092\u0001H\u0007¢\u0006\u0006\bô\u0005\u0010õ\u0005J\u001c\u0010ø\u0005\u001a\u00030÷\u00052\u0007\u0010\u001e\u001a\u00030ö\u0005H\u0007¢\u0006\u0006\bø\u0005\u0010ù\u0005J\u0013\u0010û\u0005\u001a\u00030ú\u0005H\u0007¢\u0006\u0006\bû\u0005\u0010ü\u0005J\u0013\u0010þ\u0005\u001a\u00030ý\u0005H\u0007¢\u0006\u0006\bþ\u0005\u0010ÿ\u0005J&\u0010\u0080\u0006\u001a\u00030è\u00052\b\u0010\u009b\u0005\u001a\u00030ý\u00052\u0007\u0010ò\u0005\u001a\u00020\u0014H\u0007¢\u0006\u0006\b\u0080\u0006\u0010\u0081\u0006J\u001d\u0010\u0083\u0006\u001a\u00030\u0082\u00062\b\u0010\u009b\u0005\u001a\u00030ý\u0005H\u0007¢\u0006\u0006\b\u0083\u0006\u0010\u0084\u0006J\u001c\u0010\u0087\u0006\u001a\u00030\u0086\u00062\u0007\u0010\u001e\u001a\u00030\u0085\u0006H\u0007¢\u0006\u0006\b\u0087\u0006\u0010\u0088\u0006J\u001c\u0010\u008d\u0006\u001a\u00030\u008a\u00062\u0007\u0010\u001e\u001a\u00030\u0089\u0006H\u0001¢\u0006\u0006\b\u008b\u0006\u0010\u008c\u0006J\u001a\u0010\u008e\u0006\u001a\u00020\u000f2\u0006\u00107\u001a\u000206H\u0007¢\u0006\u0006\b\u008e\u0006\u0010\u008f\u0006J\u001c\u0010\u0092\u0006\u001a\u00030\u0091\u00062\u0007\u0010\u001e\u001a\u00030\u0090\u0006H\u0007¢\u0006\u0006\b\u0092\u0006\u0010\u0093\u0006J&\u0010\u0096\u0006\u001a\u00030\u0095\u00062\b\u0010\u0094\u0006\u001a\u00030\u008a\u00062\u0007\u0010ò\u0005\u001a\u00020\u0014H\u0007¢\u0006\u0006\b\u0096\u0006\u0010\u0097\u0006J\u001c\u0010\u009a\u0006\u001a\u00030\u0099\u00062\u0007\u0010\u001e\u001a\u00030\u0098\u0006H\u0007¢\u0006\u0006\b\u009a\u0006\u0010\u009b\u0006J\u001c\u0010\u009e\u0006\u001a\u00030\u009d\u00062\u0007\u0010\u001e\u001a\u00030\u009c\u0006H\u0007¢\u0006\u0006\b\u009e\u0006\u0010\u009f\u0006R,\u0010£\u0006\u001a\n\u0012\u0005\u0012\u00030\u0083\u00010\u0082\u0001*\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b \u0006\u0010¡\u0006\u001a\u0006\b¢\u0006\u0010\u0085\u0001¨\u0006¤\u0006"}, m122960d2 = {"Lcom/expedia/bookings/dagger/AppModule;", "", "<init>", "()V", "Landroid/app/Application;", "application", "Landroid/content/Context;", "provideApplicationContext", "(Landroid/app/Application;)Landroid/content/Context;", "Lvt3/e;", "Lcom/expedia/bookings/utils/AppEvent;", "provideAppEventSubject", "()Lvt3/e;", "Lvt3/b;", "", "", "provideActionContextSubject", "()Lvt3/b;", "Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavLobProvider;", "lobProvider", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/globalnav/GlobalNavHeaderFactory;", "provideGlobalNavHeaderFactory", "(Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavLobProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)Lcom/expedia/bookings/androidcommon/globalnav/GlobalNavHeaderFactory;", "Lcom/expedia/bookings/androidcommon/stories/StoriesCacheImpl;", "impl", "Lcom/expedia/bookings/androidcommon/stories/StoriesCache;", "provideStoriesCache", "(Lcom/expedia/bookings/androidcommon/stories/StoriesCacheImpl;)Lcom/expedia/bookings/androidcommon/stories/StoriesCache;", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifierGsonParserInterface;", "provideItinIdentifierGsonParser", "()Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifierGsonParserInterface;", "Lcom/expedia/bookings/utils/time/LocaleBasedDateFormatter;", "provideLocaleBasedDateFormatter", "()Lcom/expedia/bookings/utils/time/LocaleBasedDateFormatter;", "Lcom/expedia/bookings/notification/NotificationBuilder;", "provideNotificationBuilder", "()Lcom/expedia/bookings/notification/NotificationBuilder;", "Lcom/expedia/bookings/utils/NotificationTrackingUtils;", "provideNotificationTrackingUtils", "()Lcom/expedia/bookings/utils/NotificationTrackingUtils;", "Lcom/expedia/bookings/tracking/SignInTrackingImpl;", "Lcom/expedia/account/tracking/SignInTracking;", "signInTracking", "(Lcom/expedia/bookings/tracking/SignInTrackingImpl;)Lcom/expedia/account/tracking/SignInTracking;", "context", "Lcom/expedia/bookings/utils/DateFormatSource;", "providesDateSource", "(Landroid/content/Context;)Lcom/expedia/bookings/utils/DateFormatSource;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Lcom/expedia/bookings/utils/CurrentDomainSource;", "provideCurrentDomainSource", "(Lcom/expedia/bookings/server/EndpointProviderInterface;)Lcom/expedia/bookings/utils/CurrentDomainSource;", "Lcom/expedia/bookings/itin/utils/ChatBotWebViewLauncherImpl;", "Lcom/expedia/bookings/androidcommon/utils/ChatBotWebViewLauncher;", "provideChatBotWebViewLauncher", "(Lcom/expedia/bookings/itin/utils/ChatBotWebViewLauncherImpl;)Lcom/expedia/bookings/androidcommon/utils/ChatBotWebViewLauncher;", "Lcom/expedia/bookings/launch/BadgeHelperImpl;", "Lcom/expedia/bookings/launch/BadgeHelper;", "provideBadgeHelper", "(Lcom/expedia/bookings/launch/BadgeHelperImpl;)Lcom/expedia/bookings/launch/BadgeHelper;", "Lcom/expedia/bookings/storefront/recommendations/PersonalizedOffersRecommendationBucketingHelperImpl;", "Lcom/expedia/bookings/storefront/recommendations/PersonalizedOffersRecommendationBucketingHelper;", "providePersonalizedOffersRecommendationBucketingHelper", "(Lcom/expedia/bookings/storefront/recommendations/PersonalizedOffersRecommendationBucketingHelperImpl;)Lcom/expedia/bookings/storefront/recommendations/PersonalizedOffersRecommendationBucketingHelper;", "Lcom/expedia/bookings/storefront/categoricalrecommendations/CategoricalRecommendationsItemFactoryImpl;", "Lcom/expedia/bookings/storefront/categoricalrecommendations/CategoricalRecommendationsItemFactory;", "provideCategoricalRecommendationsBucketingHelper", "(Lcom/expedia/bookings/storefront/categoricalrecommendations/CategoricalRecommendationsItemFactoryImpl;)Lcom/expedia/bookings/storefront/categoricalrecommendations/CategoricalRecommendationsItemFactory;", "Lcom/expedia/bookings/storefront/lxactivityrecommendations/LxActivityRecommendationsBucketingHelperImpl;", "Lcom/expedia/bookings/storefront/lxactivityrecommendations/LxActivityRecommendationsBucketingHelper;", "provideLxActivityRecommendationsBucketingHelper", "(Lcom/expedia/bookings/storefront/lxactivityrecommendations/LxActivityRecommendationsBucketingHelperImpl;)Lcom/expedia/bookings/storefront/lxactivityrecommendations/LxActivityRecommendationsBucketingHelper;", "Lcom/expedia/bookings/storefront/common/RecommendationsPlacementIdProviderImpl;", "Lcom/expedia/bookings/storefront/common/RecommendationsPlacementIdProvider;", "provideRecommendationsPlacementIdProvider", "(Lcom/expedia/bookings/storefront/common/RecommendationsPlacementIdProviderImpl;)Lcom/expedia/bookings/storefront/common/RecommendationsPlacementIdProvider;", "Lcom/expedia/bookings/storefront/collections/CollectionsBucketingHelperImpl;", "Lcom/expedia/bookings/storefront/collections/CollectionsBucketingHelper;", "provideCollectionsBucketingHelper", "(Lcom/expedia/bookings/storefront/collections/CollectionsBucketingHelperImpl;)Lcom/expedia/bookings/storefront/collections/CollectionsBucketingHelper;", "Lcom/expedia/bookings/storefront/destinationtravelguide/DestinationTravelGuideItemHelperImpl;", "helperImplementation", "Lcom/expedia/bookings/storefront/destinationtravelguide/DestinationTravelGuideItemHelper;", "provideDestinationTravelGuideItemHelper", "(Lcom/expedia/bookings/storefront/destinationtravelguide/DestinationTravelGuideItemHelperImpl;)Lcom/expedia/bookings/storefront/destinationtravelguide/DestinationTravelGuideItemHelper;", "Lcom/expedia/bookings/data/tnl/TnLMVTValue;", "provideStoriesMVT", "()Lcom/expedia/bookings/data/tnl/TnLMVTValue;", "Lcom/expedia/bookings/utils/DateTimeSourceImpl;", "Lcom/expedia/bookings/utils/DateTimeSource;", "provideDateTimeSource", "(Lcom/expedia/bookings/utils/DateTimeSourceImpl;)Lcom/expedia/bookings/utils/DateTimeSource;", "", "provideSdkVersion", "()I", "Landroid/app/UiModeManager;", "provideUiManager", "(Landroid/content/Context;)Landroid/app/UiModeManager;", "Lcom/expedia/bookings/utils/intent/IntentFactoryImpl;", "imp", "Lcom/expedia/bookings/utils/intent/IntentFactory;", "providesIntentFactory", "(Lcom/expedia/bookings/utils/intent/IntentFactoryImpl;)Lcom/expedia/bookings/utils/intent/IntentFactory;", "Lcom/expedia/bookings/utils/IToaster;", "provideToaster", "(Landroid/content/Context;)Lcom/expedia/bookings/utils/IToaster;", "Lcom/expedia/bookings/utils/SystemPropertyReader;", "provideSystemPropertyReader", "()Lcom/expedia/bookings/utils/SystemPropertyReader;", "systemPropertyReader", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentRefreshHelper;", "deviceUserAgentIdRefreshHelper", "Landroid/content/SharedPreferences;", "sharedPrefs", "Lxv3/o0;", "ioScope", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "provideDeviceUserAgentIdProvider", "(Lcom/expedia/bookings/utils/SystemPropertyReader;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentRefreshHelper;Landroid/content/SharedPreferences;Lxv3/o0;)Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "persistenceProvider", "provideDeviceUserAgentRefreshHelper", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;)Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentRefreshHelper;", "Le4/e;", "Lh4/d;", "providesDataStore", "(Landroid/content/Context;)Le4/e;", "Lcom/expedia/bookings/storefront/searchentry/GlobalNavActionHandlerImpl;", "Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavActionHandler;", "providesGlobalNavActionHandler", "(Lcom/expedia/bookings/storefront/searchentry/GlobalNavActionHandlerImpl;)Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavActionHandler;", "Lcom/expedia/bookings/itin/tripstore/utils/TripSyncStateModel;", "providesTripSyncStateModel", "()Lcom/expedia/bookings/itin/tripstore/utils/TripSyncStateModel;", "Lcom/expedia/bookings/data/pos/PointOfSaleProvider;", "pointOfSaleProvider", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "(Lcom/expedia/bookings/data/pos/PointOfSaleProvider;)Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "provideBaseUserStateManager", "(Lcom/expedia/account/user/IUserStateManager;)Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "Lcom/expedia/bookings/utils/EGAccountIDProvider;", "Lcom/expedia/bookings/utils/EGAccountIDSource;", "provideEGAccountIDSource", "(Lcom/expedia/bookings/utils/EGAccountIDProvider;)Lcom/expedia/bookings/utils/EGAccountIDSource;", "Lcom/expedia/bookings/utils/AppLocaleProvider;", "Lcom/expedia/bookings/utils/AppLocaleSource;", "provideAppLocaleSource", "(Lcom/expedia/bookings/utils/AppLocaleProvider;)Lcom/expedia/bookings/utils/AppLocaleSource;", "Lcom/expedia/bookings/launch/signin/SignInLauncherImpl;", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "provideSignInLauncher", "(Lcom/expedia/bookings/launch/signin/SignInLauncherImpl;)Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "Lcom/expedia/bookings/creditcard/utils/OKCCApplicationWebViewLauncherImpl;", "Lyk0/k;", "providesOKCCApplicationWebViewLauncher", "(Lcom/expedia/bookings/creditcard/utils/OKCCApplicationWebViewLauncherImpl;)Lyk0/k;", "Lcom/expedia/hotels/utils/IHotelSWPAvailabilityProvider;", "provideHotelSWPAvailabilityProvider", "(Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)Lcom/expedia/hotels/utils/IHotelSWPAvailabilityProvider;", "Lcom/expedia/bookings/utils/LocalDateTimeSource;", "provideLocalDateTimeSource", "()Lcom/expedia/bookings/utils/LocalDateTimeSource;", "localDateTimeSource", "Lcom/expedia/hotels/utils/PostMidnightBookingSource;", "providePostMidnightBookingSource", "(Lcom/expedia/bookings/utils/LocalDateTimeSource;)Lcom/expedia/hotels/utils/PostMidnightBookingSource;", "postMidnightBookingSource", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "provideHotelCalendarRules", "(Lcom/expedia/hotels/utils/PostMidnightBookingSource;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "Lcom/expedia/bookings/utils/navigation/HotelNavUtils;", "navUtils", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "hotelLauncher", "(Lcom/expedia/bookings/utils/navigation/HotelNavUtils;)Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "Lcom/expedia/bookings/utils/navigation/SDUISearchFormRouterImpl;", "router", "Lcom/expedia/bookings/utils/navigation/SDUISearchFormRouter;", "sDUISearchFormRouter", "(Lcom/expedia/bookings/utils/navigation/SDUISearchFormRouterImpl;)Lcom/expedia/bookings/utils/navigation/SDUISearchFormRouter;", "Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;", "provideFeatureConfiguration", "()Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;", "Lcom/expedia/account/user/ProductFlavourUserConfig;", "provideProductFlavourUserConfig", "()Lcom/expedia/account/user/ProductFlavourUserConfig;", "baseFeatureConfiguration", "Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", "provideBaseFeatureConfigurationInterface", "(Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;)Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", "provideProductFlavourFeatureConfigInterface", "(Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;)Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/bookings/platformfeatures/data/utils/LocaleProvider;", "provideLocale", "()Lcom/expedia/bookings/platformfeatures/data/utils/LocaleProvider;", "uniquePersistenceProvider", "Lcom/expedia/bookings/androidcommon/utils/AppLifecycleMutator;", "provideAppLifecycleMutator", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;)Lcom/expedia/bookings/androidcommon/utils/AppLifecycleMutator;", "Lcom/expedia/bookings/data/HotelMediaProvider;", "hotelMediaProvider", "Lcom/expedia/bookings/data/HotelMediaSource;", "provideHotelMediaSource", "(Lcom/expedia/bookings/data/HotelMediaProvider;)Lcom/expedia/bookings/data/HotelMediaSource;", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalDataParserImpl;", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalDataParser;", "providesLastActivitySignalDataParser", "(Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalDataParserImpl;)Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalDataParser;", "Lcom/expedia/bookings/data/sdui/trips/RecentSearchesCarouselDataParserImpl;", "Lcom/expedia/bookings/data/sdui/trips/RecentSearchesCarouselDataParser;", "providesRecentSearchDataParser", "(Lcom/expedia/bookings/data/sdui/trips/RecentSearchesCarouselDataParserImpl;)Lcom/expedia/bookings/data/sdui/trips/RecentSearchesCarouselDataParser;", "Lcom/expedia/bookings/storefront/mojo/MojoQueryDataParserImpl;", "Lcom/expedia/bookings/storefront/mojo/MojoQueryDataParser;", "providesMojoDataParser", "(Lcom/expedia/bookings/storefront/mojo/MojoQueryDataParserImpl;)Lcom/expedia/bookings/storefront/mojo/MojoQueryDataParser;", "Lcom/expedia/bookings/storefront/mojo/mojofactory/SDUIMojoDataFactoryImpl;", "Lcom/expedia/bookings/storefront/mojo/mojofactory/SDUIMojoDataFactory;", "providesSDUIMojoData", "(Lcom/expedia/bookings/storefront/mojo/mojofactory/SDUIMojoDataFactoryImpl;)Lcom/expedia/bookings/storefront/mojo/mojofactory/SDUIMojoDataFactory;", "Lij3/s;", "providesObjectMapper", "()Lij3/s;", "objectMapper", "Lcom/expedia/bookings/storefront/mojo/MojoCustomDeserializer;", "providesMojoCustomDeserializer", "(Lij3/s;)Lcom/expedia/bookings/storefront/mojo/MojoCustomDeserializer;", "mojoCustomDeserializer", "providesMojoObjectMapper", "(Lcom/expedia/bookings/storefront/mojo/MojoCustomDeserializer;)Lij3/s;", "Lcom/expedia/bookings/itin/tripstore/utils/TripsFeatureEligibilityCheckerImpl;", "Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;", "provideTripsFeatureEligibilityChecker", "(Lcom/expedia/bookings/itin/tripstore/utils/TripsFeatureEligibilityCheckerImpl;)Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;", "Lcom/expedia/bookings/itin/helpers/FindTripFolderHelperImpl;", "Lcom/expedia/bookings/itin/helpers/FindTripFolderHelper;", "provideFindTripFolderHelper", "(Lcom/expedia/bookings/itin/helpers/FindTripFolderHelperImpl;)Lcom/expedia/bookings/itin/helpers/FindTripFolderHelper;", "Lcom/expedia/bookings/tracking/AppAnalyticsFactoryImpl;", "Lcom/expedia/analytics/legacy/omnitureData/AppAnalyticsFactory;", "provideAppAnalyticsFactory", "(Lcom/expedia/bookings/tracking/AppAnalyticsFactoryImpl;)Lcom/expedia/analytics/legacy/omnitureData/AppAnalyticsFactory;", "Lcom/expedia/bookings/itin/utils/EGWebViewLauncherImpl;", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "provideEGWebViewLauncher", "(Lcom/expedia/bookings/itin/utils/EGWebViewLauncherImpl;)Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "provideUserState", "(Lcom/expedia/account/user/IUserStateManager;)Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/bookings/platformfeatures/user/UserSignOutManager;", "provideUserSignOutManager", "(Lcom/expedia/account/user/IUserStateManager;)Lcom/expedia/bookings/platformfeatures/user/UserSignOutManager;", "Lcom/expedia/bookings/itin/utils/PrivateDataUtil;", "providePrivateDataUtil", "(Landroid/content/Context;)Lcom/expedia/bookings/itin/utils/PrivateDataUtil;", "Lcom/google/gson/e;", "provideGson", "()Lcom/google/gson/e;", "provideGsonWithLocalDateAdapter", "swpAvailabilityProvider", "calendarRules", "Lcom/expedia/hotels/deeplink/HotelIntentBuilder;", "provideHotelIntentBuilder", "(Landroid/content/Context;Lcom/expedia/hotels/utils/IHotelSWPAvailabilityProvider;Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)Lcom/expedia/hotels/deeplink/HotelIntentBuilder;", "Lcom/expedia/bookings/activity/SatelliteRemoteFeatureResolver;", "Lcom/expedia/bookings/features/FeatureSource;", "provideFeatureSource", "(Lcom/expedia/bookings/activity/SatelliteRemoteFeatureResolver;)Lcom/expedia/bookings/features/FeatureSource;", "Lcom/expedia/bookings/launch/referral/RAFProvider;", "Lcom/expedia/bookings/di/RAFProviderSource;", "provideRAFProvider", "(Lcom/expedia/bookings/launch/referral/RAFProvider;)Lcom/expedia/bookings/di/RAFProviderSource;", "Lcom/expedia/bookings/launch/incentives/IncentivesProvider;", "Lcom/expedia/bookings/di/IncentiveProviderSource;", "provideIncentivesProvider", "(Lcom/expedia/bookings/launch/incentives/IncentivesProvider;)Lcom/expedia/bookings/di/IncentiveProviderSource;", "Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;", "providesNoOpAccountRefresher", "()Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "providePosInfoProvider", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "Lcom/expedia/bookings/presenter/PresenterStateListenerImp;", "presenterStateListenerImp", "Lcom/expedia/bookings/androidcommon/presenter/PresenterStateListener;", "providePresenterStateListener", "(Lcom/expedia/bookings/presenter/PresenterStateListenerImp;)Lcom/expedia/bookings/androidcommon/presenter/PresenterStateListener;", "appLifecycleMutator", "Lcom/expedia/bookings/utils/PointOfSaleHelper;", "providePointOfSaleHelper", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/utils/AppLifecycleMutator;)Lcom/expedia/bookings/utils/PointOfSaleHelper;", "Lcom/expedia/bookings/tracking/AdImpressionTrackingImpl;", "adImpressionTracking", "Lcom/expedia/analytics/legacy/AdImpressionTracking;", "provideAdImpressionTracking", "(Lcom/expedia/bookings/tracking/AdImpressionTrackingImpl;)Lcom/expedia/analytics/legacy/AdImpressionTracking;", "Lcom/expedia/bookings/dates/DateRangeFormatter;", "provideDateRangeFormatter", "(Landroid/content/Context;)Lcom/expedia/bookings/dates/DateRangeFormatter;", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "provideAppTestingStateSource", "()Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "Lcom/expedia/hotels/utils/CameraUpdateSource;", "provideCameraUpdateSource", "()Lcom/expedia/hotels/utils/CameraUpdateSource;", "Lcom/expedia/bookings/androidcommon/utils/AnimationAnimatorSource;", "provideAnimationAnimatorSource", "()Lcom/expedia/bookings/androidcommon/utils/AnimationAnimatorSource;", "Lcom/expedia/util/SystemTimeSource;", "provideSystemTimeSource", "()Lcom/expedia/util/SystemTimeSource;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarDateSource;", "calendarDateSource", "Lcom/expedia/hotels/utils/HotelCalendarDirections;", "provideHotelCalendarDirections", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/calendar/CalendarDateSource;Lcom/expedia/bookings/utils/LocalDateTimeSource;)Lcom/expedia/hotels/utils/HotelCalendarDirections;", "Lcom/expedia/bookings/tracking/AppReviewTrackingImpl;", "appReviewTracking", "Lcom/expedia/bookings/androidcommon/tracking/AppReviewTracking;", "provideAppReviewTracking", "(Lcom/expedia/bookings/tracking/AppReviewTrackingImpl;)Lcom/expedia/bookings/androidcommon/tracking/AppReviewTracking;", "Lcom/expedia/bookings/androidcommon/inappreview/InAppReviewFactoryImpl;", "inAppReviewFactory", "Lcom/expedia/bookings/androidcommon/inappreview/InAppReviewFactory;", "provideInAppReviewFactory", "(Lcom/expedia/bookings/androidcommon/inappreview/InAppReviewFactoryImpl;)Lcom/expedia/bookings/androidcommon/inappreview/InAppReviewFactory;", "Lcom/expedia/bookings/tracking/InAppReviewTrackingImpl;", "inAppReviewTracking", "Lcom/expedia/bookings/androidcommon/tracking/InAppReviewTracking;", "providesInAppReviewTracking", "(Lcom/expedia/bookings/tracking/InAppReviewTrackingImpl;)Lcom/expedia/bookings/androidcommon/tracking/InAppReviewTracking;", "Lcom/expedia/bookings/launch/directword/DirectWordLauncher;", "directWordLauncher", "Lcom/expedia/bookings/androidcommon/inappreview/RedirectNegativeFeedbackDirectWordLauncher;", "providesDirectWordLauncher", "(Lcom/expedia/bookings/launch/directword/DirectWordLauncher;)Lcom/expedia/bookings/androidcommon/inappreview/RedirectNegativeFeedbackDirectWordLauncher;", "Lcom/expedia/bookings/tracking/RedirectNegativeFeedbackTrackingImpl;", "redirectNegativeFeedbackTracking", "Lcom/expedia/bookings/androidcommon/tracking/RedirectNegativeFeedbackTracking;", "providesRedirectNegativeFeedbackTracking", "(Lcom/expedia/bookings/tracking/RedirectNegativeFeedbackTrackingImpl;)Lcom/expedia/bookings/androidcommon/tracking/RedirectNegativeFeedbackTracking;", "Lcom/expedia/bookings/tracking/ReferAFriendTrackingImpl;", "referAFriendTracking", "Lcom/expedia/bookings/androidcommon/tracking/ReferAFriendTracking;", "providesReferAFriendTracking", "(Lcom/expedia/bookings/tracking/ReferAFriendTrackingImpl;)Lcom/expedia/bookings/androidcommon/tracking/ReferAFriendTracking;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTrackingImpl;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "provideFlightsTracker", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTrackingImpl;)Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "provideUISPrimeTrackingHomePage", "Lcom/expedia/bookings/tracking/BlockingBannerTrackingImpl;", "blockingBannerTracking", "Lcom/expedia/bookings/androidcommon/tracking/BlockingBannerTracking;", "provideBlockingBannerTracking", "(Lcom/expedia/bookings/tracking/BlockingBannerTrackingImpl;)Lcom/expedia/bookings/androidcommon/tracking/BlockingBannerTracking;", "Lcom/expedia/bookings/tracking/ChatGptTrackingImpl;", "chatGptTracking", "Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/ChatGptTracking;", "provideChatGptTracking", "(Lcom/expedia/bookings/tracking/ChatGptTrackingImpl;)Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/ChatGptTracking;", "Ltz2/v;", "aiAgentTracking", "Lhy2/v2;", "provideRomieTracking", "(Ltz2/v;)Lhy2/v2;", "Lcom/expedia/bookings/tracking/TripsTrackingImpl;", "tripsTracking", "Lcom/expedia/bookings/androidcommon/trips/TripsClickStreamTracking;", "provideTripsTracking", "(Lcom/expedia/bookings/tracking/TripsTrackingImpl;)Lcom/expedia/bookings/androidcommon/trips/TripsClickStreamTracking;", "Lcom/expedia/bookings/tracking/ReviewCollectionTrackingImpl;", "reviewCollectionTracking", "Lcom/expedia/bookings/tracking/ReviewCollectionTracking;", "provideReviewsTracking", "(Lcom/expedia/bookings/tracking/ReviewCollectionTrackingImpl;)Lcom/expedia/bookings/tracking/ReviewCollectionTracking;", "Lcom/expedia/bookings/androidcommon/utils/IoUtilsWrapper;", "ioUtils", "Lcom/expedia/bookings/androidcommon/reviews/ReviewSheetControllerFactory;", "providesReviewSheetControllerFactory", "(Lcom/expedia/bookings/androidcommon/utils/IoUtilsWrapper;)Lcom/expedia/bookings/androidcommon/reviews/ReviewSheetControllerFactory;", "getIoUtilsWrapperImpl", "(Landroid/content/Context;)Lcom/expedia/bookings/androidcommon/utils/IoUtilsWrapper;", "Lcom/expedia/hotels/utils/IHotelFavoritesCache;", "provideHotelFavoritesCache", "(Landroid/content/Context;)Lcom/expedia/hotels/utils/IHotelFavoritesCache;", "provideAppVersion", "()Ljava/lang/String;", "Lcom/expedia/bookings/itin/tripstore/utils/TripsHasher;", "tripsHasher", "Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;", "provideWeatherDataJsonFileUtils", "(Landroid/content/Context;Lcom/expedia/bookings/itin/tripstore/utils/TripsHasher;)Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;", "Lcom/expedia/bookings/cookiecleanup/CookieCleanupManagerImpl;", "cookieCleanupManager", "Lcom/expedia/bookings/cookiecleanup/CookieCleanupManager;", "provideCookieCleanupManager", "(Lcom/expedia/bookings/cookiecleanup/CookieCleanupManagerImpl;)Lcom/expedia/bookings/cookiecleanup/CookieCleanupManager;", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactoryImpl;", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "provideViewModelFactory", "(Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactoryImpl;)Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "Lcom/expedia/bookings/tracking/AuthenticationTrackingImpl;", "Lcom/expedia/bookings/tracking/AuthenticationTracking;", "provideAuthenticationTracking", "(Lcom/expedia/bookings/tracking/AuthenticationTrackingImpl;)Lcom/expedia/bookings/tracking/AuthenticationTracking;", "Lcom/expedia/bookings/authrefresh/AuthRefreshErrorEvent;", "event", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "provideAuthRefreshErrorEvent", "(Lcom/expedia/bookings/authrefresh/AuthRefreshErrorEvent;)Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "Lcom/expedia/bookings/authrefresh/SignOutBannerDisplayedEvent;", "provideSignOutBannerDisplayedEvent", "(Lcom/expedia/bookings/authrefresh/SignOutBannerDisplayedEvent;)Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "Lcom/expedia/util/DateFormatProvider;", "provideDateFormatProvider", "(Landroid/content/Context;)Lcom/expedia/util/DateFormatProvider;", "", "provideBuildConfigIsDebugMode", "()Z", "provideActiveABTests", "()Ljava/util/List;", "provideConfigDownloadedSubject", "Lcom/expedia/bookings/platformfeatures/user/AuthRefreshStatus;", "provideAuthRefreshStatusSubject", "Lcom/expedia/analytics/platformentry/PlatformEntryDataCollector;", "platformEntryDataCollector", "Lcom/expedia/bookings/interfaces/ButtonMerchantProvider;", "provideButtonMerchant", "(Landroid/content/Context;Lcom/expedia/analytics/platformentry/PlatformEntryDataCollector;)Lcom/expedia/bookings/interfaces/ButtonMerchantProvider;", "Lcom/expedia/bookings/itin/utils/IUserLoginStateProvider;", "provideUserLoginStateProvider", "(Lcom/expedia/account/user/IUserStateManager;)Lcom/expedia/bookings/itin/utils/IUserLoginStateProvider;", "Lcom/expedia/bookings/launch/referral/FriendReferralLauncherImpl;", "Lcom/expedia/bookings/launch/referral/FriendReferralLauncher;", "provideFriendReferralLauncher", "(Lcom/expedia/bookings/launch/referral/FriendReferralLauncherImpl;)Lcom/expedia/bookings/launch/referral/FriendReferralLauncher;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "provideTripsGson", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)Lcom/google/gson/e;", "Lcom/expedia/bookings/sdui/db/datasource/TripsViewOfflineDataSourceImpl;", "Lcom/expedia/bookings/sdui/db/datasource/TripsViewOfflineDataSource;", "provideTripsViewOfflineDataSource", "(Lcom/expedia/bookings/sdui/db/datasource/TripsViewOfflineDataSourceImpl;)Lcom/expedia/bookings/sdui/db/datasource/TripsViewOfflineDataSource;", "Lcom/expedia/bookings/sdui/repo/SDUITripsViewProviderImpl;", "Lcom/expedia/bookings/sdui/repo/SDUITripsViewProvider;", "provideSDUITripsViewProvider", "(Lcom/expedia/bookings/sdui/repo/SDUITripsViewProviderImpl;)Lcom/expedia/bookings/sdui/repo/SDUITripsViewProvider;", "Lxs3/b;", "compositeDisposable", "()Lxs3/b;", "Lcom/expedia/bookings/utils/BrandNameProvider;", "brandNameProvider", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "provideBrandNameSource", "(Lcom/expedia/bookings/utils/BrandNameProvider;)Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "Lcom/expedia/bookings/profile/ProfileAccountSettingsUtilImpl;", "Lcom/expedia/bookings/profile/ProfileAccountSettingsUtil;", "provideProfileAccountSettingsUtil", "(Lcom/expedia/bookings/profile/ProfileAccountSettingsUtilImpl;)Lcom/expedia/bookings/profile/ProfileAccountSettingsUtil;", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "provideDeepLinkIntentFactory", "()Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "Lcom/expedia/profile/navigation/ProfileDeeplinkIntentFactory;", "provideProfileDeeplinkIntentFactory", "()Lcom/expedia/profile/navigation/ProfileDeeplinkIntentFactory;", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "provideEGTripsAnalyticsLogger", "()Lcom/expedia/bookings/analytics/AnalyticsLogger;", "Lcom/expedia/bookings/data/sdui/SDUIPageLoadAnalyticsFactory;", "provideAnalyticsExtensionProvider", "()Lcom/expedia/bookings/data/sdui/SDUIPageLoadAnalyticsFactory;", "Lcom/expedia/bookings/utils/TrackingInitializedRepo;", "Lcom/expedia/bookings/utils/WaitForTrackingInitialized;", "provideIsTrackingInitialized", "(Lcom/expedia/bookings/utils/TrackingInitializedRepo;)Lcom/expedia/bookings/utils/WaitForTrackingInitialized;", "Lcom/expedia/bookings/utils/NotifyTrackingInitialized;", "provideNotifyTrackingInitialized", "(Lcom/expedia/bookings/utils/TrackingInitializedRepo;)Lcom/expedia/bookings/utils/NotifyTrackingInitialized;", "Lcom/expedia/hotels/infosite/pricebreakdown/PriceDetailData;", "providePriceOptionSelected", "Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "providesNavUtilsRouter", "(Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;)Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "Lcom/expedia/bookings/itin/tripstore/utils/TripFolderOfflineDataSourceImpl;", "Lcom/expedia/bookings/itin/tripstore/utils/TripFolderOfflineDataSource;", "providesTripFolderOfflineDataSource", "(Lcom/expedia/bookings/itin/tripstore/utils/TripFolderOfflineDataSourceImpl;)Lcom/expedia/bookings/itin/tripstore/utils/TripFolderOfflineDataSource;", "Lcom/expedia/bookings/launch/coupon/CouponCardDataItemFactoryImpl;", "Lcom/expedia/bookings/launch/coupon/CouponCardDataItemFactory;", "providesCouponCardViewModelFactory", "(Lcom/expedia/bookings/launch/coupon/CouponCardDataItemFactoryImpl;)Lcom/expedia/bookings/launch/coupon/CouponCardDataItemFactory;", "Lcom/expedia/bookings/utils/BrandSpecificImagesImpl;", "appSpecificImages", "Lcom/expedia/bookings/androidcommon/utils/BrandSpecificImages;", "provideAppSpecificImages", "(Lcom/expedia/bookings/utils/BrandSpecificImagesImpl;)Lcom/expedia/bookings/androidcommon/utils/BrandSpecificImages;", "Lvt3/a;", "Lmd0/ef2;", "provideNotificationOptionalContextSubject", "()Lvt3/a;", "Lcom/expedia/bookings/tracking/ShoppingCustomerNotificationTracking;", "notificationTracking", "notificationOptionalContextSubject", "Lcom/expedia/bookings/services/NotificationSpinnerService;", "notificationSpinnerService", "gson", "Lkotlin/Function1;", "Lbg/a;", "Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetViewModel;", "provideUDSBannerWidgetViewModelFactory", "(Lcom/expedia/bookings/tracking/ShoppingCustomerNotificationTracking;Lvt3/a;Lcom/expedia/bookings/services/NotificationSpinnerService;Lcom/google/gson/e;)Lkotlin/jvm/functions/Function1;", "Lcom/expedia/shopping/flights/search/flightSuggestion/vm/FlightSuggestionVMProviderImpl;", "Lcom/expedia/bookings/androidcommon/search/suggestion/FlightSuggestionVMProvider;", "provideFlightsSuggestionVMProvider", "(Lcom/expedia/shopping/flights/search/flightSuggestion/vm/FlightSuggestionVMProviderImpl;)Lcom/expedia/bookings/androidcommon/search/suggestion/FlightSuggestionVMProvider;", "Lcom/expedia/search/suggestion/SearchSuggestionVMProviderImpl;", "Lcom/expedia/search/suggestion/SearchSuggestionVMProvider;", "provideSearchSuggestionVMProvider", "(Lcom/expedia/search/suggestion/SearchSuggestionVMProviderImpl;)Lcom/expedia/search/suggestion/SearchSuggestionVMProvider;", "Lkotlin/Function0;", "Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "provideHotelSuggestionViewModelFactory", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)Lkotlin/jvm/functions/Function0;", "Lcom/expedia/bookings/analytics/tracking/helpers/ParentViewProviderImpl;", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "provideParentViewProvider", "(Lcom/expedia/bookings/analytics/tracking/helpers/ParentViewProviderImpl;)Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactoryImpl;", "Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;", "provideUDSDatePickerFactory", "(Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactoryImpl;)Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;", "Lcom/expedia/bookings/utils/navigation/CruiseNavUtils;", "cruiseNavUtils", "Lcom/expedia/bookings/androidcommon/navigation/CruiseLauncher;", "provideCruiseLauncher", "(Lcom/expedia/bookings/utils/navigation/CruiseNavUtils;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)Lcom/expedia/bookings/androidcommon/navigation/CruiseLauncher;", "Lcom/expedia/bookings/services/chatbot/ChatBotAvailabilityCheckerImpl;", "Lcom/expedia/bookings/services/chatbot/ChatBotAvailabilityChecker;", "provideChatBotAvailabilityChecker", "(Lcom/expedia/bookings/services/chatbot/ChatBotAvailabilityCheckerImpl;)Lcom/expedia/bookings/services/chatbot/ChatBotAvailabilityChecker;", "Lcom/expedia/bookings/androidcommon/trips/TripPlanningFeatureHandlerImpl;", "Lcom/expedia/bookings/androidcommon/trips/TripPlanningFeatureHandler;", "provideTripPlanningFeatureEvaluator", "(Lcom/expedia/bookings/androidcommon/trips/TripPlanningFeatureHandlerImpl;)Lcom/expedia/bookings/androidcommon/trips/TripPlanningFeatureHandler;", "Lcom/expedia/bookings/utils/AnimationSource;", "provideAnimationSource", "(Landroid/content/Context;)Lcom/expedia/bookings/utils/AnimationSource;", "Lcom/expedia/bookings/sharedui/BEXExperienceApiProvider;", "Ltz2/n;", "provideExperienceApiProvider", "(Lcom/expedia/bookings/sharedui/BEXExperienceApiProvider;)Ltz2/n;", "Lhz2/e;", "provideSharedUI", "()Lhz2/e;", "Lcom/expedia/profile/flightpreferences/TypeaheadViewModelImpl;", "Li33/x0;", "provideTypeaheadViewModelImpl", "(Lcom/expedia/profile/flightpreferences/TypeaheadViewModelImpl;)Li33/x0;", "Lcom/expedia/hotels/tracking/GoogleSuggestionTracking;", "googleSuggestionTracking", "Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/IGoogleSuggestionTracking;", "provideGoogleSuggestionTracking", "(Lcom/expedia/hotels/tracking/GoogleSuggestionTracking;)Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/IGoogleSuggestionTracking;", "Lcom/expedia/hotels/tracking/HotelCalendarTracking;", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "provideHotelCalenderTracking", "(Lcom/expedia/hotels/tracking/HotelCalendarTracking;)Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "Lcom/expedia/bookings/hotel/HotelInfositeSharePreviewHelperImpl;", "Lcom/expedia/bookings/hotel/HotelInfositeSharePreviewHelper;", "provideHotelInfositeSharePreviewHelper", "(Lcom/expedia/bookings/hotel/HotelInfositeSharePreviewHelperImpl;)Lcom/expedia/bookings/hotel/HotelInfositeSharePreviewHelper;", "Lcom/expedia/bookings/growth/utils/ShareLogHelperImpl;", "Lcom/expedia/bookings/androidcommon/growth/ShareLogHelper;", "provideShareLogHelper", "(Lcom/expedia/bookings/growth/utils/ShareLogHelperImpl;)Lcom/expedia/bookings/androidcommon/growth/ShareLogHelper;", "Lcom/expedia/bookings/template/TemplateContextProviderImpl;", "Lcom/expedia/bookings/data/template/TemplateContextProvider;", "providesTemplateCtxProvider", "(Lcom/expedia/bookings/template/TemplateContextProviderImpl;)Lcom/expedia/bookings/data/template/TemplateContextProvider;", "Lx43/e;", "provideEGToolbarRenderer", "()Lx43/e;", "Lcom/google/android/gms/appset/AppSetIdClient;", "provideAppSetId", "(Landroid/content/Context;)Lcom/google/android/gms/appset/AppSetIdClient;", "provideGooglePlayServicesUtil", "(Landroid/content/Context;)Z", "Lcom/expedia/bookings/storefront/signin/SignInPromptItemFactoryImpl;", "Lcom/expedia/bookings/androidcommon/signin/SignInPromptItemFactory;", "providesSignInItemFactory", "(Lcom/expedia/bookings/storefront/signin/SignInPromptItemFactoryImpl;)Lcom/expedia/bookings/androidcommon/signin/SignInPromptItemFactory;", "Lcom/expedia/bookings/storefront/merch/MerchStorefrontHelperImpl;", "Lcom/expedia/bookings/androidcommon/merch/MerchStorefrontHelper;", "providesMerchStorefrontHelper", "(Lcom/expedia/bookings/storefront/merch/MerchStorefrontHelperImpl;)Lcom/expedia/bookings/androidcommon/merch/MerchStorefrontHelper;", "Lcom/expedia/bookings/storefront/collections/FlightsCollectionCarouselAnalyticsActionHandlerImpl;", "Lcom/expedia/bookings/tracking/FlightsCollectionCarouselAnalyticsActionHandler;", "providesFlightsCollectionCarouselAnalyticsActionHandler", "(Lcom/expedia/bookings/storefront/collections/FlightsCollectionCarouselAnalyticsActionHandlerImpl;)Lcom/expedia/bookings/tracking/FlightsCollectionCarouselAnalyticsActionHandler;", "Lcom/expedia/bookings/storefront/collections/PackagesCollectionCarouselAnalyticsActionHandlerImpl;", "Lcom/expedia/bookings/tracking/PackagesCollectionCarouselAnalyticsActionHandler;", "providesPackagesCollectionCarouselAnalyticsActionHandler", "(Lcom/expedia/bookings/storefront/collections/PackagesCollectionCarouselAnalyticsActionHandlerImpl;)Lcom/expedia/bookings/tracking/PackagesCollectionCarouselAnalyticsActionHandler;", "Lr02/e;", "Lr02/d;", "providesCollectionClickstreamAnalyticsToEventMapper", "(Lr02/e;)Lr02/d;", "Lcom/expedia/bookings/androidcommon/merch/MerchItemFactoryImpl;", "Lcom/expedia/bookings/androidcommon/merch/MerchItemFactory;", "providesMerchItemFactory", "(Lcom/expedia/bookings/androidcommon/merch/MerchItemFactoryImpl;)Lcom/expedia/bookings/androidcommon/merch/MerchItemFactory;", "Lcom/expedia/bookings/storefront/searchentry/GlobalNavLobProviderImpl;", "providesGlobalNavLobProvider", "(Lcom/expedia/bookings/storefront/searchentry/GlobalNavLobProviderImpl;)Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavLobProvider;", "Lcom/expedia/bookings/storefront/searchentry/AppGlobalNavItemFactoryImpl;", "Lcom/expedia/bookings/androidcommon/searchentry/AppGlobalNavItemFactory;", "providesAppGlobalNavItemFactory", "(Lcom/expedia/bookings/storefront/searchentry/AppGlobalNavItemFactoryImpl;)Lcom/expedia/bookings/androidcommon/searchentry/AppGlobalNavItemFactory;", "Lcom/expedia/bookings/itin/confirmation/common/ReferFriendLauncherImpl;", "Lcom/expedia/bookings/utils/navigation/ReferFriendLauncher;", "provideReferFriendLauncher$project_travelocityRelease", "(Lcom/expedia/bookings/itin/confirmation/common/ReferFriendLauncherImpl;)Lcom/expedia/bookings/utils/navigation/ReferFriendLauncher;", "provideReferFriendLauncher", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandlerImpl;", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "provideDeepLinkActionLauncher$project_travelocityRelease", "(Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandlerImpl;)Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "provideDeepLinkActionLauncher", "Lcom/expedia/bookings/storefront/rewards/LaunchRewardsDataItemFactoryImpl;", "Lcom/expedia/bookings/storefront/rewards/LaunchRewardsDataItemFactory;", "provideRewardItemFactory", "(Lcom/expedia/bookings/storefront/rewards/LaunchRewardsDataItemFactoryImpl;)Lcom/expedia/bookings/storefront/rewards/LaunchRewardsDataItemFactory;", "Lcom/expedia/util/migration/VrboHomeAwayBrandMigration;", "vrboHomeAwayBrandMigration", "Lcom/expedia/util/migration/BrandMigration;", "provideBrandMigration$project_travelocityRelease", "(Lcom/expedia/util/migration/VrboHomeAwayBrandMigration;)Lcom/expedia/util/migration/BrandMigration;", "provideBrandMigration", "Lcom/expedia/bookings/featureconfig/BuildConfigProviderImpl;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "provideBuildConfigProvider", "(Lcom/expedia/bookings/featureconfig/BuildConfigProviderImpl;)Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "Lcom/expedia/bookings/data/sdui/SDUIPageInfoFactory;", "provideSDUIPageInfoFactory", "()Lcom/expedia/bookings/data/sdui/SDUIPageInfoFactory;", "Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletApi;", "api", "Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletRepo;", "provideWalletRepo", "(Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletApi;)Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletRepo;", "Lokhttp3/OkHttpClient;", "client", "Lokhttp3/Interceptor;", "interceptor", "Lretrofit2/Retrofit$Builder;", "retrofitBuilder", "provideWalletApi", "(Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lretrofit2/Retrofit$Builder;Lcom/expedia/bookings/server/EndpointProviderInterface;)Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletApi;", "Lcom/expedia/bookings/deviceRegistry/FirebasePushTokenService;", "firebasePushTokenService", "Lcom/expedia/bookings/deviceRegistry/PushTokenService;", "providePushTokenService", "(Lcom/expedia/bookings/deviceRegistry/FirebasePushTokenService;)Lcom/expedia/bookings/deviceRegistry/PushTokenService;", C20116a.f68531i, "Lcom/expedia/bookings/deviceRegistry/DeviceRegistryApi;", "provideDeviceRegistryApi", "(Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Ljava/lang/String;)Lcom/expedia/bookings/deviceRegistry/DeviceRegistryApi;", "Lcom/expedia/bookings/deviceRegistry/DeviceRegistryServiceImpl;", "deviceRegistryServiceImpl", "Lcom/expedia/bookings/deviceRegistry/DeviceRegistryService;", "provideDeviceRegistryService", "(Lcom/expedia/bookings/deviceRegistry/DeviceRegistryServiceImpl;)Lcom/expedia/bookings/deviceRegistry/DeviceRegistryService;", "Lcom/expedia/bookings/launch/warmstartname/WarmStartNameTracking;", "Lcom/expedia/bookings/tracking/IWarmStartNameTracking;", "provideWarmStartNameTracking", "(Lcom/expedia/bookings/launch/warmstartname/WarmStartNameTracking;)Lcom/expedia/bookings/tracking/IWarmStartNameTracking;", "Lcom/expedia/bookings/tracking/TravelStoryTrackingImpl;", "Lcom/expedia/bookings/androidcommon/tracking/TravelStoryTracking;", "provideTravelStoryTracking", "(Lcom/expedia/bookings/tracking/TravelStoryTrackingImpl;)Lcom/expedia/bookings/androidcommon/tracking/TravelStoryTracking;", "Lcom/expedia/bookings/androidcommon/ads/AdvertisingIdInitHelper;", "provideAdvertiserIdInitHelper", "()Lcom/expedia/bookings/androidcommon/ads/AdvertisingIdInitHelper;", "Lcom/expedia/bookings/deeplink/MarketingDeepLinkData;", "provideMarketingDeeplinkData", "()Lcom/expedia/bookings/deeplink/MarketingDeepLinkData;", "Lcom/expedia/bookings/vac/AIAgentItemFactoryImpl;", "Lcom/expedia/bookings/vac/AIAgentItemFactory;", "providesAIAgentItemFactory", "(Lcom/expedia/bookings/vac/AIAgentItemFactoryImpl;)Lcom/expedia/bookings/vac/AIAgentItemFactory;", "Lcom/expedia/bookings/androidcommon/utils/FileCipher;", "provideFileCipher", "()Lcom/expedia/bookings/androidcommon/utils/FileCipher;", "Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSourceIml;", "affiliateTokenSourceIml", "Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "provideAffiliateTokenSource", "(Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSourceIml;)Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "Ljj1/b4;", "provideAffiliateViewModel", "()Ljj1/b4;", "Lcom/expedia/bookings/chatgpt/NavigateToChatGptActionHandlerImpl;", "Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/NavigateToChatGptActionHandler;", "provideNavigateToChatGptActionHandler", "(Lcom/expedia/bookings/chatgpt/NavigateToChatGptActionHandlerImpl;)Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/NavigateToChatGptActionHandler;", "Lcom/expedia/bookings/storefront/signin/NavigateToSignInActionHandlerImpl;", "Lcom/expedia/bookings/storefront/signin/NavigateToSignInActionHandler;", "providesNavigateToSignInActionHandler", "(Lcom/expedia/bookings/storefront/signin/NavigateToSignInActionHandlerImpl;)Lcom/expedia/bookings/storefront/signin/NavigateToSignInActionHandler;", "Lcom/expedia/offline/TripsInitiateOfflineResultRefreshHandlerImpl;", "Lcom/expedia/offline/TripsInitiateOfflineResultRefreshHandler;", "provideTripsOfflineDataFetchHandler", "(Lcom/expedia/offline/TripsInitiateOfflineResultRefreshHandlerImpl;)Lcom/expedia/offline/TripsInitiateOfflineResultRefreshHandler;", "Lcom/expedia/trips/local/itinbuilder/TripItinBuilderUserPreferencesDataSourceImpl;", "tripItinBuilderUserPreferencesDataSource", "Lcom/expedia/trips/local/itinbuilder/TripItinBuilderUserPreferencesDataSource;", "providesTripItinBuilderUserPreferencesDataSource", "(Lcom/expedia/trips/local/itinbuilder/TripItinBuilderUserPreferencesDataSourceImpl;)Lcom/expedia/trips/local/itinbuilder/TripItinBuilderUserPreferencesDataSource;", "Lcom/expedia/util/SaveOnShareHelperImpl;", "Lcom/expedia/util/SaveOnShareHelper;", "provideSaveOnShareHelper", "(Lcom/expedia/util/SaveOnShareHelperImpl;)Lcom/expedia/util/SaveOnShareHelper;", "Lcom/expedia/bookings/universallogin/ULCookieProviderImpl;", "Lcom/expedia/bookings/universallogin/ULCookiesProvider;", "provideULCookieProvider", "(Lcom/expedia/bookings/universallogin/ULCookieProviderImpl;)Lcom/expedia/bookings/universallogin/ULCookiesProvider;", "Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLinkParserHelperImpl;", "Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLinkParserHelper;", "providesCommunicationCenterDeepLinkParserHelper", "(Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLinkParserHelperImpl;)Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLinkParserHelper;", "Lretrofit2/Retrofit;", "retrofit", "Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/UploadProfileServiceApi;", "provideUploadProfileApi", "(Lretrofit2/Retrofit;)Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/UploadProfileServiceApi;", "Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/UploadProfileServiceImpl;", "uploadProfileServiceImpl", "Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/UploadProfileService;", "provideUploadProfileService", "(Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/UploadProfileServiceImpl;)Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/UploadProfileService;", "tnlEvaluator", "Lcom/expedia/bookings/launch/OneKeyEnabledSource;", "provideOneKeyEnabledSource", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/account/user/IUserStateManager;)Lcom/expedia/bookings/launch/OneKeyEnabledSource;", "Lcom/expedia/offline/purge/TripsCachePurgeHandlerImpl;", "Lcom/expedia/offline/purge/TripsCachePurgeHandler;", "provideTripsCachePurgeHandler", "(Lcom/expedia/offline/purge/TripsCachePurgeHandlerImpl;)Lcom/expedia/offline/purge/TripsCachePurgeHandler;", "Lpw1/k;", "provideAddViewModel", "()Lpw1/k;", "Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/DynamicBaseUrlInterceptor;", "provideDynamicBaseUrlInterceptor", "()Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/DynamicBaseUrlInterceptor;", "provideRetrofit", "(Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/DynamicBaseUrlInterceptor;Lcom/expedia/bookings/tnl/TnLEvaluator;)Lretrofit2/Retrofit;", "Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/BaseUrlUpdater;", "provideBaseUrlUpdater", "(Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/DynamicBaseUrlInterceptor;)Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/BaseUrlUpdater;", "Lcom/expedia/appstatus/AppStatusProviderImpl;", "Lcom/expedia/appstatus/AppStatusProvider;", "provideAppStatusProvider", "(Lcom/expedia/appstatus/AppStatusProviderImpl;)Lcom/expedia/appstatus/AppStatusProvider;", "Lxj0/e;", "Lxj0/d;", "provideTemplateRepository$project_travelocityRelease", "(Lxj0/e;)Lxj0/d;", "provideTemplateRepository", "providesTemplateApiBaseURL", "(Lcom/expedia/bookings/server/EndpointProviderInterface;)Ljava/lang/String;", "Lcom/expedia/util/SocialShareSheetActionHelperImpl;", "Lcom/expedia/util/SocialShareSheetActionHelper;", "provideSocialShareSheetActionHelper", "(Lcom/expedia/util/SocialShareSheetActionHelperImpl;)Lcom/expedia/util/SocialShareSheetActionHelper;", "templateDataProvider", "Lnk0/g;", "providePrefetchCheckoutTemplateUseCase", "(Lxj0/d;Lcom/expedia/bookings/tnl/TnLEvaluator;)Lnk0/g;", "Lcom/expedia/bookings/cookiemanagement/CookieManagementRefactorFeatureControllerImpl;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;", "provideCookieManagementRefactorFeatureController", "(Lcom/expedia/bookings/cookiemanagement/CookieManagementRefactorFeatureControllerImpl;)Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;", "Lcom/expedia/bookings/cookiemanagement/AuthCookieCleanupManagerImpl;", "Lcom/expedia/bookings/cookiemanagement/AuthCookieCleanupManager;", "provideAuthCookieCleanupManager", "(Lcom/expedia/bookings/cookiemanagement/AuthCookieCleanupManagerImpl;)Lcom/expedia/bookings/cookiemanagement/AuthCookieCleanupManager;", "dataStore$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getDataStore", "dataStore", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AppModule {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123849m(new PropertyReference2Impl(AppModule.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

    @NotNull
    public static final AppModule INSTANCE = new AppModule();

    /* renamed from: dataStore$delegate, reason: from kotlin metadata */
    @NotNull
    private static final ReadOnlyProperty dataStore = C28857a.m85935b("settings", null, null, null, 14, null);
    public static final int $stable = 8;

    private AppModule() {
    }

    private final InterfaceC23924e<AbstractC31320d> getDataStore(Context context) {
        return (InterfaceC23924e) dataStore.getValue(context, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HotelSuggestionViewModel provideHotelSuggestionViewModelFactory$lambda$4(StringSource stringSource) {
        return new HotelSuggestionViewModel(stringSource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UDSBannerForProhibitionNotificationViewModel provideUDSBannerWidgetViewModelFactory$lambda$3(ShoppingCustomerNotificationTracking shoppingCustomerNotificationTracking, C78331a c78331a, NotificationSpinnerService notificationSpinnerService, C19427e c19427e, InlineNotification notificationParts) {
        Intrinsics.checkNotNullParameter(notificationParts, "notificationParts");
        return new UDSBannerForProhibitionNotificationViewModel(shoppingCustomerNotificationTracking, notificationParts, c78331a, notificationSpinnerService, c19427e);
    }

    @NotNull
    public final C83961b compositeDisposable() {
        return new C83961b();
    }

    @NotNull
    public final IoUtilsWrapper getIoUtilsWrapperImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new IoUtilsWrapperImpl(context);
    }

    @NotNull
    public final HotelLauncher hotelLauncher(@NotNull HotelNavUtils navUtils) {
        Intrinsics.checkNotNullParameter(navUtils, "navUtils");
        return navUtils;
    }

    @NotNull
    public final PointOfSaleSource pointOfSaleSource(@NotNull PointOfSaleProvider pointOfSaleProvider) {
        Intrinsics.checkNotNullParameter(pointOfSaleProvider, "pointOfSaleProvider");
        return pointOfSaleProvider;
    }

    @NotNull
    public final C78332b<List<String>> provideActionContextSubject() {
        C78332b<List<String>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        return c78332bM246056c;
    }

    @NotNull
    public final List<Integer> provideActiveABTests() {
        List<Integer> activeTests = AbacusUtils.getActiveTests();
        Intrinsics.checkNotNullExpressionValue(activeTests, "getActiveTests(...)");
        return activeTests;
    }

    @NotNull
    public final AdImpressionTracking provideAdImpressionTracking(@NotNull AdImpressionTrackingImpl adImpressionTracking) {
        Intrinsics.checkNotNullParameter(adImpressionTracking, "adImpressionTracking");
        return adImpressionTracking;
    }

    @NotNull
    public final C61262k provideAddViewModel() {
        return (C61262k) new C4095g1.d().create(C61262k.class);
    }

    @NotNull
    public final AdvertisingIdInitHelper provideAdvertiserIdInitHelper() {
        return new AdvertisingIdInitHelper();
    }

    @NotNull
    public final AffiliateTokenSource provideAffiliateTokenSource(@NotNull AffiliateTokenSourceIml affiliateTokenSourceIml) {
        Intrinsics.checkNotNullParameter(affiliateTokenSourceIml, "affiliateTokenSourceIml");
        return affiliateTokenSourceIml;
    }

    @NotNull
    public final C36723b4 provideAffiliateViewModel() {
        return (C36723b4) new C4095g1.d().create(C36723b4.class);
    }

    @NotNull
    public final SDUIPageLoadAnalyticsFactory provideAnalyticsExtensionProvider() {
        return SDUIPageLoadAnalyticsFactoryImpl.INSTANCE;
    }

    @NotNull
    public final AnimationAnimatorSource provideAnimationAnimatorSource() {
        return new AnimationAnimatorProvider(null, 1, null);
    }

    @NotNull
    public final AnimationSource provideAnimationSource(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AnimationProvider(context);
    }

    @NotNull
    public final AppAnalyticsFactory provideAppAnalyticsFactory(@NotNull AppAnalyticsFactoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final AbstractC78335e<AppEvent> provideAppEventSubject() {
        C78331a c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        return c78331aM246046c;
    }

    @NotNull
    public final AppLifecycleMutator provideAppLifecycleMutator(@NotNull Context context, @NotNull PersistenceProvider uniquePersistenceProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uniquePersistenceProvider, "uniquePersistenceProvider");
        return new AppLifecycleMutatorImpl(context, uniquePersistenceProvider);
    }

    @NotNull
    public final AppLocaleSource provideAppLocaleSource(@NotNull AppLocaleProvider impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final AppReviewTracking provideAppReviewTracking(@NotNull AppReviewTrackingImpl appReviewTracking) {
        Intrinsics.checkNotNullParameter(appReviewTracking, "appReviewTracking");
        return appReviewTracking;
    }

    @NotNull
    public final AppSetIdClient provideAppSetId(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AppSetIdClient client = AppSet.getClient(context);
        Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
        return client;
    }

    @NotNull
    public final BrandSpecificImages provideAppSpecificImages(@NotNull BrandSpecificImagesImpl appSpecificImages) {
        Intrinsics.checkNotNullParameter(appSpecificImages, "appSpecificImages");
        return appSpecificImages;
    }

    @NotNull
    public final AppStatusProvider provideAppStatusProvider(@NotNull AppStatusProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final AppTestingStateSource provideAppTestingStateSource() {
        return new AppTestingStateProvider();
    }

    @NotNull
    public final String provideAppVersion() {
        return BuildConfig.VERSION_NAME;
    }

    @NotNull
    public final Context provideApplicationContext(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        Context applicationContext = application.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return applicationContext;
    }

    @NotNull
    public final AuthCookieCleanupManager provideAuthCookieCleanupManager(@NotNull AuthCookieCleanupManagerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final SystemEvent provideAuthRefreshErrorEvent(@NotNull AuthRefreshErrorEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return event;
    }

    @NotNull
    public final AbstractC78335e<AuthRefreshStatus> provideAuthRefreshStatusSubject() {
        C78331a c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        return c78331aM246046c;
    }

    @NotNull
    public final AuthenticationTracking provideAuthenticationTracking(@NotNull AuthenticationTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final BadgeHelper provideBadgeHelper(@NotNull BadgeHelperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final BaseFeatureConfigurationInterface provideBaseFeatureConfigurationInterface(@NotNull BaseFeatureConfiguration baseFeatureConfiguration) {
        Intrinsics.checkNotNullParameter(baseFeatureConfiguration, "baseFeatureConfiguration");
        return baseFeatureConfiguration;
    }

    @NotNull
    public final BaseUrlUpdater provideBaseUrlUpdater(@NotNull final DynamicBaseUrlInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        return new BaseUrlUpdater() { // from class: com.expedia.bookings.dagger.AppModule.provideBaseUrlUpdater.1
            @Override // com.expedia.bookings.androidcommon.utils.retrofitPostCall.BaseUrlUpdater
            public void updateBaseUrl(String newBaseUrl) {
                Intrinsics.checkNotNullParameter(newBaseUrl, "newBaseUrl");
                interceptor.updateBaseUrl(newBaseUrl);
            }
        };
    }

    @NotNull
    public final IBaseUserStateManager provideBaseUserStateManager(@NotNull IUserStateManager userStateManager) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        return userStateManager;
    }

    @NotNull
    public final BlockingBannerTracking provideBlockingBannerTracking(@NotNull BlockingBannerTrackingImpl blockingBannerTracking) {
        Intrinsics.checkNotNullParameter(blockingBannerTracking, "blockingBannerTracking");
        return blockingBannerTracking;
    }

    @NotNull
    public final BrandMigration provideBrandMigration$project_travelocityRelease(@NotNull VrboHomeAwayBrandMigration vrboHomeAwayBrandMigration) {
        Intrinsics.checkNotNullParameter(vrboHomeAwayBrandMigration, "vrboHomeAwayBrandMigration");
        return vrboHomeAwayBrandMigration;
    }

    @NotNull
    public final BrandNameSource provideBrandNameSource(@NotNull BrandNameProvider brandNameProvider) {
        Intrinsics.checkNotNullParameter(brandNameProvider, "brandNameProvider");
        return brandNameProvider;
    }

    public final boolean provideBuildConfigIsDebugMode() {
        return false;
    }

    @NotNull
    public final BuildConfigProvider provideBuildConfigProvider(@NotNull BuildConfigProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ButtonMerchantProvider provideButtonMerchant(@NotNull Context context, @NotNull PlatformEntryDataCollector platformEntryDataCollector) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(platformEntryDataCollector, "platformEntryDataCollector");
        return new ButtonMerchantImpl(context, platformEntryDataCollector);
    }

    @NotNull
    public final CameraUpdateSource provideCameraUpdateSource() {
        return new CameraUpdateProvider();
    }

    @NotNull
    public final CategoricalRecommendationsItemFactory provideCategoricalRecommendationsBucketingHelper(@NotNull CategoricalRecommendationsItemFactoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ChatBotAvailabilityChecker provideChatBotAvailabilityChecker(@NotNull ChatBotAvailabilityCheckerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ChatBotWebViewLauncher provideChatBotWebViewLauncher(@NotNull ChatBotWebViewLauncherImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ChatGptTracking provideChatGptTracking(@NotNull ChatGptTrackingImpl chatGptTracking) {
        Intrinsics.checkNotNullParameter(chatGptTracking, "chatGptTracking");
        return chatGptTracking;
    }

    @NotNull
    public final CollectionsBucketingHelper provideCollectionsBucketingHelper(@NotNull CollectionsBucketingHelperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final AbstractC78335e<Integer> provideConfigDownloadedSubject() {
        C78331a c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        return c78331aM246046c;
    }

    @NotNull
    public final CookieCleanupManager provideCookieCleanupManager(@NotNull CookieCleanupManagerImpl cookieCleanupManager) {
        Intrinsics.checkNotNullParameter(cookieCleanupManager, "cookieCleanupManager");
        return cookieCleanupManager;
    }

    @NotNull
    public final CookieManagementRefactorFeatureController provideCookieManagementRefactorFeatureController(@NotNull CookieManagementRefactorFeatureControllerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final CruiseLauncher provideCruiseLauncher(@NotNull CruiseNavUtils cruiseNavUtils, @NotNull StringSource stringSource, @NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(cruiseNavUtils, "cruiseNavUtils");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        return new CruiseLauncherImpl(cruiseNavUtils, stringSource, pointOfSaleSource.getPointOfSale());
    }

    @NotNull
    public final CurrentDomainSource provideCurrentDomainSource(@NotNull EndpointProviderInterface endpointProvider) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        return new LegacyCurrentDomainSource(endpointProvider);
    }

    @NotNull
    public final DateFormatProvider provideDateFormatProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new DateFormatProvider(context);
    }

    @NotNull
    public final DateRangeFormatter provideDateRangeFormatter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AndroidDateRangeFormatter(context);
    }

    @NotNull
    public final DateTimeSource provideDateTimeSource(@NotNull DateTimeSourceImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final DeepLinkActionHandler provideDeepLinkActionLauncher$project_travelocityRelease(@NotNull DeepLinkActionHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final DeepLinkIntentFactory provideDeepLinkIntentFactory() {
        return DeepLinkIntentFactoryImpl.INSTANCE;
    }

    @NotNull
    public final DestinationTravelGuideItemHelper provideDestinationTravelGuideItemHelper(@NotNull DestinationTravelGuideItemHelperImpl helperImplementation) {
        Intrinsics.checkNotNullParameter(helperImplementation, "helperImplementation");
        return helperImplementation;
    }

    @NotNull
    public final DeviceRegistryApi provideDeviceRegistryApi(@NotNull OkHttpClient client, @NotNull Interceptor interceptor, @BexUrl(url = BexUrls.f49119E3) @NotNull String endpoint) throws SecurityException {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Object objCreate = new Retrofit.Builder().baseUrl(endpoint).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).addConverterFactory(GsonConverterFactory.create()).client(client.newBuilder().addInterceptor(interceptor).build()).build().create(DeviceRegistryApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (DeviceRegistryApi) objCreate;
    }

    @NotNull
    public final DeviceRegistryService provideDeviceRegistryService(@NotNull DeviceRegistryServiceImpl deviceRegistryServiceImpl) {
        Intrinsics.checkNotNullParameter(deviceRegistryServiceImpl, "deviceRegistryServiceImpl");
        return deviceRegistryServiceImpl;
    }

    @NotNull
    public final DeviceUserAgentIdProvider provideDeviceUserAgentIdProvider(@NotNull SystemPropertyReader systemPropertyReader, @NotNull DeviceUserAgentRefreshHelper deviceUserAgentIdRefreshHelper, @NotNull SharedPreferences sharedPrefs, @NotNull InterfaceC84103o0 ioScope) {
        Intrinsics.checkNotNullParameter(systemPropertyReader, "systemPropertyReader");
        Intrinsics.checkNotNullParameter(deviceUserAgentIdRefreshHelper, "deviceUserAgentIdRefreshHelper");
        Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
        Intrinsics.checkNotNullParameter(ioScope, "ioScope");
        return StringExtKt.isUUID(systemPropertyReader.readProperty("debug.test.duaid"), true) ? new SystemPropertyDeviceUserAgentIdProvider(systemPropertyReader) : new DeviceUserAgentIdProviderImpl(ioScope, sharedPrefs, deviceUserAgentIdRefreshHelper);
    }

    @NotNull
    public final DeviceUserAgentRefreshHelper provideDeviceUserAgentRefreshHelper(@NotNull PersistenceProvider persistenceProvider) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        return new DeviceUserAgentRefreshHelperImpl();
    }

    @NotNull
    public final DynamicBaseUrlInterceptor provideDynamicBaseUrlInterceptor() {
        return new DynamicBaseUrlInterceptor();
    }

    @NotNull
    public final EGAccountIDSource provideEGAccountIDSource(@NotNull EGAccountIDProvider impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final InterfaceC81566e provideEGToolbarRenderer() {
        return new C81569h();
    }

    @NotNull
    public final AnalyticsLogger provideEGTripsAnalyticsLogger() {
        return AnalyticsLoggerImpl.INSTANCE;
    }

    @NotNull
    public final EGWebViewLauncher provideEGWebViewLauncher(@NotNull EGWebViewLauncherImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final InterfaceC74582n provideExperienceApiProvider(@NotNull BEXExperienceApiProvider impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final BaseFeatureConfiguration provideFeatureConfiguration() {
        BaseFeatureConfiguration productFlavorFeatureConfiguration = ProductFlavorFeatureConfiguration.getInstance();
        Intrinsics.checkNotNullExpressionValue(productFlavorFeatureConfiguration, "getInstance(...)");
        return BaseExpediaBookingApp.isInstrumentation() ? new FeatureConfiguration() { // from class: com.expedia.bookings.dagger.AppModule.provideFeatureConfiguration.1
            @Override // com.expedia.bookings.featureconfig.BaseFeatureConfiguration, com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
            public boolean shouldUseFirebaseCloudMessaging() {
                return false;
            }

            @Override // com.expedia.bookings.featureconfig.FeatureConfiguration, com.expedia.bookings.featureconfig.BaseFeatureConfiguration, com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface
            public boolean shouldUseSalesforceMarketingCloud() {
                return false;
            }
        } : productFlavorFeatureConfiguration;
    }

    @NotNull
    public final FeatureSource provideFeatureSource(@NotNull SatelliteRemoteFeatureResolver impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final FileCipher provideFileCipher() {
        return new FileCipher(AffiliateTokenSourceConstants.LOCAL_AFFILIATE_FILE_SECRET_KEY);
    }

    @NotNull
    public final FindTripFolderHelper provideFindTripFolderHelper(@NotNull FindTripFolderHelperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final FlightSuggestionVMProvider provideFlightsSuggestionVMProvider(@NotNull FlightSuggestionVMProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final UISPrimeTracking provideFlightsTracker(@NotNull UISPrimeTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final FriendReferralLauncher provideFriendReferralLauncher(@NotNull FriendReferralLauncherImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final GlobalNavHeaderFactory provideGlobalNavHeaderFactory(@NotNull GlobalNavLobProvider lobProvider, @NotNull TnLEvaluator tnLEvaluator, @NotNull StringSource stringSource, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        Intrinsics.checkNotNullParameter(lobProvider, "lobProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        return new GlobalNavHeaderFactoryImpl(lobProvider, tnLEvaluator, stringSource, productFlavourFeatureConfig);
    }

    public final boolean provideGooglePlayServicesUtil(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new GoogleApiAvailability().isGooglePlayServicesAvailable(context) == 0;
    }

    @NotNull
    public final IGoogleSuggestionTracking provideGoogleSuggestionTracking(@NotNull GoogleSuggestionTracking googleSuggestionTracking) {
        Intrinsics.checkNotNullParameter(googleSuggestionTracking, "googleSuggestionTracking");
        return googleSuggestionTracking;
    }

    @NotNull
    public final C19427e provideGson() {
        return new C19427e();
    }

    @NotNull
    public final C19427e provideGsonWithLocalDateAdapter() {
        C19427e c19427eM53935c = new C19428f().m53937e(LocalDate.class, new LocalDateTypeAdapter("yyyy-MM-dd")).m53935c();
        Intrinsics.checkNotNullExpressionValue(c19427eM53935c, "create(...)");
        return c19427eM53935c;
    }

    @NotNull
    public final HotelCalendarDirections provideHotelCalendarDirections(@NotNull StringSource stringSource, @NotNull CalendarDateSource calendarDateSource, @NotNull LocalDateTimeSource localDateTimeSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(calendarDateSource, "calendarDateSource");
        Intrinsics.checkNotNullParameter(localDateTimeSource, "localDateTimeSource");
        return new HotelCalendarDirections(stringSource, LocaleBasedDateFormatUtils.INSTANCE, calendarDateSource, localDateTimeSource, new SpannableStringBuilderProvider());
    }

    @NotNull
    public final CalendarRules provideHotelCalendarRules(@NotNull PostMidnightBookingSource postMidnightBookingSource, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        Intrinsics.checkNotNullParameter(postMidnightBookingSource, "postMidnightBookingSource");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        return CalendarRulesProvider.DefaultImpls.getRules$default(new HotelCalendarRulesProvider(postMidnightBookingSource, productFlavourFeatureConfig), null, 1, null);
    }

    @NotNull
    public final CalendarTracking provideHotelCalenderTracking(@NotNull HotelCalendarTracking impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final IHotelFavoritesCache provideHotelFavoritesCache(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new HotelFavoritesCache(context);
    }

    @NotNull
    public final HotelInfositeSharePreviewHelper provideHotelInfositeSharePreviewHelper(@NotNull HotelInfositeSharePreviewHelperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final HotelIntentBuilder provideHotelIntentBuilder(@NotNull Context context, @NotNull IHotelSWPAvailabilityProvider swpAvailabilityProvider, @NotNull CalendarRules calendarRules, @NotNull StringSource stringSource, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(swpAvailabilityProvider, "swpAvailabilityProvider");
        Intrinsics.checkNotNullParameter(calendarRules, "calendarRules");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        return new HotelIntentBuilderImpl(context, swpAvailabilityProvider, calendarRules, stringSource, productFlavourFeatureConfig);
    }

    @NotNull
    public final HotelMediaSource provideHotelMediaSource(@NotNull HotelMediaProvider hotelMediaProvider) {
        Intrinsics.checkNotNullParameter(hotelMediaProvider, "hotelMediaProvider");
        return hotelMediaProvider;
    }

    @NotNull
    public final IHotelSWPAvailabilityProvider provideHotelSWPAvailabilityProvider(@NotNull IUserStateManager userStateManager, @NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        return new HotelSWPAvailabilityProvider(userStateManager, pointOfSaleSource);
    }

    @NotNull
    public final Function0<BaseSuggestionViewModel> provideHotelSuggestionViewModelFactory(@NotNull final StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        return new Function0() { // from class: com.expedia.bookings.dagger.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AppModule.provideHotelSuggestionViewModelFactory$lambda$4(stringSource);
            }
        };
    }

    @NotNull
    public final InAppReviewFactory provideInAppReviewFactory(@NotNull InAppReviewFactoryImpl inAppReviewFactory) {
        Intrinsics.checkNotNullParameter(inAppReviewFactory, "inAppReviewFactory");
        return inAppReviewFactory;
    }

    @NotNull
    public final IncentiveProviderSource provideIncentivesProvider(@NotNull IncentivesProvider impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final WaitForTrackingInitialized provideIsTrackingInitialized(@NotNull TrackingInitializedRepo impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ItinIdentifierGsonParserInterface provideItinIdentifierGsonParser() {
        return new ItinIdentifierGsonParser();
    }

    @NotNull
    public final LocalDateTimeSource provideLocalDateTimeSource() {
        return new LocalDateTimeProvider();
    }

    @NotNull
    public final LocaleProvider provideLocale() {
        return new DefaultLocaleProvider();
    }

    @NotNull
    public final LocaleBasedDateFormatter provideLocaleBasedDateFormatter() {
        return LocaleBasedDateFormatUtils.INSTANCE;
    }

    @NotNull
    public final LxActivityRecommendationsBucketingHelper provideLxActivityRecommendationsBucketingHelper(@NotNull LxActivityRecommendationsBucketingHelperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MarketingDeepLinkData provideMarketingDeeplinkData() {
        return new MarketingDeepLinkData();
    }

    @NotNull
    public final NavigateToChatGptActionHandler provideNavigateToChatGptActionHandler(@NotNull NavigateToChatGptActionHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final NotificationBuilder provideNotificationBuilder() {
        return NotificationBuilder.INSTANCE;
    }

    @NotNull
    public final C78331a<NotificationOptionalContextInput> provideNotificationOptionalContextSubject() {
        C78331a<NotificationOptionalContextInput> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        return c78331aM246046c;
    }

    @NotNull
    public final NotificationTrackingUtils provideNotificationTrackingUtils() {
        return NotificationTrackingUtils.INSTANCE;
    }

    @NotNull
    public final NotifyTrackingInitialized provideNotifyTrackingInitialized(@NotNull TrackingInitializedRepo impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final OneKeyEnabledSource provideOneKeyEnabledSource(@NotNull TnLEvaluator tnlEvaluator, @NotNull IUserStateManager userStateManager) {
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        return new OneKeyEnabledSourceImpl(tnlEvaluator, userStateManager);
    }

    @NotNull
    public final ParentViewProvider provideParentViewProvider(@NotNull ParentViewProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final PersonalizedOffersRecommendationBucketingHelper providePersonalizedOffersRecommendationBucketingHelper(@NotNull PersonalizedOffersRecommendationBucketingHelperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final PointOfSaleHelper providePointOfSaleHelper(@NotNull Context context, @NotNull AppLifecycleMutator appLifecycleMutator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appLifecycleMutator, "appLifecycleMutator");
        return new PointOfSaleHelperImpl(context, appLifecycleMutator);
    }

    @NotNull
    public final IPOSInfoProvider providePosInfoProvider(@NotNull Context context, @NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        return new POSInfoProvider(context, pointOfSaleSource);
    }

    @NotNull
    public final PostMidnightBookingSource providePostMidnightBookingSource(@NotNull LocalDateTimeSource localDateTimeSource) {
        Intrinsics.checkNotNullParameter(localDateTimeSource, "localDateTimeSource");
        return new PostMidnightBookingProvider(localDateTimeSource);
    }

    @NotNull
    public final C55360g providePrefetchCheckoutTemplateUseCase(@NotNull InterfaceC83041d templateDataProvider, @NotNull TnLEvaluator tnlEvaluator) {
        Intrinsics.checkNotNullParameter(templateDataProvider, "templateDataProvider");
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        return new C55360g(templateDataProvider, tnlEvaluator);
    }

    @NotNull
    public final PresenterStateListener providePresenterStateListener(@NotNull PresenterStateListenerImp presenterStateListenerImp) {
        Intrinsics.checkNotNullParameter(presenterStateListenerImp, "presenterStateListenerImp");
        return presenterStateListenerImp;
    }

    @NotNull
    public final C78332b<PriceDetailData> providePriceOptionSelected() {
        C78332b<PriceDetailData> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        return c78332bM246056c;
    }

    @NotNull
    public final PrivateDataUtil providePrivateDataUtil(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new PrivateDataUtilImpl(context);
    }

    @NotNull
    public final ProductFlavourFeatureConfig provideProductFlavourFeatureConfigInterface(@NotNull BaseFeatureConfiguration baseFeatureConfiguration) {
        Intrinsics.checkNotNullParameter(baseFeatureConfiguration, "baseFeatureConfiguration");
        return baseFeatureConfiguration;
    }

    @NotNull
    public final ProductFlavourUserConfig provideProductFlavourUserConfig() {
        BaseProductFlavourUserConfig productFlavorUserConfiguration = ProductFlavorUserConfiguration.getInstance();
        Intrinsics.checkNotNullExpressionValue(productFlavorUserConfiguration, "getInstance(...)");
        return productFlavorUserConfiguration;
    }

    @NotNull
    public final ProfileAccountSettingsUtil provideProfileAccountSettingsUtil(@NotNull ProfileAccountSettingsUtilImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ProfileDeeplinkIntentFactory provideProfileDeeplinkIntentFactory() {
        return ProfileDeeplinkIntentFactoryImpl.INSTANCE;
    }

    @NotNull
    public final PushTokenService providePushTokenService(@NotNull FirebasePushTokenService firebasePushTokenService) {
        Intrinsics.checkNotNullParameter(firebasePushTokenService, "firebasePushTokenService");
        return firebasePushTokenService;
    }

    @NotNull
    public final RAFProviderSource provideRAFProvider(@NotNull RAFProvider impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final RecommendationsPlacementIdProvider provideRecommendationsPlacementIdProvider(@NotNull RecommendationsPlacementIdProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ReferFriendLauncher provideReferFriendLauncher$project_travelocityRelease(@NotNull ReferFriendLauncherImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final Retrofit provideRetrofit(@NotNull DynamicBaseUrlInterceptor interceptor, @NotNull TnLEvaluator tnlEvaluator) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        if (TnLEvaluator.DefaultImpls.isVariant$default(tnlEvaluator, TnLMVTValue.UNIVERSAL_PROFILE_AVATAR_S3_UPLOAD_EXPERIMENT, false, 2, null)) {
            Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://demo.vap.expedia.com").client(new OkHttpClient.Builder().build()).build();
            Intrinsics.checkNotNullExpressionValue(retrofitBuild, "build(...)");
            return retrofitBuild;
        }
        OkHttpClient okHttpClientBuild = new OkHttpClient.Builder().addInterceptor(interceptor).build();
        interceptor.updateBaseUrl("https://demo.vap.expedia.com");
        Retrofit retrofitBuild2 = new Retrofit.Builder().baseUrl("https://demo.vap.expedia.com").client(okHttpClientBuild).build();
        Intrinsics.checkNotNullExpressionValue(retrofitBuild2, "build(...)");
        return retrofitBuild2;
    }

    @NotNull
    public final ReviewCollectionTracking provideReviewsTracking(@NotNull ReviewCollectionTrackingImpl reviewCollectionTracking) {
        Intrinsics.checkNotNullParameter(reviewCollectionTracking, "reviewCollectionTracking");
        return reviewCollectionTracking;
    }

    @NotNull
    public final LaunchRewardsDataItemFactory provideRewardItemFactory(@NotNull LaunchRewardsDataItemFactoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final C33375v2 provideRomieTracking(@NotNull InterfaceC74590v aiAgentTracking) {
        Intrinsics.checkNotNullParameter(aiAgentTracking, "aiAgentTracking");
        return new C33375v2(aiAgentTracking);
    }

    @NotNull
    public final SDUIPageInfoFactory provideSDUIPageInfoFactory() {
        return SDUIPageInfoFactoryImpl.INSTANCE;
    }

    @NotNull
    public final SDUITripsViewProvider provideSDUITripsViewProvider(@NotNull SDUITripsViewProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final SaveOnShareHelper provideSaveOnShareHelper(@NotNull SaveOnShareHelperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    public final int provideSdkVersion() {
        return Build.VERSION.SDK_INT;
    }

    @NotNull
    public final SearchSuggestionVMProvider provideSearchSuggestionVMProvider(@NotNull SearchSuggestionVMProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ShareLogHelper provideShareLogHelper(@NotNull ShareLogHelperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final C33416e provideSharedUI() {
        return C33416e.f126056a;
    }

    @NotNull
    public final SignInLauncher provideSignInLauncher(@NotNull SignInLauncherImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final SystemEvent provideSignOutBannerDisplayedEvent(@NotNull SignOutBannerDisplayedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return event;
    }

    @NotNull
    public final SocialShareSheetActionHelper provideSocialShareSheetActionHelper(@NotNull SocialShareSheetActionHelperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final StoriesCache provideStoriesCache(@NotNull StoriesCacheImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final TnLMVTValue provideStoriesMVT() {
        return TnLMVTValue.STORIES_MIGRATION_SHARED_UI;
    }

    @NotNull
    public final SystemPropertyReader provideSystemPropertyReader() {
        return new DefaultSystemPropertyReader();
    }

    @NotNull
    public final SystemTimeSource provideSystemTimeSource() {
        return new SystemTimeProvider();
    }

    @NotNull
    public final InterfaceC83041d provideTemplateRepository$project_travelocityRelease(@NotNull C83042e impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final IToaster provideToaster(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Toaster(context);
    }

    @NotNull
    public final TravelStoryTracking provideTravelStoryTracking(@NotNull TravelStoryTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final TripPlanningFeatureHandler provideTripPlanningFeatureEvaluator(@NotNull TripPlanningFeatureHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final TripsCachePurgeHandler provideTripsCachePurgeHandler(@NotNull TripsCachePurgeHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final TripsFeatureEligibilityChecker provideTripsFeatureEligibilityChecker(@NotNull TripsFeatureEligibilityCheckerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final C19427e provideTripsGson(@NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        C19427e c19427eM53935c = new C19428f().m53937e(LocalDate.class, new LocalDateTypeAdapter("yyyy-MM-dd")).m53937e(DateTime.class, new DateTimeTypeAdapterRetainTimezone()).m53938f(new TripFolderLOBTypeAdapterFactory(systemEventLogger)).m53935c();
        Intrinsics.checkNotNullExpressionValue(c19427eM53935c, "create(...)");
        return c19427eM53935c;
    }

    @NotNull
    public final TripsInitiateOfflineResultRefreshHandler provideTripsOfflineDataFetchHandler(@NotNull TripsInitiateOfflineResultRefreshHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final TripsClickStreamTracking provideTripsTracking(@NotNull TripsTrackingImpl tripsTracking) {
        Intrinsics.checkNotNullParameter(tripsTracking, "tripsTracking");
        return tripsTracking;
    }

    @NotNull
    public final TripsViewOfflineDataSource provideTripsViewOfflineDataSource(@NotNull TripsViewOfflineDataSourceImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final InterfaceC33619x0 provideTypeaheadViewModelImpl(@NotNull TypeaheadViewModelImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final Function1<InlineNotification, UDSBannerWidgetViewModel> provideUDSBannerWidgetViewModelFactory(@NotNull final ShoppingCustomerNotificationTracking notificationTracking, @NotNull final C78331a<NotificationOptionalContextInput> notificationOptionalContextSubject, @NotNull final NotificationSpinnerService notificationSpinnerService, @NotNull final C19427e gson) {
        Intrinsics.checkNotNullParameter(notificationTracking, "notificationTracking");
        Intrinsics.checkNotNullParameter(notificationOptionalContextSubject, "notificationOptionalContextSubject");
        Intrinsics.checkNotNullParameter(notificationSpinnerService, "notificationSpinnerService");
        Intrinsics.checkNotNullParameter(gson, "gson");
        return new Function1() { // from class: com.expedia.bookings.dagger.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppModule.provideUDSBannerWidgetViewModelFactory$lambda$3(notificationTracking, notificationOptionalContextSubject, notificationSpinnerService, gson, (InlineNotification) obj);
            }
        };
    }

    @NotNull
    public final UDSDatePickerFactory provideUDSDatePickerFactory(@NotNull UDSDatePickerFactoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final UISPrimeTracking provideUISPrimeTrackingHomePage(@NotNull UISPrimeTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ULCookiesProvider provideULCookieProvider(@NotNull ULCookieProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final UiModeManager provideUiManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("uimode");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.app.UiModeManager");
        return (UiModeManager) systemService;
    }

    @NotNull
    public final UploadProfileServiceApi provideUploadProfileApi(@NotNull Retrofit retrofit) throws SecurityException {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objCreate = retrofit.create(UploadProfileServiceApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (UploadProfileServiceApi) objCreate;
    }

    @NotNull
    public final UploadProfileService provideUploadProfileService(@NotNull UploadProfileServiceImpl uploadProfileServiceImpl) {
        Intrinsics.checkNotNullParameter(uploadProfileServiceImpl, "uploadProfileServiceImpl");
        return uploadProfileServiceImpl;
    }

    @NotNull
    public final IUserLoginStateProvider provideUserLoginStateProvider(@NotNull IUserStateManager userStateManager) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        return new UserLoginStateProvider(userStateManager);
    }

    @NotNull
    public final UserSignOutManager provideUserSignOutManager(@NotNull IUserStateManager userStateManager) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        return userStateManager;
    }

    @NotNull
    public final UserState provideUserState(@NotNull IUserStateManager userStateManager) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        return userStateManager;
    }

    @NotNull
    public final ViewModelFactory provideViewModelFactory(@NotNull ViewModelFactoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final WalletApi provideWalletApi(@NotNull OkHttpClient client, @NotNull Interceptor interceptor, @NotNull Retrofit.Builder retrofitBuilder, @NotNull EndpointProviderInterface endpointProvider) throws SecurityException {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(retrofitBuilder, "retrofitBuilder");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        OkHttpClient.Builder builderNewBuilder = client.newBuilder();
        builderNewBuilder.addInterceptor(interceptor);
        Object objCreate = retrofitBuilder.baseUrl(endpointProvider.getE3EndpointUrl()).client(builderNewBuilder.build()).addConverterFactory(GsonConverterFactory.create()).build().create(WalletApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (WalletApi) objCreate;
    }

    @NotNull
    public final WalletRepo provideWalletRepo(@NotNull WalletApi api) {
        Intrinsics.checkNotNullParameter(api, "api");
        return new WalletRepoImpl(api);
    }

    @NotNull
    public final IWarmStartNameTracking provideWarmStartNameTracking(@NotNull WarmStartNameTracking impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ITripsJsonFileUtils provideWeatherDataJsonFileUtils(@NotNull Context context, @NotNull TripsHasher tripsHasher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripsHasher, "tripsHasher");
        File dir = context.getDir("WEATHER_DATA_JSON_STORE", 0);
        Intrinsics.m123812g(dir);
        return new TripsJsonFileUtils(dir, tripsHasher);
    }

    @NotNull
    public final AIAgentItemFactory providesAIAgentItemFactory(@NotNull AIAgentItemFactoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final AppGlobalNavItemFactory providesAppGlobalNavItemFactory(@NotNull AppGlobalNavItemFactoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final InterfaceC63523d providesCollectionClickstreamAnalyticsToEventMapper(@NotNull C63524e impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final CommunicationCenterDeepLinkParserHelper providesCommunicationCenterDeepLinkParserHelper(@NotNull CommunicationCenterDeepLinkParserHelperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final CouponCardDataItemFactory providesCouponCardViewModelFactory(@NotNull CouponCardDataItemFactoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final InterfaceC23924e<AbstractC31320d> providesDataStore(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getDataStore(context);
    }

    @NotNull
    public final DateFormatSource providesDateSource(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new DateFormatProvider(context);
    }

    @NotNull
    public final RedirectNegativeFeedbackDirectWordLauncher providesDirectWordLauncher(@NotNull DirectWordLauncher directWordLauncher) {
        Intrinsics.checkNotNullParameter(directWordLauncher, "directWordLauncher");
        return directWordLauncher;
    }

    @NotNull
    public final FlightsCollectionCarouselAnalyticsActionHandler providesFlightsCollectionCarouselAnalyticsActionHandler(@NotNull FlightsCollectionCarouselAnalyticsActionHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final GlobalNavActionHandler providesGlobalNavActionHandler(@NotNull GlobalNavActionHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final GlobalNavLobProvider providesGlobalNavLobProvider(@NotNull GlobalNavLobProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final InAppReviewTracking providesInAppReviewTracking(@NotNull InAppReviewTrackingImpl inAppReviewTracking) {
        Intrinsics.checkNotNullParameter(inAppReviewTracking, "inAppReviewTracking");
        return inAppReviewTracking;
    }

    @NotNull
    public final IntentFactory providesIntentFactory(@NotNull IntentFactoryImpl imp) {
        Intrinsics.checkNotNullParameter(imp, "imp");
        return imp;
    }

    @NotNull
    public final LastActivitySignalDataParser providesLastActivitySignalDataParser(@NotNull LastActivitySignalDataParserImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MerchItemFactory providesMerchItemFactory(@NotNull MerchItemFactoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MerchStorefrontHelper providesMerchStorefrontHelper(@NotNull MerchStorefrontHelperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MojoCustomDeserializer providesMojoCustomDeserializer(@NotNull C34830s objectMapper) {
        Intrinsics.checkNotNullParameter(objectMapper, "objectMapper");
        return new MojoCustomDeserializer(objectMapper);
    }

    @NotNull
    public final MojoQueryDataParser providesMojoDataParser(@NotNull MojoQueryDataParserImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final C34830s providesMojoObjectMapper(@NotNull final MojoCustomDeserializer mojoCustomDeserializer) {
        Intrinsics.checkNotNullParameter(mojoCustomDeserializer, "mojoCustomDeserializer");
        C34830s c34830s = new C34830s();
        c34830s.m104134q(EnumC34819h.FAIL_ON_UNKNOWN_PROPERTIES, false);
        C75818c c75818c = new C75818c();
        c75818c.m237493l(new AbstractC44134g() { // from class: com.expedia.bookings.dagger.AppModule$providesMojoObjectMapper$1$1$1
            @Override // lj3.AbstractC44134g
            public AbstractC34822k<?> modifyDeserializer(C34817f config, AbstractC34814c beanDesc, AbstractC34822k<?> deserializer) {
                return mojoCustomDeserializer;
            }
        });
        c34830s.m104111K(c75818c);
        return c34830s;
    }

    @NotNull
    public final INavUtilsWrapper providesNavUtilsRouter(@NotNull NavUtilsWrapper impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final NavigateToSignInActionHandler providesNavigateToSignInActionHandler(@NotNull NavigateToSignInActionHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final INoOpAccountRefresher providesNoOpAccountRefresher() {
        return new NoOpAccountRefresher();
    }

    @NotNull
    public final InterfaceC85671k providesOKCCApplicationWebViewLauncher(@NotNull OKCCApplicationWebViewLauncherImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final C34830s providesObjectMapper() {
        C34830s c34830s = new C34830s();
        c34830s.m104134q(EnumC34819h.FAIL_ON_UNKNOWN_PROPERTIES, false);
        return c34830s;
    }

    @NotNull
    public final PackagesCollectionCarouselAnalyticsActionHandler providesPackagesCollectionCarouselAnalyticsActionHandler(@NotNull PackagesCollectionCarouselAnalyticsActionHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final RecentSearchesCarouselDataParser providesRecentSearchDataParser(@NotNull RecentSearchesCarouselDataParserImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final RedirectNegativeFeedbackTracking providesRedirectNegativeFeedbackTracking(@NotNull RedirectNegativeFeedbackTrackingImpl redirectNegativeFeedbackTracking) {
        Intrinsics.checkNotNullParameter(redirectNegativeFeedbackTracking, "redirectNegativeFeedbackTracking");
        return redirectNegativeFeedbackTracking;
    }

    @NotNull
    public final ReferAFriendTracking providesReferAFriendTracking(@NotNull ReferAFriendTrackingImpl referAFriendTracking) {
        Intrinsics.checkNotNullParameter(referAFriendTracking, "referAFriendTracking");
        return referAFriendTracking;
    }

    @NotNull
    public final ReviewSheetControllerFactory providesReviewSheetControllerFactory(@NotNull IoUtilsWrapper ioUtils) {
        Intrinsics.checkNotNullParameter(ioUtils, "ioUtils");
        return new ReviewSheetControllerFactoryImpl(ioUtils);
    }

    @NotNull
    public final SDUIMojoDataFactory providesSDUIMojoData(@NotNull SDUIMojoDataFactoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final SignInPromptItemFactory providesSignInItemFactory(@NotNull SignInPromptItemFactoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final String providesTemplateApiBaseURL(@NotNull EndpointProviderInterface endpointProvider) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        return endpointProvider.getE3EndpointUrl();
    }

    @NotNull
    public final TemplateContextProvider providesTemplateCtxProvider(@NotNull TemplateContextProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final TripFolderOfflineDataSource providesTripFolderOfflineDataSource(@NotNull TripFolderOfflineDataSourceImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final TripItinBuilderUserPreferencesDataSource providesTripItinBuilderUserPreferencesDataSource(@NotNull TripItinBuilderUserPreferencesDataSourceImpl tripItinBuilderUserPreferencesDataSource) {
        Intrinsics.checkNotNullParameter(tripItinBuilderUserPreferencesDataSource, "tripItinBuilderUserPreferencesDataSource");
        return tripItinBuilderUserPreferencesDataSource;
    }

    @NotNull
    public final TripSyncStateModel providesTripSyncStateModel() {
        return new TripSyncStateModelImpl();
    }

    @NotNull
    public final SDUISearchFormRouter sDUISearchFormRouter(@NotNull SDUISearchFormRouterImpl router) {
        Intrinsics.checkNotNullParameter(router, "router");
        return router;
    }

    @NotNull
    public final SignInTracking signInTracking(@NotNull SignInTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}

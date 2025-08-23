package com.expedia.bookings.androidcommon.dagger;

import com.expedia.android.design.component.dialog.helper.UDSDialogHelper;
import com.expedia.bookings.androidcommon.BexSystemClock;
import com.expedia.bookings.androidcommon.BexSystemClockImpl;
import com.expedia.bookings.androidcommon.abacus.AbacusAndFeatureConfigDownloader;
import com.expedia.bookings.androidcommon.abacus.AbacusAndFeatureConfigDownloaderImpl;
import com.expedia.bookings.androidcommon.ads.AdvertisingIdProvider;
import com.expedia.bookings.androidcommon.ads.AdvertisingIdSource;
import com.expedia.bookings.androidcommon.animation.LottieCompositionFactory;
import com.expedia.bookings.androidcommon.animation.LottieCompositionFactoryImpl;
import com.expedia.bookings.androidcommon.calendar.CalendarDateProvider;
import com.expedia.bookings.androidcommon.calendar.CalendarDateSource;
import com.expedia.bookings.androidcommon.checkout.WebViewHeaderProvider;
import com.expedia.bookings.androidcommon.checkout.WebViewHeaderProviderImpl;
import com.expedia.bookings.androidcommon.connectivity.AndroidNetworkConnectivity;
import com.expedia.bookings.androidcommon.connectivity.NetworkConnectivity;
import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory;
import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactoryImpl;
import com.expedia.bookings.androidcommon.download.FileDownloadDispatcher;
import com.expedia.bookings.androidcommon.download.FileDownloadDispatcherImpl;
import com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactory;
import com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactoryImpl;
import com.expedia.bookings.androidcommon.globalnav.LoyaltyOneKeyCashConfigFactory;
import com.expedia.bookings.androidcommon.globalnav.LoyaltyOneKeyCashConfigFactoryImpl;
import com.expedia.bookings.androidcommon.itin.ItinFilters;
import com.expedia.bookings.androidcommon.itin.ItinFiltersSource;
import com.expedia.bookings.androidcommon.location.LocationProvider;
import com.expedia.bookings.androidcommon.location.LocationProviderImpl;
import com.expedia.bookings.androidcommon.map.EGCameraUpdateFactory;
import com.expedia.bookings.androidcommon.map.EGCameraUpdateFactoryImpl;
import com.expedia.bookings.androidcommon.map.MapPinFactory;
import com.expedia.bookings.androidcommon.map.MapPinFactoryImpl;
import com.expedia.bookings.androidcommon.map.MapStyleProvider;
import com.expedia.bookings.androidcommon.map.MapStyleProviderImpl;
import com.expedia.bookings.androidcommon.pos.GetPointOfSaleIdImpl;
import com.expedia.bookings.androidcommon.searchentry.ProductSelectorActionFactory;
import com.expedia.bookings.androidcommon.searchentry.ProductSelectorActionFactoryImpl;
import com.expedia.bookings.androidcommon.socialshare.utils.IScreenshotUtil;
import com.expedia.bookings.androidcommon.socialshare.utils.ScreenshotUtil;
import com.expedia.bookings.androidcommon.splashscreen.SplashScreenLaunchListener;
import com.expedia.bookings.androidcommon.splashscreen.SplashScreenLaunchListenerImpl;
import com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingAllowedProvider;
import com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingAllowedProviderImpl;
import com.expedia.bookings.androidcommon.startup.AppLaunchTypeEvaluator;
import com.expedia.bookings.androidcommon.startup.AppLaunchTypeEvaluatorImpl;
import com.expedia.bookings.androidcommon.startup.AppStartupStateTracker;
import com.expedia.bookings.androidcommon.startup.AppStartupStateTrackerImpl;
import com.expedia.bookings.androidcommon.stories.StoriesRepoImpl;
import com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepo;
import com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepoImpl;
import com.expedia.bookings.androidcommon.trustwidget.EFRService;
import com.expedia.bookings.androidcommon.trustwidget.EFRServiceImpl;
import com.expedia.bookings.androidcommon.trustwidget.TrustWidgetPayloadProvider;
import com.expedia.bookings.androidcommon.trustwidget.TrustWidgetPayloadProviderImpl;
import com.expedia.bookings.androidcommon.util.ScreenDimensionProvider;
import com.expedia.bookings.androidcommon.util.ScreenDimensionSource;
import com.expedia.bookings.androidcommon.utils.AccessibilityState;
import com.expedia.bookings.androidcommon.utils.AccessibilityStateImpl;
import com.expedia.bookings.androidcommon.utils.AndroidTextUtils;
import com.expedia.bookings.androidcommon.utils.AndroidTextUtilsImpl;
import com.expedia.bookings.androidcommon.utils.AppLocalesProvider;
import com.expedia.bookings.androidcommon.utils.AppLocalesProviderImpl;
import com.expedia.bookings.androidcommon.utils.DeviceTypeProvider;
import com.expedia.bookings.androidcommon.utils.DeviceTypeSource;
import com.expedia.bookings.androidcommon.utils.EGResourceFinder;
import com.expedia.bookings.androidcommon.utils.FontProvider;
import com.expedia.bookings.androidcommon.utils.FontProviderImpl;
import com.expedia.bookings.androidcommon.utils.HardwareKeyboardState;
import com.expedia.bookings.androidcommon.utils.HardwareKeyboardStateImpl;
import com.expedia.bookings.androidcommon.utils.IconResIdHolderFactory;
import com.expedia.bookings.androidcommon.utils.IconResIdHolderFactoryImpl;
import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import com.expedia.bookings.androidcommon.utils.ServerXDebugTraceController;
import com.expedia.bookings.androidcommon.utils.SnackbarProvider;
import com.expedia.bookings.androidcommon.utils.SnackbarProviderImpl;
import com.expedia.bookings.androidcommon.utils.StartupTimeProvider;
import com.expedia.bookings.androidcommon.utils.StartupTimeProviderImpl;
import com.expedia.bookings.androidcommon.utils.StorageProvider;
import com.expedia.bookings.androidcommon.utils.StorageSource;
import com.expedia.bookings.androidcommon.utils.UriBuilder;
import com.expedia.bookings.androidcommon.utils.UriBuilderImpl;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.androidcommon.utils.UriProviderImpl;
import com.expedia.bookings.androidcommon.utils.VectorToBitmapDescriptorProvider;
import com.expedia.bookings.androidcommon.utils.VectorToBitmapDescriptorSource;
import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelperImpl;
import com.expedia.bookings.androidcommon.utils.fetchresource.FetchResources;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.imageloader.ImageLoader;
import com.expedia.bookings.androidcommon.utils.imageloader.PicassoImageLoader;
import com.expedia.bookings.androidcommon.utils.imageloader.SVGImageLoaderImpl;
import com.expedia.bookings.androidcommon.utils.network.NetworkUtil;
import com.expedia.bookings.androidcommon.utils.network.NetworkUtilImpl;
import com.expedia.bookings.androidcommon.utils.stringFetcher.HtmlCompat;
import com.expedia.bookings.androidcommon.utils.stringFetcher.IHtmlCompat;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils;
import com.expedia.bookings.platformfeatures.pos.GetPointOfSaleId;
import com.expedia.bookings.stories.StoriesRepo;
import com.expedia.bookings.trace.util.ServerXDebugTraceControllerImpl;
import com.expedia.bookings.utils.EGImageLoader;
import com.expedia.bookings.utils.SuggestionV4Utils;
import com.expedia.bookings.utils.UDSDialogWithImageHelperImpl;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import com.expedia.bookings.utils.inflater.EGLayoutInflaterImpl;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import com.expedia.bookings.utils.intent.EGIntentFactoryImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidCommonModule.kt */
@Metadata(m122959d1 = {"\u0000´\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\bH'J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000bH'J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u000eH'J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0011H'J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0014H'J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u0017H'J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u001aH'J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u001dH'J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0004\u001a\u00020 H'J\u0010\u0010!\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020#H'J\u0010\u0010$\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020&H'J\u0010\u0010'\u001a\u00020(2\u0006\u0010\u0004\u001a\u00020)H'J\u0010\u0010*\u001a\u00020+2\u0006\u0010\u0004\u001a\u00020,H'J\u0010\u0010-\u001a\u00020.2\u0006\u0010\u0004\u001a\u00020/H'J\u0010\u00100\u001a\u0002012\u0006\u0010\u0004\u001a\u000202H'J\u0010\u00103\u001a\u0002042\u0006\u0010\u0004\u001a\u000205H'J\u0010\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H'J\u0010\u0010:\u001a\u00020;2\u0006\u0010\u0004\u001a\u00020<H'J\u0010\u0010=\u001a\u00020>2\u0006\u0010\u0004\u001a\u00020?H'J\u0010\u0010@\u001a\u00020A2\u0006\u0010\u0004\u001a\u00020BH'J\u0010\u0010C\u001a\u00020D2\u0006\u0010\u0004\u001a\u00020EH'J\u0010\u0010F\u001a\u00020G2\u0006\u0010\u0004\u001a\u00020HH'J\u0010\u0010I\u001a\u00020J2\u0006\u0010\u0004\u001a\u00020KH'J\u0010\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020OH'J\u0010\u0010P\u001a\u00020Q2\u0006\u0010\u0004\u001a\u00020RH'J\u0010\u0010S\u001a\u00020T2\u0006\u0010\u0004\u001a\u00020UH'J\u0010\u0010V\u001a\u00020W2\u0006\u0010\u0004\u001a\u00020XH'J\u0010\u0010Y\u001a\u00020Z2\u0006\u0010\u0004\u001a\u00020[H'J\u0010\u0010\\\u001a\u00020]2\u0006\u0010\u0004\u001a\u00020^H'J\u0010\u0010_\u001a\u00020`2\u0006\u0010\u0004\u001a\u00020aH'J\u0010\u0010b\u001a\u00020c2\u0006\u0010\u0004\u001a\u00020dH'J\u0010\u0010e\u001a\u00020f2\u0006\u0010\u0004\u001a\u00020gH'J\u0010\u0010h\u001a\u00020i2\u0006\u0010\u0004\u001a\u00020jH'J\u0010\u0010k\u001a\u00020l2\u0006\u0010\u0004\u001a\u00020mH'J\u0010\u0010n\u001a\u00020o2\u0006\u0010\u0004\u001a\u00020pH'J\u0010\u0010q\u001a\u00020r2\u0006\u0010\u0004\u001a\u00020sH'J\u0010\u0010t\u001a\u00020u2\u0006\u0010\u0004\u001a\u00020vH'J\u0010\u0010w\u001a\u00020x2\u0006\u0010\u0004\u001a\u00020yH'J\u0010\u0010z\u001a\u00020{2\u0006\u0010\u0004\u001a\u00020|H'J\u0010\u0010}\u001a\u00020~2\u0006\u0010\u0004\u001a\u00020\u007fH'J\u0013\u0010\u0080\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u0004\u001a\u00030\u0082\u0001H'J\u0013\u0010\u0083\u0001\u001a\u00030\u0084\u00012\u0007\u0010\u0004\u001a\u00030\u0085\u0001H'J\u0013\u0010\u0086\u0001\u001a\u00030\u0087\u00012\u0007\u0010\u0004\u001a\u00030\u0088\u0001H'J\u0013\u0010\u0089\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u0004\u001a\u00030\u008b\u0001H'J\u0013\u0010\u008c\u0001\u001a\u00030\u008d\u00012\u0007\u0010\u0004\u001a\u00030\u008e\u0001H'J\u0013\u0010\u008f\u0001\u001a\u00030\u0090\u00012\u0007\u0010\u0004\u001a\u00030\u0091\u0001H'J\u0014\u0010\u0092\u0001\u001a\u00030\u0093\u00012\b\u0010\u0094\u0001\u001a\u00030\u0095\u0001H'J\u0014\u0010\u0096\u0001\u001a\u00030\u0097\u00012\b\u0010\u0098\u0001\u001a\u00030\u0099\u0001H'J\u0014\u0010\u009a\u0001\u001a\u00030\u009b\u00012\b\u0010\u009c\u0001\u001a\u00030\u009d\u0001H'J\u0014\u0010\u009e\u0001\u001a\u00030\u009f\u00012\b\u0010 \u0001\u001a\u00030¡\u0001H'J\u0013\u0010¢\u0001\u001a\u00030£\u00012\u0007\u0010\u0004\u001a\u00030¤\u0001H'J\u0013\u0010¥\u0001\u001a\u00030¦\u00012\u0007\u0010\u0004\u001a\u00030§\u0001H'J\u0013\u0010¨\u0001\u001a\u00030©\u00012\u0007\u0010\u0004\u001a\u00030ª\u0001H'¨\u0006«\u0001"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/dagger/AndroidCommonModule;", "", "bindsPrivacyTrackingAllowedProvider", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingAllowedProvider;", "impl", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingAllowedProviderImpl;", "udsDialogHelper", "Lcom/expedia/android/design/component/dialog/helper/UDSDialogHelper;", "Lcom/expedia/bookings/utils/UDSDialogWithImageHelperImpl;", "bindsStorageSource", "Lcom/expedia/bookings/androidcommon/utils/StorageSource;", "Lcom/expedia/bookings/androidcommon/utils/StorageProvider;", "bindsStringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringProvider;", "bindsSuggestionV4Utils", "Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;", "Lcom/expedia/bookings/utils/SuggestionV4Utils;", "bindsEGCameraUpdateFactory", "Lcom/expedia/bookings/androidcommon/map/EGCameraUpdateFactory;", "Lcom/expedia/bookings/androidcommon/map/EGCameraUpdateFactoryImpl;", "bindsItinFilters", "Lcom/expedia/bookings/androidcommon/itin/ItinFiltersSource;", "Lcom/expedia/bookings/androidcommon/itin/ItinFilters;", "bindsStoriesRepo", "Lcom/expedia/bookings/stories/StoriesRepo;", "Lcom/expedia/bookings/androidcommon/stories/StoriesRepoImpl;", "bindsTravelStoryRepo", "Lcom/expedia/bookings/androidcommon/travelStories/TravelStoriesRepo;", "Lcom/expedia/bookings/androidcommon/travelStories/TravelStoriesRepoImpl;", "getPointOfSaleId", "Lcom/expedia/bookings/platformfeatures/pos/GetPointOfSaleId;", "Lcom/expedia/bookings/androidcommon/pos/GetPointOfSaleIdImpl;", "deviceTypeSource", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeSource;", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;", "bindsImageLoader", "Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoader;", "Lcom/expedia/bookings/androidcommon/utils/imageloader/PicassoImageLoader;", "bindsABTestDownloader", "Lcom/expedia/bookings/androidcommon/abacus/AbacusAndFeatureConfigDownloader;", "Lcom/expedia/bookings/androidcommon/abacus/AbacusAndFeatureConfigDownloaderImpl;", "bindsFetchResources", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/FetchResources;", "bindsFontProvider", "Lcom/expedia/bookings/androidcommon/utils/FontProvider;", "Lcom/expedia/bookings/androidcommon/utils/FontProviderImpl;", "bindsLottieCompositionFactory", "Lcom/expedia/bookings/androidcommon/animation/LottieCompositionFactory;", "Lcom/expedia/bookings/androidcommon/animation/LottieCompositionFactoryImpl;", "bindsEGIntentFactory", "Lcom/expedia/bookings/utils/intent/EGIntentFactory;", "Lcom/expedia/bookings/utils/intent/EGIntentFactoryImpl;", "bindsUriProvider", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "uriProviderImpl", "Lcom/expedia/bookings/androidcommon/utils/UriProviderImpl;", "bindsServerXDebugTraceController", "Lcom/expedia/bookings/androidcommon/utils/ServerXDebugTraceController;", "Lcom/expedia/bookings/trace/util/ServerXDebugTraceControllerImpl;", "bindsAdvertisingIdSource", "Lcom/expedia/bookings/androidcommon/ads/AdvertisingIdSource;", "Lcom/expedia/bookings/androidcommon/ads/AdvertisingIdProvider;", "bindsVectorToBitmapDescriptorSource", "Lcom/expedia/bookings/androidcommon/utils/VectorToBitmapDescriptorSource;", "Lcom/expedia/bookings/androidcommon/utils/VectorToBitmapDescriptorProvider;", "bindsScreenDimensionSource", "Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;", "Lcom/expedia/bookings/androidcommon/util/ScreenDimensionProvider;", "bindsCalendarDateSource", "Lcom/expedia/bookings/androidcommon/calendar/CalendarDateSource;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarDateProvider;", "bindsUriBuilder", "Lcom/expedia/bookings/androidcommon/utils/UriBuilder;", "Lcom/expedia/bookings/androidcommon/utils/UriBuilderImpl;", "bindsCoroutineHelper", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "coroutineHelper", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelperImpl;", "bindsAndroidTextUtils", "Lcom/expedia/bookings/androidcommon/utils/AndroidTextUtils;", "Lcom/expedia/bookings/androidcommon/utils/AndroidTextUtilsImpl;", "bindsFileDownloadDispatcher", "Lcom/expedia/bookings/androidcommon/download/FileDownloadDispatcher;", "Lcom/expedia/bookings/androidcommon/download/FileDownloadDispatcherImpl;", "bindsMapStylizer", "Lcom/expedia/bookings/androidcommon/map/MapStyleProvider;", "Lcom/expedia/bookings/androidcommon/map/MapStyleProviderImpl;", "bindsHardwareKeyboardState", "Lcom/expedia/bookings/androidcommon/utils/HardwareKeyboardState;", "Lcom/expedia/bookings/androidcommon/utils/HardwareKeyboardStateImpl;", "bindsAccessibilityState", "Lcom/expedia/bookings/androidcommon/utils/AccessibilityState;", "Lcom/expedia/bookings/androidcommon/utils/AccessibilityStateImpl;", "bindsSnackbarProvider", "Lcom/expedia/bookings/androidcommon/utils/SnackbarProvider;", "Lcom/expedia/bookings/androidcommon/utils/SnackbarProviderImpl;", "bindsDrawableResIdHolderFactory", "Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;", "Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactoryImpl;", "bindsMapPinProvider", "Lcom/expedia/bookings/androidcommon/map/MapPinFactory;", "Lcom/expedia/bookings/androidcommon/map/MapPinFactoryImpl;", "bindsResourceFinder", "Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;", "Lcom/expedia/bookings/androidcommon/utils/EGResourceFinder;", "bindsIconResIdFactory", "Lcom/expedia/bookings/androidcommon/utils/IconResIdHolderFactory;", "Lcom/expedia/bookings/androidcommon/utils/IconResIdHolderFactoryImpl;", "bindsNetworkUtil", "Lcom/expedia/bookings/androidcommon/utils/network/NetworkUtil;", "Lcom/expedia/bookings/androidcommon/utils/network/NetworkUtilImpl;", "bindsTypographyFactory", "Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;", "Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactoryImpl;", "bindsEGLayoutInflater", "Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "Lcom/expedia/bookings/utils/inflater/EGLayoutInflaterImpl;", "bindsScreenshotUtil", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IScreenshotUtil;", "Lcom/expedia/bookings/androidcommon/socialshare/utils/ScreenshotUtil;", "bindsEGImageLoader", "Lcom/expedia/bookings/utils/EGImageLoader;", "Lcom/expedia/bookings/androidcommon/utils/imageloader/SVGImageLoaderImpl;", "bindsHtmlCompat", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/IHtmlCompat;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/HtmlCompat$HtmlCompatNougat;", "bindsNetworkConnectivity", "Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;", "Lcom/expedia/bookings/androidcommon/connectivity/AndroidNetworkConnectivity;", "bindsProductSelectorActionFactory", "Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorActionFactory;", "Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorActionFactoryImpl;", "bindsLoyaltyOneKeyCashConfigFactory", "Lcom/expedia/bookings/androidcommon/globalnav/LoyaltyOneKeyCashConfigFactory;", "Lcom/expedia/bookings/androidcommon/globalnav/LoyaltyOneKeyCashConfigFactoryImpl;", "bindsWebViewHeaderProvider", "Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProviderImpl;", "bindsAppLocalesProvider", "Lcom/expedia/bookings/androidcommon/utils/AppLocalesProvider;", "Lcom/expedia/bookings/androidcommon/utils/AppLocalesProviderImpl;", "bindsLocationProvider", "Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "Lcom/expedia/bookings/androidcommon/location/LocationProviderImpl;", "bindsBexSystemClock", "Lcom/expedia/bookings/androidcommon/BexSystemClock;", "bexSystemClockImpl", "Lcom/expedia/bookings/androidcommon/BexSystemClockImpl;", "bindsAppLaunchTypeEvaluator", "Lcom/expedia/bookings/androidcommon/startup/AppLaunchTypeEvaluator;", "appLaunchTypeEvaluatorImpl", "Lcom/expedia/bookings/androidcommon/startup/AppLaunchTypeEvaluatorImpl;", "bindsStartupTimeProvider", "Lcom/expedia/bookings/androidcommon/utils/StartupTimeProvider;", "startupTimeProviderImpl", "Lcom/expedia/bookings/androidcommon/utils/StartupTimeProviderImpl;", "bindsAppStartupStateTracker", "Lcom/expedia/bookings/androidcommon/startup/AppStartupStateTracker;", "appStartupStateTracker", "Lcom/expedia/bookings/androidcommon/startup/AppStartupStateTrackerImpl;", "bindsSplashScreenLaunchListener", "Lcom/expedia/bookings/androidcommon/splashscreen/SplashScreenLaunchListener;", "Lcom/expedia/bookings/androidcommon/splashscreen/SplashScreenLaunchListenerImpl;", "bindsTrustWidgetPayloadProvider", "Lcom/expedia/bookings/androidcommon/trustwidget/TrustWidgetPayloadProvider;", "Lcom/expedia/bookings/androidcommon/trustwidget/TrustWidgetPayloadProviderImpl;", "bindsEFRService", "Lcom/expedia/bookings/androidcommon/trustwidget/EFRService;", "Lcom/expedia/bookings/androidcommon/trustwidget/EFRServiceImpl;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface AndroidCommonModule {
    @NotNull
    AbacusAndFeatureConfigDownloader bindsABTestDownloader(@NotNull AbacusAndFeatureConfigDownloaderImpl impl);

    @NotNull
    AccessibilityState bindsAccessibilityState(@NotNull AccessibilityStateImpl impl);

    @NotNull
    AdvertisingIdSource bindsAdvertisingIdSource(@NotNull AdvertisingIdProvider impl);

    @NotNull
    AndroidTextUtils bindsAndroidTextUtils(@NotNull AndroidTextUtilsImpl impl);

    @NotNull
    AppLaunchTypeEvaluator bindsAppLaunchTypeEvaluator(@NotNull AppLaunchTypeEvaluatorImpl appLaunchTypeEvaluatorImpl);

    @NotNull
    AppLocalesProvider bindsAppLocalesProvider(@NotNull AppLocalesProviderImpl impl);

    @NotNull
    AppStartupStateTracker bindsAppStartupStateTracker(@NotNull AppStartupStateTrackerImpl appStartupStateTracker);

    @NotNull
    BexSystemClock bindsBexSystemClock(@NotNull BexSystemClockImpl bexSystemClockImpl);

    @NotNull
    CalendarDateSource bindsCalendarDateSource(@NotNull CalendarDateProvider impl);

    @NotNull
    CoroutineHelper bindsCoroutineHelper(@NotNull CoroutineHelperImpl coroutineHelper);

    @NotNull
    DrawableResIdHolderFactory bindsDrawableResIdHolderFactory(@NotNull DrawableResIdHolderFactoryImpl impl);

    @NotNull
    EFRService bindsEFRService(@NotNull EFRServiceImpl impl);

    @NotNull
    EGCameraUpdateFactory bindsEGCameraUpdateFactory(@NotNull EGCameraUpdateFactoryImpl impl);

    @NotNull
    EGImageLoader bindsEGImageLoader(@NotNull SVGImageLoaderImpl impl);

    @NotNull
    EGIntentFactory bindsEGIntentFactory(@NotNull EGIntentFactoryImpl impl);

    @NotNull
    EGLayoutInflater bindsEGLayoutInflater(@NotNull EGLayoutInflaterImpl impl);

    @NotNull
    IFetchResources bindsFetchResources(@NotNull FetchResources impl);

    @NotNull
    FileDownloadDispatcher bindsFileDownloadDispatcher(@NotNull FileDownloadDispatcherImpl impl);

    @NotNull
    FontProvider bindsFontProvider(@NotNull FontProviderImpl impl);

    @NotNull
    HardwareKeyboardState bindsHardwareKeyboardState(@NotNull HardwareKeyboardStateImpl impl);

    @NotNull
    IHtmlCompat bindsHtmlCompat(@NotNull HtmlCompat.HtmlCompatNougat impl);

    @NotNull
    IconResIdHolderFactory bindsIconResIdFactory(@NotNull IconResIdHolderFactoryImpl impl);

    @NotNull
    ImageLoader bindsImageLoader(@NotNull PicassoImageLoader impl);

    @NotNull
    ItinFiltersSource bindsItinFilters(@NotNull ItinFilters impl);

    @NotNull
    LocationProvider bindsLocationProvider(@NotNull LocationProviderImpl impl);

    @NotNull
    LottieCompositionFactory bindsLottieCompositionFactory(@NotNull LottieCompositionFactoryImpl impl);

    @NotNull
    LoyaltyOneKeyCashConfigFactory bindsLoyaltyOneKeyCashConfigFactory(@NotNull LoyaltyOneKeyCashConfigFactoryImpl impl);

    @NotNull
    MapPinFactory bindsMapPinProvider(@NotNull MapPinFactoryImpl impl);

    @NotNull
    MapStyleProvider bindsMapStylizer(@NotNull MapStyleProviderImpl impl);

    @NotNull
    NetworkConnectivity bindsNetworkConnectivity(@NotNull AndroidNetworkConnectivity impl);

    @NotNull
    NetworkUtil bindsNetworkUtil(@NotNull NetworkUtilImpl impl);

    @NotNull
    PrivacyTrackingAllowedProvider bindsPrivacyTrackingAllowedProvider(@NotNull PrivacyTrackingAllowedProviderImpl impl);

    @NotNull
    ProductSelectorActionFactory bindsProductSelectorActionFactory(@NotNull ProductSelectorActionFactoryImpl impl);

    @NotNull
    ResourceFinder bindsResourceFinder(@NotNull EGResourceFinder impl);

    @NotNull
    ScreenDimensionSource bindsScreenDimensionSource(@NotNull ScreenDimensionProvider impl);

    @NotNull
    IScreenshotUtil bindsScreenshotUtil(@NotNull ScreenshotUtil impl);

    @NotNull
    ServerXDebugTraceController bindsServerXDebugTraceController(@NotNull ServerXDebugTraceControllerImpl impl);

    @NotNull
    SnackbarProvider bindsSnackbarProvider(@NotNull SnackbarProviderImpl impl);

    @NotNull
    SplashScreenLaunchListener bindsSplashScreenLaunchListener(@NotNull SplashScreenLaunchListenerImpl impl);

    @NotNull
    StartupTimeProvider bindsStartupTimeProvider(@NotNull StartupTimeProviderImpl startupTimeProviderImpl);

    @NotNull
    StorageSource bindsStorageSource(@NotNull StorageProvider impl);

    @NotNull
    StoriesRepo bindsStoriesRepo(@NotNull StoriesRepoImpl impl);

    @NotNull
    StringSource bindsStringSource(@NotNull StringProvider impl);

    @NotNull
    ISuggestionV4Utils bindsSuggestionV4Utils(@NotNull SuggestionV4Utils impl);

    @NotNull
    TravelStoriesRepo bindsTravelStoryRepo(@NotNull TravelStoriesRepoImpl impl);

    @NotNull
    TrustWidgetPayloadProvider bindsTrustWidgetPayloadProvider(@NotNull TrustWidgetPayloadProviderImpl impl);

    @NotNull
    EGCTypographyItemFactory bindsTypographyFactory(@NotNull EGCTypographyItemFactoryImpl impl);

    @NotNull
    UriBuilder bindsUriBuilder(@NotNull UriBuilderImpl impl);

    @NotNull
    UriProvider bindsUriProvider(@NotNull UriProviderImpl uriProviderImpl);

    @NotNull
    VectorToBitmapDescriptorSource bindsVectorToBitmapDescriptorSource(@NotNull VectorToBitmapDescriptorProvider impl);

    @NotNull
    WebViewHeaderProvider bindsWebViewHeaderProvider(@NotNull WebViewHeaderProviderImpl impl);

    @NotNull
    DeviceTypeSource deviceTypeSource(@NotNull DeviceTypeProvider impl);

    @NotNull
    GetPointOfSaleId getPointOfSaleId(@NotNull GetPointOfSaleIdImpl impl);

    @NotNull
    UDSDialogHelper udsDialogHelper(@NotNull UDSDialogWithImageHelperImpl impl);
}

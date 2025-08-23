package com.expedia.bookings.itin.scopes;

import android.content.SharedPreferences;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.androidcommon.itin.ItinSource;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.FontProvider;
import com.expedia.bookings.androidcommon.utils.IDialogLauncher;
import com.expedia.bookings.androidcommon.utils.PhoneCallUtil;
import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.androidcommon.utils.imageloader.ImageLoader;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.itin.helpers.FindTripFolderHelper;
import com.expedia.bookings.itin.helpers.GuestAndSharedHelper;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.itin.tripstore.ItinRepoInterface;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.utils.ITripSyncManager;
import com.expedia.bookings.itin.tripstore.utils.TripFoldersLastUpdatedTimeUtil;
import com.expedia.bookings.itin.utils.BrandConfigProvider;
import com.expedia.bookings.itin.utils.ITripTextUtil;
import com.expedia.bookings.itin.utils.IUserLoginStateProvider;
import com.expedia.bookings.itin.utils.navigation.ItinActivityLauncher;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.itin.utils.tracking.ITripsTracking;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.DateFormatSource;
import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.bookings.utils.IToaster;
import vt3.C78331a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripDetailsScope_Factory implements InterfaceC86007c<TripDetailsScope> {
    private final InterfaceC83974a<ABTestEvaluator> abacusProvider;
    private final InterfaceC83974a<ItinActivityLauncher> activityLauncherProvider;
    private final InterfaceC83974a<BrandConfigProvider> brandConfigurationProvider;
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<DateFormatSource> dateFormatSourceProvider;
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<IDialogLauncher> dialogLauncherProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<FeatureSource> featuresProvider;
    private final InterfaceC83974a<FindTripFolderHelper> findTripFolderHelperProvider;
    private final InterfaceC83974a<FontProvider> fontProvider;
    private final InterfaceC83974a<GuestAndSharedHelper> guestAndSharedHelperProvider;
    private final InterfaceC83974a<ItinIdentifier> identifierProvider;
    private final InterfaceC83974a<ImageLoader> imageLoaderProvider;
    private final InterfaceC83974a<ItinRepoInterface> itinRepoProvider;
    private final InterfaceC83974a<C78331a<Itin>> itinSubjectProvider;
    private final InterfaceC83974a<ItinSource> jsonUtilProvider;
    private final InterfaceC83974a<TripFoldersLastUpdatedTimeUtil> lastUpdatedTimeUtilProvider;
    private final InterfaceC83974a<InterfaceC4149x> lifecycleOwnerProvider;
    private final InterfaceC83974a<PhoneCallUtil> phoneCallUtilProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;
    private final InterfaceC83974a<StringSource> stringsProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<IToaster> toasterProvider;
    private final InterfaceC83974a<ITripSyncManager> tripSyncManagerProvider;
    private final InterfaceC83974a<ITripTextUtil> tripTextUtilProvider;
    private final InterfaceC83974a<TripsFeatureEligibilityChecker> tripsEligibilityCheckerProvider;
    private final InterfaceC83974a<ITripsTracking> tripsTrackingProvider;
    private final InterfaceC83974a<String> typeProvider;
    private final InterfaceC83974a<String> urlAnchorProvider;
    private final InterfaceC83974a<IUserLoginStateProvider> userLoginStateProvider;
    private final InterfaceC83974a<UserState> userStateProvider;
    private final InterfaceC83974a<WebViewLauncher> webViewLauncherProvider;

    public TripDetailsScope_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<WebViewLauncher> interfaceC83974a2, InterfaceC83974a<ItinActivityLauncher> interfaceC83974a3, InterfaceC83974a<IDialogLauncher> interfaceC83974a4, InterfaceC83974a<ItinSource> interfaceC83974a5, InterfaceC83974a<ITripsTracking> interfaceC83974a6, InterfaceC83974a<IToaster> interfaceC83974a7, InterfaceC83974a<PhoneCallUtil> interfaceC83974a8, InterfaceC83974a<ItinRepoInterface> interfaceC83974a9, InterfaceC83974a<InterfaceC4149x> interfaceC83974a10, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a11, InterfaceC83974a<String> interfaceC83974a12, InterfaceC83974a<String> interfaceC83974a13, InterfaceC83974a<ABTestEvaluator> interfaceC83974a14, InterfaceC83974a<C78331a<Itin>> interfaceC83974a15, InterfaceC83974a<DateTimeSource> interfaceC83974a16, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a17, InterfaceC83974a<FeatureSource> interfaceC83974a18, InterfaceC83974a<ITripSyncManager> interfaceC83974a19, InterfaceC83974a<TripFoldersLastUpdatedTimeUtil> interfaceC83974a20, InterfaceC83974a<ITripTextUtil> interfaceC83974a21, InterfaceC83974a<IUserLoginStateProvider> interfaceC83974a22, InterfaceC83974a<SharedPreferences> interfaceC83974a23, InterfaceC83974a<ItinIdentifier> interfaceC83974a24, InterfaceC83974a<FindTripFolderHelper> interfaceC83974a25, InterfaceC83974a<FontProvider> interfaceC83974a26, InterfaceC83974a<BrandConfigProvider> interfaceC83974a27, InterfaceC83974a<GuestAndSharedHelper> interfaceC83974a28, InterfaceC83974a<SystemEventLogger> interfaceC83974a29, InterfaceC83974a<UserState> interfaceC83974a30, InterfaceC83974a<DateFormatSource> interfaceC83974a31, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a32, InterfaceC83974a<BrandNameSource> interfaceC83974a33, InterfaceC83974a<ImageLoader> interfaceC83974a34) {
        this.stringsProvider = interfaceC83974a;
        this.webViewLauncherProvider = interfaceC83974a2;
        this.activityLauncherProvider = interfaceC83974a3;
        this.dialogLauncherProvider = interfaceC83974a4;
        this.jsonUtilProvider = interfaceC83974a5;
        this.tripsTrackingProvider = interfaceC83974a6;
        this.toasterProvider = interfaceC83974a7;
        this.phoneCallUtilProvider = interfaceC83974a8;
        this.itinRepoProvider = interfaceC83974a9;
        this.lifecycleOwnerProvider = interfaceC83974a10;
        this.posInfoProvider = interfaceC83974a11;
        this.typeProvider = interfaceC83974a12;
        this.urlAnchorProvider = interfaceC83974a13;
        this.abacusProvider = interfaceC83974a14;
        this.itinSubjectProvider = interfaceC83974a15;
        this.dateTimeSourceProvider = interfaceC83974a16;
        this.endpointProvider = interfaceC83974a17;
        this.featuresProvider = interfaceC83974a18;
        this.tripSyncManagerProvider = interfaceC83974a19;
        this.lastUpdatedTimeUtilProvider = interfaceC83974a20;
        this.tripTextUtilProvider = interfaceC83974a21;
        this.userLoginStateProvider = interfaceC83974a22;
        this.sharedPreferencesProvider = interfaceC83974a23;
        this.identifierProvider = interfaceC83974a24;
        this.findTripFolderHelperProvider = interfaceC83974a25;
        this.fontProvider = interfaceC83974a26;
        this.brandConfigurationProvider = interfaceC83974a27;
        this.guestAndSharedHelperProvider = interfaceC83974a28;
        this.systemEventLoggerProvider = interfaceC83974a29;
        this.userStateProvider = interfaceC83974a30;
        this.dateFormatSourceProvider = interfaceC83974a31;
        this.tripsEligibilityCheckerProvider = interfaceC83974a32;
        this.brandNameSourceProvider = interfaceC83974a33;
        this.imageLoaderProvider = interfaceC83974a34;
    }

    public static TripDetailsScope_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<WebViewLauncher> interfaceC83974a2, InterfaceC83974a<ItinActivityLauncher> interfaceC83974a3, InterfaceC83974a<IDialogLauncher> interfaceC83974a4, InterfaceC83974a<ItinSource> interfaceC83974a5, InterfaceC83974a<ITripsTracking> interfaceC83974a6, InterfaceC83974a<IToaster> interfaceC83974a7, InterfaceC83974a<PhoneCallUtil> interfaceC83974a8, InterfaceC83974a<ItinRepoInterface> interfaceC83974a9, InterfaceC83974a<InterfaceC4149x> interfaceC83974a10, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a11, InterfaceC83974a<String> interfaceC83974a12, InterfaceC83974a<String> interfaceC83974a13, InterfaceC83974a<ABTestEvaluator> interfaceC83974a14, InterfaceC83974a<C78331a<Itin>> interfaceC83974a15, InterfaceC83974a<DateTimeSource> interfaceC83974a16, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a17, InterfaceC83974a<FeatureSource> interfaceC83974a18, InterfaceC83974a<ITripSyncManager> interfaceC83974a19, InterfaceC83974a<TripFoldersLastUpdatedTimeUtil> interfaceC83974a20, InterfaceC83974a<ITripTextUtil> interfaceC83974a21, InterfaceC83974a<IUserLoginStateProvider> interfaceC83974a22, InterfaceC83974a<SharedPreferences> interfaceC83974a23, InterfaceC83974a<ItinIdentifier> interfaceC83974a24, InterfaceC83974a<FindTripFolderHelper> interfaceC83974a25, InterfaceC83974a<FontProvider> interfaceC83974a26, InterfaceC83974a<BrandConfigProvider> interfaceC83974a27, InterfaceC83974a<GuestAndSharedHelper> interfaceC83974a28, InterfaceC83974a<SystemEventLogger> interfaceC83974a29, InterfaceC83974a<UserState> interfaceC83974a30, InterfaceC83974a<DateFormatSource> interfaceC83974a31, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a32, InterfaceC83974a<BrandNameSource> interfaceC83974a33, InterfaceC83974a<ImageLoader> interfaceC83974a34) {
        return new TripDetailsScope_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24, interfaceC83974a25, interfaceC83974a26, interfaceC83974a27, interfaceC83974a28, interfaceC83974a29, interfaceC83974a30, interfaceC83974a31, interfaceC83974a32, interfaceC83974a33, interfaceC83974a34);
    }

    public static TripDetailsScope newInstance(StringSource stringSource, WebViewLauncher webViewLauncher, ItinActivityLauncher itinActivityLauncher, IDialogLauncher iDialogLauncher, ItinSource itinSource, ITripsTracking iTripsTracking, IToaster iToaster, PhoneCallUtil phoneCallUtil, ItinRepoInterface itinRepoInterface, InterfaceC4149x interfaceC4149x, IPOSInfoProvider iPOSInfoProvider, String str, String str2, ABTestEvaluator aBTestEvaluator, C78331a<Itin> c78331a, DateTimeSource dateTimeSource, EndpointProviderInterface endpointProviderInterface, FeatureSource featureSource, ITripSyncManager iTripSyncManager, TripFoldersLastUpdatedTimeUtil tripFoldersLastUpdatedTimeUtil, ITripTextUtil iTripTextUtil, IUserLoginStateProvider iUserLoginStateProvider, SharedPreferences sharedPreferences, ItinIdentifier itinIdentifier, FindTripFolderHelper findTripFolderHelper, FontProvider fontProvider, BrandConfigProvider brandConfigProvider, GuestAndSharedHelper guestAndSharedHelper, SystemEventLogger systemEventLogger, UserState userState, DateFormatSource dateFormatSource, TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker, BrandNameSource brandNameSource, ImageLoader imageLoader) {
        return new TripDetailsScope(stringSource, webViewLauncher, itinActivityLauncher, iDialogLauncher, itinSource, iTripsTracking, iToaster, phoneCallUtil, itinRepoInterface, interfaceC4149x, iPOSInfoProvider, str, str2, aBTestEvaluator, c78331a, dateTimeSource, endpointProviderInterface, featureSource, iTripSyncManager, tripFoldersLastUpdatedTimeUtil, iTripTextUtil, iUserLoginStateProvider, sharedPreferences, itinIdentifier, findTripFolderHelper, fontProvider, brandConfigProvider, guestAndSharedHelper, systemEventLogger, userState, dateFormatSource, tripsFeatureEligibilityChecker, brandNameSource, imageLoader);
    }

    @Override // xt3.InterfaceC83974a
    public TripDetailsScope get() {
        return newInstance(this.stringsProvider.get(), this.webViewLauncherProvider.get(), this.activityLauncherProvider.get(), this.dialogLauncherProvider.get(), this.jsonUtilProvider.get(), this.tripsTrackingProvider.get(), this.toasterProvider.get(), this.phoneCallUtilProvider.get(), this.itinRepoProvider.get(), this.lifecycleOwnerProvider.get(), this.posInfoProvider.get(), this.typeProvider.get(), this.urlAnchorProvider.get(), this.abacusProvider.get(), this.itinSubjectProvider.get(), this.dateTimeSourceProvider.get(), this.endpointProvider.get(), this.featuresProvider.get(), this.tripSyncManagerProvider.get(), this.lastUpdatedTimeUtilProvider.get(), this.tripTextUtilProvider.get(), this.userLoginStateProvider.get(), this.sharedPreferencesProvider.get(), this.identifierProvider.get(), this.findTripFolderHelperProvider.get(), this.fontProvider.get(), this.brandConfigurationProvider.get(), this.guestAndSharedHelperProvider.get(), this.systemEventLoggerProvider.get(), this.userStateProvider.get(), this.dateFormatSourceProvider.get(), this.tripsEligibilityCheckerProvider.get(), this.brandNameSourceProvider.get(), this.imageLoaderProvider.get());
    }
}

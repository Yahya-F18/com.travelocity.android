package com.expedia.p148vm.launch;

import android.content.Context;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.appstartup.AppStartupDeeplinkHandler;
import com.expedia.bookings.creditcard.utils.OKCCApplicationRouter;
import com.expedia.bookings.deeplink.AffiliateShopDeeplinkHandler;
import com.expedia.bookings.deeplink.CopyDuaidDeepLinkHandler;
import com.expedia.bookings.deeplink.DeepLinkIntentExtra;
import com.expedia.bookings.deeplink.MerchandisingCampaignDeepLinkRouter;
import com.expedia.bookings.deeplink.TripsSDUIDeepLinkRouter;
import com.expedia.bookings.engagement.util.EngagementBucketingUtil;
import com.expedia.bookings.itin.utils.TripsDeeplinkRouter;
import com.expedia.bookings.launch.referral.invite.InviteFriendDeepLinkUtil;
import com.expedia.bookings.p082lx.deeplinkrouter.LXDeepLinkRouter;
import com.expedia.bookings.packages.deeplink.PackageIntentBuilder;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.tnl.ForceBucketingDeeplinkHandler;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tracking.DeepLinkTracking;
import com.expedia.bookings.utils.AboutUtils;
import com.expedia.bookings.utils.DebugInfoUtilsWrapper;
import com.expedia.bookings.utils.SocialUtilsWrapper;
import com.expedia.bookings.utils.navigation.CarNavUtils;
import com.expedia.bookings.utils.navigation.FlightNavUtils;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import com.expedia.bookings.utils.navigation.PackageNavUtils;
import com.expedia.communications.deeplink.CommunicationCenterDeeplinkHandler;
import com.expedia.deeplink.handler.ShoppingDeepLinkHandler;
import com.expedia.destination.DestinationDeeplinkRouter;
import com.expedia.hotels.deeplink.HotelIntentBuilder;
import com.expedia.hotels.tracking.HotelTracking;
import com.expedia.util.ForceEnableFeatureFlagHelper;
import com.expedia.util.ServerSideABTestBucketingUtil;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DeepLinkRouter_Factory implements InterfaceC86007c<DeepLinkRouter> {
    private final InterfaceC83974a<AboutUtils> aboutUtilsProvider;
    private final InterfaceC83974a<AffiliateShopDeeplinkHandler> affiliateShopDeepLinkHandlerProvider;
    private final InterfaceC83974a<AffiliateTokenSource> affiliateTokenSourceProvider;
    private final InterfaceC83974a<AppStartupDeeplinkHandler> appStartupDeeplinkHandlerProvider;
    private final InterfaceC83974a<CarNavUtils> carNavUtilsProvider;
    private final InterfaceC83974a<CommunicationCenterDeeplinkHandler> communicationCenterDeeplinkHandlerProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<CopyDuaidDeepLinkHandler> copyDuaidDeepLinkHandlerProvider;
    private final InterfaceC83974a<DebugInfoUtilsWrapper> debugInfoUtilsProvider;
    private final InterfaceC83974a<DeepLinkIntentExtra> deepLinkIntentExtraProvider;
    private final InterfaceC83974a<DeepLinkTracking> deepLinkTrackingProvider;
    private final InterfaceC83974a<DestinationDeeplinkRouter> destinationDeepLinkRouterProvider;
    private final InterfaceC83974a<EngagementBucketingUtil> engagementBucketingUtilProvider;
    private final InterfaceC83974a<FlightMetaSearchParamsFactory> flightMetaSearchParamsFactoryProvider;
    private final InterfaceC83974a<FlightNavUtils> flightNavUtilsProvider;
    private final InterfaceC83974a<FlightSearchParamsFactory> flightSearchParamsFactoryProvider;
    private final InterfaceC83974a<ForceBucketingDeeplinkHandler> forceBucketingDeeplinkHandlerProvider;
    private final InterfaceC83974a<ForceEnableFeatureFlagHelper> forceEnableFeatureFlagHelperProvider;
    private final InterfaceC83974a<HotelIntentBuilder> hotelIntentBuilderImplProvider;
    private final InterfaceC83974a<HotelLauncher> hotelLauncherProvider;
    private final InterfaceC83974a<HotelTracking> hotelTrackingProvider;
    private final InterfaceC83974a<InviteFriendDeepLinkUtil> inviteFriendDeepLinkUtilProvider;
    private final InterfaceC83974a<LXDeepLinkRouter> lxDeeplinkRouterProvider;
    private final InterfaceC83974a<MerchandisingCampaignDeepLinkRouter> merchandisingCampaignDeepLinkRouterProvider;
    private final InterfaceC83974a<NavUtilsWrapper> navUtilsProvider;
    private final InterfaceC83974a<OKCCApplicationRouter> okccApplicationRouterProvider;
    private final InterfaceC83974a<PackageIntentBuilder> packageIntentBuilderProvider;
    private final InterfaceC83974a<PackageNavUtils> packageNavUtilsProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<ServerSideABTestBucketingUtil> serverSideABTestBucketingUtilProvider;
    private final InterfaceC83974a<ShoppingDeepLinkHandler> shoppingDeepLinkHandlerProvider;
    private final InterfaceC83974a<SocialUtilsWrapper> socialUtilsProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;
    private final InterfaceC83974a<TripsDeeplinkRouter> tripsDeeplinkRouterProvider;
    private final InterfaceC83974a<TripsSDUIDeepLinkRouter> tripsSDUIDeepLinkRouterProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;
    private final InterfaceC83974a<WebViewLauncher> webViewLauncherProvider;

    public DeepLinkRouter_Factory(InterfaceC83974a<HotelIntentBuilder> interfaceC83974a, InterfaceC83974a<PackageIntentBuilder> interfaceC83974a2, InterfaceC83974a<Context> interfaceC83974a3, InterfaceC83974a<PointOfSaleSource> interfaceC83974a4, InterfaceC83974a<IUserStateManager> interfaceC83974a5, InterfaceC83974a<StringSource> interfaceC83974a6, InterfaceC83974a<ForceEnableFeatureFlagHelper> interfaceC83974a7, InterfaceC83974a<DebugInfoUtilsWrapper> interfaceC83974a8, InterfaceC83974a<SocialUtilsWrapper> interfaceC83974a9, InterfaceC83974a<NavUtilsWrapper> interfaceC83974a10, InterfaceC83974a<HotelLauncher> interfaceC83974a11, InterfaceC83974a<LXDeepLinkRouter> interfaceC83974a12, InterfaceC83974a<FlightNavUtils> interfaceC83974a13, InterfaceC83974a<CarNavUtils> interfaceC83974a14, InterfaceC83974a<PackageNavUtils> interfaceC83974a15, InterfaceC83974a<HotelTracking> interfaceC83974a16, InterfaceC83974a<FlightSearchParamsFactory> interfaceC83974a17, InterfaceC83974a<FlightMetaSearchParamsFactory> interfaceC83974a18, InterfaceC83974a<TripsDeeplinkRouter> interfaceC83974a19, InterfaceC83974a<InviteFriendDeepLinkUtil> interfaceC83974a20, InterfaceC83974a<DeepLinkTracking> interfaceC83974a21, InterfaceC83974a<ServerSideABTestBucketingUtil> interfaceC83974a22, InterfaceC83974a<WebViewLauncher> interfaceC83974a23, InterfaceC83974a<TripsSDUIDeepLinkRouter> interfaceC83974a24, InterfaceC83974a<MerchandisingCampaignDeepLinkRouter> interfaceC83974a25, InterfaceC83974a<DestinationDeeplinkRouter> interfaceC83974a26, InterfaceC83974a<AboutUtils> interfaceC83974a27, InterfaceC83974a<DeepLinkIntentExtra> interfaceC83974a28, InterfaceC83974a<ForceBucketingDeeplinkHandler> interfaceC83974a29, InterfaceC83974a<TnLEvaluator> interfaceC83974a30, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a31, InterfaceC83974a<CopyDuaidDeepLinkHandler> interfaceC83974a32, InterfaceC83974a<EngagementBucketingUtil> interfaceC83974a33, InterfaceC83974a<OKCCApplicationRouter> interfaceC83974a34, InterfaceC83974a<CommunicationCenterDeeplinkHandler> interfaceC83974a35, InterfaceC83974a<ShoppingDeepLinkHandler> interfaceC83974a36, InterfaceC83974a<AffiliateShopDeeplinkHandler> interfaceC83974a37, InterfaceC83974a<AffiliateTokenSource> interfaceC83974a38, InterfaceC83974a<AppStartupDeeplinkHandler> interfaceC83974a39) {
        this.hotelIntentBuilderImplProvider = interfaceC83974a;
        this.packageIntentBuilderProvider = interfaceC83974a2;
        this.contextProvider = interfaceC83974a3;
        this.pointOfSaleSourceProvider = interfaceC83974a4;
        this.userStateManagerProvider = interfaceC83974a5;
        this.stringSourceProvider = interfaceC83974a6;
        this.forceEnableFeatureFlagHelperProvider = interfaceC83974a7;
        this.debugInfoUtilsProvider = interfaceC83974a8;
        this.socialUtilsProvider = interfaceC83974a9;
        this.navUtilsProvider = interfaceC83974a10;
        this.hotelLauncherProvider = interfaceC83974a11;
        this.lxDeeplinkRouterProvider = interfaceC83974a12;
        this.flightNavUtilsProvider = interfaceC83974a13;
        this.carNavUtilsProvider = interfaceC83974a14;
        this.packageNavUtilsProvider = interfaceC83974a15;
        this.hotelTrackingProvider = interfaceC83974a16;
        this.flightSearchParamsFactoryProvider = interfaceC83974a17;
        this.flightMetaSearchParamsFactoryProvider = interfaceC83974a18;
        this.tripsDeeplinkRouterProvider = interfaceC83974a19;
        this.inviteFriendDeepLinkUtilProvider = interfaceC83974a20;
        this.deepLinkTrackingProvider = interfaceC83974a21;
        this.serverSideABTestBucketingUtilProvider = interfaceC83974a22;
        this.webViewLauncherProvider = interfaceC83974a23;
        this.tripsSDUIDeepLinkRouterProvider = interfaceC83974a24;
        this.merchandisingCampaignDeepLinkRouterProvider = interfaceC83974a25;
        this.destinationDeepLinkRouterProvider = interfaceC83974a26;
        this.aboutUtilsProvider = interfaceC83974a27;
        this.deepLinkIntentExtraProvider = interfaceC83974a28;
        this.forceBucketingDeeplinkHandlerProvider = interfaceC83974a29;
        this.tnlEvaluatorProvider = interfaceC83974a30;
        this.userLoginStateChangeListenerProvider = interfaceC83974a31;
        this.copyDuaidDeepLinkHandlerProvider = interfaceC83974a32;
        this.engagementBucketingUtilProvider = interfaceC83974a33;
        this.okccApplicationRouterProvider = interfaceC83974a34;
        this.communicationCenterDeeplinkHandlerProvider = interfaceC83974a35;
        this.shoppingDeepLinkHandlerProvider = interfaceC83974a36;
        this.affiliateShopDeepLinkHandlerProvider = interfaceC83974a37;
        this.affiliateTokenSourceProvider = interfaceC83974a38;
        this.appStartupDeeplinkHandlerProvider = interfaceC83974a39;
    }

    public static DeepLinkRouter_Factory create(InterfaceC83974a<HotelIntentBuilder> interfaceC83974a, InterfaceC83974a<PackageIntentBuilder> interfaceC83974a2, InterfaceC83974a<Context> interfaceC83974a3, InterfaceC83974a<PointOfSaleSource> interfaceC83974a4, InterfaceC83974a<IUserStateManager> interfaceC83974a5, InterfaceC83974a<StringSource> interfaceC83974a6, InterfaceC83974a<ForceEnableFeatureFlagHelper> interfaceC83974a7, InterfaceC83974a<DebugInfoUtilsWrapper> interfaceC83974a8, InterfaceC83974a<SocialUtilsWrapper> interfaceC83974a9, InterfaceC83974a<NavUtilsWrapper> interfaceC83974a10, InterfaceC83974a<HotelLauncher> interfaceC83974a11, InterfaceC83974a<LXDeepLinkRouter> interfaceC83974a12, InterfaceC83974a<FlightNavUtils> interfaceC83974a13, InterfaceC83974a<CarNavUtils> interfaceC83974a14, InterfaceC83974a<PackageNavUtils> interfaceC83974a15, InterfaceC83974a<HotelTracking> interfaceC83974a16, InterfaceC83974a<FlightSearchParamsFactory> interfaceC83974a17, InterfaceC83974a<FlightMetaSearchParamsFactory> interfaceC83974a18, InterfaceC83974a<TripsDeeplinkRouter> interfaceC83974a19, InterfaceC83974a<InviteFriendDeepLinkUtil> interfaceC83974a20, InterfaceC83974a<DeepLinkTracking> interfaceC83974a21, InterfaceC83974a<ServerSideABTestBucketingUtil> interfaceC83974a22, InterfaceC83974a<WebViewLauncher> interfaceC83974a23, InterfaceC83974a<TripsSDUIDeepLinkRouter> interfaceC83974a24, InterfaceC83974a<MerchandisingCampaignDeepLinkRouter> interfaceC83974a25, InterfaceC83974a<DestinationDeeplinkRouter> interfaceC83974a26, InterfaceC83974a<AboutUtils> interfaceC83974a27, InterfaceC83974a<DeepLinkIntentExtra> interfaceC83974a28, InterfaceC83974a<ForceBucketingDeeplinkHandler> interfaceC83974a29, InterfaceC83974a<TnLEvaluator> interfaceC83974a30, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a31, InterfaceC83974a<CopyDuaidDeepLinkHandler> interfaceC83974a32, InterfaceC83974a<EngagementBucketingUtil> interfaceC83974a33, InterfaceC83974a<OKCCApplicationRouter> interfaceC83974a34, InterfaceC83974a<CommunicationCenterDeeplinkHandler> interfaceC83974a35, InterfaceC83974a<ShoppingDeepLinkHandler> interfaceC83974a36, InterfaceC83974a<AffiliateShopDeeplinkHandler> interfaceC83974a37, InterfaceC83974a<AffiliateTokenSource> interfaceC83974a38, InterfaceC83974a<AppStartupDeeplinkHandler> interfaceC83974a39) {
        return new DeepLinkRouter_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23, interfaceC83974a24, interfaceC83974a25, interfaceC83974a26, interfaceC83974a27, interfaceC83974a28, interfaceC83974a29, interfaceC83974a30, interfaceC83974a31, interfaceC83974a32, interfaceC83974a33, interfaceC83974a34, interfaceC83974a35, interfaceC83974a36, interfaceC83974a37, interfaceC83974a38, interfaceC83974a39);
    }

    public static DeepLinkRouter newInstance(HotelIntentBuilder hotelIntentBuilder, PackageIntentBuilder packageIntentBuilder, Context context, PointOfSaleSource pointOfSaleSource, IUserStateManager iUserStateManager, StringSource stringSource, ForceEnableFeatureFlagHelper forceEnableFeatureFlagHelper, DebugInfoUtilsWrapper debugInfoUtilsWrapper, SocialUtilsWrapper socialUtilsWrapper, NavUtilsWrapper navUtilsWrapper, HotelLauncher hotelLauncher, LXDeepLinkRouter lXDeepLinkRouter, FlightNavUtils flightNavUtils, CarNavUtils carNavUtils, PackageNavUtils packageNavUtils, HotelTracking hotelTracking, FlightSearchParamsFactory flightSearchParamsFactory, FlightMetaSearchParamsFactory flightMetaSearchParamsFactory, TripsDeeplinkRouter tripsDeeplinkRouter, InviteFriendDeepLinkUtil inviteFriendDeepLinkUtil, DeepLinkTracking deepLinkTracking, ServerSideABTestBucketingUtil serverSideABTestBucketingUtil, WebViewLauncher webViewLauncher, TripsSDUIDeepLinkRouter tripsSDUIDeepLinkRouter, MerchandisingCampaignDeepLinkRouter merchandisingCampaignDeepLinkRouter, DestinationDeeplinkRouter destinationDeeplinkRouter, AboutUtils aboutUtils, DeepLinkIntentExtra deepLinkIntentExtra, ForceBucketingDeeplinkHandler forceBucketingDeeplinkHandler, TnLEvaluator tnLEvaluator, UserLoginStateChangeListener userLoginStateChangeListener, CopyDuaidDeepLinkHandler copyDuaidDeepLinkHandler, EngagementBucketingUtil engagementBucketingUtil, OKCCApplicationRouter oKCCApplicationRouter, CommunicationCenterDeeplinkHandler communicationCenterDeeplinkHandler, ShoppingDeepLinkHandler shoppingDeepLinkHandler, AffiliateShopDeeplinkHandler affiliateShopDeeplinkHandler, AffiliateTokenSource affiliateTokenSource, AppStartupDeeplinkHandler appStartupDeeplinkHandler) {
        return new DeepLinkRouter(hotelIntentBuilder, packageIntentBuilder, context, pointOfSaleSource, iUserStateManager, stringSource, forceEnableFeatureFlagHelper, debugInfoUtilsWrapper, socialUtilsWrapper, navUtilsWrapper, hotelLauncher, lXDeepLinkRouter, flightNavUtils, carNavUtils, packageNavUtils, hotelTracking, flightSearchParamsFactory, flightMetaSearchParamsFactory, tripsDeeplinkRouter, inviteFriendDeepLinkUtil, deepLinkTracking, serverSideABTestBucketingUtil, webViewLauncher, tripsSDUIDeepLinkRouter, merchandisingCampaignDeepLinkRouter, destinationDeeplinkRouter, aboutUtils, deepLinkIntentExtra, forceBucketingDeeplinkHandler, tnLEvaluator, userLoginStateChangeListener, copyDuaidDeepLinkHandler, engagementBucketingUtil, oKCCApplicationRouter, communicationCenterDeeplinkHandler, shoppingDeepLinkHandler, affiliateShopDeeplinkHandler, affiliateTokenSource, appStartupDeeplinkHandler);
    }

    @Override // xt3.InterfaceC83974a
    public DeepLinkRouter get() {
        return newInstance(this.hotelIntentBuilderImplProvider.get(), this.packageIntentBuilderProvider.get(), this.contextProvider.get(), this.pointOfSaleSourceProvider.get(), this.userStateManagerProvider.get(), this.stringSourceProvider.get(), this.forceEnableFeatureFlagHelperProvider.get(), this.debugInfoUtilsProvider.get(), this.socialUtilsProvider.get(), this.navUtilsProvider.get(), this.hotelLauncherProvider.get(), this.lxDeeplinkRouterProvider.get(), this.flightNavUtilsProvider.get(), this.carNavUtilsProvider.get(), this.packageNavUtilsProvider.get(), this.hotelTrackingProvider.get(), this.flightSearchParamsFactoryProvider.get(), this.flightMetaSearchParamsFactoryProvider.get(), this.tripsDeeplinkRouterProvider.get(), this.inviteFriendDeepLinkUtilProvider.get(), this.deepLinkTrackingProvider.get(), this.serverSideABTestBucketingUtilProvider.get(), this.webViewLauncherProvider.get(), this.tripsSDUIDeepLinkRouterProvider.get(), this.merchandisingCampaignDeepLinkRouterProvider.get(), this.destinationDeepLinkRouterProvider.get(), this.aboutUtilsProvider.get(), this.deepLinkIntentExtraProvider.get(), this.forceBucketingDeeplinkHandlerProvider.get(), this.tnlEvaluatorProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.copyDuaidDeepLinkHandlerProvider.get(), this.engagementBucketingUtilProvider.get(), this.okccApplicationRouterProvider.get(), this.communicationCenterDeeplinkHandlerProvider.get(), this.shoppingDeepLinkHandlerProvider.get(), this.affiliateShopDeepLinkHandlerProvider.get(), this.affiliateTokenSourceProvider.get(), this.appStartupDeeplinkHandlerProvider.get());
    }
}

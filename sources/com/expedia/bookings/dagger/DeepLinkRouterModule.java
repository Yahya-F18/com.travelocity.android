package com.expedia.bookings.dagger;

import android.content.Context;
import androidx.view.AbstractC4086d1;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.dagger.ViewModelKey;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.ChatBotWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.car.utils.CarsIntentProvider;
import com.expedia.bookings.dagger.tags.DeepLinkRouterScope;
import com.expedia.bookings.deeplink.CopyDuaidDeepLinkHandler;
import com.expedia.bookings.deeplink.CopyDuaidDeepLinkHandlerImpl;
import com.expedia.bookings.deeplink.DeepLinkLogger;
import com.expedia.bookings.deeplink.DeeplinkRedirectResolver;
import com.expedia.bookings.deeplink.HomeDeepLink;
import com.expedia.bookings.deeplink.IDeepLinkRouter;
import com.expedia.bookings.deeplink.ShortlyHostnameSource;
import com.expedia.bookings.deeplink.TripsSDUIDeepLinkRouter;
import com.expedia.bookings.deeplink.TripsSDUIDeepLinkRouterImpl;
import com.expedia.bookings.engagement.util.EngagementBucketingUtil;
import com.expedia.bookings.engagement.util.EngagementBucketingUtilImpl;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.itin.utils.WebViewLauncherImpl;
import com.expedia.bookings.launch.referral.FriendReferralLauncher;
import com.expedia.bookings.launch.referral.invite.InviteFriendDeepLinkUtil;
import com.expedia.bookings.p082lx.deeplinkrouter.LXDeepLinkRouter;
import com.expedia.bookings.p082lx.deeplinkrouter.LXDeepLinkRouterImpl;
import com.expedia.bookings.packages.deeplink.PackageIntentBuilder;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.HTMLServices;
import com.expedia.bookings.services.deeplinks.DeeplinkRedirectService;
import com.expedia.bookings.tracking.DeepLinkTracking;
import com.expedia.bookings.utils.AboutUtils;
import com.expedia.bookings.utils.DeepLinkAnalytics;
import com.expedia.bookings.utils.IToaster;
import com.expedia.bookings.utils.OmnitureDeepLinkAnalytics;
import com.expedia.bookings.utils.intent.IntentFactory;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import com.expedia.communications.deeplink.CommunicationCenterDeeplinkHandler;
import com.expedia.communications.deeplink.CommunicationCenterDeeplinkHandlerImpl;
import com.expedia.hotels.constants.HotelsSharedTrackingConstants;
import com.expedia.p125lx.common.LXUtils;
import com.expedia.p125lx.tracking.LXSearchTracking;
import com.expedia.p125lx.tracking.LXSearchTrackingSource;
import com.expedia.p148vm.launch.DeepLinkRouter;
import com.expedia.p148vm.launch.DeepLinkRouterViewModel;
import com.expedia.p148vm.launch.DeepLinkRouterViewModelImpl;
import com.expedia.util.SystemTimeSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeepLinkRouterModule.kt */
@Metadata(m122959d1 = {"\u0000Ì\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJA\u0010(\u001a\u00020'2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b(\u0010)J\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u0002002\u0006\u0010+\u001a\u00020/H\u0007¢\u0006\u0004\b1\u00102J\u0017\u00106\u001a\u0002052\u0006\u00104\u001a\u000203H\u0007¢\u0006\u0004\b6\u00107J\u0017\u0010;\u001a\u00020:2\u0006\u00109\u001a\u000208H\u0007¢\u0006\u0004\b;\u0010<J\u0017\u0010A\u001a\u00020>2\u0006\u00109\u001a\u00020=H\u0001¢\u0006\u0004\b?\u0010@J\u000f\u0010C\u001a\u00020BH\u0007¢\u0006\u0004\bC\u0010DJ1\u0010L\u001a\u00020K2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010F\u001a\u00020E2\u0006\u0010H\u001a\u00020G2\u0006\u0010J\u001a\u00020IH\u0007¢\u0006\u0004\bL\u0010MJ\u000f\u0010O\u001a\u00020NH\u0007¢\u0006\u0004\bO\u0010PJ!\u0010X\u001a\u00020U2\u0006\u0010R\u001a\u00020Q2\b\b\u0001\u0010T\u001a\u00020SH\u0001¢\u0006\u0004\bV\u0010WJ7\u0010f\u001a\u00020c2\u0006\u0010Z\u001a\u00020Y2\u0006\u0010\\\u001a\u00020[2\u0006\u0010^\u001a\u00020]2\u0006\u0010`\u001a\u00020_2\u0006\u0010b\u001a\u00020aH\u0001¢\u0006\u0004\bd\u0010eJ/\u0010o\u001a\u00020n2\u0006\u0010h\u001a\u00020g2\u0006\u0010i\u001a\u0002032\u0006\u0010k\u001a\u00020j2\u0006\u0010m\u001a\u00020lH\u0007¢\u0006\u0004\bo\u0010pJ\u000f\u0010r\u001a\u00020qH\u0007¢\u0006\u0004\br\u0010sJ\u0017\u0010v\u001a\u00020u2\u0006\u00109\u001a\u00020tH\u0007¢\u0006\u0004\bv\u0010w¨\u0006x"}, m122960d2 = {"Lcom/expedia/bookings/dagger/DeepLinkRouterModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/packages/deeplink/PackageIntentBuilder;", "providePackageIntentBuilder", "(Landroid/content/Context;)Lcom/expedia/bookings/packages/deeplink/PackageIntentBuilder;", "Lcom/expedia/hotels/constants/HotelsSharedTrackingConstants;", "provideHotelsSharedTrackingConstants", "()Lcom/expedia/hotels/constants/HotelsSharedTrackingConstants;", "Lcom/expedia/lx/tracking/LXSearchTrackingSource;", "provideLXTracking", "()Lcom/expedia/lx/tracking/LXSearchTrackingSource;", "Lcom/expedia/lx/common/LXUtils;", "provideLXUtils", "()Lcom/expedia/lx/common/LXUtils;", "Lcom/expedia/bookings/utils/DeepLinkAnalytics;", "provideDeepLinkAnalytics", "()Lcom/expedia/bookings/utils/DeepLinkAnalytics;", "Lcom/expedia/vm/launch/DeepLinkRouterViewModelImpl;", "viewModel", "Lcom/expedia/vm/launch/DeepLinkRouterViewModel;", "provideDeepLinkRouterViewModel", "(Lcom/expedia/vm/launch/DeepLinkRouterViewModelImpl;)Lcom/expedia/vm/launch/DeepLinkRouterViewModel;", "Landroidx/lifecycle/d1;", "provideDeepLinkRouterViewModelImpl", "(Lcom/expedia/vm/launch/DeepLinkRouterViewModelImpl;)Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/androidcommon/utils/ChatBotWebViewLauncher;", "chatBotWebViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "egWebViewLauncher", "Lcom/expedia/bookings/car/utils/CarsIntentProvider;", "carsIntentProvider", "Lcom/expedia/bookings/utils/intent/IntentFactory;", "intentFactory", "Lcom/expedia/bookings/utils/IToaster;", "toaster", "Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;", "providesWebViewLauncher", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/utils/ChatBotWebViewLauncher;Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;Lcom/expedia/bookings/car/utils/CarsIntentProvider;Lcom/expedia/bookings/utils/intent/IntentFactory;Lcom/expedia/bookings/utils/IToaster;)Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;", "Lcom/expedia/vm/launch/DeepLinkRouter;", "router", "Lcom/expedia/bookings/deeplink/IDeepLinkRouter;", "provideIDeepLinkRouter", "(Lcom/expedia/vm/launch/DeepLinkRouter;)Lcom/expedia/bookings/deeplink/IDeepLinkRouter;", "Lcom/expedia/bookings/lx/deeplinkrouter/LXDeepLinkRouterImpl;", "Lcom/expedia/bookings/lx/deeplinkrouter/LXDeepLinkRouter;", "providesLXDeeplinkRouter", "(Lcom/expedia/bookings/lx/deeplinkrouter/LXDeepLinkRouterImpl;)Lcom/expedia/bookings/lx/deeplinkrouter/LXDeepLinkRouter;", "Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "wrapper", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "provideINavUtilsWrapper", "(Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;)Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "Lcom/expedia/bookings/deeplink/CopyDuaidDeepLinkHandlerImpl;", "impl", "Lcom/expedia/bookings/deeplink/CopyDuaidDeepLinkHandler;", "providesCopyDuaidDeepLinkHandler", "(Lcom/expedia/bookings/deeplink/CopyDuaidDeepLinkHandlerImpl;)Lcom/expedia/bookings/deeplink/CopyDuaidDeepLinkHandler;", "Lcom/expedia/communications/deeplink/CommunicationCenterDeeplinkHandlerImpl;", "Lcom/expedia/communications/deeplink/CommunicationCenterDeeplinkHandler;", "provideCommunicationCenterDeeplinkHandler$project_travelocityRelease", "(Lcom/expedia/communications/deeplink/CommunicationCenterDeeplinkHandlerImpl;)Lcom/expedia/communications/deeplink/CommunicationCenterDeeplinkHandler;", "provideCommunicationCenterDeeplinkHandler", "Lcom/expedia/bookings/deeplink/TripsSDUIDeepLinkRouter;", "providesTripsSDUIDeepLinkRouter", "()Lcom/expedia/bookings/deeplink/TripsSDUIDeepLinkRouter;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Lcom/expedia/bookings/utils/AboutUtils;", "provideAboutUtils", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/bookings/server/EndpointProviderInterface;)Lcom/expedia/bookings/utils/AboutUtils;", "Lcom/expedia/bookings/tracking/DeepLinkTracking;", "provideDeeplinkTracking", "()Lcom/expedia/bookings/tracking/DeepLinkTracking;", "Lokhttp3/OkHttpClient;", "okHttpClient", "Lokhttp3/Interceptor;", "interceptor", "Lcom/expedia/bookings/services/HTMLServices;", "provideHtmlServices$project_travelocityRelease", "(Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;)Lcom/expedia/bookings/services/HTMLServices;", "provideHtmlServices", "Lcom/expedia/bookings/services/deeplinks/DeeplinkRedirectService;", "deeplinkRedirectService", "Lcom/expedia/util/SystemTimeSource;", "systemTimeSource", "Lcom/expedia/bookings/deeplink/ShortlyHostnameSource;", "shortlyHostnameSource", "Lcom/expedia/bookings/features/FeatureSource;", "featureSource", "Lcom/expedia/bookings/deeplink/DeepLinkLogger;", "deepLinkLogger", "Lcom/expedia/bookings/deeplink/DeeplinkRedirectResolver;", "provideDeeplinkRedirectResolver$project_travelocityRelease", "(Lcom/expedia/bookings/services/deeplinks/DeeplinkRedirectService;Lcom/expedia/util/SystemTimeSource;Lcom/expedia/bookings/deeplink/ShortlyHostnameSource;Lcom/expedia/bookings/features/FeatureSource;Lcom/expedia/bookings/deeplink/DeepLinkLogger;)Lcom/expedia/bookings/deeplink/DeeplinkRedirectResolver;", "provideDeeplinkRedirectResolver", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "navUtilsWrapper", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/launch/referral/FriendReferralLauncher;", "friendReferralLauncher", "Lcom/expedia/bookings/launch/referral/invite/InviteFriendDeepLinkUtil;", "provideDeepLinkInviteFriendUtil", "(Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/launch/referral/FriendReferralLauncher;)Lcom/expedia/bookings/launch/referral/invite/InviteFriendDeepLinkUtil;", "Lcom/expedia/bookings/deeplink/HomeDeepLink;", "provideHomeDeepLink", "()Lcom/expedia/bookings/deeplink/HomeDeepLink;", "Lcom/expedia/bookings/engagement/util/EngagementBucketingUtilImpl;", "Lcom/expedia/bookings/engagement/util/EngagementBucketingUtil;", "provideEngagementBucketingUtil", "(Lcom/expedia/bookings/engagement/util/EngagementBucketingUtilImpl;)Lcom/expedia/bookings/engagement/util/EngagementBucketingUtil;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DeepLinkRouterModule {
    public static final int $stable = 0;

    @NotNull
    public final AboutUtils provideAboutUtils(@NotNull Context context, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull EndpointProviderInterface endpointProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        return new AboutUtils(context, pointOfSaleSource, productFlavourFeatureConfig, endpointProvider);
    }

    @NotNull
    /* renamed from: provideCommunicationCenterDeeplinkHandler$project_travelocityRelease */
    public final CommunicationCenterDeeplinkHandler m40701x8005e177(@NotNull CommunicationCenterDeeplinkHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @DeepLinkRouterScope
    @NotNull
    public final DeepLinkAnalytics provideDeepLinkAnalytics() {
        return new OmnitureDeepLinkAnalytics();
    }

    @DeepLinkRouterScope
    @NotNull
    public final InviteFriendDeepLinkUtil provideDeepLinkInviteFriendUtil(@NotNull ABTestEvaluator abTestEvaluator, @NotNull NavUtilsWrapper navUtilsWrapper, @NotNull IUserStateManager userStateManager, @NotNull FriendReferralLauncher friendReferralLauncher) {
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(navUtilsWrapper, "navUtilsWrapper");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(friendReferralLauncher, "friendReferralLauncher");
        return new InviteFriendDeepLinkUtil(navUtilsWrapper, abTestEvaluator, userStateManager, friendReferralLauncher);
    }

    @NotNull
    public final DeepLinkRouterViewModel provideDeepLinkRouterViewModel(@NotNull DeepLinkRouterViewModelImpl viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return viewModel;
    }

    @ViewModelKey(DeepLinkRouterViewModelImpl.class)
    @NotNull
    public final AbstractC4086d1 provideDeepLinkRouterViewModelImpl(@NotNull DeepLinkRouterViewModelImpl viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return viewModel;
    }

    @DeepLinkRouterScope
    @NotNull
    public final DeeplinkRedirectResolver provideDeeplinkRedirectResolver$project_travelocityRelease(@NotNull DeeplinkRedirectService deeplinkRedirectService, @NotNull SystemTimeSource systemTimeSource, @NotNull ShortlyHostnameSource shortlyHostnameSource, @NotNull FeatureSource featureSource, @NotNull DeepLinkLogger deepLinkLogger) {
        Intrinsics.checkNotNullParameter(deeplinkRedirectService, "deeplinkRedirectService");
        Intrinsics.checkNotNullParameter(systemTimeSource, "systemTimeSource");
        Intrinsics.checkNotNullParameter(shortlyHostnameSource, "shortlyHostnameSource");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        Intrinsics.checkNotNullParameter(deepLinkLogger, "deepLinkLogger");
        return new DeeplinkRedirectResolver(deeplinkRedirectService, systemTimeSource, shortlyHostnameSource, featureSource, deepLinkLogger);
    }

    @DeepLinkRouterScope
    @NotNull
    public final DeepLinkTracking provideDeeplinkTracking() {
        return new DeepLinkTracking();
    }

    @DeepLinkRouterScope
    @NotNull
    public final EngagementBucketingUtil provideEngagementBucketingUtil(@NotNull EngagementBucketingUtilImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final HomeDeepLink provideHomeDeepLink() {
        return new HomeDeepLink(false, null, 3, null);
    }

    @DeepLinkRouterScope
    @NotNull
    public final HotelsSharedTrackingConstants provideHotelsSharedTrackingConstants() {
        return new HotelsSharedTrackingConstants(true, null, 2, null);
    }

    @DeepLinkRouterScope
    @NotNull
    public final HTMLServices provideHtmlServices$project_travelocityRelease(@NotNull OkHttpClient okHttpClient, @NotNull Interceptor interceptor) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        return new HTMLServices(okHttpClient, interceptor);
    }

    @NotNull
    public final IDeepLinkRouter provideIDeepLinkRouter(@NotNull DeepLinkRouter router) {
        Intrinsics.checkNotNullParameter(router, "router");
        return router;
    }

    @NotNull
    public final INavUtilsWrapper provideINavUtilsWrapper(@NotNull NavUtilsWrapper wrapper) {
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        return wrapper;
    }

    @DeepLinkRouterScope
    @NotNull
    public final LXSearchTrackingSource provideLXTracking() {
        return LXSearchTracking.INSTANCE;
    }

    @NotNull
    public final LXUtils provideLXUtils() {
        return LXUtils.INSTANCE;
    }

    @DeepLinkRouterScope
    @NotNull
    public final PackageIntentBuilder providePackageIntentBuilder(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new PackageIntentBuilder(context);
    }

    @NotNull
    public final CopyDuaidDeepLinkHandler providesCopyDuaidDeepLinkHandler(@NotNull CopyDuaidDeepLinkHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final LXDeepLinkRouter providesLXDeeplinkRouter(@NotNull LXDeepLinkRouterImpl router) {
        Intrinsics.checkNotNullParameter(router, "router");
        return router;
    }

    @NotNull
    public final TripsSDUIDeepLinkRouter providesTripsSDUIDeepLinkRouter() {
        return TripsSDUIDeepLinkRouterImpl.INSTANCE;
    }

    @DeepLinkRouterScope
    @NotNull
    public final WebViewLauncher providesWebViewLauncher(@NotNull Context context, @NotNull ChatBotWebViewLauncher chatBotWebViewLauncher, @NotNull EGWebViewLauncher egWebViewLauncher, @NotNull CarsIntentProvider carsIntentProvider, @NotNull IntentFactory intentFactory, @NotNull IToaster toaster) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chatBotWebViewLauncher, "chatBotWebViewLauncher");
        Intrinsics.checkNotNullParameter(egWebViewLauncher, "egWebViewLauncher");
        Intrinsics.checkNotNullParameter(carsIntentProvider, "carsIntentProvider");
        Intrinsics.checkNotNullParameter(intentFactory, "intentFactory");
        Intrinsics.checkNotNullParameter(toaster, "toaster");
        return new WebViewLauncherImpl(context, egWebViewLauncher, chatBotWebViewLauncher, carsIntentProvider, intentFactory, toaster);
    }
}

package com.expedia.p148vm.launch;

import android.content.Intent;
import android.net.Uri;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.InterfaceC5605i0;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.analytics.appsflyer.AppsFlyerDeepLinkSource;
import com.expedia.analytics.appsflyer.AppsFlyerInitializer;
import com.expedia.analytics.legacy.branch.data.BranchSessionInitData;
import com.expedia.analytics.legacy.branch.data.BranchSessionInitResponseData;
import com.expedia.analytics.platformentry.PlatformEntryDataCollector;
import com.expedia.bookings.activity.DeepLinkRouterActivity;
import com.expedia.bookings.activity.RouterActivity;
import com.expedia.bookings.affiliate.affiliateshop.ShopsDeeplinkHandlerKt;
import com.expedia.bookings.androidcommon.abacus.AbacusAndFeatureConfigDownloader;
import com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager;
import com.expedia.bookings.appstartup.AppStartupDeeplinkHandler;
import com.expedia.bookings.launch.DeeplinkRefreshEvent;
import com.expedia.bookings.loyalty.OneKeyUser;
import com.expedia.bookings.platformfeatures.startup.AppStartupConstants;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.privacy.gdpr.consent.activity.TcfActivity;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.bookings.utils.BrandNameProvider;
import com.expedia.bookings.utils.RedirectionUrlResolver;
import com.expedia.bookings.utils.TrackingUtils;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.p148vm.AuthRefreshResult;
import com.expedia.p148vm.AuthRefresher;
import com.expedia.util.AppInitializerChecker;
import com.expedia.util.BranchUtil;
import com.expedia.util.CGPSerializableMap;
import com.expedia.util.RouterBucketingUtil;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import ws3.AbstractC80849q;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: DeepLinkRouterViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u0081\u00012\u00020\u00012\u00020\u0002:\u0002\u0081\u0001B\u0089\u0001\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)J:\u00100\u001a\u00020.2\u0006\u0010&\u001a\u00020%2!\u0010/\u001a\u001d\u0012\u0013\u0012\u00110%¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020.0*H\u0002¢\u0006\u0004\b0\u00101JB\u00104\u001a\u00020.2\u0006\u0010&\u001a\u00020%2\u0006\u00103\u001a\u0002022!\u0010/\u001a\u001d\u0012\u0013\u0012\u00110%¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020.0*H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020'2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J%\u0010<\u001a\u00020.2\u0006\u00107\u001a\u0002062\f\u0010;\u001a\b\u0012\u0004\u0012\u00020.0:H\u0002¢\u0006\u0004\b<\u0010=J%\u0010>\u001a\u00020.2\u0006\u00107\u001a\u0002062\f\u0010;\u001a\b\u0012\u0004\u0012\u00020.0:H\u0002¢\u0006\u0004\b>\u0010=J%\u0010?\u001a\u00020.2\u0006\u00107\u001a\u0002062\f\u0010;\u001a\b\u0012\u0004\u0012\u00020.0:H\u0002¢\u0006\u0004\b?\u0010=J%\u0010@\u001a\u00020.2\u0006\u00107\u001a\u0002062\f\u0010;\u001a\b\u0012\u0004\u0012\u00020.0:H\u0002¢\u0006\u0004\b@\u0010=JA\u0010G\u001a\u00020.2\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020'2\u0012\u0010E\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020.0*2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020.0:H\u0002¢\u0006\u0004\bG\u0010HJ%\u0010I\u001a\u00020.2\u0006\u00107\u001a\u0002062\f\u0010;\u001a\b\u0012\u0004\u0012\u00020.0:H\u0002¢\u0006\u0004\bI\u0010=J\u001f\u0010K\u001a\u00020.2\u0006\u0010J\u001a\u00020D2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\bK\u0010LJ-\u0010N\u001a\u00020.2\u0006\u0010B\u001a\u00020A2\u0006\u0010M\u001a\u00020'2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020.0:H\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020.H\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020.H\u0016¢\u0006\u0004\bR\u0010QJJ\u0010T\u001a\u00020.2\u0006\u0010&\u001a\u00020%2\u0006\u0010S\u001a\u00020'2\u0006\u00103\u001a\u0002022!\u0010/\u001a\u001d\u0012\u0013\u0012\u00110%¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020.0*H\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010W\u001a\u00020'2\u0006\u0010V\u001a\u00020%H\u0016¢\u0006\u0004\bW\u0010)J\u0017\u0010X\u001a\u00020'2\u0006\u0010S\u001a\u00020'H\u0016¢\u0006\u0004\bX\u0010YJ8\u0010Z\u001a\u00020.2\u0006\u0010&\u001a\u00020%2!\u0010/\u001a\u001d\u0012\u0013\u0012\u00110%¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020.0*¢\u0006\u0004\bZ\u00101J\u001b\u0010[\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b[\u0010\\J/\u0010]\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020.0*2\u0006\u00107\u001a\u0002062\f\u0010;\u001a\b\u0012\u0004\u0012\u00020.0:¢\u0006\u0004\b]\u0010^J)\u0010_\u001a\b\u0012\u0004\u0012\u00020.0:2\u0006\u00107\u001a\u0002062\f\u0010;\u001a\b\u0012\u0004\u0012\u00020.0:¢\u0006\u0004\b_\u0010`R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010cR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010dR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010eR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010fR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010gR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010hR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010iR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010jR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010kR\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010lR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010mR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010nR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010oR\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010pR\"\u0010s\u001a\u0010\u0012\f\u0012\n r*\u0004\u0018\u00010.0.0q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\"\u0010u\u001a\u0010\u0012\f\u0012\n r*\u0004\u0018\u00010.0.0q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010tR!\u0010x\u001a\u00020'8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bv\u0010w\u0012\u0004\bz\u0010Q\u001a\u0004\bx\u0010yR\u001a\u0010~\u001a\b\u0012\u0004\u0012\u00020.0{8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b|\u0010}R\u001b\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020.0{8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u007f\u0010}¨\u0006\u0082\u0001"}, m122960d2 = {"Lcom/expedia/vm/launch/DeepLinkRouterViewModelImpl;", "Lcom/expedia/vm/launch/DeepLinkRouterViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/androidcommon/abacus/AbacusAndFeatureConfigDownloader;", "abacusAndFeatureConfigDownloader", "Lcom/expedia/bookings/utils/TrackingUtils;", "trackingUtils", "Lcom/expedia/vm/launch/DeepLinkHandler;", "deeplinkHandler", "Lcom/expedia/util/AppInitializerChecker;", "initializerChecker", "Lcom/expedia/vm/AuthRefresher;", "authRefresher", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "logger", "Lcom/expedia/util/BranchUtil;", "branchUtil", "Lcom/expedia/bookings/loyalty/OneKeyUser;", "oneKeyUser", "Lcom/expedia/bookings/androidcommon/gdpr/tcf/GdprConsentManager;", "gdprConsentManager", "Lcom/expedia/analytics/platformentry/PlatformEntryDataCollector;", "platformEntryDataCollector", "Lcom/expedia/bookings/utils/BrandNameProvider;", "brandNameProvider", "Lcom/expedia/util/RouterBucketingUtil;", "bucketingUtil", "Lcom/expedia/analytics/appsflyer/AppsFlyerDeepLinkSource;", "appsFlyerDeeplinkSource", "Lcom/expedia/bookings/appstartup/AppStartupDeeplinkHandler;", "appStartupDeeplinkHandler", "Lcom/expedia/analytics/appsflyer/AppsFlyerInitializer;", "appsFlyerInitializer", "<init>", "(Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/androidcommon/abacus/AbacusAndFeatureConfigDownloader;Lcom/expedia/bookings/utils/TrackingUtils;Lcom/expedia/vm/launch/DeepLinkHandler;Lcom/expedia/util/AppInitializerChecker;Lcom/expedia/vm/AuthRefresher;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/util/BranchUtil;Lcom/expedia/bookings/loyalty/OneKeyUser;Lcom/expedia/bookings/androidcommon/gdpr/tcf/GdprConsentManager;Lcom/expedia/analytics/platformentry/PlatformEntryDataCollector;Lcom/expedia/bookings/utils/BrandNameProvider;Lcom/expedia/util/RouterBucketingUtil;Lcom/expedia/analytics/appsflyer/AppsFlyerDeepLinkSource;Lcom/expedia/bookings/appstartup/AppStartupDeeplinkHandler;Lcom/expedia/analytics/appsflyer/AppsFlyerInitializer;)V", "", "url", "", "isAppsFlyerUrl", "(Ljava/lang/String;)Z", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "processedUrl", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "handleAppsFlyerUrl", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lxv3/o0;", "lifecycleScope", "handleUnfurlUrl", "(Ljava/lang/String;Lxv3/o0;Lkotlin/jvm/functions/Function1;)V", "Landroid/content/Intent;", CancelUrlParams.intent, "shouldHandleOnboardingV2", "(Landroid/content/Intent;)Z", "Lkotlin/Function0;", "finishCompletion", "refreshUserIfApplicable", "(Landroid/content/Intent;Lkotlin/jvm/functions/Function0;)V", "nextScreenHandling", "requestGdprOrHandleDeeplink", "handleGdpr", "Lcom/expedia/bookings/activity/DeepLinkRouterActivity;", "activity", "isInitOnNewIntent", "Lcom/expedia/analytics/legacy/branch/data/BranchSessionInitResponseData;", "success", "error", "initializeBranch", "(Lcom/expedia/bookings/activity/DeepLinkRouterActivity;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "handleDeepLink", "branchSessionInitResponseData", "abovAndForceBucketDeeplink", "(Lcom/expedia/analytics/legacy/branch/data/BranchSessionInitResponseData;Landroid/content/Intent;)V", "isOnNewIntent", "startProcess", "(Lcom/expedia/bookings/activity/DeepLinkRouterActivity;ZLkotlin/jvm/functions/Function0;)V", "onDestroy", "()V", "fetchOneKeyUserData", "isInternalDeepLink", "processDeepLink", "(Ljava/lang/String;ZLxv3/o0;Lkotlin/jvm/functions/Function1;)V", "deepLink", "isTsInternalEnabled", "shouldUseInternalTheme", "(Z)Z", "handleShopUrl", "insertMobileDeepLink", "(Ljava/lang/String;)Ljava/lang/String;", "getOpenBranchDeeplinkLambda", "(Landroid/content/Intent;Lkotlin/jvm/functions/Function0;)Lkotlin/jvm/functions/Function1;", "getOpenHomeScreenLambda", "(Landroid/content/Intent;Lkotlin/jvm/functions/Function0;)Lkotlin/jvm/functions/Function0;", "Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/bookings/androidcommon/abacus/AbacusAndFeatureConfigDownloader;", "Lcom/expedia/bookings/utils/TrackingUtils;", "Lcom/expedia/vm/launch/DeepLinkHandler;", "Lcom/expedia/util/AppInitializerChecker;", "Lcom/expedia/vm/AuthRefresher;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lcom/expedia/util/BranchUtil;", "Lcom/expedia/bookings/loyalty/OneKeyUser;", "Lcom/expedia/bookings/androidcommon/gdpr/tcf/GdprConsentManager;", "Lcom/expedia/analytics/platformentry/PlatformEntryDataCollector;", "Lcom/expedia/bookings/utils/BrandNameProvider;", "Lcom/expedia/util/RouterBucketingUtil;", "Lcom/expedia/analytics/appsflyer/AppsFlyerDeepLinkSource;", "Lcom/expedia/bookings/appstartup/AppStartupDeeplinkHandler;", "Lcom/expedia/analytics/appsflyer/AppsFlyerInitializer;", "Lvt3/b;", "kotlin.jvm.PlatformType", "_routeToTcfScreen", "Lvt3/b;", "_routeToRouterActivity", "isInterceptRedirectedDeeplinkEnabled$delegate", "Lkotlin/Lazy;", "isInterceptRedirectedDeeplinkEnabled", "()Z", "isInterceptRedirectedDeeplinkEnabled$annotations", "Lws3/q;", "getRouteToTcfScreen", "()Lws3/q;", "routeToTcfScreen", "getRouteToRouterActivity", "routeToRouterActivity", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class DeepLinkRouterViewModelImpl extends AbstractC4086d1 implements DeepLinkRouterViewModel {

    @NotNull
    private final C78332b<Unit> _routeToRouterActivity;

    @NotNull
    private final C78332b<Unit> _routeToTcfScreen;

    @NotNull
    private final AbacusAndFeatureConfigDownloader abacusAndFeatureConfigDownloader;

    @NotNull
    private final AppStartupDeeplinkHandler appStartupDeeplinkHandler;

    @NotNull
    private final AppsFlyerDeepLinkSource appsFlyerDeeplinkSource;

    @NotNull
    private final AppsFlyerInitializer appsFlyerInitializer;

    @NotNull
    private final AuthRefresher authRefresher;

    @NotNull
    private final BranchUtil branchUtil;

    @NotNull
    private final BrandNameProvider brandNameProvider;

    @NotNull
    private final RouterBucketingUtil bucketingUtil;

    @NotNull
    private final DeepLinkHandler deeplinkHandler;

    @NotNull
    private final GdprConsentManager gdprConsentManager;

    @NotNull
    private final AppInitializerChecker initializerChecker;

    /* renamed from: isInterceptRedirectedDeeplinkEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isInterceptRedirectedDeeplinkEnabled;

    @NotNull
    private final SystemEventLogger logger;

    @NotNull
    private final OneKeyUser oneKeyUser;

    @NotNull
    private final PlatformEntryDataCollector platformEntryDataCollector;

    @NotNull
    private final TrackingUtils trackingUtils;

    @NotNull
    private final IUserStateManager userStateManager;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final String STATUS = "STATUS";

    /* compiled from: DeepLinkRouterViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/vm/launch/DeepLinkRouterViewModelImpl$Companion;", "", "<init>", "()V", "STATUS", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: DeepLinkRouterViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.vm.launch.DeepLinkRouterViewModelImpl$fetchOneKeyUserData$1", m123675f = "DeepLinkRouterViewModelImpl.kt", m123676l = {101}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.vm.launch.DeepLinkRouterViewModelImpl$fetchOneKeyUserData$1 */
    public static final class C183571 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C183571(Continuation<? super C183571> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DeepLinkRouterViewModelImpl.this.new C183571(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                OneKeyUser oneKeyUser = DeepLinkRouterViewModelImpl.this.oneKeyUser;
                this.label = 1;
                if (oneKeyUser.mo279880fetchOneKeyUserDataIoAF18A(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                ((Result) obj).getValue();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C183571) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DeepLinkRouterViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.vm.launch.DeepLinkRouterViewModelImpl$handleAppsFlyerUrl$1", m123675f = "DeepLinkRouterViewModelImpl.kt", m123676l = {134}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.vm.launch.DeepLinkRouterViewModelImpl$handleAppsFlyerUrl$1 */
    public static final class C183581 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<String, Unit> $listener;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C183581(Function1<? super String, Unit> function1, String str, Continuation<? super C183581> continuation) {
            super(2, continuation);
            this.$listener = function1;
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DeepLinkRouterViewModelImpl.this.new C183581(this.$listener, this.$url, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                DeepLinkRouterViewModelImpl.this.appsFlyerInitializer.startForDeeplink();
                InterfaceC5605i0<String> deeplinkFlow = DeepLinkRouterViewModelImpl.this.appsFlyerDeeplinkSource.getDeeplinkFlow();
                this.label = 1;
                obj = C5608k.m25653D(deeplinkFlow, this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            String str = (String) obj;
            Function1<String, Unit> function1 = this.$listener;
            if (str == null) {
                str = this.$url;
            }
            function1.invoke(str);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C183581) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DeepLinkRouterViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.vm.launch.DeepLinkRouterViewModelImpl$handleGdpr$1", m123675f = "DeepLinkRouterViewModelImpl.kt", m123676l = {251}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.vm.launch.DeepLinkRouterViewModelImpl$handleGdpr$1 */
    public static final class C183591 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $finishCompletion;
        final /* synthetic */ Intent $intent;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C183591(Intent intent, Function0<Unit> function0, Continuation<? super C183591> continuation) {
            super(2, continuation);
            this.$intent = intent;
            this.$finishCompletion = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DeepLinkRouterViewModelImpl.this.new C183591(this.$intent, this.$finishCompletion, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                GdprConsentManager gdprConsentManager = DeepLinkRouterViewModelImpl.this.gdprConsentManager;
                this.label = 1;
                obj = gdprConsentManager.shouldShowBanner(this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                DeepLinkRouterViewModelImpl.this._routeToTcfScreen.onNext(Unit.f159932a);
            } else {
                DeepLinkRouterViewModelImpl.this.deeplinkHandler.handleDeepLink(this.$intent, this.$finishCompletion);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C183591) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DeepLinkRouterViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.vm.launch.DeepLinkRouterViewModelImpl$refreshUserIfApplicable$1", m123675f = "DeepLinkRouterViewModelImpl.kt", m123676l = {227}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.vm.launch.DeepLinkRouterViewModelImpl$refreshUserIfApplicable$1 */
    public static final class C183601 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $finishCompletion;
        final /* synthetic */ Intent $intent;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C183601(Intent intent, Function0<Unit> function0, Continuation<? super C183601> continuation) {
            super(2, continuation);
            this.$intent = intent;
            this.$finishCompletion = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DeepLinkRouterViewModelImpl.this.new C183601(this.$intent, this.$finishCompletion, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AuthRefresher authRefresher = DeepLinkRouterViewModelImpl.this.authRefresher;
                this.label = 1;
                obj = authRefresher.performAuthRefresh(this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            SystemEventLogger.DefaultImpls.log$default(DeepLinkRouterViewModelImpl.this.logger, new DeeplinkRefreshEvent(), C41076s.m123584f(TuplesKt.m122991a(DeepLinkRouterViewModelImpl.STATUS, ((AuthRefreshResult) obj).name())), null, 4, null);
            DeepLinkRouterViewModelImpl.this.nextScreenHandling(this.$intent, this.$finishCompletion);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C183601) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public DeepLinkRouterViewModelImpl(@NotNull IUserStateManager userStateManager, @NotNull AbacusAndFeatureConfigDownloader abacusAndFeatureConfigDownloader, @NotNull TrackingUtils trackingUtils, @NotNull DeepLinkHandler deeplinkHandler, @NotNull AppInitializerChecker initializerChecker, @NotNull AuthRefresher authRefresher, @NotNull SystemEventLogger logger, @NotNull BranchUtil branchUtil, @NotNull OneKeyUser oneKeyUser, @NotNull GdprConsentManager gdprConsentManager, @NotNull PlatformEntryDataCollector platformEntryDataCollector, @NotNull BrandNameProvider brandNameProvider, @NotNull RouterBucketingUtil bucketingUtil, @NotNull AppsFlyerDeepLinkSource appsFlyerDeeplinkSource, @NotNull AppStartupDeeplinkHandler appStartupDeeplinkHandler, @NotNull AppsFlyerInitializer appsFlyerInitializer) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(abacusAndFeatureConfigDownloader, "abacusAndFeatureConfigDownloader");
        Intrinsics.checkNotNullParameter(trackingUtils, "trackingUtils");
        Intrinsics.checkNotNullParameter(deeplinkHandler, "deeplinkHandler");
        Intrinsics.checkNotNullParameter(initializerChecker, "initializerChecker");
        Intrinsics.checkNotNullParameter(authRefresher, "authRefresher");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(branchUtil, "branchUtil");
        Intrinsics.checkNotNullParameter(oneKeyUser, "oneKeyUser");
        Intrinsics.checkNotNullParameter(gdprConsentManager, "gdprConsentManager");
        Intrinsics.checkNotNullParameter(platformEntryDataCollector, "platformEntryDataCollector");
        Intrinsics.checkNotNullParameter(brandNameProvider, "brandNameProvider");
        Intrinsics.checkNotNullParameter(bucketingUtil, "bucketingUtil");
        Intrinsics.checkNotNullParameter(appsFlyerDeeplinkSource, "appsFlyerDeeplinkSource");
        Intrinsics.checkNotNullParameter(appStartupDeeplinkHandler, "appStartupDeeplinkHandler");
        Intrinsics.checkNotNullParameter(appsFlyerInitializer, "appsFlyerInitializer");
        this.userStateManager = userStateManager;
        this.abacusAndFeatureConfigDownloader = abacusAndFeatureConfigDownloader;
        this.trackingUtils = trackingUtils;
        this.deeplinkHandler = deeplinkHandler;
        this.initializerChecker = initializerChecker;
        this.authRefresher = authRefresher;
        this.logger = logger;
        this.branchUtil = branchUtil;
        this.oneKeyUser = oneKeyUser;
        this.gdprConsentManager = gdprConsentManager;
        this.platformEntryDataCollector = platformEntryDataCollector;
        this.brandNameProvider = brandNameProvider;
        this.bucketingUtil = bucketingUtil;
        this.appsFlyerDeeplinkSource = appsFlyerDeeplinkSource;
        this.appStartupDeeplinkHandler = appStartupDeeplinkHandler;
        this.appsFlyerInitializer = appsFlyerInitializer;
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this._routeToTcfScreen = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this._routeToRouterActivity = c78332bM246056c2;
        this.isInterceptRedirectedDeeplinkEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.vm.launch.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(DeepLinkRouterViewModelImpl.isInterceptRedirectedDeeplinkEnabled_delegate$lambda$8(this.f55599d));
            }
        });
    }

    private final void abovAndForceBucketDeeplink(BranchSessionInitResponseData branchSessionInitResponseData, Intent intent) {
        String str;
        if (branchSessionInitResponseData.getForceBucket() != null) {
            str = "://forcebucket_abov/?forcebucket=" + branchSessionInitResponseData.getForceBucket();
        } else {
            str = "";
        }
        if (branchSessionInitResponseData.getAbov() != null) {
            str = str + "&abov=" + branchSessionInitResponseData.getAbov();
        }
        if (str.length() == 0) {
            intent.setData(Uri.parse("tvly://home"));
            return;
        }
        intent.setData(Uri.parse("tvly" + str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOpenBranchDeeplinkLambda$lambda$10(Intent intent, DeepLinkRouterViewModelImpl deepLinkRouterViewModelImpl, Function0 function0, BranchSessionInitResponseData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zIsBranchLinkClicked = it.isBranchLinkClicked();
        String strValueOf = String.valueOf(intent.getData());
        if (zIsBranchLinkClicked && deepLinkRouterViewModelImpl.branchUtil.isValidCanonicalURL(it.getCanonicalURL())) {
            intent.setData(Uri.parse(it.getCanonicalURL()));
        } else {
            deepLinkRouterViewModelImpl.abovAndForceBucketDeeplink(it, intent);
        }
        if (it.getCgpMap() != null) {
            intent.putExtra(BranchConstants.CGP_BRANCH_MAP, new CGPSerializableMap(it.getCgpMap()));
        }
        if (Intrinsics.m123810e(intent.getData(), Uri.parse("tvly://home"))) {
            deepLinkRouterViewModelImpl.appStartupDeeplinkHandler.logFailureDeeplink(C41077t.m123594n(TuplesKt.m122991a(AppStartupConstants.KEY_FAILURE_DEEPLINK_URL, strValueOf), TuplesKt.m122991a(AppStartupConstants.KEY_FAILURE_DEEPLINK_MESSAGE, "Empty string for abovAndForceBucketDeeplink")));
        }
        deepLinkRouterViewModelImpl.handleDeepLink(intent, function0);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOpenHomeScreenLambda$lambda$11(DeepLinkRouterViewModelImpl deepLinkRouterViewModelImpl, Intent intent, Function0 function0) {
        deepLinkRouterViewModelImpl.appStartupDeeplinkHandler.logFailureDeeplink(C41077t.m123594n(TuplesKt.m122991a(AppStartupConstants.KEY_FAILURE_DEEPLINK_URL, String.valueOf(intent.getData())), TuplesKt.m122991a(AppStartupConstants.KEY_FAILURE_DEEPLINK_MESSAGE, "Init branch failed")));
        intent.setData(Uri.parse("tvly://home"));
        deepLinkRouterViewModelImpl.handleDeepLink(intent, function0);
        return Unit.f159932a;
    }

    private final void handleAppsFlyerUrl(String url, Function1<? super String, Unit> listener) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C183581(listener, url, null), 3, null);
    }

    private final void handleDeepLink(final Intent intent, final Function0<Unit> finishCompletion) {
        if (this.initializerChecker.checkAndSet()) {
            nextScreenHandling(intent, finishCompletion);
        } else {
            this.trackingUtils.initializeFacebookTracking();
            AbacusAndFeatureConfigDownloader.DefaultImpls.downloadTestBucketingWithShortTimeout$default(this.abacusAndFeatureConfigDownloader, new Function0() { // from class: com.expedia.vm.launch.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DeepLinkRouterViewModelImpl.handleDeepLink$lambda$9(this.f55596d, intent, finishCompletion);
                }
            }, null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleDeepLink$lambda$9(DeepLinkRouterViewModelImpl deepLinkRouterViewModelImpl, Intent intent, Function0 function0) {
        deepLinkRouterViewModelImpl.refreshUserIfApplicable(intent, function0);
        return Unit.f159932a;
    }

    private final void handleGdpr(Intent intent, Function0<Unit> finishCompletion) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C183591(intent, finishCompletion, null), 3, null);
    }

    private final void handleUnfurlUrl(final String url, InterfaceC84103o0 lifecycleScope, final Function1<? super String, Unit> listener) {
        RedirectionUrlResolver.INSTANCE.resolveAsync(url, lifecycleScope, isInterceptRedirectedDeeplinkEnabled(), new Function1() { // from class: com.expedia.vm.launch.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeepLinkRouterViewModelImpl.handleUnfurlUrl$lambda$3(listener, this, url, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleUnfurlUrl$lambda$3(Function1 function1, DeepLinkRouterViewModelImpl deepLinkRouterViewModelImpl, String str, String str2) {
        if (str2 != null) {
            deepLinkRouterViewModelImpl.platformEntryDataCollector.updateTargetUrl(str2);
        }
        String strInsertMobileDeepLink = deepLinkRouterViewModelImpl.insertMobileDeepLink(str2);
        if (strInsertMobileDeepLink != null) {
            str = strInsertMobileDeepLink;
        }
        function1.invoke(str);
        return Unit.f159932a;
    }

    private final void initializeBranch(DeepLinkRouterActivity activity, boolean isInitOnNewIntent, Function1<? super BranchSessionInitResponseData, Unit> success, Function0<Unit> error) {
        Intent intent = activity.getIntent();
        this.trackingUtils.initializeBranchTracking(new BranchSessionInitData(activity, isInitOnNewIntent, intent != null ? intent.getData() : null, success, error));
    }

    private final boolean isAppsFlyerUrl(String url) {
        return StringsKt.m130301U(url, AppsFlyerConstants.ONE_LINK_HOST, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isInterceptRedirectedDeeplinkEnabled_delegate$lambda$8(DeepLinkRouterViewModelImpl deepLinkRouterViewModelImpl) {
        return deepLinkRouterViewModelImpl.bucketingUtil.isAffiliateDeeplinkEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void nextScreenHandling(Intent intent, Function0<Unit> finishCompletion) {
        requestGdprOrHandleDeeplink(intent, finishCompletion);
    }

    private final void refreshUserIfApplicable(Intent intent, Function0<Unit> finishCompletion) {
        if (this.userStateManager.isUserAuthenticated()) {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new C183601(intent, finishCompletion, null), 3, null);
        } else {
            nextScreenHandling(intent, finishCompletion);
        }
    }

    private final void requestGdprOrHandleDeeplink(Intent intent, Function0<Unit> finishCompletion) {
        if (intent.getBooleanExtra(TcfActivity.SKIP_GDPR_CHECK_KEY, false) || !this.gdprConsentManager.isGdprApplicable()) {
            this.deeplinkHandler.handleDeepLink(intent, finishCompletion);
        } else {
            handleGdpr(intent, finishCompletion);
        }
    }

    private final boolean shouldHandleOnboardingV2(Intent intent) {
        return (this.bucketingUtil.isOnboardingFrameworkEnabled() && (this.bucketingUtil.isOnboardingFlowOneKeyEnabled() || this.bucketingUtil.isOnboardingFlowOneIdentityEnabled())) && this.userStateManager.isUserAuthenticated() && !intent.getBooleanExtra(RouterActivity.IS_ONBOARDING_V2_DEEPLINK_HANDLED, false) && !intent.getBooleanExtra("isInternalDeepLink", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startProcess$lambda$0(BranchSessionInitResponseData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    @Override // com.expedia.p148vm.launch.DeepLinkRouterViewModel
    public void fetchOneKeyUserData() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C183571(null), 3, null);
    }

    @NotNull
    public final Function1<BranchSessionInitResponseData, Unit> getOpenBranchDeeplinkLambda(@NotNull final Intent intent, @NotNull final Function0<Unit> finishCompletion) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(finishCompletion, "finishCompletion");
        return new Function1() { // from class: com.expedia.vm.launch.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeepLinkRouterViewModelImpl.getOpenBranchDeeplinkLambda$lambda$10(intent, this, finishCompletion, (BranchSessionInitResponseData) obj);
            }
        };
    }

    @NotNull
    public final Function0<Unit> getOpenHomeScreenLambda(@NotNull final Intent intent, @NotNull final Function0<Unit> finishCompletion) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(finishCompletion, "finishCompletion");
        return new Function0() { // from class: com.expedia.vm.launch.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeepLinkRouterViewModelImpl.getOpenHomeScreenLambda$lambda$11(this.f55593d, intent, finishCompletion);
            }
        };
    }

    @Override // com.expedia.p148vm.launch.DeepLinkRouterViewModel
    @NotNull
    public AbstractC80849q<Unit> getRouteToRouterActivity() {
        return this._routeToRouterActivity;
    }

    @Override // com.expedia.p148vm.launch.DeepLinkRouterViewModel
    @NotNull
    public AbstractC80849q<Unit> getRouteToTcfScreen() {
        return this._routeToTcfScreen;
    }

    public final void handleShopUrl(@NotNull String url, @NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String strInsertMobileDeepLink = insertMobileDeepLink(url);
        if (strInsertMobileDeepLink != null) {
            url = strInsertMobileDeepLink;
        }
        listener.invoke(url);
    }

    @Override // com.expedia.p148vm.launch.DeepLinkRouterViewModel
    public String insertMobileDeepLink(String url) {
        HttpUrl httpUrl;
        if (url == null || (httpUrl = HttpUrl.INSTANCE.parse(url)) == null) {
            return null;
        }
        List listM123533t = C41063f.m123533t("mobile", "deeplink");
        listM123533t.addAll(httpUrl.pathSegments());
        HttpUrl.Builder builderHost = new HttpUrl.Builder().scheme(httpUrl.scheme()).host(httpUrl.host());
        Iterator it = listM123533t.iterator();
        while (it.hasNext()) {
            builderHost.addPathSegment((String) it.next());
        }
        for (String str : httpUrl.queryParameterNames()) {
            builderHost.addQueryParameter(str, httpUrl.queryParameter(str));
        }
        HttpUrl httpUrlBuild = builderHost.build();
        if (!Intrinsics.m123810e(httpUrlBuild.getUrl(), url.toString())) {
            this.platformEntryDataCollector.updateTargetUrl(httpUrlBuild.getUrl());
        }
        return httpUrlBuild.getUrl();
    }

    public final boolean isInterceptRedirectedDeeplinkEnabled() {
        return ((Boolean) this.isInterceptRedirectedDeeplinkEnabled.getValue()).booleanValue();
    }

    @Override // com.expedia.p148vm.launch.DeepLinkRouterViewModel
    public boolean isTsInternalEnabled(@NotNull String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        return Uri.parse(deepLink).getBooleanQueryParameter("ts_internal", false);
    }

    @Override // com.expedia.p148vm.launch.DeepLinkRouterViewModel
    public void onDestroy() {
        this.deeplinkHandler.onDestroy();
    }

    @Override // com.expedia.p148vm.launch.DeepLinkRouterViewModel
    public void processDeepLink(@NotNull String url, boolean isInternalDeepLink, @NotNull InterfaceC84103o0 lifecycleScope, @NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (isInternalDeepLink || isTsInternalEnabled(url)) {
            if (ShopsDeeplinkHandlerKt.isShopUrl(url)) {
                handleShopUrl(url, listener);
                return;
            } else {
                listener.invoke(url);
                return;
            }
        }
        if (ShopsDeeplinkHandlerKt.shouldUnfurlUrl(url)) {
            handleUnfurlUrl(url, lifecycleScope, listener);
            return;
        }
        if (ShopsDeeplinkHandlerKt.isShopUrl(url)) {
            handleShopUrl(url, listener);
        } else if (isAppsFlyerUrl(url)) {
            handleAppsFlyerUrl(url, listener);
        } else {
            listener.invoke(url);
        }
    }

    @Override // com.expedia.p148vm.launch.DeepLinkRouterViewModel
    public boolean shouldUseInternalTheme(boolean isInternalDeepLink) {
        return isInternalDeepLink && Intrinsics.m123810e(this.brandNameProvider.getBrandConfigFlavor(), "hcom");
    }

    @Override // com.expedia.p148vm.launch.DeepLinkRouterViewModel
    public void startProcess(@NotNull DeepLinkRouterActivity activity, boolean isOnNewIntent, @NotNull Function0<Unit> finishCompletion) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(finishCompletion, "finishCompletion");
        Function1<? super BranchSessionInitResponseData, Unit> function1 = new Function1() { // from class: com.expedia.vm.launch.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeepLinkRouterViewModelImpl.startProcess$lambda$0((BranchSessionInitResponseData) obj);
            }
        };
        Function0<Unit> function0 = new Function0() { // from class: com.expedia.vm.launch.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f159932a;
            }
        };
        if (activity.getIntent() == null) {
            initializeBranch(activity, isOnNewIntent, function1, function0);
            return;
        }
        if (this.bucketingUtil.isOnboardingBlockScreenEnabled()) {
            this._routeToRouterActivity.onNext(Unit.f159932a);
            return;
        }
        BranchUtil branchUtil = this.branchUtil;
        Uri data = activity.getIntent().getData();
        if (branchUtil.matches(data != null ? data.getHost() : null)) {
            Intent intent = activity.getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            Function1<BranchSessionInitResponseData, Unit> openBranchDeeplinkLambda = getOpenBranchDeeplinkLambda(intent, finishCompletion);
            Intent intent2 = activity.getIntent();
            Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
            initializeBranch(activity, isOnNewIntent, openBranchDeeplinkLambda, getOpenHomeScreenLambda(intent2, finishCompletion));
            return;
        }
        Intent intent3 = activity.getIntent();
        Intrinsics.checkNotNullExpressionValue(intent3, "getIntent(...)");
        if (shouldHandleOnboardingV2(intent3)) {
            this._routeToRouterActivity.onNext(Unit.f159932a);
            return;
        }
        initializeBranch(activity, isOnNewIntent, function1, function0);
        Intent intent4 = activity.getIntent();
        Intrinsics.checkNotNullExpressionValue(intent4, "getIntent(...)");
        handleDeepLink(intent4, finishCompletion);
    }

    public static /* synthetic */ void isInterceptRedirectedDeeplinkEnabled$annotations() {
    }
}

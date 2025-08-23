package com.expedia.p148vm;

import android.content.SharedPreferences;
import android.os.Build;
import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4088e0;
import androidx.view.C4089e1;
import androidx.view.C4103j0;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.legacy.branch.data.BranchSessionInitResponseData;
import com.expedia.analytics.tracking.trace.BexTrace;
import com.expedia.analytics.tracking.trace.BexTraceKt;
import com.expedia.analytics.tracking.trace.BexTraceProvider;
import com.expedia.bookings.activity.SplashScreenVisibilityManagerInt;
import com.expedia.bookings.analyticsServiceUtils.AnalyticsServiceUtils;
import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager;
import com.expedia.bookings.androidcommon.splashscreen.SplashScreenLaunchListener;
import com.expedia.bookings.androidcommon.startup.AppLaunchType;
import com.expedia.bookings.androidcommon.startup.AppLaunchTypeEvaluator;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.appstartup.AppStartupTelemetry;
import com.expedia.bookings.authrefresh.AuthRefreshManager;
import com.expedia.bookings.cookiecleanup.CookieCleanupManager;
import com.expedia.bookings.deeplink.MarketingDeepLinkData;
import com.expedia.bookings.engagement.appUpgrade.AppUpgradeSessionStore;
import com.expedia.bookings.launch.incentives.IncentivesProvider;
import com.expedia.bookings.launch.profilecompleteness.UserSessionCounter;
import com.expedia.bookings.launch.referral.RAFProvider;
import com.expedia.bookings.loyalty.OneKeyUser;
import com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPrefetchHandler;
import com.expedia.bookings.platformfeatures.startup.AppStartupConstants;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.telemetry.WebkitCookieStoreTelemetry;
import com.expedia.bookings.tnl.TnlSDKInitializationData;
import com.expedia.bookings.tnl.TnlSDKInitializationStateHolder;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.bookings.utils.RouterResourceProvider;
import com.expedia.bookings.utils.WhiteListedPlacementIdsKt;
import com.expedia.hotels.utils.ComparePeekManager;
import com.expedia.util.AppInitializerChecker;
import com.expedia.util.BranchUtil;
import com.expedia.util.RouterBucketingUtil;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import e12.SDUIAppUpgradeData;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: RouterActivityViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000 \u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 ¯\u00012\u00020\u00012\u00020\u0002:\u0004¯\u0001°\u0001Bá\u0001\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010.\u001a\u00020-\u0012\u0006\u00100\u001a\u00020/\u0012\u0006\u00102\u001a\u000201\u0012\u0006\u00104\u001a\u000203\u0012\u0006\u00106\u001a\u000205\u0012\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\u000f\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b<\u0010=J\u0018\u0010@\u001a\u00020;2\u0006\u0010?\u001a\u00020>H\u0082@¢\u0006\u0004\b@\u0010AJ\u0010\u0010C\u001a\u00020BH\u0082@¢\u0006\u0004\bC\u0010DJ\u0016\u0010H\u001a\b\u0012\u0004\u0012\u00020F0EH\u0082@¢\u0006\u0004\bG\u0010DJ\u000f\u0010I\u001a\u00020;H\u0016¢\u0006\u0004\bI\u0010=J#\u0010L\u001a\u00020;2\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020;0JH\u0016¢\u0006\u0004\bL\u0010MJ\u0019\u0010P\u001a\u00020;2\b\u0010O\u001a\u0004\u0018\u00010NH\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020;2\u0006\u0010R\u001a\u00020BH\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020B2\u0006\u0010?\u001a\u00020>H\u0007¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020BH\u0016¢\u0006\u0004\bW\u0010XJ\u0019\u0010[\u001a\u00020B2\b\u0010Z\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0004\b[\u0010\\J\u0019\u0010^\u001a\u00020B2\b\u0010]\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0004\b^\u0010\\J\u0019\u0010`\u001a\u0004\u0018\u00010Y2\u0006\u0010_\u001a\u00020YH\u0016¢\u0006\u0004\b`\u0010aJ\u0019\u0010c\u001a\u00020B2\b\u0010b\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0004\bc\u0010\\J\u000f\u0010d\u001a\u00020BH\u0016¢\u0006\u0004\bd\u0010XJ\u000f\u0010e\u001a\u00020;H\u0014¢\u0006\u0004\be\u0010=J\u000f\u0010f\u001a\u00020;H\u0016¢\u0006\u0004\bf\u0010=J\u000f\u0010g\u001a\u00020;H\u0016¢\u0006\u0004\bg\u0010=J\u000f\u0010h\u001a\u00020;H\u0016¢\u0006\u0004\bh\u0010=J\u000f\u0010i\u001a\u00020;H\u0016¢\u0006\u0004\bi\u0010=J\u000f\u0010j\u001a\u00020;H\u0016¢\u0006\u0004\bj\u0010=J\u0011\u0010l\u001a\u0004\u0018\u00010kH\u0016¢\u0006\u0004\bl\u0010mJ\u0011\u0010n\u001a\u0004\u0018\u00010kH\u0016¢\u0006\u0004\bn\u0010mJ\u000f\u0010o\u001a\u00020BH\u0016¢\u0006\u0004\bo\u0010XJ\u000f\u0010p\u001a\u00020;H\u0016¢\u0006\u0004\bp\u0010=J\u000f\u0010q\u001a\u00020;H\u0016¢\u0006\u0004\bq\u0010=J\u0017\u0010s\u001a\u00020B2\u0006\u0010r\u001a\u00020NH\u0016¢\u0006\u0004\bs\u0010tR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010uR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010vR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010wR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010xR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010yR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010zR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010{R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010|R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010}R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010~R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u007fR\u0015\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001a\u0010\u0080\u0001R\u0015\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001c\u0010\u0081\u0001R\u0015\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001e\u0010\u0082\u0001R\u0015\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0010\u0083\u0001R\u0015\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\"\u0010\u0084\u0001R\u0015\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b$\u0010\u0085\u0001R\u0015\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b&\u0010\u0086\u0001R\u0015\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b(\u0010\u0087\u0001R\u0015\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b*\u0010\u0088\u0001R\u0015\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b,\u0010\u0089\u0001R\u0015\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b.\u0010\u008a\u0001R\u0015\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b0\u0010\u008b\u0001R\u0015\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b2\u0010\u008c\u0001R\u0015\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b4\u0010\u008d\u0001R\u0015\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b6\u0010\u008e\u0001R\u0015\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b8\u0010\u008f\u0001R%\u0010\u0090\u0001\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020;0J8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R%\u0010\u0094\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020;0\u0093\u00010\u0092\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001e\u0010\u0096\u0001\u001a\t\u0012\u0004\u0012\u00020N0\u0092\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0095\u0001R'\u0010\u0097\u0001\u001a\u0012\u0012\r\u0012\u000b\u0012\u0006\u0012\u0004\u0018\u00010>0\u0093\u00010\u0092\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0095\u0001R%\u0010\u0098\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020;0\u0093\u00010\u0092\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0095\u0001R!\u0010\u009e\u0001\u001a\u00030\u0099\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R \u0010 \u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010N0\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001e\u0010£\u0001\u001a\t\u0012\u0004\u0012\u00020B0¢\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R%\u0010¨\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020;0\u0093\u00010¥\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b¦\u0001\u0010§\u0001R\u001e\u0010ª\u0001\u001a\t\u0012\u0004\u0012\u00020N0¥\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b©\u0001\u0010§\u0001R'\u0010¬\u0001\u001a\u0012\u0012\r\u0012\u000b\u0012\u0006\u0012\u0004\u0018\u00010>0\u0093\u00010¥\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b«\u0001\u0010§\u0001R%\u0010®\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020;0\u0093\u00010¥\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u00ad\u0001\u0010§\u0001¨\u0006±\u0001"}, m122960d2 = {"Lcom/expedia/vm/RouterActivityViewModelImpl;", "Landroidx/lifecycle/d1;", "Lcom/expedia/vm/RouterActivityViewModel;", "Lcom/expedia/bookings/authrefresh/AuthRefreshManager;", "authRefreshManager", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/expedia/util/AppInitializerChecker;", "appInitializerChecker", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/analyticsServiceUtils/AnalyticsServiceUtils;", "analyticsUtils", "Lcom/expedia/bookings/loyalty/OneKeyUser;", "oneKeyUser", "Lcom/expedia/bookings/androidcommon/gdpr/tcf/GdprConsentManager;", "gdprConsentManager", "Lcom/expedia/bookings/launch/referral/RAFProvider;", "rafProvider", "Lcom/expedia/bookings/launch/incentives/IncentivesProvider;", "incentivesProvider", "Lcom/expedia/vm/AuthRefresher;", "authRefresher", "Lcom/expedia/bookings/cookiecleanup/CookieCleanupManager;", "cookieCleanupManager", "Lcom/expedia/bookings/telemetry/WebkitCookieStoreTelemetry;", "cookieTelemetry", "Lcom/expedia/hotels/utils/ComparePeekManager;", "comparePeekManager", "Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "traceProvider", "Lcom/expedia/bookings/utils/RouterResourceProvider;", "resourceProvider", "Lcom/expedia/bookings/activity/SplashScreenVisibilityManagerInt;", "splashScreenVisibilityManagerInt", "Lcom/expedia/bookings/tnl/TnlSDKInitializationStateHolder;", "tnlSDKInitializationStateHolder", "Lcom/expedia/bookings/launch/profilecompleteness/UserSessionCounter;", "userSessionCounter", "Lcom/expedia/bookings/deeplink/MarketingDeepLinkData;", "marketingDeepLinkData", "Lcom/expedia/util/RouterBucketingUtil;", "bucketingUtil", "Lcom/expedia/util/BranchUtil;", "branchUtil", "Lcom/expedia/bookings/appstartup/AppStartupTelemetry;", "appStartupTelemetry", "Lcom/expedia/bookings/androidcommon/splashscreen/SplashScreenLaunchListener;", "splashScreenLaunchListener", "Lcom/expedia/bookings/androidcommon/startup/AppLaunchTypeEvaluator;", "appLaunchTypeEvaluator", "Lcom/expedia/bookings/engagement/appUpgrade/AppUpgradeSessionStore;", "appUpgradeSessionStore", "Lcom/expedia/bookings/loyalty/onboarding/UniversalOnboardingPrefetchHandler;", "onboardingPrefetchHandler", "<init>", "(Lcom/expedia/bookings/authrefresh/AuthRefreshManager;Lcom/expedia/account/user/IUserStateManager;Landroid/content/SharedPreferences;Lcom/expedia/util/AppInitializerChecker;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/analyticsServiceUtils/AnalyticsServiceUtils;Lcom/expedia/bookings/loyalty/OneKeyUser;Lcom/expedia/bookings/androidcommon/gdpr/tcf/GdprConsentManager;Lcom/expedia/bookings/launch/referral/RAFProvider;Lcom/expedia/bookings/launch/incentives/IncentivesProvider;Lcom/expedia/vm/AuthRefresher;Lcom/expedia/bookings/cookiecleanup/CookieCleanupManager;Lcom/expedia/bookings/telemetry/WebkitCookieStoreTelemetry;Lcom/expedia/hotels/utils/ComparePeekManager;Lcom/expedia/analytics/tracking/trace/BexTraceProvider;Lcom/expedia/bookings/utils/RouterResourceProvider;Lcom/expedia/bookings/activity/SplashScreenVisibilityManagerInt;Lcom/expedia/bookings/tnl/TnlSDKInitializationStateHolder;Lcom/expedia/bookings/launch/profilecompleteness/UserSessionCounter;Lcom/expedia/bookings/deeplink/MarketingDeepLinkData;Lcom/expedia/util/RouterBucketingUtil;Lcom/expedia/util/BranchUtil;Lcom/expedia/bookings/appstartup/AppStartupTelemetry;Lcom/expedia/bookings/androidcommon/splashscreen/SplashScreenLaunchListener;Lcom/expedia/bookings/androidcommon/startup/AppLaunchTypeEvaluator;Lcom/expedia/bookings/engagement/appUpgrade/AppUpgradeSessionStore;Lcom/expedia/bookings/loyalty/onboarding/UniversalOnboardingPrefetchHandler;)V", "", "conditionalBranchSync", "()V", "Lcom/expedia/vm/RouterActivityViewModelImpl$RouterLaunchData;", "routerData", "startRouting", "(Lcom/expedia/vm/RouterActivityViewModelImpl$RouterLaunchData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "shouldShowGdprScreen", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Result;", "Lcom/expedia/vm/AuthRefreshResult;", "authRefresh-IoAF18A", "authRefresh", "onCreate", "Lkotlin/Function1;", "completion", "setRouteToNextScreenCompletion", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/expedia/analytics/legacy/branch/data/BranchSessionInitResponseData;", "responseData", "branchCallback", "(Lcom/expedia/analytics/legacy/branch/data/BranchSessionInitResponseData;)V", "shouldSkipGdprCheck", "beginRoutingProcess", "(Z)V", "shouldTcfLaunchWithData", "(Lcom/expedia/vm/RouterActivityViewModelImpl$RouterLaunchData;)Z", "isCustomerPlacementValid", "()Z", "", "placementId", "isPlacementIdWhiteListed", "(Ljava/lang/String;)Z", "canonicalUrl", "doesCanonicalUrlContainsHomePath", "deeplink", "fetchRafCodeFromBranch", "(Ljava/lang/String;)Ljava/lang/String;", "customerPlacementId", "shouldLaunchIncentives", "isIncentivesLaunched", "onCleared", "fetchOneKeyData", "logLaunchInformationEvent", "showPropertyComparePeek", "onStart", "onStop", "", "getLayoutResource", "()Ljava/lang/Integer;", "getLottieResource", "showSplashScreenAnimation", "updateSplashScreenPrefs", "clearMarketingDeepLinkData", "branchData", "shouldTriggerOnboardingOnDeeplink", "(Lcom/expedia/analytics/legacy/branch/data/BranchSessionInitResponseData;)Z", "Lcom/expedia/bookings/authrefresh/AuthRefreshManager;", "Lcom/expedia/account/user/IUserStateManager;", "Landroid/content/SharedPreferences;", "Lcom/expedia/util/AppInitializerChecker;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lcom/expedia/bookings/analyticsServiceUtils/AnalyticsServiceUtils;", "Lcom/expedia/bookings/loyalty/OneKeyUser;", "Lcom/expedia/bookings/androidcommon/gdpr/tcf/GdprConsentManager;", "Lcom/expedia/bookings/launch/referral/RAFProvider;", "Lcom/expedia/bookings/launch/incentives/IncentivesProvider;", "Lcom/expedia/vm/AuthRefresher;", "Lcom/expedia/bookings/cookiecleanup/CookieCleanupManager;", "Lcom/expedia/bookings/telemetry/WebkitCookieStoreTelemetry;", "Lcom/expedia/hotels/utils/ComparePeekManager;", "Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "Lcom/expedia/bookings/utils/RouterResourceProvider;", "Lcom/expedia/bookings/activity/SplashScreenVisibilityManagerInt;", "Lcom/expedia/bookings/tnl/TnlSDKInitializationStateHolder;", "Lcom/expedia/bookings/launch/profilecompleteness/UserSessionCounter;", "Lcom/expedia/bookings/deeplink/MarketingDeepLinkData;", "Lcom/expedia/util/RouterBucketingUtil;", "Lcom/expedia/util/BranchUtil;", "Lcom/expedia/bookings/appstartup/AppStartupTelemetry;", "Lcom/expedia/bookings/androidcommon/splashscreen/SplashScreenLaunchListener;", "Lcom/expedia/bookings/androidcommon/startup/AppLaunchTypeEvaluator;", "Lcom/expedia/bookings/engagement/appUpgrade/AppUpgradeSessionStore;", "Lcom/expedia/bookings/loyalty/onboarding/UniversalOnboardingPrefetchHandler;", "routeToNextScreenCompletion", "Lkotlin/jvm/functions/Function1;", "Landroidx/lifecycle/j0;", "Lcom/expedia/bookings/androidcommon/utils/Event;", "_navigateToTcfScreen", "Landroidx/lifecycle/j0;", "_processBranch", "_navigateToTcfScreenWithData", "_navigateToForceUpgradeActivity", "Lcom/expedia/analytics/tracking/trace/BexTrace;", "splashScreenPresentedTrace$delegate", "Lkotlin/Lazy;", "getSplashScreenPresentedTrace", "()Lcom/expedia/analytics/tracking/trace/BexTrace;", "splashScreenPresentedTrace", "Law3/d0;", "branchRoutingFlow", "Law3/d0;", "Law3/i;", "isLoadSignInView", "Law3/i;", "Landroidx/lifecycle/e0;", "getNavigateToTcfScreen", "()Landroidx/lifecycle/e0;", "navigateToTcfScreen", "getProcessBranch", "processBranch", "getNavigateToTcfScreenWithData", "navigateToTcfScreenWithData", "getNavigateToForceUpgradeActivity", "navigateToForceUpgradeActivity", "Companion", "RouterLaunchData", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class RouterActivityViewModelImpl extends AbstractC4086d1 implements RouterActivityViewModel {

    @NotNull
    private static final String LAUNCH_INFO_EVENT = "LaunchInformationEvent";

    @NotNull
    private final C4103j0<Event<Unit>> _navigateToForceUpgradeActivity;

    @NotNull
    private final C4103j0<Event<Unit>> _navigateToTcfScreen;

    @NotNull
    private final C4103j0<Event<RouterLaunchData>> _navigateToTcfScreenWithData;

    @NotNull
    private final C4103j0<BranchSessionInitResponseData> _processBranch;

    @NotNull
    private final AnalyticsServiceUtils analyticsUtils;

    @NotNull
    private final AppInitializerChecker appInitializerChecker;

    @NotNull
    private final AppLaunchTypeEvaluator appLaunchTypeEvaluator;

    @NotNull
    private final AppStartupTelemetry appStartupTelemetry;

    @NotNull
    private final AppUpgradeSessionStore appUpgradeSessionStore;

    @NotNull
    private final AuthRefreshManager authRefreshManager;

    @NotNull
    private final AuthRefresher authRefresher;

    @NotNull
    private final InterfaceC5595d0<BranchSessionInitResponseData> branchRoutingFlow;

    @NotNull
    private final BranchUtil branchUtil;

    @NotNull
    private final RouterBucketingUtil bucketingUtil;

    @NotNull
    private final ComparePeekManager comparePeekManager;

    @NotNull
    private final CookieCleanupManager cookieCleanupManager;

    @NotNull
    private final WebkitCookieStoreTelemetry cookieTelemetry;

    @NotNull
    private final GdprConsentManager gdprConsentManager;

    @NotNull
    private final IncentivesProvider incentivesProvider;

    @NotNull
    private final InterfaceC5604i<Boolean> isLoadSignInView;

    @NotNull
    private final MarketingDeepLinkData marketingDeepLinkData;

    @NotNull
    private final UniversalOnboardingPrefetchHandler onboardingPrefetchHandler;

    @NotNull
    private final OneKeyUser oneKeyUser;

    @NotNull
    private final RAFProvider rafProvider;

    @NotNull
    private final RouterResourceProvider resourceProvider;

    @NotNull
    private Function1<? super Boolean, Unit> routeToNextScreenCompletion;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final SplashScreenLaunchListener splashScreenLaunchListener;

    /* renamed from: splashScreenPresentedTrace$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy splashScreenPresentedTrace;

    @NotNull
    private final SplashScreenVisibilityManagerInt splashScreenVisibilityManagerInt;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final TnlSDKInitializationStateHolder tnlSDKInitializationStateHolder;

    @NotNull
    private final BexTraceProvider traceProvider;

    @NotNull
    private final UserSessionCounter userSessionCounter;

    @NotNull
    private final IUserStateManager userStateManager;
    public static final int $stable = 8;

    /* compiled from: RouterActivityViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JF\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b\u0003\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b\"\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b\u0007\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010\u0013¨\u0006%"}, m122960d2 = {"Lcom/expedia/vm/RouterActivityViewModelImpl$RouterLaunchData;", "", "", "isTnlSdkReady", "Lcom/expedia/analytics/legacy/branch/data/BranchSessionInitResponseData;", "branchData", "shouldSkipGdprCheck", "isLoadSignInView", "Le12/d;", "forceUpgradeData", "<init>", "(ZLcom/expedia/analytics/legacy/branch/data/BranchSessionInitResponseData;ZZLe12/d;)V", "component1", "()Z", "component2", "()Lcom/expedia/analytics/legacy/branch/data/BranchSessionInitResponseData;", "component3", "component4", "component5", "()Le12/d;", "copy", "(ZLcom/expedia/analytics/legacy/branch/data/BranchSessionInitResponseData;ZZLe12/d;)Lcom/expedia/vm/RouterActivityViewModelImpl$RouterLaunchData;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "Lcom/expedia/analytics/legacy/branch/data/BranchSessionInitResponseData;", "getBranchData", "getShouldSkipGdprCheck", "Le12/d;", "getForceUpgradeData", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class RouterLaunchData {
        public static final int $stable = 8;
        private final BranchSessionInitResponseData branchData;
        private final SDUIAppUpgradeData forceUpgradeData;
        private final boolean isLoadSignInView;
        private final boolean isTnlSdkReady;
        private final boolean shouldSkipGdprCheck;

        public RouterLaunchData(boolean z14, BranchSessionInitResponseData branchSessionInitResponseData, boolean z15, boolean z16, SDUIAppUpgradeData sDUIAppUpgradeData) {
            this.isTnlSdkReady = z14;
            this.branchData = branchSessionInitResponseData;
            this.shouldSkipGdprCheck = z15;
            this.isLoadSignInView = z16;
            this.forceUpgradeData = sDUIAppUpgradeData;
        }

        public static /* synthetic */ RouterLaunchData copy$default(RouterLaunchData routerLaunchData, boolean z14, BranchSessionInitResponseData branchSessionInitResponseData, boolean z15, boolean z16, SDUIAppUpgradeData sDUIAppUpgradeData, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = routerLaunchData.isTnlSdkReady;
            }
            if ((i14 & 2) != 0) {
                branchSessionInitResponseData = routerLaunchData.branchData;
            }
            if ((i14 & 4) != 0) {
                z15 = routerLaunchData.shouldSkipGdprCheck;
            }
            if ((i14 & 8) != 0) {
                z16 = routerLaunchData.isLoadSignInView;
            }
            if ((i14 & 16) != 0) {
                sDUIAppUpgradeData = routerLaunchData.forceUpgradeData;
            }
            SDUIAppUpgradeData sDUIAppUpgradeData2 = sDUIAppUpgradeData;
            boolean z17 = z15;
            return routerLaunchData.copy(z14, branchSessionInitResponseData, z17, z16, sDUIAppUpgradeData2);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsTnlSdkReady() {
            return this.isTnlSdkReady;
        }

        /* renamed from: component2, reason: from getter */
        public final BranchSessionInitResponseData getBranchData() {
            return this.branchData;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getShouldSkipGdprCheck() {
            return this.shouldSkipGdprCheck;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getIsLoadSignInView() {
            return this.isLoadSignInView;
        }

        /* renamed from: component5, reason: from getter */
        public final SDUIAppUpgradeData getForceUpgradeData() {
            return this.forceUpgradeData;
        }

        @NotNull
        public final RouterLaunchData copy(boolean isTnlSdkReady, BranchSessionInitResponseData branchData, boolean shouldSkipGdprCheck, boolean isLoadSignInView, SDUIAppUpgradeData forceUpgradeData) {
            return new RouterLaunchData(isTnlSdkReady, branchData, shouldSkipGdprCheck, isLoadSignInView, forceUpgradeData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouterLaunchData)) {
                return false;
            }
            RouterLaunchData routerLaunchData = (RouterLaunchData) other;
            return this.isTnlSdkReady == routerLaunchData.isTnlSdkReady && Intrinsics.m123810e(this.branchData, routerLaunchData.branchData) && this.shouldSkipGdprCheck == routerLaunchData.shouldSkipGdprCheck && this.isLoadSignInView == routerLaunchData.isLoadSignInView && Intrinsics.m123810e(this.forceUpgradeData, routerLaunchData.forceUpgradeData);
        }

        public final BranchSessionInitResponseData getBranchData() {
            return this.branchData;
        }

        public final SDUIAppUpgradeData getForceUpgradeData() {
            return this.forceUpgradeData;
        }

        public final boolean getShouldSkipGdprCheck() {
            return this.shouldSkipGdprCheck;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.isTnlSdkReady) * 31;
            BranchSessionInitResponseData branchSessionInitResponseData = this.branchData;
            int iHashCode2 = (((((iHashCode + (branchSessionInitResponseData == null ? 0 : branchSessionInitResponseData.hashCode())) * 31) + Boolean.hashCode(this.shouldSkipGdprCheck)) * 31) + Boolean.hashCode(this.isLoadSignInView)) * 31;
            SDUIAppUpgradeData sDUIAppUpgradeData = this.forceUpgradeData;
            return iHashCode2 + (sDUIAppUpgradeData != null ? sDUIAppUpgradeData.hashCode() : 0);
        }

        public final boolean isLoadSignInView() {
            return this.isLoadSignInView;
        }

        public final boolean isTnlSdkReady() {
            return this.isTnlSdkReady;
        }

        @NotNull
        public String toString() {
            return "RouterLaunchData(isTnlSdkReady=" + this.isTnlSdkReady + ", branchData=" + this.branchData + ", shouldSkipGdprCheck=" + this.shouldSkipGdprCheck + ", isLoadSignInView=" + this.isLoadSignInView + ", forceUpgradeData=" + this.forceUpgradeData + ")";
        }
    }

    /* compiled from: RouterActivityViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.vm.RouterActivityViewModelImpl$beginRoutingProcess$1", m123675f = "RouterActivityViewModelImpl.kt", m123676l = {195}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.vm.RouterActivityViewModelImpl$beginRoutingProcess$1 */
    public static final class C183331 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $shouldSkipGdprCheck;
        int label;

        /* compiled from: RouterActivityViewModelImpl.kt */
        @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m122960d2 = {"", "tnl", "Lcom/expedia/analytics/legacy/branch/data/BranchSessionInitResponseData;", "branchData", "isLoadSignInView", "Le12/d;", "appUpgrade", "Lcom/expedia/vm/RouterActivityViewModelImpl$RouterLaunchData;", "<anonymous>", "(ZLcom/expedia/analytics/legacy/branch/data/BranchSessionInitResponseData;ZLe12/d;)Lcom/expedia/vm/RouterActivityViewModelImpl$RouterLaunchData;"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.vm.RouterActivityViewModelImpl$beginRoutingProcess$1$2", m123675f = "RouterActivityViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.vm.RouterActivityViewModelImpl$beginRoutingProcess$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function5<Boolean, BranchSessionInitResponseData, Boolean, SDUIAppUpgradeData, Continuation<? super RouterLaunchData>, Object> {
            final /* synthetic */ boolean $shouldSkipGdprCheck;
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            /* synthetic */ boolean Z$0;
            /* synthetic */ boolean Z$1;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(boolean z14, Continuation<? super AnonymousClass2> continuation) {
                super(5, continuation);
                this.$shouldSkipGdprCheck = z14;
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, BranchSessionInitResponseData branchSessionInitResponseData, Boolean bool2, SDUIAppUpgradeData sDUIAppUpgradeData, Continuation<? super RouterLaunchData> continuation) {
                return invoke(bool.booleanValue(), branchSessionInitResponseData, bool2.booleanValue(), sDUIAppUpgradeData, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return new RouterLaunchData(this.Z$0, (BranchSessionInitResponseData) this.L$0, this.$shouldSkipGdprCheck, this.Z$1, (SDUIAppUpgradeData) this.L$1);
            }

            public final Object invoke(boolean z14, BranchSessionInitResponseData branchSessionInitResponseData, boolean z15, SDUIAppUpgradeData sDUIAppUpgradeData, Continuation<? super RouterLaunchData> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$shouldSkipGdprCheck, continuation);
                anonymousClass2.Z$0 = z14;
                anonymousClass2.L$0 = branchSessionInitResponseData;
                anonymousClass2.Z$1 = z15;
                anonymousClass2.L$1 = sDUIAppUpgradeData;
                return anonymousClass2.invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C183331(boolean z14, Continuation<? super C183331> continuation) {
            super(2, continuation);
            this.$shouldSkipGdprCheck = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RouterActivityViewModelImpl.this.new C183331(this.$shouldSkipGdprCheck, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final InterfaceC5625s0<TnlSDKInitializationData> state = RouterActivityViewModelImpl.this.tnlSDKInitializationStateHolder.getState();
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C5608k.m25700m(new InterfaceC5604i<Boolean>() { // from class: com.expedia.vm.RouterActivityViewModelImpl$beginRoutingProcess$1$invokeSuspend$$inlined$map$1

                    /* compiled from: Emitters.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.vm.RouterActivityViewModelImpl$beginRoutingProcess$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements InterfaceC5606j {
                        final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @DebugMetadata(m123674c = "com.expedia.vm.RouterActivityViewModelImpl$beginRoutingProcess$1$invokeSuspend$$inlined$map$1$2", m123675f = "RouterActivityViewModelImpl.kt", m123676l = {50}, m123677m = "emit")
                        /* renamed from: com.expedia.vm.RouterActivityViewModelImpl$beginRoutingProcess$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(InterfaceC5606j interfaceC5606j) {
                            this.$this_unsafeFlow = interfaceC5606j;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                        @Override // aw3.InterfaceC5606j
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                            /*
                                r4 = this;
                                boolean r0 = r6 instanceof com.expedia.p148vm.C18332xcc7f989.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r6
                                com.expedia.vm.RouterActivityViewModelImpl$beginRoutingProcess$1$invokeSuspend$$inlined$map$1$2$1 r0 = (com.expedia.p148vm.C18332xcc7f989.AnonymousClass2.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                com.expedia.vm.RouterActivityViewModelImpl$beginRoutingProcess$1$invokeSuspend$$inlined$map$1$2$1 r0 = new com.expedia.vm.RouterActivityViewModelImpl$beginRoutingProcess$1$invokeSuspend$$inlined$map$1$2$1
                                r0.<init>(r6)
                            L18:
                                java.lang.Object r6 = r0.result
                                java.lang.Object r1 = du3.C23268a.m68194g()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L31
                                if (r2 != r3) goto L29
                                kotlin.ResultKt.m122984b(r6)
                                goto L49
                            L29:
                                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                                r4.<init>(r5)
                                throw r4
                            L31:
                                kotlin.ResultKt.m122984b(r6)
                                aw3.j r4 = r4.$this_unsafeFlow
                                com.expedia.bookings.tnl.TnlSDKInitializationData r5 = (com.expedia.bookings.tnl.TnlSDKInitializationData) r5
                                boolean r5 = r5.isReady()
                                java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r5)
                                r0.label = r3
                                java.lang.Object r4 = r4.emit(r5, r0)
                                if (r4 != r1) goto L49
                                return r1
                            L49:
                                kotlin.Unit r4 = kotlin.Unit.f159932a
                                return r4
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.p148vm.C18332xcc7f989.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // aw3.InterfaceC5604i
                    public Object collect(InterfaceC5606j<? super Boolean> interfaceC5606j, Continuation continuation) {
                        Object objCollect = state.collect(new AnonymousClass2(interfaceC5606j), continuation);
                        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                    }
                }, RouterActivityViewModelImpl.this.branchRoutingFlow, RouterActivityViewModelImpl.this.isLoadSignInView, RouterActivityViewModelImpl.this.appUpgradeSessionStore.getAppUpgradeSessionData(), new AnonymousClass2(this.$shouldSkipGdprCheck, null)));
                final RouterActivityViewModelImpl routerActivityViewModelImpl = RouterActivityViewModelImpl.this;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.vm.RouterActivityViewModelImpl.beginRoutingProcess.1.3
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((RouterLaunchData) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(RouterLaunchData routerLaunchData, Continuation<? super Unit> continuation) {
                        if (!routerLaunchData.isTnlSdkReady()) {
                            return Unit.f159932a;
                        }
                        Object objStartRouting = routerActivityViewModelImpl.startRouting(routerLaunchData, continuation);
                        return objStartRouting == C23268a.m68194g() ? objStartRouting : Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5604iM25707t.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C183331) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RouterActivityViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.vm.RouterActivityViewModelImpl$branchCallback$1", m123675f = "RouterActivityViewModelImpl.kt", m123676l = {173}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.vm.RouterActivityViewModelImpl$branchCallback$1 */
    public static final class C183341 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ BranchSessionInitResponseData $responseData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C183341(BranchSessionInitResponseData branchSessionInitResponseData, Continuation<? super C183341> continuation) {
            super(2, continuation);
            this.$responseData = branchSessionInitResponseData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RouterActivityViewModelImpl.this.new C183341(this.$responseData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = RouterActivityViewModelImpl.this.branchRoutingFlow;
                BranchSessionInitResponseData branchSessionInitResponseData = this.$responseData;
                this.label = 1;
                if (interfaceC5595d0.emit(branchSessionInitResponseData, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C183341) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RouterActivityViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.vm.RouterActivityViewModelImpl$conditionalBranchSync$1", m123675f = "RouterActivityViewModelImpl.kt", m123676l = {164}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.vm.RouterActivityViewModelImpl$conditionalBranchSync$1 */
    public static final class C183351 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C183351(Continuation<? super C183351> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RouterActivityViewModelImpl.this.new C183351(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = RouterActivityViewModelImpl.this.branchRoutingFlow;
                this.label = 1;
                if (interfaceC5595d0.emit(null, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C183351) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RouterActivityViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.vm.RouterActivityViewModelImpl$fetchOneKeyData$1", m123675f = "RouterActivityViewModelImpl.kt", m123676l = {269}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.vm.RouterActivityViewModelImpl$fetchOneKeyData$1 */
    public static final class C183361 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C183361(Continuation<? super C183361> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RouterActivityViewModelImpl.this.new C183361(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Throwable th4;
            BexTrace bexTrace;
            BexTrace bexTrace2;
            Object value;
            String message;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                BexTraceProvider bexTraceProvider = RouterActivityViewModelImpl.this.traceProvider;
                RouterActivityViewModelImpl routerActivityViewModelImpl = RouterActivityViewModelImpl.this;
                BexTrace bexTraceNewTrace = bexTraceProvider.newTrace(AppStartupConstants.METRIC_NAME, AppStartupConstants.TRACE_ONEKEY_FETCH);
                bexTraceNewTrace.start();
                try {
                    OneKeyUser oneKeyUser = routerActivityViewModelImpl.oneKeyUser;
                    this.L$0 = bexTraceNewTrace;
                    this.L$1 = bexTraceNewTrace;
                    this.label = 1;
                    Object objMo279880fetchOneKeyUserDataIoAF18A = oneKeyUser.mo279880fetchOneKeyUserDataIoAF18A(this);
                    if (objMo279880fetchOneKeyUserDataIoAF18A == objM68194g) {
                        return objM68194g;
                    }
                    bexTrace2 = bexTraceNewTrace;
                    value = objMo279880fetchOneKeyUserDataIoAF18A;
                    bexTrace = bexTrace2;
                } catch (Throwable th5) {
                    th4 = th5;
                    bexTrace = bexTraceNewTrace;
                    bexTrace.stop();
                    throw th4;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bexTrace2 = (BexTrace) this.L$1;
                bexTrace = (BexTrace) this.L$0;
                try {
                    ResultKt.m122984b(obj);
                    value = ((Result) obj).getValue();
                } catch (Throwable th6) {
                    th4 = th6;
                    bexTrace.stop();
                    throw th4;
                }
            }
            if (Result.m122979g(value)) {
                Throwable thM122977e = Result.m122977e(value);
                if (thM122977e == null || (message = thM122977e.getMessage()) == null) {
                    message = "Error fetching OneKey data";
                }
                BexTraceKt.addError(bexTrace2, message);
            }
            Unit unit = Unit.f159932a;
            bexTrace.stop();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C183361) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RouterActivityViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.vm.RouterActivityViewModelImpl$showPropertyComparePeek$1", m123675f = "RouterActivityViewModelImpl.kt", m123676l = {294}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.vm.RouterActivityViewModelImpl$showPropertyComparePeek$1 */
    public static final class C183381 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C183381(Continuation<? super C183381> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RouterActivityViewModelImpl.this.new C183381(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                ComparePeekManager comparePeekManager = RouterActivityViewModelImpl.this.comparePeekManager;
                this.label = 1;
                if (comparePeekManager.showPropertyComparePeek(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C183381) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RouterActivityViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.vm.RouterActivityViewModelImpl", m123675f = "RouterActivityViewModelImpl.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF}, m123677m = "startRouting")
    /* renamed from: com.expedia.vm.RouterActivityViewModelImpl$startRouting$1 */
    public static final class C183391 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C183391(Continuation<? super C183391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RouterActivityViewModelImpl.this.startRouting(null, this);
        }
    }

    public RouterActivityViewModelImpl(@NotNull AuthRefreshManager authRefreshManager, @NotNull IUserStateManager userStateManager, @NotNull SharedPreferences sharedPreferences, @NotNull AppInitializerChecker appInitializerChecker, @NotNull SystemEventLogger systemEventLogger, @NotNull AnalyticsServiceUtils analyticsUtils, @NotNull OneKeyUser oneKeyUser, @NotNull GdprConsentManager gdprConsentManager, @NotNull RAFProvider rafProvider, @NotNull IncentivesProvider incentivesProvider, @NotNull AuthRefresher authRefresher, @NotNull CookieCleanupManager cookieCleanupManager, @NotNull WebkitCookieStoreTelemetry cookieTelemetry, @NotNull ComparePeekManager comparePeekManager, @NotNull BexTraceProvider traceProvider, @NotNull RouterResourceProvider resourceProvider, @NotNull SplashScreenVisibilityManagerInt splashScreenVisibilityManagerInt, @NotNull TnlSDKInitializationStateHolder tnlSDKInitializationStateHolder, @NotNull UserSessionCounter userSessionCounter, @NotNull MarketingDeepLinkData marketingDeepLinkData, @NotNull RouterBucketingUtil bucketingUtil, @NotNull BranchUtil branchUtil, @NotNull AppStartupTelemetry appStartupTelemetry, @NotNull SplashScreenLaunchListener splashScreenLaunchListener, @NotNull AppLaunchTypeEvaluator appLaunchTypeEvaluator, @NotNull AppUpgradeSessionStore appUpgradeSessionStore, @NotNull UniversalOnboardingPrefetchHandler onboardingPrefetchHandler) {
        Intrinsics.checkNotNullParameter(authRefreshManager, "authRefreshManager");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(appInitializerChecker, "appInitializerChecker");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(analyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(oneKeyUser, "oneKeyUser");
        Intrinsics.checkNotNullParameter(gdprConsentManager, "gdprConsentManager");
        Intrinsics.checkNotNullParameter(rafProvider, "rafProvider");
        Intrinsics.checkNotNullParameter(incentivesProvider, "incentivesProvider");
        Intrinsics.checkNotNullParameter(authRefresher, "authRefresher");
        Intrinsics.checkNotNullParameter(cookieCleanupManager, "cookieCleanupManager");
        Intrinsics.checkNotNullParameter(cookieTelemetry, "cookieTelemetry");
        Intrinsics.checkNotNullParameter(comparePeekManager, "comparePeekManager");
        Intrinsics.checkNotNullParameter(traceProvider, "traceProvider");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(splashScreenVisibilityManagerInt, "splashScreenVisibilityManagerInt");
        Intrinsics.checkNotNullParameter(tnlSDKInitializationStateHolder, "tnlSDKInitializationStateHolder");
        Intrinsics.checkNotNullParameter(userSessionCounter, "userSessionCounter");
        Intrinsics.checkNotNullParameter(marketingDeepLinkData, "marketingDeepLinkData");
        Intrinsics.checkNotNullParameter(bucketingUtil, "bucketingUtil");
        Intrinsics.checkNotNullParameter(branchUtil, "branchUtil");
        Intrinsics.checkNotNullParameter(appStartupTelemetry, "appStartupTelemetry");
        Intrinsics.checkNotNullParameter(splashScreenLaunchListener, "splashScreenLaunchListener");
        Intrinsics.checkNotNullParameter(appLaunchTypeEvaluator, "appLaunchTypeEvaluator");
        Intrinsics.checkNotNullParameter(appUpgradeSessionStore, "appUpgradeSessionStore");
        Intrinsics.checkNotNullParameter(onboardingPrefetchHandler, "onboardingPrefetchHandler");
        this.authRefreshManager = authRefreshManager;
        this.userStateManager = userStateManager;
        this.sharedPreferences = sharedPreferences;
        this.appInitializerChecker = appInitializerChecker;
        this.systemEventLogger = systemEventLogger;
        this.analyticsUtils = analyticsUtils;
        this.oneKeyUser = oneKeyUser;
        this.gdprConsentManager = gdprConsentManager;
        this.rafProvider = rafProvider;
        this.incentivesProvider = incentivesProvider;
        this.authRefresher = authRefresher;
        this.cookieCleanupManager = cookieCleanupManager;
        this.cookieTelemetry = cookieTelemetry;
        this.comparePeekManager = comparePeekManager;
        this.traceProvider = traceProvider;
        this.resourceProvider = resourceProvider;
        this.splashScreenVisibilityManagerInt = splashScreenVisibilityManagerInt;
        this.tnlSDKInitializationStateHolder = tnlSDKInitializationStateHolder;
        this.userSessionCounter = userSessionCounter;
        this.marketingDeepLinkData = marketingDeepLinkData;
        this.bucketingUtil = bucketingUtil;
        this.branchUtil = branchUtil;
        this.appStartupTelemetry = appStartupTelemetry;
        this.splashScreenLaunchListener = splashScreenLaunchListener;
        this.appLaunchTypeEvaluator = appLaunchTypeEvaluator;
        this.appUpgradeSessionStore = appUpgradeSessionStore;
        this.onboardingPrefetchHandler = onboardingPrefetchHandler;
        this.routeToNextScreenCompletion = new Function1() { // from class: com.expedia.vm.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RouterActivityViewModelImpl.routeToNextScreenCompletion$lambda$0(((Boolean) obj).booleanValue());
            }
        };
        this._navigateToTcfScreen = new C4103j0<>();
        this._processBranch = new C4103j0<>();
        this._navigateToTcfScreenWithData = new C4103j0<>();
        this._navigateToForceUpgradeActivity = new C4103j0<>();
        this.splashScreenPresentedTrace = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.vm.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RouterActivityViewModelImpl.splashScreenPresentedTrace_delegate$lambda$1(this.f55576d);
            }
        });
        this.branchRoutingFlow = C5609k0.m25715b(1, 0, null, 6, null);
        this.isLoadSignInView = C5608k.m25659J(new RouterActivityViewModelImpl$isLoadSignInView$1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.expedia.vm.RouterActivityViewModelImpl$authRefresh$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.expedia.analytics.tracking.trace.BexTrace] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.expedia.vm.AuthRefresher] */
    /* renamed from: authRefresh-IoAF18A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m280075authRefreshIoAF18A(kotlin.coroutines.Continuation<? super kotlin.Result<? extends com.expedia.p148vm.AuthRefreshResult>> r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.expedia.p148vm.RouterActivityViewModelImpl$authRefresh$1
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.vm.RouterActivityViewModelImpl$authRefresh$1 r0 = (com.expedia.p148vm.RouterActivityViewModelImpl$authRefresh$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.vm.RouterActivityViewModelImpl$authRefresh$1 r0 = new com.expedia.vm.RouterActivityViewModelImpl$authRefresh$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r5 = r0.L$1
            com.expedia.analytics.tracking.trace.BexTrace r5 = (com.expedia.analytics.tracking.trace.BexTrace) r5
            java.lang.Object r0 = r0.L$0
            com.expedia.analytics.tracking.trace.BexTrace r0 = (com.expedia.analytics.tracking.trace.BexTrace) r0
            kotlin.ResultKt.m122984b(r6)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            goto L61
        L31:
            r5 = move-exception
            goto L86
        L33:
            r6 = move-exception
            goto L6d
        L35:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3d:
            kotlin.ResultKt.m122984b(r6)
            com.expedia.analytics.tracking.trace.BexTraceProvider r6 = r5.traceProvider
            java.lang.String r2 = "AppStartupMeasurementEvent"
            java.lang.String r4 = "app_startup_auth_refresh"
            com.expedia.analytics.tracking.trace.BexTrace r6 = r6.newTrace(r2, r4)
            r6.start()
            kotlin.Result$Companion r2 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L66 java.lang.Exception -> L69
            com.expedia.vm.AuthRefresher r5 = r5.authRefresher     // Catch: java.lang.Throwable -> L66 java.lang.Exception -> L69
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L66 java.lang.Exception -> L69
            r0.L$1 = r6     // Catch: java.lang.Throwable -> L66 java.lang.Exception -> L69
            r0.label = r3     // Catch: java.lang.Throwable -> L66 java.lang.Exception -> L69
            java.lang.Object r5 = r5.performAuthRefresh(r0)     // Catch: java.lang.Throwable -> L66 java.lang.Exception -> L69
            if (r5 != r1) goto L5e
            return r1
        L5e:
            r0 = r6
            r6 = r5
            r5 = r0
        L61:
            java.lang.Object r5 = kotlin.Result.m122974b(r6)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            goto L82
        L66:
            r5 = move-exception
            r0 = r6
            goto L86
        L69:
            r5 = move-exception
            r0 = r6
            r6 = r5
            r5 = r0
        L6d:
            java.lang.String r1 = r6.getMessage()     // Catch: java.lang.Throwable -> L31
            if (r1 != 0) goto L75
            java.lang.String r1 = "Error during auth refresh"
        L75:
            com.expedia.analytics.tracking.trace.BexTraceKt.addError(r5, r1)     // Catch: java.lang.Throwable -> L31
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L31
            java.lang.Object r5 = kotlin.ResultKt.m122983a(r6)     // Catch: java.lang.Throwable -> L31
            java.lang.Object r5 = kotlin.Result.m122974b(r5)     // Catch: java.lang.Throwable -> L31
        L82:
            r0.stop()
            return r5
        L86:
            r0.stop()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.p148vm.RouterActivityViewModelImpl.m280075authRefreshIoAF18A(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void conditionalBranchSync() {
        if (this.appLaunchTypeEvaluator.getCurrentLaunchType() != AppLaunchType.FIRST_LAUNCH) {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new C183351(null), 3, null);
        }
    }

    private final BexTrace getSplashScreenPresentedTrace() {
        return (BexTrace) this.splashScreenPresentedTrace.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit routeToNextScreenCompletion$lambda$0(boolean z14) {
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object shouldShowGdprScreen(Continuation<? super Boolean> continuation) {
        return this.gdprConsentManager.shouldShowBanner(continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BexTrace splashScreenPresentedTrace_delegate$lambda$1(RouterActivityViewModelImpl routerActivityViewModelImpl) {
        return routerActivityViewModelImpl.traceProvider.newTrace(AppStartupConstants.METRIC_NAME, AppStartupConstants.TRACE_SPLASH_SCREEN_PRESENTED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object startRouting(com.expedia.p148vm.RouterActivityViewModelImpl.RouterLaunchData r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.expedia.p148vm.RouterActivityViewModelImpl.C183391
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.vm.RouterActivityViewModelImpl$startRouting$1 r0 = (com.expedia.p148vm.RouterActivityViewModelImpl.C183391) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.vm.RouterActivityViewModelImpl$startRouting$1 r0 = new com.expedia.vm.RouterActivityViewModelImpl$startRouting$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r4 = r0.L$1
            r5 = r4
            com.expedia.vm.RouterActivityViewModelImpl$RouterLaunchData r5 = (com.expedia.p148vm.RouterActivityViewModelImpl.RouterLaunchData) r5
            java.lang.Object r4 = r0.L$0
            com.expedia.vm.RouterActivityViewModelImpl r4 = (com.expedia.p148vm.RouterActivityViewModelImpl) r4
            kotlin.ResultKt.m122984b(r6)
            goto L74
        L32:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3a:
            kotlin.ResultKt.m122984b(r6)
            e12.d r6 = r5.getForceUpgradeData()
            if (r6 == 0) goto L48
            e12.b r6 = r6.getForceUpgradeData()
            goto L49
        L48:
            r6 = 0
        L49:
            if (r6 == 0) goto L59
            androidx.lifecycle.j0<com.expedia.bookings.androidcommon.utils.Event<kotlin.Unit>> r5 = r4._navigateToForceUpgradeActivity
            com.expedia.bookings.androidcommon.utils.Event r6 = new com.expedia.bookings.androidcommon.utils.Event
            kotlin.Unit r0 = kotlin.Unit.f159932a
            r6.<init>(r0)
            r5.mo18675p(r6)
            goto Lc9
        L59:
            boolean r6 = r5.getShouldSkipGdprCheck()
            if (r6 != 0) goto L9a
            com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager r6 = r4.gdprConsentManager
            boolean r6 = r6.isGdprApplicable()
            if (r6 == 0) goto L9a
            r0.L$0 = r4
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r6 = r4.shouldShowGdprScreen(r0)
            if (r6 != r1) goto L74
            return r1
        L74:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L9a
            boolean r6 = r4.shouldTcfLaunchWithData(r5)
            if (r6 == 0) goto L8d
            androidx.lifecycle.j0<com.expedia.bookings.androidcommon.utils.Event<com.expedia.vm.RouterActivityViewModelImpl$RouterLaunchData>> r6 = r4._navigateToTcfScreenWithData
            com.expedia.bookings.androidcommon.utils.Event r0 = new com.expedia.bookings.androidcommon.utils.Event
            r0.<init>(r5)
            r6.mo18675p(r0)
            goto Lc9
        L8d:
            androidx.lifecycle.j0<com.expedia.bookings.androidcommon.utils.Event<kotlin.Unit>> r5 = r4._navigateToTcfScreen
            com.expedia.bookings.androidcommon.utils.Event r6 = new com.expedia.bookings.androidcommon.utils.Event
            kotlin.Unit r0 = kotlin.Unit.f159932a
            r6.<init>(r0)
            r5.mo18675p(r6)
            goto Lc9
        L9a:
            com.expedia.analytics.legacy.branch.data.BranchSessionInitResponseData r6 = r5.getBranchData()
            if (r6 == 0) goto Lb7
            com.expedia.analytics.legacy.branch.data.BranchSessionInitResponseData r6 = r5.getBranchData()
            boolean r6 = r6.isBranchLinkClicked()
            if (r6 == 0) goto Lb7
            androidx.lifecycle.j0<com.expedia.analytics.legacy.branch.data.BranchSessionInitResponseData> r6 = r4._processBranch
            com.expedia.analytics.legacy.branch.data.BranchSessionInitResponseData r5 = r5.getBranchData()
            kotlin.jvm.internal.Intrinsics.m123812g(r5)
            r6.mo18675p(r5)
            goto Lc9
        Lb7:
            com.expedia.util.AppInitializerChecker r6 = r4.appInitializerChecker
            r6.checkAndSet()
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r6 = r4.routeToNextScreenCompletion
            boolean r5 = r5.isLoadSignInView()
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r5)
            r6.invoke(r5)
        Lc9:
            com.expedia.bookings.analyticsServiceUtils.AnalyticsServiceUtils r4 = r4.analyticsUtils
            r4.initializeAnalytics()
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.p148vm.RouterActivityViewModelImpl.startRouting(com.expedia.vm.RouterActivityViewModelImpl$RouterLaunchData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    public void beginRoutingProcess(boolean shouldSkipGdprCheck) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C183331(shouldSkipGdprCheck, null), 3, null);
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    public void branchCallback(BranchSessionInitResponseData responseData) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C183341(responseData, null), 3, null);
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    public void clearMarketingDeepLinkData() {
        this.marketingDeepLinkData.clearData();
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    public boolean doesCanonicalUrlContainsHomePath(String canonicalUrl) {
        Set<String> setQueryParameterNames;
        if (canonicalUrl == null) {
            return true;
        }
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(canonicalUrl);
        Integer numValueOf = (httpUrl == null || (setQueryParameterNames = httpUrl.queryParameterNames()) == null) ? null : Integer.valueOf(setQueryParameterNames.size());
        return numValueOf == null || numValueOf.intValue() == 0;
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    public void fetchOneKeyData() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C183361(null), 3, null);
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    public String fetchRafCodeFromBranch(@NotNull String deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        return this.rafProvider.fetchRafCodeFromBranch(deeplink);
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    public Integer getLayoutResource() {
        return this.resourceProvider.getLayoutResource();
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    public Integer getLottieResource() {
        return this.resourceProvider.getLottieResource();
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    @NotNull
    public AbstractC4088e0<Event<Unit>> getNavigateToForceUpgradeActivity() {
        return this._navigateToForceUpgradeActivity;
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    @NotNull
    public AbstractC4088e0<Event<Unit>> getNavigateToTcfScreen() {
        return this._navigateToTcfScreen;
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    @NotNull
    public AbstractC4088e0<Event<RouterLaunchData>> getNavigateToTcfScreenWithData() {
        return this._navigateToTcfScreenWithData;
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    @NotNull
    public AbstractC4088e0<BranchSessionInitResponseData> getProcessBranch() {
        return this._processBranch;
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    public boolean isCustomerPlacementValid() {
        String string = this.sharedPreferences.getString(BranchConstants.DEEPLINK_CUSTOMER_PLACEMENT, "");
        return !(string == null || string.length() == 0);
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    public boolean isIncentivesLaunched() {
        return this.incentivesProvider.isIncentivesFlowLaunched();
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    public boolean isPlacementIdWhiteListed(String placementId) {
        return CollectionsKt.m123339k0(WhiteListedPlacementIdsKt.getWhiteListedPlacementIds(), placementId);
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    public void logLaunchInformationEvent() {
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new SystemEvent() { // from class: com.expedia.vm.RouterActivityViewModelImpl.logLaunchInformationEvent.1
            private final SystemEventLogLevel level = SystemEventLogLevel.INFO;
            private final String name = RouterActivityViewModelImpl.LAUNCH_INFO_EVENT;

            @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
            public SystemEventLogLevel getLevel() {
                return this.level;
            }

            @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
            public String getName() {
                return this.name;
            }
        }, C41077t.m123594n(TuplesKt.m122991a("systemVersion", String.valueOf(Build.VERSION.SDK_INT)), TuplesKt.m122991a("model", Build.MODEL), TuplesKt.m122991a("modelName", Build.DEVICE)), null, 4, null);
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        this.authRefreshManager.cancelRefresh();
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    public void onCreate() {
        this.appUpgradeSessionStore.onLoad();
        this.appStartupTelemetry.reportApplicationStart();
        this.onboardingPrefetchHandler.prefetch();
        this.userSessionCounter.incrementUserSessionCounter();
        this.cookieTelemetry.log();
        this.cookieCleanupManager.cleanUpCookieStore();
        this.splashScreenLaunchListener.onSplashScreenLaunched();
        conditionalBranchSync();
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    public void onStart() {
        this.appStartupTelemetry.recordAndReportLaunchActivityStart();
        getSplashScreenPresentedTrace().start();
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    public void onStop() {
        getSplashScreenPresentedTrace().stop();
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    public void setRouteToNextScreenCompletion(@NotNull Function1<? super Boolean, Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        this.routeToNextScreenCompletion = completion;
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    public boolean shouldLaunchIncentives(String customerPlacementId) {
        return this.incentivesProvider.shouldLaunchIncentivesScreen(customerPlacementId);
    }

    public final boolean shouldTcfLaunchWithData(@NotNull RouterLaunchData routerData) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(routerData, "routerData");
        BranchSessionInitResponseData branchData = routerData.getBranchData();
        if (branchData != null) {
            boolValueOf = Boolean.valueOf(branchData.isBranchLinkClicked() && this.branchUtil.isValidCanonicalURL(branchData.getCanonicalURL()));
        } else {
            boolValueOf = null;
        }
        return BoolExtensionsKt.orFalse(boolValueOf);
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    public boolean shouldTriggerOnboardingOnDeeplink(@NotNull BranchSessionInitResponseData branchData) {
        Intrinsics.checkNotNullParameter(branchData, "branchData");
        if (branchData.isBranchLinkClicked()) {
            return isPlacementIdWhiteListed(branchData.getCustomerPlacement()) || doesCanonicalUrlContainsHomePath(branchData.getCanonicalURL());
        }
        return false;
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    public void showPropertyComparePeek() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C183381(null), 3, null);
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    public boolean showSplashScreenAnimation() {
        return this.bucketingUtil.isSplashAnimationEnabled() && (this.splashScreenVisibilityManagerInt.isUpdated() || this.splashScreenVisibilityManagerInt.isFirstInstall());
    }

    @Override // com.expedia.p148vm.RouterActivityViewModel
    public void updateSplashScreenPrefs() {
        this.splashScreenVisibilityManagerInt.updatePrefs();
    }
}

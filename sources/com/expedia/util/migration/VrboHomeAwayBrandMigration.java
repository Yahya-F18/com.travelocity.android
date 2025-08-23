package com.expedia.util.migration;

import android.content.Context;
import android.content.SharedPreferences;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.tracking.trace.BexTrace;
import com.expedia.analytics.tracking.trace.BexTraceProvider;
import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController;
import com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler;
import com.expedia.bookings.data.homeawaysessionrefresh.HomeAwaySessionRefreshAction;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.startup.AppStartupConstants;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.IUserAccountRefreshListener;
import com.expedia.bookings.platformfeatures.user.IUserAccountRefresher;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.homeawaysessionrefresh.HomeAwaySessionRefreshService;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.PersistentCookieManager;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import du3.C23268a;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Cookie;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: VrboHomeAwayBrandMigration.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 U2\u00020\u00012\u00020\u0002:\u0001UBk\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020\u001dH\u0002¢\u0006\u0004\b$\u0010\u001fJ\u000f\u0010%\u001a\u00020 H\u0002¢\u0006\u0004\b%\u0010\"J\u000f\u0010&\u001a\u00020\u001dH\u0002¢\u0006\u0004\b&\u0010\u001fJ\u000f\u0010'\u001a\u00020\u001dH\u0002¢\u0006\u0004\b'\u0010\u001fJ\u0015\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010/\u001a\u00020)2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u001dH\u0002¢\u0006\u0004\b1\u0010\u001fJ\u000f\u00102\u001a\u00020\u001dH\u0002¢\u0006\u0004\b2\u0010\u001fJ\u000f\u00103\u001a\u00020\u001dH\u0002¢\u0006\u0004\b3\u0010\u001fJ#\u00107\u001a\u00020\u001d2\u0006\u00104\u001a\u00020,2\n\b\u0002\u00106\u001a\u0004\u0018\u000105H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u001dH\u0002¢\u0006\u0004\b9\u0010\u001fJ\u000f\u0010:\u001a\u00020\u001dH\u0016¢\u0006\u0004\b:\u0010\u001fJ\u000f\u0010;\u001a\u00020\u001dH\u0016¢\u0006\u0004\b;\u0010\u001fJ\u000f\u0010<\u001a\u00020\u001dH\u0016¢\u0006\u0004\b<\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010=R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010>R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010?R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010@R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010AR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010BR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010CR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010DR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010ER\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010FR\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010GR\u001b\u0010M\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u001d\u0010Q\u001a\u0004\u0018\u00010,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010J\u001a\u0004\bO\u0010PR\u001d\u0010T\u001a\u0004\u0018\u00010,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010J\u001a\u0004\bS\u0010P¨\u0006V"}, m122960d2 = {"Lcom/expedia/util/migration/VrboHomeAwayBrandMigration;", "Lcom/expedia/util/migration/BrandMigration;", "Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefreshListener;", "Landroid/content/Context;", "context", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/utils/PersistentCookieManager;", "cookieManager", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProviderInterface", "Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefresher;", "userAccountRefresher", "Lxv3/o0;", "mainScope", "Lcom/expedia/bookings/services/homeawaysessionrefresh/HomeAwaySessionRefreshService;", "homeAwaySessionRefreshService", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "logger", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;", "cookieHandler", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;", "cookieRefactorController", "Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "bexTraceProvider", "<init>", "(Landroid/content/Context;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/utils/PersistentCookieManager;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefresher;Lxv3/o0;Lcom/expedia/bookings/services/homeawaysessionrefresh/HomeAwaySessionRefreshService;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;Lcom/expedia/analytics/tracking/trace/BexTraceProvider;)V", "", "refreshSessionAndFetchAccountOnSuccessOrLogoutOnFailure", "()V", "", "isLegacySessionPresentForFirstMigration", "()Z", "isLegacySessionDataSavedAsCookies", "saveCookiesToStore", "isCookieRefactorEnabled", "saveCookiesUsingVariantFlow", "saveCookiesUsingControlFlow", "", "Lokhttp3/Cookie;", "createCookieListFromLegacySessionData", "()Ljava/util/List;", "", "name", "value", "createCookie", "(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Cookie;", "clearLegacySessionData", "signOutUser", "fetchAccountData", "eventName", "", "exception", "logEvent", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "logAATest", "performBrandMigration", "onUserAccountRefreshed", "onUserAccountRefreshFailed", "Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/bookings/utils/PersistentCookieManager;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefresher;", "Lxv3/o0;", "Lcom/expedia/bookings/services/homeawaysessionrefresh/HomeAwaySessionRefreshService;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;", "Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "Landroid/content/SharedPreferences;", "legacyLoginPreference$delegate", "Lkotlin/Lazy;", "getLegacyLoginPreference", "()Landroid/content/SharedPreferences;", "legacyLoginPreference", "legacyEGSessionToken$delegate", "getLegacyEGSessionToken", "()Ljava/lang/String;", "legacyEGSessionToken", "legacyHatgcLotcToken$delegate", "getLegacyHatgcLotcToken", "legacyHatgcLotcToken", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class VrboHomeAwayBrandMigration implements BrandMigration, IUserAccountRefreshListener {

    @NotNull
    public static final String EG_SESSION_COOKIE = "EG_SESSIONTOKEN";

    @NotNull
    public static final String EG_SESSION_TOKEN_KEY = "eg_session_auth_header";

    @NotNull
    public static final String HATGC_LOTC_COOKIE = "HATGC_LOTC";

    @NotNull
    public static final String HATGC_LOTC_TOKEN_KEY = "tgt_header";

    @NotNull
    private static final String PERSISTENT_DATA_FILE_NAME = "Login";

    @NotNull
    private final BexTraceProvider bexTraceProvider;

    @NotNull
    private final EGCookieHandler cookieHandler;

    @NotNull
    private final PersistentCookieManager cookieManager;

    @NotNull
    private final CookieManagementRefactorFeatureController cookieRefactorController;

    @NotNull
    private final EndpointProviderInterface endpointProviderInterface;

    @NotNull
    private final HomeAwaySessionRefreshService homeAwaySessionRefreshService;

    /* renamed from: legacyEGSessionToken$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy legacyEGSessionToken;

    /* renamed from: legacyHatgcLotcToken$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy legacyHatgcLotcToken;

    /* renamed from: legacyLoginPreference$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy legacyLoginPreference;

    @NotNull
    private final SystemEventLogger logger;

    @NotNull
    private final InterfaceC84103o0 mainScope;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final IUserAccountRefresher userAccountRefresher;

    @NotNull
    private final IUserStateManager userStateManager;
    public static final int $stable = 8;

    /* compiled from: VrboHomeAwayBrandMigration.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.util.migration.VrboHomeAwayBrandMigration$refreshSessionAndFetchAccountOnSuccessOrLogoutOnFailure$1", m123675f = "VrboHomeAwayBrandMigration.kt", m123676l = {TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.util.migration.VrboHomeAwayBrandMigration$refreshSessionAndFetchAccountOnSuccessOrLogoutOnFailure$1 */
    public static final class C183171 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: VrboHomeAwayBrandMigration.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.expedia.util.migration.VrboHomeAwayBrandMigration$refreshSessionAndFetchAccountOnSuccessOrLogoutOnFailure$1$WhenMappings */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[HomeAwaySessionRefreshAction.values().length];
                try {
                    iArr[HomeAwaySessionRefreshAction.PROCEED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[HomeAwaySessionRefreshAction.LOGOUT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public C183171(Continuation<? super C183171> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VrboHomeAwayBrandMigration.this.new C183171(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                HomeAwaySessionRefreshService homeAwaySessionRefreshService = VrboHomeAwayBrandMigration.this.homeAwaySessionRefreshService;
                this.label = 1;
                obj = homeAwaySessionRefreshService.refreshSession(this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            int i15 = WhenMappings.$EnumSwitchMapping$0[((HomeAwaySessionRefreshAction) obj).ordinal()];
            if (i15 == 1) {
                VrboHomeAwayBrandMigration.logEvent$default(VrboHomeAwayBrandMigration.this, "SESSION_UPGRADE_SUCCESS", null, 2, null);
                VrboHomeAwayBrandMigration.this.fetchAccountData();
            } else {
                if (i15 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                VrboHomeAwayBrandMigration.logEvent$default(VrboHomeAwayBrandMigration.this, "SESSION_UPGRADE_FAILURE", null, 2, null);
                VrboHomeAwayBrandMigration.this.signOutUser();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C183171) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public VrboHomeAwayBrandMigration(@NotNull final Context context, @NotNull IUserStateManager userStateManager, @NotNull PersistentCookieManager cookieManager, @NotNull EndpointProviderInterface endpointProviderInterface, @NotNull IUserAccountRefresher userAccountRefresher, @NotNull InterfaceC84103o0 mainScope, @NotNull HomeAwaySessionRefreshService homeAwaySessionRefreshService, @NotNull SystemEventLogger logger, @NotNull TnLEvaluator tnLEvaluator, @NotNull EGCookieHandler cookieHandler, @NotNull CookieManagementRefactorFeatureController cookieRefactorController, @NotNull BexTraceProvider bexTraceProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(cookieManager, "cookieManager");
        Intrinsics.checkNotNullParameter(endpointProviderInterface, "endpointProviderInterface");
        Intrinsics.checkNotNullParameter(userAccountRefresher, "userAccountRefresher");
        Intrinsics.checkNotNullParameter(mainScope, "mainScope");
        Intrinsics.checkNotNullParameter(homeAwaySessionRefreshService, "homeAwaySessionRefreshService");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(cookieHandler, "cookieHandler");
        Intrinsics.checkNotNullParameter(cookieRefactorController, "cookieRefactorController");
        Intrinsics.checkNotNullParameter(bexTraceProvider, "bexTraceProvider");
        this.userStateManager = userStateManager;
        this.cookieManager = cookieManager;
        this.endpointProviderInterface = endpointProviderInterface;
        this.userAccountRefresher = userAccountRefresher;
        this.mainScope = mainScope;
        this.homeAwaySessionRefreshService = homeAwaySessionRefreshService;
        this.logger = logger;
        this.tnLEvaluator = tnLEvaluator;
        this.cookieHandler = cookieHandler;
        this.cookieRefactorController = cookieRefactorController;
        this.bexTraceProvider = bexTraceProvider;
        this.legacyLoginPreference = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.util.migration.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VrboHomeAwayBrandMigration.legacyLoginPreference_delegate$lambda$0(context);
            }
        });
        this.legacyEGSessionToken = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.util.migration.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VrboHomeAwayBrandMigration.legacyEGSessionToken_delegate$lambda$1(this.f55570d);
            }
        });
        this.legacyHatgcLotcToken = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.util.migration.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VrboHomeAwayBrandMigration.legacyHatgcLotcToken_delegate$lambda$2(this.f55571d);
            }
        });
    }

    private final void clearLegacySessionData() {
        logEvent$default(this, "CLEARING_LEGACY_TOKENS", null, 2, null);
        getLegacyLoginPreference().edit().clear().apply();
    }

    private final Cookie createCookie(String name, String value) {
        Cookie.Builder builder = new Cookie.Builder();
        builder.value(value);
        builder.name(name);
        String host = this.endpointProviderInterface.getE3EndpointAsHttpUrl().url().getHost();
        Intrinsics.checkNotNullExpressionValue(host, "getHost(...)");
        builder.domain(host);
        builder.secure();
        return builder.build();
    }

    private final List<Cookie> createCookieListFromLegacySessionData() {
        List listM123516c = C41062e.m123516c();
        String legacyEGSessionToken = getLegacyEGSessionToken();
        listM123516c.add(legacyEGSessionToken != null ? createCookie("EG_SESSIONTOKEN", legacyEGSessionToken) : null);
        String legacyHatgcLotcToken = getLegacyHatgcLotcToken();
        listM123516c.add(legacyHatgcLotcToken != null ? createCookie(HATGC_LOTC_COOKIE, legacyHatgcLotcToken) : null);
        return CollectionsKt.m123355s0(C41062e.m123514a(listM123516c));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchAccountData() {
        logEvent$default(this, "USER_REFRESH_START", null, 2, null);
        this.userAccountRefresher.addUserAccountRefreshListener(this);
        this.userAccountRefresher.fetchAccountInfo();
    }

    private final String getLegacyEGSessionToken() {
        return (String) this.legacyEGSessionToken.getValue();
    }

    private final String getLegacyHatgcLotcToken() {
        return (String) this.legacyHatgcLotcToken.getValue();
    }

    private final SharedPreferences getLegacyLoginPreference() {
        Object value = this.legacyLoginPreference.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SharedPreferences) value;
    }

    private final boolean isCookieRefactorEnabled() {
        return this.cookieRefactorController.isRefactoredEnabledForVrboHAMigration();
    }

    private final boolean isLegacySessionDataSavedAsCookies() {
        try {
            saveCookiesToStore();
            logEvent$default(this, "COOKIES_CREATION_SUCCESS", null, 2, null);
            return true;
        } catch (Exception e14) {
            logEvent("COOKIES_CREATION_FAILURE", e14);
            return false;
        }
    }

    private final boolean isLegacySessionPresentForFirstMigration() {
        if (getLegacyEGSessionToken() == null || getLegacyHatgcLotcToken() == null) {
            logEvent$default(this, "LEGACY_TOKENS_NOT_PRESENT", null, 2, null);
            return false;
        }
        logEvent$default(this, "LEGACY_TOKENS_PRESENT", null, 2, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String legacyEGSessionToken_delegate$lambda$1(VrboHomeAwayBrandMigration vrboHomeAwayBrandMigration) {
        return vrboHomeAwayBrandMigration.getLegacyLoginPreference().getString(EG_SESSION_TOKEN_KEY, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String legacyHatgcLotcToken_delegate$lambda$2(VrboHomeAwayBrandMigration vrboHomeAwayBrandMigration) {
        return vrboHomeAwayBrandMigration.getLegacyLoginPreference().getString(HATGC_LOTC_TOKEN_KEY, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences legacyLoginPreference_delegate$lambda$0(Context context) {
        return context.getSharedPreferences(PERSISTENT_DATA_FILE_NAME, 0);
    }

    private final void logAATest() {
        this.tnLEvaluator.getEvaluationData(TnLMVTValue.VRBEX_HERITAGE_ANDROID_AA, true);
        this.tnLEvaluator.getEvaluationData(TnLMVTValue.VRBEX_ANDROID_AA, true);
    }

    private final void logEvent(String eventName, Throwable exception) {
        this.logger.log(new VrboHomeAwayBrandMigrationEvent(null, 1, null), C41076s.m123584f(TuplesKt.m122991a("event", eventName)), exception);
    }

    public static /* synthetic */ void logEvent$default(VrboHomeAwayBrandMigration vrboHomeAwayBrandMigration, String str, Throwable th4, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            th4 = null;
        }
        vrboHomeAwayBrandMigration.logEvent(str, th4);
    }

    private final void refreshSessionAndFetchAccountOnSuccessOrLogoutOnFailure() {
        logEvent$default(this, "SESSION_UPGRADE_START", null, 2, null);
        C84086k.m264625d(this.mainScope, null, null, new C183171(null), 3, null);
    }

    private final void saveCookiesToStore() {
        if (isCookieRefactorEnabled()) {
            saveCookiesUsingVariantFlow();
        } else {
            saveCookiesUsingControlFlow();
        }
    }

    private final void saveCookiesUsingControlFlow() {
        this.cookieManager.saveFromResponse(this.endpointProviderInterface.getE3EndpointAsHttpUrl(), createCookieListFromLegacySessionData());
    }

    private final void saveCookiesUsingVariantFlow() {
        String legacyEGSessionToken = getLegacyEGSessionToken();
        if (legacyEGSessionToken != null) {
            this.cookieHandler.setCookie("EG_SESSIONTOKEN", legacyEGSessionToken);
        }
        String legacyHatgcLotcToken = getLegacyHatgcLotcToken();
        if (legacyHatgcLotcToken != null) {
            this.cookieHandler.setCookie(HATGC_LOTC_COOKIE, legacyHatgcLotcToken);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void signOutUser() {
        logEvent$default(this, "SIGNING_OUT_USER", null, 2, null);
        this.userStateManager.signOut("VrboHomeAwayBrandMigration signOutUser");
    }

    @Override // com.expedia.bookings.platformfeatures.user.IUserAccountRefreshListener
    public void onUserAccountRefreshFailed() {
        this.userStateManager.signOut("VrboHomeAwayBrandMigration onUserAccountRefreshFailed");
        this.userAccountRefresher.removeUserAccountRefreshListener(this);
        logEvent$default(this, "USER_REFRESH_FAILURE", null, 2, null);
    }

    @Override // com.expedia.bookings.platformfeatures.user.IUserAccountRefreshListener
    public void onUserAccountRefreshed() {
        this.userStateManager.addUserToAccountManager(this.userStateManager.getUserSource().getUser());
        this.userAccountRefresher.removeUserAccountRefreshListener(this);
        logEvent$default(this, "USER_REFRESH_SUCCESS", null, 2, null);
    }

    @Override // com.expedia.util.migration.BrandMigration
    public void performBrandMigration() {
        BexTrace bexTraceNewTrace = this.bexTraceProvider.newTrace(AppStartupConstants.METRIC_NAME, AppStartupConstants.TRACE_VRBO_BRAND_MIGRATION);
        bexTraceNewTrace.start();
        try {
            logAATest();
            if (isLegacySessionPresentForFirstMigration()) {
                if (!isLegacySessionDataSavedAsCookies()) {
                    bexTraceNewTrace.stop();
                    return;
                } else {
                    refreshSessionAndFetchAccountOnSuccessOrLogoutOnFailure();
                    clearLegacySessionData();
                }
            }
            Unit unit = Unit.f159932a;
            bexTraceNewTrace.stop();
        } catch (Throwable th4) {
            bexTraceNewTrace.stop();
            throw th4;
        }
    }
}

package com.expedia.bookings.user;

import com.appsflyer.attribution.RequestError;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.bookings.utils.HomeAwayUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mr3.InterfaceC53109a;
import okhttp3.Cookie;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: UserLogoutService.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001fBG\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\u00172\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001dR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001e¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/user/UserLogoutServiceImpl;", "Lcom/expedia/bookings/user/UserLogoutService;", "Lcom/expedia/bookings/user/CookielessUserLogoutApi;", "logoutApi", "Lxv3/o0;", "ioScope", "Lmr3/a;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/utils/HomeAwayUtils;", "homeAwayUtils", "<init>", "(Lcom/expedia/bookings/user/CookielessUserLogoutApi;Lxv3/o0;Lmr3/a;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lmr3/a;Lcom/expedia/bookings/utils/HomeAwayUtils;)V", "", "Lokhttp3/Cookie;", "cookies", "", "buildCookieHeader", "(Ljava/util/List;)Ljava/lang/String;", "", "logOut", "(Ljava/util/List;)V", "Lcom/expedia/bookings/user/CookielessUserLogoutApi;", "Lxv3/o0;", "Lmr3/a;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/bookings/utils/HomeAwayUtils;", "UserLogoutServiceEvent", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class UserLogoutServiceImpl implements UserLogoutService {
    public static final int $stable = 8;

    @NotNull
    private final HomeAwayUtils homeAwayUtils;

    @NotNull
    private final InterfaceC84103o0 ioScope;

    @NotNull
    private final CookielessUserLogoutApi logoutApi;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    @NotNull
    private final InterfaceC53109a<SystemEventLogger> systemEventLogger;

    @NotNull
    private final InterfaceC53109a<TnLEvaluator> tnLEvaluator;

    /* compiled from: UserLogoutService.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/user/UserLogoutServiceImpl$UserLogoutServiceEvent;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "<init>", "()V", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class UserLogoutServiceEvent implements SystemEvent {

        @NotNull
        private final SystemEventLogLevel level = SystemEventLogLevel.ERROR;

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public SystemEventLogLevel getLevel() {
            return this.level;
        }

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public String getName() {
            return SystemEvent.DefaultImpls.getName(this);
        }
    }

    /* compiled from: UserLogoutService.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.user.UserLogoutServiceImpl$logOut$1", m123675f = "UserLogoutService.kt", m123676l = {39, RequestError.NO_DEV_KEY}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.user.UserLogoutServiceImpl$logOut$1 */
    public static final class C128181 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Cookie> $cookies;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C128181(List<Cookie> list, Continuation<? super C128181> continuation) {
            super(2, continuation);
            this.$cookies = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserLogoutServiceImpl.this.new C128181(this.$cookies, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0085, code lost:
        
            if (r8 == r0) goto L25;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r7.label
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L24
                if (r1 == r2) goto L20
                if (r1 != r3) goto L18
                kotlin.ResultKt.m122984b(r8)     // Catch: java.lang.Exception -> L13
                goto L88
            L13:
                r0 = move-exception
                r8 = r0
                r3 = r8
                goto Lcd
            L18:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L20:
                kotlin.ResultKt.m122984b(r8)     // Catch: java.lang.Exception -> L13
                goto L76
            L24:
                kotlin.ResultKt.m122984b(r8)
                com.expedia.bookings.user.UserLogoutServiceImpl r8 = com.expedia.bookings.user.UserLogoutServiceImpl.this     // Catch: java.lang.Exception -> L13
                java.util.List<okhttp3.Cookie> r1 = r7.$cookies     // Catch: java.lang.Exception -> L13
                java.lang.String r8 = com.expedia.bookings.user.UserLogoutServiceImpl.access$buildCookieHeader(r8, r1)     // Catch: java.lang.Exception -> L13
                com.expedia.bookings.user.UserLogoutServiceImpl r1 = com.expedia.bookings.user.UserLogoutServiceImpl.this     // Catch: java.lang.Exception -> L13
                mr3.a r1 = com.expedia.bookings.user.UserLogoutServiceImpl.access$getTnLEvaluator$p(r1)     // Catch: java.lang.Exception -> L13
                java.lang.Object r1 = r1.get()     // Catch: java.lang.Exception -> L13
                com.expedia.bookings.tnl.TnLEvaluator r1 = (com.expedia.bookings.tnl.TnLEvaluator) r1     // Catch: java.lang.Exception -> L13
                com.expedia.bookings.data.tnl.TnLMVTValue r4 = com.expedia.bookings.data.tnl.TnLMVTValue.ENABLE_VRBO_LOGOUT_URL     // Catch: java.lang.Exception -> L13
                r5 = 0
                r6 = 0
                boolean r1 = com.expedia.bookings.tnl.TnLEvaluator.DefaultImpls.isVariant$default(r1, r4, r5, r3, r6)     // Catch: java.lang.Exception -> L13
                if (r1 == 0) goto L79
                com.expedia.bookings.user.UserLogoutServiceImpl r1 = com.expedia.bookings.user.UserLogoutServiceImpl.this     // Catch: java.lang.Exception -> L13
                com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig r1 = com.expedia.bookings.user.UserLogoutServiceImpl.access$getProductFlavourFeatureConfig$p(r1)     // Catch: java.lang.Exception -> L13
                boolean r1 = r1.isVrBrand()     // Catch: java.lang.Exception -> L13
                if (r1 == 0) goto L79
                com.expedia.bookings.user.UserLogoutServiceImpl r1 = com.expedia.bookings.user.UserLogoutServiceImpl.this     // Catch: java.lang.Exception -> L13
                com.expedia.bookings.utils.HomeAwayUtils r1 = com.expedia.bookings.user.UserLogoutServiceImpl.access$getHomeAwayUtils$p(r1)     // Catch: java.lang.Exception -> L13
                java.lang.String r1 = r1.getSiteName()     // Catch: java.lang.Exception -> L13
                com.expedia.bookings.user.UserLogoutServiceImpl r3 = com.expedia.bookings.user.UserLogoutServiceImpl.this     // Catch: java.lang.Exception -> L13
                com.expedia.bookings.user.CookielessUserLogoutApi r3 = com.expedia.bookings.user.UserLogoutServiceImpl.access$getLogoutApi$p(r3)     // Catch: java.lang.Exception -> L13
                java.util.Locale r4 = java.util.Locale.ROOT     // Catch: java.lang.Exception -> L13
                java.lang.String r1 = r1.toLowerCase(r4)     // Catch: java.lang.Exception -> L13
                java.lang.String r4 = "toLowerCase(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)     // Catch: java.lang.Exception -> L13
                r7.label = r2     // Catch: java.lang.Exception -> L13
                java.lang.Object r8 = r3.logOutVrbo(r8, r1, r7)     // Catch: java.lang.Exception -> L13
                if (r8 != r0) goto L76
                goto L87
            L76:
                retrofit2.Response r8 = (retrofit2.Response) r8     // Catch: java.lang.Exception -> L13
                goto L8a
            L79:
                com.expedia.bookings.user.UserLogoutServiceImpl r1 = com.expedia.bookings.user.UserLogoutServiceImpl.this     // Catch: java.lang.Exception -> L13
                com.expedia.bookings.user.CookielessUserLogoutApi r1 = com.expedia.bookings.user.UserLogoutServiceImpl.access$getLogoutApi$p(r1)     // Catch: java.lang.Exception -> L13
                r7.label = r3     // Catch: java.lang.Exception -> L13
                java.lang.Object r8 = r1.logOut(r8, r7)     // Catch: java.lang.Exception -> L13
                if (r8 != r0) goto L88
            L87:
                return r0
            L88:
                retrofit2.Response r8 = (retrofit2.Response) r8     // Catch: java.lang.Exception -> L13
            L8a:
                boolean r0 = r8.isSuccessful()     // Catch: java.lang.Exception -> L13
                if (r0 != 0) goto Le5
                com.expedia.bookings.user.UserLogoutServiceImpl r0 = com.expedia.bookings.user.UserLogoutServiceImpl.this     // Catch: java.lang.Exception -> L13
                mr3.a r0 = com.expedia.bookings.user.UserLogoutServiceImpl.access$getSystemEventLogger$p(r0)     // Catch: java.lang.Exception -> L13
                java.lang.Object r0 = r0.get()     // Catch: java.lang.Exception -> L13
                r1 = r0
                com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger r1 = (com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger) r1     // Catch: java.lang.Exception -> L13
                com.expedia.bookings.user.UserLogoutServiceImpl$UserLogoutServiceEvent r2 = new com.expedia.bookings.user.UserLogoutServiceImpl$UserLogoutServiceEvent     // Catch: java.lang.Exception -> L13
                r2.<init>()     // Catch: java.lang.Exception -> L13
                java.lang.String r0 = "RESPONSE_CODE"
                int r3 = r8.code()     // Catch: java.lang.Exception -> L13
                java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch: java.lang.Exception -> L13
                kotlin.Pair r0 = kotlin.TuplesKt.m122991a(r0, r3)     // Catch: java.lang.Exception -> L13
                java.lang.String r3 = "RESPONSE_STATUS_MESSAGE"
                java.lang.String r8 = r8.message()     // Catch: java.lang.Exception -> L13
                java.lang.String r8 = r8.toString()     // Catch: java.lang.Exception -> L13
                kotlin.Pair r8 = kotlin.TuplesKt.m122991a(r3, r8)     // Catch: java.lang.Exception -> L13
                kotlin.Pair[] r8 = new kotlin.Pair[]{r0, r8}     // Catch: java.lang.Exception -> L13
                java.util.Map r3 = kotlin.collections.C41077t.m123594n(r8)     // Catch: java.lang.Exception -> L13
                r5 = 4
                r6 = 0
                r4 = 0
                com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger.DefaultImpls.log$default(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L13
                goto Le5
            Lcd:
                com.expedia.bookings.user.UserLogoutServiceImpl r7 = com.expedia.bookings.user.UserLogoutServiceImpl.this
                mr3.a r7 = com.expedia.bookings.user.UserLogoutServiceImpl.access$getSystemEventLogger$p(r7)
                java.lang.Object r7 = r7.get()
                r0 = r7
                com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger r0 = (com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger) r0
                com.expedia.bookings.user.UserLogoutServiceImpl$UserLogoutServiceEvent r1 = new com.expedia.bookings.user.UserLogoutServiceImpl$UserLogoutServiceEvent
                r1.<init>()
                r4 = 2
                r5 = 0
                r2 = 0
                com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger.DefaultImpls.log$default(r0, r1, r2, r3, r4, r5)
            Le5:
                kotlin.Unit r7 = kotlin.Unit.f159932a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.user.UserLogoutServiceImpl.C128181.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C128181) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public UserLogoutServiceImpl(@NotNull CookielessUserLogoutApi logoutApi, @NotNull InterfaceC84103o0 ioScope, @NotNull InterfaceC53109a<SystemEventLogger> systemEventLogger, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull InterfaceC53109a<TnLEvaluator> tnLEvaluator, @NotNull HomeAwayUtils homeAwayUtils) {
        Intrinsics.checkNotNullParameter(logoutApi, "logoutApi");
        Intrinsics.checkNotNullParameter(ioScope, "ioScope");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(homeAwayUtils, "homeAwayUtils");
        this.logoutApi = logoutApi;
        this.ioScope = ioScope;
        this.systemEventLogger = systemEventLogger;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        this.tnLEvaluator = tnLEvaluator;
        this.homeAwayUtils = homeAwayUtils;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String buildCookieHeader(List<Cookie> cookies) {
        StringBuilder sb4 = new StringBuilder();
        int i14 = 0;
        for (Object obj : cookies) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            Cookie cookie = (Cookie) obj;
            if (i14 > 0) {
                sb4.append("; ");
            }
            sb4.append(cookie.name() + "=" + cookie.value());
            i14 = i15;
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.expedia.bookings.user.UserLogoutService
    public void logOut(@NotNull List<Cookie> cookies) {
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        C84086k.m264625d(this.ioScope, null, null, new C128181(cookies, null), 3, null);
    }
}

package com.expedia.bookings.user.refresh;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.featureconfig.SatelliteFeatureConfigManager;
import com.expedia.bookings.data.homeawaysessionrefresh.HomeAwaySessionRefreshAction;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.homeawaysessionrefresh.HomeAwaySessionRefreshService;
import com.expedia.p148vm.AuthRefresherEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeAwaySessionRefresher.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u001c\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/user/refresh/HomeAwaySessionRefresher;", "", "homeAwaySessionRefreshService", "Lcom/expedia/bookings/services/homeawaysessionrefresh/HomeAwaySessionRefreshService;", "logger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", SatelliteFeatureConfigManager.PREFS_FILE_NAME, "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "<init>", "(Lcom/expedia/bookings/services/homeawaysessionrefresh/HomeAwaySessionRefreshService;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)V", "refresh", "Lcom/expedia/bookings/platformfeatures/user/AuthRefreshStatus;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logEvent", "", "data", "", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HomeAwaySessionRefresher {
    public static final int $stable = 8;

    @NotNull
    private final ProductFlavourFeatureConfig featureConfig;

    @NotNull
    private final HomeAwaySessionRefreshService homeAwaySessionRefreshService;

    @NotNull
    private final SystemEventLogger logger;

    /* compiled from: HomeAwaySessionRefresher.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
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

    /* compiled from: HomeAwaySessionRefresher.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.user.refresh.HomeAwaySessionRefresher", m123675f = "HomeAwaySessionRefresher.kt", m123676l = {24}, m123677m = "refresh")
    /* renamed from: com.expedia.bookings.user.refresh.HomeAwaySessionRefresher$refresh$1 */
    public static final class C128191 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C128191(Continuation<? super C128191> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeAwaySessionRefresher.this.refresh(this);
        }
    }

    public HomeAwaySessionRefresher(@NotNull HomeAwaySessionRefreshService homeAwaySessionRefreshService, @NotNull SystemEventLogger logger, @NotNull ProductFlavourFeatureConfig featureConfig) {
        Intrinsics.checkNotNullParameter(homeAwaySessionRefreshService, "homeAwaySessionRefreshService");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
        this.homeAwaySessionRefreshService = homeAwaySessionRefreshService;
        this.logger = logger;
        this.featureConfig = featureConfig;
    }

    private final void logEvent(Map<String, String> data) {
        SystemEventLogger.DefaultImpls.log$default(this.logger, new AuthRefresherEvent(null, 1, null), data, null, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refresh(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.expedia.bookings.platformfeatures.user.AuthRefreshStatus> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.expedia.bookings.user.refresh.HomeAwaySessionRefresher.C128191
            if (r0 == 0) goto L13
            r0 = r8
            com.expedia.bookings.user.refresh.HomeAwaySessionRefresher$refresh$1 r0 = (com.expedia.bookings.user.refresh.HomeAwaySessionRefresher.C128191) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.user.refresh.HomeAwaySessionRefresher$refresh$1 r0 = new com.expedia.bookings.user.refresh.HomeAwaySessionRefresher$refresh$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            java.lang.String r3 = "event"
            java.lang.String r4 = "HA_SESSION_REFRESH"
            java.lang.String r5 = "method"
            r6 = 1
            if (r2 == 0) goto L3b
            if (r2 != r6) goto L33
            java.lang.Object r7 = r0.L$0
            com.expedia.bookings.user.refresh.HomeAwaySessionRefresher r7 = (com.expedia.bookings.user.refresh.HomeAwaySessionRefresher) r7
            kotlin.ResultKt.m122984b(r8)
            goto L6b
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3b:
            kotlin.ResultKt.m122984b(r8)
            com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig r8 = r7.featureConfig
            boolean r8 = r8.shouldRefreshHomeAwaySession()
            if (r8 != 0) goto L49
            com.expedia.bookings.platformfeatures.user.AuthRefreshStatus r7 = com.expedia.bookings.platformfeatures.user.AuthRefreshStatus.f48940OK
            return r7
        L49:
            kotlin.Pair r8 = kotlin.TuplesKt.m122991a(r5, r4)
            java.lang.String r2 = "REFRESH_START"
            kotlin.Pair r2 = kotlin.TuplesKt.m122991a(r3, r2)
            kotlin.Pair[] r8 = new kotlin.Pair[]{r8, r2}
            java.util.Map r8 = kotlin.collections.C41077t.m123594n(r8)
            r7.logEvent(r8)
            com.expedia.bookings.services.homeawaysessionrefresh.HomeAwaySessionRefreshService r8 = r7.homeAwaySessionRefreshService
            r0.L$0 = r7
            r0.label = r6
            java.lang.Object r8 = r8.refreshSession(r0)
            if (r8 != r1) goto L6b
            return r1
        L6b:
            com.expedia.bookings.data.homeawaysessionrefresh.HomeAwaySessionRefreshAction r8 = (com.expedia.bookings.data.homeawaysessionrefresh.HomeAwaySessionRefreshAction) r8
            kotlin.Pair r0 = kotlin.TuplesKt.m122991a(r5, r4)
            java.lang.String r1 = "REFRESH_COMPLETE"
            kotlin.Pair r1 = kotlin.TuplesKt.m122991a(r3, r1)
            com.expedia.bookings.data.homeawaysessionrefresh.HomeAwaySessionRefreshAction r2 = com.expedia.bookings.data.homeawaysessionrefresh.HomeAwaySessionRefreshAction.LOGOUT
            if (r8 != r2) goto L7d
            r2 = r6
            goto L7e
        L7d:
            r2 = 0
        L7e:
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r3 = "shouldLogout"
            kotlin.Pair r2 = kotlin.TuplesKt.m122991a(r3, r2)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0, r1, r2}
            java.util.Map r0 = kotlin.collections.C41077t.m123594n(r0)
            r7.logEvent(r0)
            int[] r7 = com.expedia.bookings.user.refresh.HomeAwaySessionRefresher.WhenMappings.$EnumSwitchMapping$0
            int r8 = r8.ordinal()
            r7 = r7[r8]
            if (r7 == r6) goto Laa
            r8 = 2
            if (r7 != r8) goto La4
            com.expedia.bookings.platformfeatures.user.AuthRefreshStatus r7 = com.expedia.bookings.platformfeatures.user.AuthRefreshStatus.AUTH_ERROR
            return r7
        La4:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        Laa:
            com.expedia.bookings.platformfeatures.user.AuthRefreshStatus r7 = com.expedia.bookings.platformfeatures.user.AuthRefreshStatus.f48940OK
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.user.refresh.HomeAwaySessionRefresher.refresh(kotlin.coroutines.Continuation):java.lang.Object");
    }
}

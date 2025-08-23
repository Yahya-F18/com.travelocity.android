package com.expedia.bookings.analyticsServiceUtils;

import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementEvent;
import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController;
import com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tracking.SimpleEventLogger;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.PersistentCookieManager;
import com.google.android.gms.maps.model.PinConfig;
import com.google.android.gms.tasks.OnSuccessListener;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.C84106p;
import xv3.InterfaceC84103o0;

/* compiled from: AnalyticsServiceUtils.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001BK\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u001a\u0010\u0018J)\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001e\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0014¢\u0006\u0004\b!\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010&R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010'R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010(R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010)¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/analyticsServiceUtils/AnalyticsServiceUtils;", "", "Lcom/expedia/bookings/utils/PersistentCookieManager;", "cookieManager", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Lcom/expedia/bookings/analyticsServiceUtils/AnalyticsTrackingUtils;", "analyticsUtils", "Lcom/expedia/bookings/tracking/SimpleEventLogger;", "simpleEventLogger", "Lxv3/o0;", "ioScope", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;", "egCookieHandler", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;", "cookieManagementRefactorFeatureController", "<init>", "(Lcom/expedia/bookings/utils/PersistentCookieManager;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/analyticsServiceUtils/AnalyticsTrackingUtils;Lcom/expedia/bookings/tracking/SimpleEventLogger;Lxv3/o0;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;)V", "", "setAppVersionCookie", "()V", "injectAppInstance", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "injectAppSetId", "injectGoogleAdvertisingId", "", CookieManagementEvent.COOKIE_KEY, CookieManagementEvent.COOKIE_VALUE, "url", "setAnalyticsCookie", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "initializeAnalytics", "Lcom/expedia/bookings/utils/PersistentCookieManager;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lcom/expedia/bookings/analyticsServiceUtils/AnalyticsTrackingUtils;", "Lcom/expedia/bookings/tracking/SimpleEventLogger;", "Lxv3/o0;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class AnalyticsServiceUtils {
    public static final int $stable = 8;

    @NotNull
    private final AnalyticsTrackingUtils analyticsUtils;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    @NotNull
    private final CookieManagementRefactorFeatureController cookieManagementRefactorFeatureController;

    @NotNull
    private final PersistentCookieManager cookieManager;

    @NotNull
    private final EGCookieHandler egCookieHandler;

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    @NotNull
    private final InterfaceC84103o0 ioScope;

    @NotNull
    private final SimpleEventLogger simpleEventLogger;

    /* compiled from: AnalyticsServiceUtils.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.analyticsServiceUtils.AnalyticsServiceUtils$initializeAnalytics$1", m123675f = "AnalyticsServiceUtils.kt", m123676l = {Presenter.FLAG_SKIP_ANIMATION_TIME, 36, PinConfig.BITMAP_LENGTH_DP}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.analyticsServiceUtils.AnalyticsServiceUtils$initializeAnalytics$1 */
    public static final class C99971 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C99971(Continuation<? super C99971> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AnalyticsServiceUtils.this.new C99971(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
        
            if (r6.injectAppSetId(r5) != r0) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r5.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L25
                if (r1 == r4) goto L21
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                kotlin.ResultKt.m122984b(r6)
                goto L4e
            L15:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1d:
                kotlin.ResultKt.m122984b(r6)
                goto L43
            L21:
                kotlin.ResultKt.m122984b(r6)
                goto L33
            L25:
                kotlin.ResultKt.m122984b(r6)
                com.expedia.bookings.analyticsServiceUtils.AnalyticsServiceUtils r6 = com.expedia.bookings.analyticsServiceUtils.AnalyticsServiceUtils.this
                r5.label = r4
                java.lang.Object r6 = com.expedia.bookings.analyticsServiceUtils.AnalyticsServiceUtils.access$injectAppInstance(r6, r5)
                if (r6 != r0) goto L33
                goto L4d
            L33:
                com.expedia.bookings.analyticsServiceUtils.AnalyticsServiceUtils r6 = com.expedia.bookings.analyticsServiceUtils.AnalyticsServiceUtils.this
                com.expedia.bookings.analyticsServiceUtils.AnalyticsServiceUtils.access$setAppVersionCookie(r6)
                com.expedia.bookings.analyticsServiceUtils.AnalyticsServiceUtils r6 = com.expedia.bookings.analyticsServiceUtils.AnalyticsServiceUtils.this
                r5.label = r3
                java.lang.Object r6 = com.expedia.bookings.analyticsServiceUtils.AnalyticsServiceUtils.access$injectGoogleAdvertisingId(r6, r5)
                if (r6 != r0) goto L43
                goto L4d
            L43:
                com.expedia.bookings.analyticsServiceUtils.AnalyticsServiceUtils r6 = com.expedia.bookings.analyticsServiceUtils.AnalyticsServiceUtils.this
                r5.label = r2
                java.lang.Object r6 = com.expedia.bookings.analyticsServiceUtils.AnalyticsServiceUtils.access$injectAppSetId(r6, r5)
                if (r6 != r0) goto L4e
            L4d:
                return r0
            L4e:
                com.expedia.bookings.analyticsServiceUtils.AnalyticsServiceUtils r5 = com.expedia.bookings.analyticsServiceUtils.AnalyticsServiceUtils.this
                com.expedia.bookings.tracking.SimpleEventLogger r5 = com.expedia.bookings.analyticsServiceUtils.AnalyticsServiceUtils.access$getSimpleEventLogger$p(r5)
                r5.logAppOpen()
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.analyticsServiceUtils.AnalyticsServiceUtils.C99971.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C99971) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public AnalyticsServiceUtils(@NotNull PersistentCookieManager cookieManager, @NotNull EndpointProviderInterface endpointProvider, @NotNull AnalyticsTrackingUtils analyticsUtils, @NotNull SimpleEventLogger simpleEventLogger, @NotNull InterfaceC84103o0 ioScope, @NotNull BuildConfigProvider buildConfigProvider, @NotNull EGCookieHandler egCookieHandler, @NotNull CookieManagementRefactorFeatureController cookieManagementRefactorFeatureController) {
        Intrinsics.checkNotNullParameter(cookieManager, "cookieManager");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(analyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(simpleEventLogger, "simpleEventLogger");
        Intrinsics.checkNotNullParameter(ioScope, "ioScope");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(egCookieHandler, "egCookieHandler");
        Intrinsics.checkNotNullParameter(cookieManagementRefactorFeatureController, "cookieManagementRefactorFeatureController");
        this.cookieManager = cookieManager;
        this.endpointProvider = endpointProvider;
        this.analyticsUtils = analyticsUtils;
        this.simpleEventLogger = simpleEventLogger;
        this.ioScope = ioScope;
        this.buildConfigProvider = buildConfigProvider;
        this.egCookieHandler = egCookieHandler;
        this.cookieManagementRefactorFeatureController = cookieManagementRefactorFeatureController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object injectAppInstance(Continuation<? super Unit> continuation) {
        final C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        this.analyticsUtils.setAppInstanceIdSuccessListener(new OnSuccessListener() { // from class: com.expedia.bookings.analyticsServiceUtils.AnalyticsServiceUtils$injectAppInstance$2$1
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(String str) {
                AnalyticsServiceUtils analyticsServiceUtils = this.this$0;
                analyticsServiceUtils.setAnalyticsCookie(Constants.FIREBASE_APPINSTANCE_COOKIE, str, analyticsServiceUtils.endpointProvider.getDomainUrl());
                AnalyticsServiceUtilsKt.resumeIfActive(c84106p, Unit.f159932a);
            }
        });
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u == C23268a.m68194g() ? objM264711u : Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object injectAppSetId(Continuation<? super Unit> continuation) {
        final C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        this.analyticsUtils.setAppSetIdSuccessListener(new OnSuccessListener() { // from class: com.expedia.bookings.analyticsServiceUtils.AnalyticsServiceUtils$injectAppSetId$2$1
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(String str) {
                AnalyticsServiceUtils analyticsServiceUtils = this.this$0;
                analyticsServiceUtils.setAnalyticsCookie(Constants.APP_VENDOR_ID_COOKIE, str, analyticsServiceUtils.endpointProvider.getDomainUrl());
                AnalyticsServiceUtilsKt.resumeIfActive(c84106p, Unit.f159932a);
            }
        });
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u == C23268a.m68194g() ? objM264711u : Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object injectGoogleAdvertisingId(Continuation<? super Unit> continuation) {
        final C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        this.analyticsUtils.getGoogleAdvertisingId(new OnSuccessListener() { // from class: com.expedia.bookings.analyticsServiceUtils.AnalyticsServiceUtils$injectGoogleAdvertisingId$2$1
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(String str) {
                AnalyticsServiceUtils analyticsServiceUtils = this.this$0;
                analyticsServiceUtils.setAnalyticsCookie(Constants.APP_ADVERTISER_ID_COOKIE, str, analyticsServiceUtils.endpointProvider.getDomainUrl());
                AnalyticsServiceUtilsKt.resumeIfActive(c84106p, Unit.f159932a);
            }
        });
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u == C23268a.m68194g() ? objM264711u : Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAnalyticsCookie(String cookieKey, String cookieValue, String url) {
        if (!this.cookieManagementRefactorFeatureController.isRefactoredEnabledForAnalyticsServiceUtils()) {
            this.cookieManager.setAnalyticsCookie(cookieKey, cookieValue, url);
            return;
        }
        this.egCookieHandler.removeCookie(cookieKey);
        EGCookieHandler eGCookieHandler = this.egCookieHandler;
        if (cookieValue == null) {
            cookieValue = "";
        }
        eGCookieHandler.setCookie(cookieKey, cookieValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAppVersionCookie() {
        setAnalyticsCookie(Constants.APP_VERSION_COOKIE, this.buildConfigProvider.getVersionName(), this.endpointProvider.getDomainUrl());
    }

    public final void initializeAnalytics() {
        C84086k.m264625d(this.ioScope, null, null, new C99971(null), 3, null);
    }
}

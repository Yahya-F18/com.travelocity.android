package com.expedia.bookings.loyalty.onboarding;

import android.content.Context;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.tracking.trace.BexTraceProvider;
import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.GenericExtensionKt;
import com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider;
import com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepository;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.utils.navigation.NavUtils;
import com.expedia.util.RouterBucketingUtil;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84107p0;
import zs3.InterfaceC88517g;

/* compiled from: UniversalOnboardingPostSection.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BI\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\"R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010#R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010$R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010%R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010&R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00150'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00150*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/UniversalOnboardingPostSection;", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingSection;", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingSectionPrefetcher;", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;", "egNetworkStatusProvider", "Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalOnboardingRepository;", "repository", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "traceProvider", "Lxv3/k0;", "defaultDispatcher", "Lcom/expedia/util/RouterBucketingUtil;", "routerBucketingUtil", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "telemetry", "<init>", "(Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalOnboardingRepository;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/analytics/tracking/trace/BexTraceProvider;Lxv3/k0;Lcom/expedia/util/RouterBucketingUtil;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "", "shouldShowSection", "()Z", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "", "endSectionCallback", "showSection", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "prefetchData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;", "Lcom/expedia/bookings/loyalty/onboarding/universalonboarding/UniversalOnboardingRepository;", "Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "Lcom/expedia/util/RouterBucketingUtil;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Law3/e0;", "userAuthenticatedStateFlow", "Law3/e0;", "Law3/i0;", "mergedPrerequisites", "Law3/i0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class UniversalOnboardingPostSection implements OnboardingSection, OnboardingSectionPrefetcher {
    public static final int $stable = 8;

    @NotNull
    private final EGNetworkStatusProvider egNetworkStatusProvider;

    @NotNull
    private final InterfaceC5605i0<Boolean> mergedPrerequisites;

    @NotNull
    private final UniversalOnboardingRepository repository;

    @NotNull
    private final RouterBucketingUtil routerBucketingUtil;

    @NotNull
    private final SystemEventLogger telemetry;

    @NotNull
    private final BexTraceProvider traceProvider;

    @NotNull
    private final InterfaceC5597e0<Boolean> userAuthenticatedStateFlow;

    @NotNull
    private final IUserStateManager userStateManager;

    /* compiled from: UniversalOnboardingPostSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection", m123675f = "UniversalOnboardingPostSection.kt", m123676l = {88}, m123677m = "prefetchData")
    /* renamed from: com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection$prefetchData$1 */
    public static final class C119371 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C119371(Continuation<? super C119371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UniversalOnboardingPostSection.this.prefetchData(this);
        }
    }

    /* compiled from: UniversalOnboardingPostSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection$prefetchData$2 */
    public static final class C119382<T> implements InterfaceC5606j {
        public C119382() {
        }

        @Override // aw3.InterfaceC5606j
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r5v0, types: [boolean] */
        /* JADX WARN: Type inference failed for: r5v1, types: [com.expedia.analytics.tracking.trace.BexTrace] */
        /* JADX WARN: Type inference failed for: r5v10 */
        /* JADX WARN: Type inference failed for: r5v5, types: [com.expedia.analytics.tracking.trace.BexTrace] */
        /* JADX WARN: Type inference failed for: r5v9 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(boolean r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection$prefetchData$2$emit$1
                if (r0 == 0) goto L13
                r0 = r6
                com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection$prefetchData$2$emit$1 r0 = (com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection$prefetchData$2$emit$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection$prefetchData$2$emit$1 r0 = new com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection$prefetchData$2$emit$1
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.result
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L41
                if (r2 != r3) goto L39
                java.lang.Object r4 = r0.L$1
                com.expedia.analytics.tracking.trace.BexTrace r4 = (com.expedia.analytics.tracking.trace.BexTrace) r4
                java.lang.Object r5 = r0.L$0
                com.expedia.analytics.tracking.trace.BexTrace r5 = (com.expedia.analytics.tracking.trace.BexTrace) r5
                kotlin.ResultKt.m122984b(r6)     // Catch: java.lang.Throwable -> L37
                kotlin.Result r6 = (kotlin.Result) r6     // Catch: java.lang.Throwable -> L37
                java.lang.Object r6 = r6.getValue()     // Catch: java.lang.Throwable -> L37
                goto L6b
            L37:
                r4 = move-exception
                goto L88
            L39:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L41:
                kotlin.ResultKt.m122984b(r6)
                if (r5 == 0) goto L8c
                com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection r5 = com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection.this
                com.expedia.analytics.tracking.trace.BexTraceProvider r5 = com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection.access$getTraceProvider$p(r5)
                com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection r4 = com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection.this
                java.lang.String r6 = "AppStartupMeasurementEvent"
                java.lang.String r2 = "app_startup_onboarding_fetch"
                com.expedia.analytics.tracking.trace.BexTrace r5 = r5.newTrace(r6, r2)
                r5.start()
                com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingRepository r4 = com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection.access$getRepository$p(r4)     // Catch: java.lang.Throwable -> L37
                r0.L$0 = r5     // Catch: java.lang.Throwable -> L37
                r0.L$1 = r5     // Catch: java.lang.Throwable -> L37
                r0.label = r3     // Catch: java.lang.Throwable -> L37
                java.lang.Object r6 = r4.mo279886fetchUniversalOnboardingDataIoAF18A(r0)     // Catch: java.lang.Throwable -> L37
                if (r6 != r1) goto L6a
                return r1
            L6a:
                r4 = r5
            L6b:
                boolean r0 = kotlin.Result.m122979g(r6)     // Catch: java.lang.Throwable -> L37
                if (r0 == 0) goto L82
                java.lang.Throwable r6 = kotlin.Result.m122977e(r6)     // Catch: java.lang.Throwable -> L37
                if (r6 == 0) goto L7d
                java.lang.String r6 = r6.getMessage()     // Catch: java.lang.Throwable -> L37
                if (r6 != 0) goto L7f
            L7d:
                java.lang.String r6 = "Error fetching onboarding data"
            L7f:
                com.expedia.analytics.tracking.trace.BexTraceKt.addError(r4, r6)     // Catch: java.lang.Throwable -> L37
            L82:
                kotlin.Unit r4 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L37
                r5.stop()
                goto L8c
            L88:
                r5.stop()
                throw r4
            L8c:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection.C119382.emit(boolean, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public UniversalOnboardingPostSection(@NotNull IUserStateManager userStateManager, @NotNull EGNetworkStatusProvider egNetworkStatusProvider, @NotNull UniversalOnboardingRepository repository, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull BexTraceProvider traceProvider, @NotNull AbstractC84087k0 defaultDispatcher, @NotNull RouterBucketingUtil routerBucketingUtil, @NotNull SystemEventLogger telemetry) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(egNetworkStatusProvider, "egNetworkStatusProvider");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(traceProvider, "traceProvider");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(routerBucketingUtil, "routerBucketingUtil");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        this.userStateManager = userStateManager;
        this.egNetworkStatusProvider = egNetworkStatusProvider;
        this.repository = repository;
        this.traceProvider = traceProvider;
        this.routerBucketingUtil = routerBucketingUtil;
        this.telemetry = telemetry;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.valueOf(userStateManager.isUserAuthenticated()));
        this.userAuthenticatedStateFlow = interfaceC5597e0M25784a;
        this.mergedPrerequisites = C5608k.m25677a0(C5608k.m25707t(C5608k.m25702o(egNetworkStatusProvider.isOnline(), interfaceC5597e0M25784a, new UniversalOnboardingPostSection$mergedPrerequisites$1(null))), C84107p0.m264714a(defaultDispatcher), InterfaceC5617o0.INSTANCE.m25748c(), 1);
        if (routerBucketingUtil.isOnboardingPrefetchPostSectionEnabled()) {
            userLoginStateChangeListener.getUserLoginStateChanged().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection.1
                @Override // zs3.InterfaceC88517g
                public final void accept(Boolean it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    UniversalOnboardingPostSection.this.userAuthenticatedStateFlow.setValue(it);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.loyalty.onboarding.OnboardingSectionPrefetcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object prefetchData(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection.C119371
            if (r0 == 0) goto L13
            r0 = r5
            com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection$prefetchData$1 r0 = (com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection.C119371) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection$prefetchData$1 r0 = new com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection$prefetchData$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.ResultKt.m122984b(r5)
            goto L4c
        L31:
            kotlin.ResultKt.m122984b(r5)
            com.expedia.util.RouterBucketingUtil r5 = r4.routerBucketingUtil
            boolean r5 = r5.isOnboardingPrefetchPostSectionEnabled()
            if (r5 == 0) goto L52
            aw3.i0<java.lang.Boolean> r5 = r4.mergedPrerequisites
            com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection$prefetchData$2 r2 = new com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection$prefetchData$2
            r2.<init>()
            r0.label = r3
            java.lang.Object r4 = r5.collect(r2, r0)
            if (r4 != r1) goto L4c
            return r1
        L4c:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        L52:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.loyalty.onboarding.UniversalOnboardingPostSection.prefetchData(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.expedia.bookings.loyalty.onboarding.OnboardingSection
    public boolean shouldShowSection() {
        if (!this.routerBucketingUtil.isOnboardingPrefetchPostSectionEnabled()) {
            return this.egNetworkStatusProvider.isOnline().getValue().booleanValue() && this.userStateManager.isUserAuthenticated();
        }
        Boolean bool = (Boolean) CollectionsKt.firstOrNull(this.mergedPrerequisites.mo25609a());
        if (GenericExtensionKt.isNull(bool)) {
            SystemEventLogger.DefaultImpls.log$default(this.telemetry, new UniversalOnboardingPostSectionEvent(null, 1, null), C41077t.m123594n(TuplesKt.m122991a("isAuthenticated", String.valueOf(this.userStateManager.isUserAuthenticated())), TuplesKt.m122991a("isOnline", String.valueOf(this.egNetworkStatusProvider.isOnline().getValue().booleanValue()))), null, 4, null);
        }
        return BoolExtensionsKt.orFalse(bool);
    }

    @Override // com.expedia.bookings.loyalty.onboarding.OnboardingSection
    public void showSection(@NotNull Context context, @NotNull Function0<Unit> endSectionCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(endSectionCallback, "endSectionCallback");
        NavUtils.goToUniversalOnboarding(context);
    }
}

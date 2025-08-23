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
import com.expedia.bookings.loyalty.onboarding.onekeyonboarding.OneKeyOnboardingFlags;
import com.expedia.bookings.loyalty.onboarding.presignin.PreSignInRepository;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.tnl.TnlSDKInitializationStateHolder;
import com.expedia.bookings.tnl.TnlSDKInitializationStateHolderKt;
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

/* compiled from: UniversalOnboardingInitialSection.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BQ\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010!\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\u001fH\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010$R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010%R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010&R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010'R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010(R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010)R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001a0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001a0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/UniversalOnboardingInitialSection;", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingSection;", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingSectionPrefetcher;", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/loyalty/onboarding/onekeyonboarding/OneKeyOnboardingFlags;", "oneKeyOnboardingFlags", "Lcom/expedia/bookings/loyalty/onboarding/presignin/PreSignInRepository;", "preSignInRepository", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lxv3/k0;", "defaultDispatcher", "Lcom/expedia/util/RouterBucketingUtil;", "bucketingUtil", "Lcom/expedia/bookings/tnl/TnlSDKInitializationStateHolder;", "tnlStateHolder", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "telemetry", "Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "traceProvider", "<init>", "(Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/loyalty/onboarding/onekeyonboarding/OneKeyOnboardingFlags;Lcom/expedia/bookings/loyalty/onboarding/presignin/PreSignInRepository;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lxv3/k0;Lcom/expedia/util/RouterBucketingUtil;Lcom/expedia/bookings/tnl/TnlSDKInitializationStateHolder;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/analytics/tracking/trace/BexTraceProvider;)V", "", "prefetchData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "shouldShowSection", "()Z", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "endSectionCallback", "showSection", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/bookings/loyalty/onboarding/onekeyonboarding/OneKeyOnboardingFlags;", "Lcom/expedia/bookings/loyalty/onboarding/presignin/PreSignInRepository;", "Lcom/expedia/util/RouterBucketingUtil;", "Lcom/expedia/bookings/tnl/TnlSDKInitializationStateHolder;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "Law3/e0;", "userAuthenticatedStateFlow", "Law3/e0;", "Law3/i0;", "mergedPrerequisites", "Law3/i0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class UniversalOnboardingInitialSection implements OnboardingSection, OnboardingSectionPrefetcher {
    public static final int $stable = 8;

    @NotNull
    private final RouterBucketingUtil bucketingUtil;

    @NotNull
    private final InterfaceC5605i0<Boolean> mergedPrerequisites;

    @NotNull
    private final OneKeyOnboardingFlags oneKeyOnboardingFlags;

    @NotNull
    private final PreSignInRepository preSignInRepository;

    @NotNull
    private final SystemEventLogger telemetry;

    @NotNull
    private final TnlSDKInitializationStateHolder tnlStateHolder;

    @NotNull
    private final BexTraceProvider traceProvider;

    @NotNull
    private final InterfaceC5597e0<Boolean> userAuthenticatedStateFlow;

    @NotNull
    private final IUserStateManager userStateManager;

    /* compiled from: UniversalOnboardingInitialSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection", m123675f = "UniversalOnboardingInitialSection.kt", m123676l = {66}, m123677m = "prefetchData")
    /* renamed from: com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection$prefetchData$1 */
    public static final class C119341 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C119341(Continuation<? super C119341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UniversalOnboardingInitialSection.this.prefetchData(this);
        }
    }

    /* compiled from: UniversalOnboardingInitialSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection$prefetchData$2 */
    public static final class C119352<T> implements InterfaceC5606j {
        public C119352() {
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
                boolean r0 = r6 instanceof com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection$prefetchData$2$emit$1
                if (r0 == 0) goto L13
                r0 = r6
                com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection$prefetchData$2$emit$1 r0 = (com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection$prefetchData$2$emit$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection$prefetchData$2$emit$1 r0 = new com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection$prefetchData$2$emit$1
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.result
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L3b
                if (r2 != r3) goto L33
                java.lang.Object r4 = r0.L$1
                com.expedia.analytics.tracking.trace.BexTrace r4 = (com.expedia.analytics.tracking.trace.BexTrace) r4
                java.lang.Object r5 = r0.L$0
                com.expedia.analytics.tracking.trace.BexTrace r5 = (com.expedia.analytics.tracking.trace.BexTrace) r5
                kotlin.ResultKt.m122984b(r6)     // Catch: java.lang.Throwable -> L31
                goto L65
            L31:
                r4 = move-exception
                goto L78
            L33:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L3b:
                kotlin.ResultKt.m122984b(r6)
                if (r5 == 0) goto L7c
                com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection r5 = com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection.this
                com.expedia.analytics.tracking.trace.BexTraceProvider r5 = com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection.access$getTraceProvider$p(r5)
                com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection r4 = com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection.this
                java.lang.String r6 = "AppStartupMeasurementEvent"
                java.lang.String r2 = "app_startup_onboarding_fetch"
                com.expedia.analytics.tracking.trace.BexTrace r5 = r5.newTrace(r6, r2)
                r5.start()
                com.expedia.bookings.loyalty.onboarding.presignin.PreSignInRepository r4 = com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection.access$getPreSignInRepository$p(r4)     // Catch: java.lang.Throwable -> L31
                r0.L$0 = r5     // Catch: java.lang.Throwable -> L31
                r0.L$1 = r5     // Catch: java.lang.Throwable -> L31
                r0.label = r3     // Catch: java.lang.Throwable -> L31
                java.lang.Object r6 = r4.fetchPreSignInData(r0)     // Catch: java.lang.Throwable -> L31
                if (r6 != r1) goto L64
                return r1
            L64:
                r4 = r5
            L65:
                java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.lang.Throwable -> L31
                boolean r6 = r6.booleanValue()     // Catch: java.lang.Throwable -> L31
                if (r6 != 0) goto L72
                java.lang.String r6 = "Error fetching onboarding data"
                com.expedia.analytics.tracking.trace.BexTraceKt.addError(r4, r6)     // Catch: java.lang.Throwable -> L31
            L72:
                kotlin.Unit r4 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L31
                r5.stop()
                goto L7c
            L78:
                r5.stop()
                throw r4
            L7c:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection.C119352.emit(boolean, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public UniversalOnboardingInitialSection(@NotNull IUserStateManager userStateManager, @NotNull OneKeyOnboardingFlags oneKeyOnboardingFlags, @NotNull PreSignInRepository preSignInRepository, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull AbstractC84087k0 defaultDispatcher, @NotNull RouterBucketingUtil bucketingUtil, @NotNull TnlSDKInitializationStateHolder tnlStateHolder, @NotNull SystemEventLogger telemetry, @NotNull BexTraceProvider traceProvider) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(oneKeyOnboardingFlags, "oneKeyOnboardingFlags");
        Intrinsics.checkNotNullParameter(preSignInRepository, "preSignInRepository");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(bucketingUtil, "bucketingUtil");
        Intrinsics.checkNotNullParameter(tnlStateHolder, "tnlStateHolder");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(traceProvider, "traceProvider");
        this.userStateManager = userStateManager;
        this.oneKeyOnboardingFlags = oneKeyOnboardingFlags;
        this.preSignInRepository = preSignInRepository;
        this.bucketingUtil = bucketingUtil;
        this.tnlStateHolder = tnlStateHolder;
        this.telemetry = telemetry;
        this.traceProvider = traceProvider;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.valueOf(userStateManager.isUserAuthenticated()));
        this.userAuthenticatedStateFlow = interfaceC5597e0M25784a;
        this.mergedPrerequisites = C5608k.m25677a0(C5608k.m25707t(C5608k.m25701n(C5608k.m25661L(Boolean.valueOf(oneKeyOnboardingFlags.hasUserSeenGenericOnboarding())), interfaceC5597e0M25784a, tnlStateHolder.getState(), new UniversalOnboardingInitialSection$mergedPrerequisites$1(null))), C84107p0.m264714a(defaultDispatcher), InterfaceC5617o0.INSTANCE.m25748c(), 1);
        userLoginStateChangeListener.getUserLoginStateChanged().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                UniversalOnboardingInitialSection.this.userAuthenticatedStateFlow.setValue(it);
            }
        });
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
            boolean r0 = r5 instanceof com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection.C119341
            if (r0 == 0) goto L13
            r0 = r5
            com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection$prefetchData$1 r0 = (com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection.C119341) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection$prefetchData$1 r0 = new com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection$prefetchData$1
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
            com.expedia.util.RouterBucketingUtil r5 = r4.bucketingUtil
            boolean r5 = r5.isOnboardingPrefetchInitialSectionEnabled()
            if (r5 == 0) goto L52
            aw3.i0<java.lang.Boolean> r5 = r4.mergedPrerequisites
            com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection$prefetchData$2 r2 = new com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection$prefetchData$2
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
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.loyalty.onboarding.UniversalOnboardingInitialSection.prefetchData(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.expedia.bookings.loyalty.onboarding.OnboardingSection
    public boolean shouldShowSection() {
        if (!this.bucketingUtil.isOnboardingPrefetchInitialSectionEnabled()) {
            return (this.userStateManager.isUserAuthenticated() || this.oneKeyOnboardingFlags.hasUserSeenGenericOnboarding()) ? false : true;
        }
        Boolean bool = (Boolean) CollectionsKt.firstOrNull(this.mergedPrerequisites.mo25609a());
        if (GenericExtensionKt.isNull(bool)) {
            SystemEventLogger.DefaultImpls.log$default(this.telemetry, new UniversalOnboardingInitialSectionEvent(null, 1, null), C41077t.m123594n(TuplesKt.m122991a("isAuthenticated", String.valueOf(this.userStateManager.isUserAuthenticated())), TuplesKt.m122991a("hasSeenOnboarding", String.valueOf(this.oneKeyOnboardingFlags.hasUserSeenGenericOnboarding())), TuplesKt.m122991a("isEGTNLReady", String.valueOf(TnlSDKInitializationStateHolderKt.isReady(this.tnlStateHolder.getState())))), null, 4, null);
        }
        return BoolExtensionsKt.orFalse(bool);
    }

    @Override // com.expedia.bookings.loyalty.onboarding.OnboardingSection
    public void showSection(@NotNull Context context, @NotNull Function0<Unit> endSectionCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(endSectionCallback, "endSectionCallback");
        NavUtils.goToPreSignInV2Screen(context);
    }
}

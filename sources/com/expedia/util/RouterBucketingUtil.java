package com.expedia.util;

import com.expedia.bookings.androidcommon.startup.AppLaunchType;
import com.expedia.bookings.androidcommon.startup.AppLaunchTypeEvaluator;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RouterBucketingUtil.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\b\u0010\nR\u001b\u0010\r\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\f\u001a\u0004\b\r\u0010\nR\u001b\u0010\u000f\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u000f\u0010\nR\u001b\u0010\u0011\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0011\u0010\nR\u001b\u0010\u0013\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\f\u001a\u0004\b\u0013\u0010\nR\u001b\u0010\u0015\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0015\u0010\nR\u001b\u0010\u0017\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\f\u001a\u0004\b\u0017\u0010\nR\u001b\u0010\u0019\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u0019\u0010\n¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/util/RouterBucketingUtil;", "", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "appLaunchTypeEvaluator", "Lcom/expedia/bookings/androidcommon/startup/AppLaunchTypeEvaluator;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/startup/AppLaunchTypeEvaluator;)V", "isOnboardingBlockScreenEnabled", "", "()Z", "isOnboardingBlockScreenEnabled$delegate", "Lkotlin/Lazy;", "isOnboardingFrameworkEnabled", "isOnboardingFrameworkEnabled$delegate", "isSplashAnimationEnabled", "isSplashAnimationEnabled$delegate", "isAffiliateDeeplinkEnabled", "isAffiliateDeeplinkEnabled$delegate", "isOnboardingFlowOneKeyEnabled", "isOnboardingFlowOneKeyEnabled$delegate", "isOnboardingFlowOneIdentityEnabled", "isOnboardingFlowOneIdentityEnabled$delegate", "isOnboardingPrefetchPostSectionEnabled", "isOnboardingPrefetchPostSectionEnabled$delegate", "isOnboardingPrefetchInitialSectionEnabled", "isOnboardingPrefetchInitialSectionEnabled$delegate", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class RouterBucketingUtil {
    public static final int $stable = 8;

    @NotNull
    private final AppLaunchTypeEvaluator appLaunchTypeEvaluator;

    /* renamed from: isAffiliateDeeplinkEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isAffiliateDeeplinkEnabled;

    /* renamed from: isOnboardingBlockScreenEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isOnboardingBlockScreenEnabled;

    /* renamed from: isOnboardingFlowOneIdentityEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isOnboardingFlowOneIdentityEnabled;

    /* renamed from: isOnboardingFlowOneKeyEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isOnboardingFlowOneKeyEnabled;

    /* renamed from: isOnboardingFrameworkEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isOnboardingFrameworkEnabled;

    /* renamed from: isOnboardingPrefetchInitialSectionEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isOnboardingPrefetchInitialSectionEnabled;

    /* renamed from: isOnboardingPrefetchPostSectionEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isOnboardingPrefetchPostSectionEnabled;

    /* renamed from: isSplashAnimationEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isSplashAnimationEnabled;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public RouterBucketingUtil(@NotNull TnLEvaluator tnLEvaluator, @NotNull AppLaunchTypeEvaluator appLaunchTypeEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(appLaunchTypeEvaluator, "appLaunchTypeEvaluator");
        this.tnLEvaluator = tnLEvaluator;
        this.appLaunchTypeEvaluator = appLaunchTypeEvaluator;
        this.isOnboardingBlockScreenEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.util.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(RouterBucketingUtil.isOnboardingBlockScreenEnabled_delegate$lambda$0(this.f55561d));
            }
        });
        this.isOnboardingFrameworkEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.util.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(RouterBucketingUtil.isOnboardingFrameworkEnabled_delegate$lambda$1(this.f55562d));
            }
        });
        this.isSplashAnimationEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.util.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(RouterBucketingUtil.isSplashAnimationEnabled_delegate$lambda$2(this.f55563d));
            }
        });
        this.isAffiliateDeeplinkEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.util.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(RouterBucketingUtil.isAffiliateDeeplinkEnabled_delegate$lambda$3(this.f55564d));
            }
        });
        this.isOnboardingFlowOneKeyEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.util.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(RouterBucketingUtil.isOnboardingFlowOneKeyEnabled_delegate$lambda$4(this.f55565d));
            }
        });
        this.isOnboardingFlowOneIdentityEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.util.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(RouterBucketingUtil.isOnboardingFlowOneIdentityEnabled_delegate$lambda$5(this.f55566d));
            }
        });
        this.isOnboardingPrefetchPostSectionEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.util.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(RouterBucketingUtil.isOnboardingPrefetchPostSectionEnabled_delegate$lambda$6(this.f55567d));
            }
        });
        this.isOnboardingPrefetchInitialSectionEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.util.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(RouterBucketingUtil.isOnboardingPrefetchInitialSectionEnabled_delegate$lambda$7(this.f55568d));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isAffiliateDeeplinkEnabled_delegate$lambda$3(RouterBucketingUtil routerBucketingUtil) {
        return TnLEvaluator.DefaultImpls.isVariant$default(routerBucketingUtil.tnLEvaluator, TnLMVTValue.AFFILIATE_INTERCEPT_INTERMEDIATE_REDIRECTED_DEEPLINK, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isOnboardingBlockScreenEnabled_delegate$lambda$0(RouterBucketingUtil routerBucketingUtil) {
        return TnLEvaluator.DefaultImpls.isVariant$default(routerBucketingUtil.tnLEvaluator, TnLMVTValue.LAUNCH_ONBOARDING_BLOCKING_SCREEN_FOR_NATIVE_APPS, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isOnboardingFlowOneIdentityEnabled_delegate$lambda$5(RouterBucketingUtil routerBucketingUtil) {
        return TnLEvaluator.DefaultImpls.isVariant$default(routerBucketingUtil.tnLEvaluator, TnLMVTValue.ONBOARDING_FLOW_ONEIDENTITY, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isOnboardingFlowOneKeyEnabled_delegate$lambda$4(RouterBucketingUtil routerBucketingUtil) {
        return TnLEvaluator.DefaultImpls.isVariant$default(routerBucketingUtil.tnLEvaluator, TnLMVTValue.ONBOARDING_FLOW_ONEKEY, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isOnboardingFrameworkEnabled_delegate$lambda$1(RouterBucketingUtil routerBucketingUtil) {
        return TnLEvaluator.DefaultImpls.isVariant$default(routerBucketingUtil.tnLEvaluator, TnLMVTValue.ONBOARDING_FRAMEWORK, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isOnboardingPrefetchInitialSectionEnabled_delegate$lambda$7(RouterBucketingUtil routerBucketingUtil) {
        return routerBucketingUtil.tnLEvaluator.isVariant(TnLMVTValue.APP_LAUNCH_PREFETCH_INITIAL_SECTION, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isOnboardingPrefetchPostSectionEnabled_delegate$lambda$6(RouterBucketingUtil routerBucketingUtil) {
        return routerBucketingUtil.appLaunchTypeEvaluator.getCurrentLaunchType() == AppLaunchType.NORMAL && routerBucketingUtil.tnLEvaluator.isVariant(TnLMVTValue.APP_LAUNCH_PREFETCH_POST_SECTION, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isSplashAnimationEnabled_delegate$lambda$2(RouterBucketingUtil routerBucketingUtil) {
        return TnLEvaluator.DefaultImpls.isVariant$default(routerBucketingUtil.tnLEvaluator, TnLMVTValue.SPLASH_ANIMATIONS, false, 2, null);
    }

    public final boolean isAffiliateDeeplinkEnabled() {
        return ((Boolean) this.isAffiliateDeeplinkEnabled.getValue()).booleanValue();
    }

    public final boolean isOnboardingBlockScreenEnabled() {
        return ((Boolean) this.isOnboardingBlockScreenEnabled.getValue()).booleanValue();
    }

    public final boolean isOnboardingFlowOneIdentityEnabled() {
        return ((Boolean) this.isOnboardingFlowOneIdentityEnabled.getValue()).booleanValue();
    }

    public final boolean isOnboardingFlowOneKeyEnabled() {
        return ((Boolean) this.isOnboardingFlowOneKeyEnabled.getValue()).booleanValue();
    }

    public final boolean isOnboardingFrameworkEnabled() {
        return ((Boolean) this.isOnboardingFrameworkEnabled.getValue()).booleanValue();
    }

    public final boolean isOnboardingPrefetchInitialSectionEnabled() {
        return ((Boolean) this.isOnboardingPrefetchInitialSectionEnabled.getValue()).booleanValue();
    }

    public final boolean isOnboardingPrefetchPostSectionEnabled() {
        return ((Boolean) this.isOnboardingPrefetchPostSectionEnabled.getValue()).booleanValue();
    }

    public final boolean isSplashAnimationEnabled() {
        return ((Boolean) this.isSplashAnimationEnabled.getValue()).booleanValue();
    }
}

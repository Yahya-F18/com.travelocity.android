package com.expedia.bookings.loyalty.onboarding;

import android.content.Context;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.tracking.trace.BexTrace;
import com.expedia.analytics.tracking.trace.BexTraceProvider;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.platformfeatures.startup.AppStartupConstants;
import com.expedia.p148vm.UniversalLoginViewModelImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalLoginSection.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/UniversalLoginSection;", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingSection;", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "signInLauncher", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "traceProvider", "Lcom/expedia/analytics/tracking/trace/BexTraceProvider;", "<init>", "(Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;Lcom/expedia/analytics/tracking/trace/BexTraceProvider;)V", "shouldShowSection", "", "showSection", "", "context", "Landroid/content/Context;", "endSectionCallback", "Lkotlin/Function0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class UniversalLoginSection implements OnboardingSection {
    public static final int $stable = 8;

    @NotNull
    private final SignInLauncher signInLauncher;

    @NotNull
    private final BexTraceProvider traceProvider;

    @NotNull
    private final IUserStateManager userStateManager;

    public UniversalLoginSection(@NotNull IUserStateManager userStateManager, @NotNull SignInLauncher signInLauncher, @NotNull BexTraceProvider traceProvider) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(signInLauncher, "signInLauncher");
        Intrinsics.checkNotNullParameter(traceProvider, "traceProvider");
        this.userStateManager = userStateManager;
        this.signInLauncher = signInLauncher;
        this.traceProvider = traceProvider;
    }

    @Override // com.expedia.bookings.loyalty.onboarding.OnboardingSection
    public boolean shouldShowSection() {
        return !this.userStateManager.isUserAuthenticated();
    }

    @Override // com.expedia.bookings.loyalty.onboarding.OnboardingSection
    public void showSection(@NotNull Context context, @NotNull Function0<Unit> endSectionCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(endSectionCallback, "endSectionCallback");
        BexTrace bexTraceNewTrace = this.traceProvider.newTrace(AppStartupConstants.METRIC_NAME, AppStartupConstants.TRACE_PRE_LOGIN_NAV);
        bexTraceNewTrace.start();
        try {
            this.signInLauncher.goToSignIn(context, new SignInOptions(false, false, null, false, UniversalLoginViewModelImpl.PAGE_IDENTIFIER_ONBOARDING_V2, null, 38, null));
            Unit unit = Unit.f159932a;
        } finally {
            bexTraceNewTrace.stop();
        }
    }
}

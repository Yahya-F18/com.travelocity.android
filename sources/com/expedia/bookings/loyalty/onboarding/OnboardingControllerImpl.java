package com.expedia.bookings.loyalty.onboarding;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.BuildConfig;
import com.expedia.bookings.activity.DeepLinkRouterActivity;
import com.expedia.bookings.activity.RouterActivity;
import com.expedia.bookings.androidcommon.utils.ContextExtensionsKt;
import com.expedia.bookings.launch.incentives.IncentivesProvider;
import com.expedia.bookings.launch.referral.RAFProvider;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingFlowEnded;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingLogger;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingSectionStarted;
import com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingSplunkLogger;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: OnboardingController.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0019\u001a\u00020\u0014H\u0016J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0012\u0010 \u001a\u00020\u001b2\b\u0010!\u001a\u0004\u0018\u00010\u0016H\u0016J\u0010\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u0014H\u0016J\u0010\u0010$\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010%\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0018\u0010&\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020(H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/OnboardingControllerImpl;", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingController;", "onboardingSectionSource", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingSectionSource;", "navUtilsWrapper", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "incentivesProvider", "Lcom/expedia/bookings/launch/incentives/IncentivesProvider;", "onboardingSplunkLogger", "Lcom/expedia/bookings/loyalty/onboarding/onboardinglogger/OnboardingSplunkLogger;", "rafProvider", "Lcom/expedia/bookings/launch/referral/RAFProvider;", "<init>", "(Lcom/expedia/bookings/loyalty/onboarding/OnboardingSectionSource;Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;Lcom/expedia/bookings/launch/incentives/IncentivesProvider;Lcom/expedia/bookings/loyalty/onboarding/onboardinglogger/OnboardingSplunkLogger;Lcom/expedia/bookings/launch/referral/RAFProvider;)V", "sections", "", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingSection;", "getSections", "()Ljava/util/List;", "shouldOpenHomeScreenOnFinish", "", "deeplinkUri", "Landroid/net/Uri;", "parentActivity", "Landroidx/appcompat/app/AppCompatActivity;", "hasAvailableSections", "launchOnboarding", "", "context", "Landroid/content/Context;", "onSectionEnd", "onOnboardingTerminated", "setDeeplinkParameter", "uri", "setShouldOpenHomeScreenOnFinish", "openHomeScreenOnFinish", "showNextSection", "finishOnboarding", "startDeeplinkRouterIntent", "url", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class OnboardingControllerImpl implements OnboardingController {
    public static final int $stable = 8;
    private Uri deeplinkUri;

    @NotNull
    private final IncentivesProvider incentivesProvider;

    @NotNull
    private final INavUtilsWrapper navUtilsWrapper;

    @NotNull
    private final OnboardingSectionSource onboardingSectionSource;

    @NotNull
    private final OnboardingSplunkLogger onboardingSplunkLogger;
    private AppCompatActivity parentActivity;

    @NotNull
    private final RAFProvider rafProvider;

    @NotNull
    private final List<OnboardingSection> sections;
    private boolean shouldOpenHomeScreenOnFinish;

    public OnboardingControllerImpl(@NotNull OnboardingSectionSource onboardingSectionSource, @NotNull INavUtilsWrapper navUtilsWrapper, @NotNull IncentivesProvider incentivesProvider, @NotNull OnboardingSplunkLogger onboardingSplunkLogger, @NotNull RAFProvider rafProvider) {
        Intrinsics.checkNotNullParameter(onboardingSectionSource, "onboardingSectionSource");
        Intrinsics.checkNotNullParameter(navUtilsWrapper, "navUtilsWrapper");
        Intrinsics.checkNotNullParameter(incentivesProvider, "incentivesProvider");
        Intrinsics.checkNotNullParameter(onboardingSplunkLogger, "onboardingSplunkLogger");
        Intrinsics.checkNotNullParameter(rafProvider, "rafProvider");
        this.onboardingSectionSource = onboardingSectionSource;
        this.navUtilsWrapper = navUtilsWrapper;
        this.incentivesProvider = incentivesProvider;
        this.onboardingSplunkLogger = onboardingSplunkLogger;
        this.rafProvider = rafProvider;
        this.sections = new ArrayList();
        this.shouldOpenHomeScreenOnFinish = true;
    }

    private final void finishOnboarding(Context context) {
        if (this.rafProvider.shouldRouteToShortJourneyV2()) {
            this.navUtilsWrapper.goToShortJourneyConfirmation(context, this.deeplinkUri);
            OnboardingLogger.DefaultImpls.log$default(this.onboardingSplunkLogger, new OnboardingFlowEnded(), "ShortJourneyConfirmation", null, 4, null);
        } else if (this.incentivesProvider.shouldRouteToIncentivesConfirmationScreen()) {
            this.navUtilsWrapper.goToIncentivesConfirmation(context, this.deeplinkUri);
            OnboardingLogger.DefaultImpls.log$default(this.onboardingSplunkLogger, new OnboardingFlowEnded(), "IncentivesConfirmation", null, 4, null);
        } else {
            Uri uri = this.deeplinkUri;
            if (uri != null) {
                startDeeplinkRouterIntent(context, String.valueOf(uri));
                OnboardingLogger.DefaultImpls.log$default(this.onboardingSplunkLogger, new OnboardingFlowEnded(), "DeeplinkRouterIntent", null, 4, null);
                this.deeplinkUri = null;
            } else if (this.shouldOpenHomeScreenOnFinish) {
                this.navUtilsWrapper.goToLaunchScreen(context, false);
                OnboardingLogger.DefaultImpls.log$default(this.onboardingSplunkLogger, new OnboardingFlowEnded(), "LaunchHomeScreen", null, 4, null);
            } else {
                OnboardingLogger.DefaultImpls.log$default(this.onboardingSplunkLogger, new OnboardingFlowEnded(), "NoAction", null, 4, null);
            }
        }
        this.shouldOpenHomeScreenOnFinish = true;
        AppCompatActivity appCompatActivity = this.parentActivity;
        if (appCompatActivity != null) {
            appCompatActivity.finish();
        }
    }

    private final void showNextSection(final Context context) {
        List<OnboardingSection> list = this.sections;
        ArrayList arrayList = new ArrayList();
        boolean z14 = false;
        for (Object obj : list) {
            if (z14) {
                arrayList.add(obj);
            } else if (((OnboardingSection) obj).shouldShowSection()) {
                arrayList.add(obj);
                z14 = true;
            }
        }
        OnboardingSection onboardingSection = (OnboardingSection) CollectionsKt.firstOrNull(CollectionsKt.m123358t1(arrayList));
        if (onboardingSection == null) {
            finishOnboarding(context);
            return;
        }
        onboardingSection.showSection(context, new Function0() { // from class: com.expedia.bookings.loyalty.onboarding.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OnboardingControllerImpl.showNextSection$lambda$1(this.f48827d, context);
            }
        });
        OnboardingSplunkLogger onboardingSplunkLogger = this.onboardingSplunkLogger;
        OnboardingSectionStarted onboardingSectionStarted = new OnboardingSectionStarted();
        String name = onboardingSection.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        OnboardingLogger.DefaultImpls.log$default(onboardingSplunkLogger, onboardingSectionStarted, (String) CollectionsKt.m123304G0(StringsKt.split$default(name, new String[]{TypeaheadConstants.DOT_VALUE}, false, 0, 6, null)), null, 4, null);
        this.sections.remove(onboardingSection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showNextSection$lambda$1(OnboardingControllerImpl onboardingControllerImpl, Context context) {
        onboardingControllerImpl.onSectionEnd(context);
        return Unit.f159932a;
    }

    private final void startDeeplinkRouterIntent(Context context, String url) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(url));
        intent.putExtra(RouterActivity.IS_ONBOARDING_V2_DEEPLINK_HANDLED, true);
        intent.setComponent(new ComponentName(BuildConfig.APPLICATION_ID, DeepLinkRouterActivity.class.getName()));
        intent.addFlags(268468224);
        context.startActivity(intent);
    }

    @NotNull
    public final List<OnboardingSection> getSections() {
        return this.sections;
    }

    @Override // com.expedia.bookings.loyalty.onboarding.OnboardingController
    public boolean hasAvailableSections() {
        return !this.sections.isEmpty();
    }

    @Override // com.expedia.bookings.loyalty.onboarding.OnboardingController
    public void launchOnboarding(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.parentActivity = ContextExtensionsKt.findActivity(context);
        this.sections.clear();
        this.sections.addAll(this.onboardingSectionSource.prepareSections());
        if (this.sections.isEmpty()) {
            finishOnboarding(context);
        } else {
            showNextSection(context);
        }
    }

    @Override // com.expedia.bookings.loyalty.onboarding.OnboardingController
    public void onOnboardingTerminated(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        finishOnboarding(context);
    }

    @Override // com.expedia.bookings.loyalty.onboarding.OnboardingController
    public void onSectionEnd(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        showNextSection(context);
    }

    @Override // com.expedia.bookings.loyalty.onboarding.OnboardingController
    public void setDeeplinkParameter(Uri uri) {
        this.deeplinkUri = uri;
    }

    @Override // com.expedia.bookings.loyalty.onboarding.OnboardingController
    public void setShouldOpenHomeScreenOnFinish(boolean openHomeScreenOnFinish) {
        this.shouldOpenHomeScreenOnFinish = openHomeScreenOnFinish;
    }
}

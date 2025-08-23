package com.expedia.bookings.launch.incentives;

import android.content.Context;
import android.content.SharedPreferences;
import com.expedia.bookings.androidcommon.signin.AccountTab;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.performance.tracker.model.ScreenId;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;

/* compiled from: IncentivesViewModelImpl.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0003\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/launch/incentives/IncentivesViewModelImpl;", "Lcom/expedia/bookings/launch/incentives/IncentivesViewModel;", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Ltj0/c0;", "rumTrackable", "<init>", "(Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;Landroid/content/SharedPreferences;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Ltj0/c0;)V", "Landroid/content/Context;", "context", "", "(Landroid/content/Context;)V", "", "getScenario", "()Ljava/lang/String;", "getCustomerPlacementId", "clearCustomerPlacementId", "()V", "eventName", "logEvent", "(Ljava/lang/String;)V", "logErrorEvent", "startPerformanceTracker", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "Landroid/content/SharedPreferences;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Ltj0/c0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class IncentivesViewModelImpl extends IncentivesViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC72640c0 rumTrackable;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final SignInLauncher signInLauncher;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    public IncentivesViewModelImpl(@NotNull SignInLauncher signInLauncher, @NotNull SharedPreferences sharedPreferences, @NotNull SystemEventLogger systemEventLogger, @NotNull InterfaceC72640c0 rumTrackable) {
        Intrinsics.checkNotNullParameter(signInLauncher, "signInLauncher");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(rumTrackable, "rumTrackable");
        this.signInLauncher = signInLauncher;
        this.sharedPreferences = sharedPreferences;
        this.systemEventLogger = systemEventLogger;
        this.rumTrackable = rumTrackable;
    }

    @Override // com.expedia.bookings.launch.incentives.IncentivesViewModel
    public void clearCustomerPlacementId() {
        this.sharedPreferences.edit().remove(BranchConstants.DEEPLINK_CUSTOMER_PLACEMENT).apply();
    }

    @Override // com.expedia.bookings.launch.incentives.IncentivesViewModel
    @NotNull
    public String getCustomerPlacementId() {
        String string = this.sharedPreferences.getString(BranchConstants.DEEPLINK_CUSTOMER_PLACEMENT, "");
        return string == null ? "" : string;
    }

    @Override // com.expedia.bookings.launch.incentives.IncentivesViewModel
    public String getScenario() {
        return this.sharedPreferences.getString(ShortJourneyConstants.SHORT_JOURNEY_UL_SCENARIO, null);
    }

    @Override // com.expedia.bookings.launch.incentives.IncentivesViewModel
    public void logErrorEvent(@NotNull String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Pair pairM122991a = TuplesKt.m122991a(IncentivesConstants.INCENTIVES_ERROR_PAGE, eventName);
        String scenario = getScenario();
        if (scenario == null) {
            scenario = "";
        }
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new IncentivesErrorLogger(), C41077t.m123594n(pairM122991a, TuplesKt.m122991a(IncentivesConstants.INCENTIVES_UL_LOGIN_SCENARIO, scenario)), null, 4, null);
    }

    @Override // com.expedia.bookings.launch.incentives.IncentivesViewModel
    public void logEvent(@NotNull String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Pair pairM122991a = TuplesKt.m122991a(IncentivesConstants.INCENTIVES_PAGE, eventName);
        String scenario = getScenario();
        if (scenario == null) {
            scenario = "";
        }
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new IncentivesLogger(), C41077t.m123594n(pairM122991a, TuplesKt.m122991a(IncentivesConstants.INCENTIVES_UL_LOGIN_SCENARIO, scenario)), null, 4, null);
    }

    @Override // com.expedia.bookings.launch.incentives.IncentivesViewModel
    public void signInLauncher(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.signInLauncher.goToSignIn(context, new SignInOptions(false, false, AccountTab.CREATE_ACCOUNT, false, null, null, 50, null));
    }

    @Override // com.expedia.bookings.launch.incentives.IncentivesViewModel
    public void startPerformanceTracker() {
        InterfaceC72640c0 interfaceC72640c0 = this.rumTrackable;
        ScreenId screenId = ScreenId.INCENTIVES;
        interfaceC72640c0.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), IncentivesComponentsKt.getIncentivesComponentsIds(), null, 8, null));
    }
}

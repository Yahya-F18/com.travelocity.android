package com.expedia.p148vm;

import androidx.view.AbstractC4088e0;
import com.expedia.analytics.legacy.branch.data.BranchSessionInitResponseData;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.p148vm.RouterActivityViewModelImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: RouterActivityViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0003H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0003H&¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u0012\u0010\u0010J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\rH&¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u0017\u0010\u0010J\u000f\u0010\u0018\u001a\u00020\u0003H&¢\u0006\u0004\b\u0018\u0010\fJ\u000f\u0010\u0019\u001a\u00020\u0004H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0004H&¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u0004H&¢\u0006\u0004\b\u001d\u0010\u001aJ\u000f\u0010\u001e\u001a\u00020\u0004H&¢\u0006\u0004\b\u001e\u0010\u001aJ\u000f\u0010\u001f\u001a\u00020\u0004H&¢\u0006\u0004\b\u001f\u0010\u001aJ\u0011\u0010!\u001a\u0004\u0018\u00010 H&¢\u0006\u0004\b!\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010 H&¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020\u0003H&¢\u0006\u0004\b$\u0010\fJ\u000f\u0010%\u001a\u00020\u0004H&¢\u0006\u0004\b%\u0010\u001aJ\u000f\u0010&\u001a\u00020\u0004H&¢\u0006\u0004\b&\u0010\u001aJ\u0017\u0010)\u001a\u00020\u00032\u0006\u0010(\u001a\u00020'H&¢\u0006\u0004\b)\u0010*J\u0019\u0010,\u001a\u00020\u00042\b\u0010+\u001a\u0004\u0018\u00010'H&¢\u0006\u0004\b,\u0010-R \u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040/0.8&X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020'0.8&X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u00101R\"\u00107\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001050/0.8&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u00101R \u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040/0.8&X¦\u0004¢\u0006\u0006\u001a\u0004\b8\u00101¨\u0006:"}, m122960d2 = {"Lcom/expedia/vm/RouterActivityViewModel;", "", "Lkotlin/Function1;", "", "", "completion", "setRouteToNextScreenCompletion", "(Lkotlin/jvm/functions/Function1;)V", "shouldSkipGdprCheck", "beginRoutingProcess", "(Z)V", "isCustomerPlacementValid", "()Z", "", "placementId", "isPlacementIdWhiteListed", "(Ljava/lang/String;)Z", "canonicalUrl", "doesCanonicalUrlContainsHomePath", "deeplink", "fetchRafCodeFromBranch", "(Ljava/lang/String;)Ljava/lang/String;", "customerPlacementId", "shouldLaunchIncentives", "isIncentivesLaunched", "fetchOneKeyData", "()V", "logLaunchInformationEvent", "showPropertyComparePeek", "onCreate", "onStart", "onStop", "", "getLayoutResource", "()Ljava/lang/Integer;", "getLottieResource", "showSplashScreenAnimation", "updateSplashScreenPrefs", "clearMarketingDeepLinkData", "Lcom/expedia/analytics/legacy/branch/data/BranchSessionInitResponseData;", "branchData", "shouldTriggerOnboardingOnDeeplink", "(Lcom/expedia/analytics/legacy/branch/data/BranchSessionInitResponseData;)Z", "responseData", "branchCallback", "(Lcom/expedia/analytics/legacy/branch/data/BranchSessionInitResponseData;)V", "Landroidx/lifecycle/e0;", "Lcom/expedia/bookings/androidcommon/utils/Event;", "getNavigateToTcfScreen", "()Landroidx/lifecycle/e0;", "navigateToTcfScreen", "getProcessBranch", "processBranch", "Lcom/expedia/vm/RouterActivityViewModelImpl$RouterLaunchData;", "getNavigateToTcfScreenWithData", "navigateToTcfScreenWithData", "getNavigateToForceUpgradeActivity", "navigateToForceUpgradeActivity", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface RouterActivityViewModel {
    void beginRoutingProcess(boolean shouldSkipGdprCheck);

    void branchCallback(BranchSessionInitResponseData responseData);

    void clearMarketingDeepLinkData();

    boolean doesCanonicalUrlContainsHomePath(String canonicalUrl);

    void fetchOneKeyData();

    String fetchRafCodeFromBranch(@NotNull String deeplink);

    Integer getLayoutResource();

    Integer getLottieResource();

    @NotNull
    AbstractC4088e0<Event<Unit>> getNavigateToForceUpgradeActivity();

    @NotNull
    AbstractC4088e0<Event<Unit>> getNavigateToTcfScreen();

    @NotNull
    AbstractC4088e0<Event<RouterActivityViewModelImpl.RouterLaunchData>> getNavigateToTcfScreenWithData();

    @NotNull
    AbstractC4088e0<BranchSessionInitResponseData> getProcessBranch();

    boolean isCustomerPlacementValid();

    boolean isIncentivesLaunched();

    boolean isPlacementIdWhiteListed(String placementId);

    void logLaunchInformationEvent();

    void onCreate();

    void onStart();

    void onStop();

    void setRouteToNextScreenCompletion(@NotNull Function1<? super Boolean, Unit> completion);

    boolean shouldLaunchIncentives(String customerPlacementId);

    boolean shouldTriggerOnboardingOnDeeplink(@NotNull BranchSessionInitResponseData branchData);

    void showPropertyComparePeek();

    boolean showSplashScreenAnimation();

    void updateSplashScreenPrefs();

    /* compiled from: RouterActivityViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static void logLaunchInformationEvent(@NotNull RouterActivityViewModel routerActivityViewModel) {
        }
    }
}

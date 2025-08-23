package com.expedia.packages.psr.search.p132vm.results;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.packages.deeplink.PackageExtras;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.packages.common.BaseViewModel;
import com.expedia.packages.psr.ViewType;
import com.expedia.packages.psr.detailsPage.data.PackageDetailsPageSharedState;
import com.expedia.packages.psr.search.tracking.PackageSearchResultsScreenTracking;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.toolbar.PackageToolbarDataProvider;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import md0.MultiItemSearchContextInput;
import org.jetbrains.annotations.NotNull;
import xs3.C83961b;

/* compiled from: PackagesSearchResultsFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001d\u001a\u00020\u00188&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R \u0010'\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\t0#8&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020)0(8&X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020.0-8&X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00105\u001a\u0002028&X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00109\u001a\u0002068&X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8&X¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8&X¦\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@¨\u0006B"}, m122960d2 = {"Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsFragmentViewModel;", "Lcom/expedia/packages/common/BaseViewModel;", "<init>", "()V", "Lmd0/nd2;", "multiItemSearchContextInput", "()Lmd0/nd2;", "Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedState;", "state", "", "setDetailState", "(Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedState;)V", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "compositeDisposable", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "getPkgSharedViewModel", "()Lcom/expedia/packages/shared/PackagesSharedViewModel;", "pkgSharedViewModel", "Lcom/expedia/packages/toolbar/PackageToolbarDataProvider;", "getToolbarDataProvider", "()Lcom/expedia/packages/toolbar/PackageToolbarDataProvider;", "toolbarDataProvider", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", "getPackageSearchParams", "()Lcom/expedia/bookings/data/packages/PackageSearchParams;", "setPackageSearchParams", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;)V", PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS, "Law3/s0;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsState;", "getViewState", "()Law3/s0;", "viewState", "Lkotlin/Function1;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent;", "getAction", "()Lkotlin/jvm/functions/Function1;", "action", "Law3/i;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEffect;", "getEffect", "()Law3/i;", "effect", "Ln0/i1;", "Lcom/expedia/packages/psr/ViewType;", "getCurrentScreen", "()Ln0/i1;", "currentScreen", "Lcom/expedia/packages/psr/search/tracking/PackageSearchResultsScreenTracking;", "getTrackingProvider", "()Lcom/expedia/packages/psr/search/tracking/PackageSearchResultsScreenTracking;", "trackingProvider", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "getSignInLauncher", "()Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "getUserLoginStateChangeListener", "()Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class PackagesSearchResultsFragmentViewModel extends BaseViewModel {
    public static final int $stable = 0;

    @NotNull
    public abstract Function1<PackagesSearchResultsEvent, Unit> getAction();

    @NotNull
    public abstract C83961b getCompositeDisposable();

    @NotNull
    public abstract InterfaceC53449i1<ViewType> getCurrentScreen();

    @NotNull
    public abstract InterfaceC5604i<PackagesSearchResultsEffect> getEffect();

    @NotNull
    public abstract PackageSearchParams getPackageSearchParams();

    @NotNull
    public abstract PackagesSharedViewModel getPkgSharedViewModel();

    @NotNull
    public abstract SignInLauncher getSignInLauncher();

    @NotNull
    public abstract TnLEvaluator getTnLEvaluator();

    @NotNull
    public abstract PackageToolbarDataProvider getToolbarDataProvider();

    @NotNull
    public abstract PackageSearchResultsScreenTracking getTrackingProvider();

    @NotNull
    public abstract UserLoginStateChangeListener getUserLoginStateChangeListener();

    @NotNull
    public abstract InterfaceC5625s0<PackagesSearchResultsState> getViewState();

    @NotNull
    public abstract MultiItemSearchContextInput multiItemSearchContextInput();

    public abstract void setDetailState(@NotNull PackageDetailsPageSharedState state);

    public abstract void setPackageSearchParams(@NotNull PackageSearchParams packageSearchParams);
}

package com.expedia.packages.checkout;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEvent;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutView;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.FragmentBackPress;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import com.expedia.bookings.utils.navigation.ItinCheckoutUtil;
import com.expedia.packages.data.PackagesConstants;
import com.expedia.packages.databinding.PackagesWebCheckoutFragmentBinding;
import com.expedia.packages.shared.PackagesNavigationSource;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xt3.InterfaceC83974a;
import zs3.InterfaceC88517g;

/* compiled from: PackagesWebCheckoutFragment.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0004R\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R(\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0017\u00109\u001a\u0002088\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001b\u0010A\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@¨\u0006B"}, m122960d2 = {"Lcom/expedia/packages/checkout/PackagesWebCheckoutFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/expedia/bookings/androidcommon/utils/FragmentBackPress;", "<init>", "()V", "Lcom/expedia/packages/checkout/PackagesWebCheckoutViewViewModel;", "webCheckoutViewViewModel", "", "openCkoWebview", "(Lcom/expedia/packages/checkout/PackagesWebCheckoutViewViewModel;)V", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutView;", "webCheckoutView", "clearWebViewHistory", "(Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutView;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onBackPressed", "()Z", "onDestroyView", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "viewModelFactory", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "getViewModelFactory", "()Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "setViewModelFactory", "(Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;)V", "Lxt3/a;", "Lcom/expedia/packages/checkout/PackagesWebCheckoutFragmentViewModel;", "webCheckoutFragmentViewModelProvider", "Lxt3/a;", "getWebCheckoutFragmentViewModelProvider", "()Lxt3/a;", "setWebCheckoutFragmentViewModelProvider", "(Lxt3/a;)V", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "navigationSource", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "getNavigationSource", "()Lcom/expedia/packages/shared/PackagesNavigationSource;", "setNavigationSource", "(Lcom/expedia/packages/shared/PackagesNavigationSource;)V", "Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;", "itinCheckoutUtil", "Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;", "getItinCheckoutUtil", "()Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;", "setItinCheckoutUtil", "(Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;)V", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "pkgWebCheckoutFragmentViewModel$delegate", "Lkotlin/Lazy;", "getPkgWebCheckoutFragmentViewModel", "()Lcom/expedia/packages/checkout/PackagesWebCheckoutFragmentViewModel;", "pkgWebCheckoutFragmentViewModel", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesWebCheckoutFragment extends Fragment implements FragmentBackPress {
    public static final int $stable = 8;
    public ItinCheckoutUtil itinCheckoutUtil;
    public PackagesNavigationSource navigationSource;
    public ViewModelFactory viewModelFactory;
    public InterfaceC83974a<PackagesWebCheckoutFragmentViewModel> webCheckoutFragmentViewModelProvider;

    @NotNull
    private final C83961b compositeDisposable = new C83961b();

    /* renamed from: pkgWebCheckoutFragmentViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy pkgWebCheckoutFragmentViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.checkout.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PackagesWebCheckoutFragment.pkgWebCheckoutFragmentViewModel_delegate$lambda$0(this.f53450d);
        }
    });

    private final void clearWebViewHistory(WebCheckoutView webCheckoutView) {
        webCheckoutView.clearHistory();
        webCheckoutView.getWebView().clearHistory();
        webCheckoutView.getViewModel().postUrl("about:blank");
    }

    private final PackagesWebCheckoutFragmentViewModel getPkgWebCheckoutFragmentViewModel() {
        return (PackagesWebCheckoutFragmentViewModel) this.pkgWebCheckoutFragmentViewModel.getValue();
    }

    private final void openCkoWebview(PackagesWebCheckoutViewViewModel webCheckoutViewViewModel) throws JSONException {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(PackagesConstants.PACKAGES_CHECKOUT_URL) : null;
        if (string != null) {
            C10637Ui.setFullScreen(getContext(), true);
            HttpUrl httpUrl = HttpUrl.INSTANCE.parse(string);
            String strQueryParameter = httpUrl != null ? httpUrl.queryParameter("tripid") : null;
            if (strQueryParameter == null) {
                strQueryParameter = "";
            }
            webCheckoutViewViewModel.log(Log.Level.INFO, new CheckoutLoggingEvent.CheckoutInitiated(false, true, "", webCheckoutViewViewModel.getLOBString(), strQueryParameter, string, null, 0, 0, 0, 0, false, 4032, null));
            webCheckoutViewViewModel.postUrl(string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackagesWebCheckoutFragmentViewModel pkgWebCheckoutFragmentViewModel_delegate$lambda$0(PackagesWebCheckoutFragment packagesWebCheckoutFragment) {
        return (PackagesWebCheckoutFragmentViewModel) packagesWebCheckoutFragment.getViewModelFactory().newViewModel((Fragment) packagesWebCheckoutFragment, (InterfaceC83974a) packagesWebCheckoutFragment.getWebCheckoutFragmentViewModelProvider());
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final ItinCheckoutUtil getItinCheckoutUtil() {
        ItinCheckoutUtil itinCheckoutUtil = this.itinCheckoutUtil;
        if (itinCheckoutUtil != null) {
            return itinCheckoutUtil;
        }
        Intrinsics.m123828w("itinCheckoutUtil");
        return null;
    }

    @NotNull
    public final PackagesNavigationSource getNavigationSource() {
        PackagesNavigationSource packagesNavigationSource = this.navigationSource;
        if (packagesNavigationSource != null) {
            return packagesNavigationSource;
        }
        Intrinsics.m123828w("navigationSource");
        return null;
    }

    @NotNull
    public final ViewModelFactory getViewModelFactory() {
        ViewModelFactory viewModelFactory = this.viewModelFactory;
        if (viewModelFactory != null) {
            return viewModelFactory;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    @NotNull
    public final InterfaceC83974a<PackagesWebCheckoutFragmentViewModel> getWebCheckoutFragmentViewModelProvider() {
        InterfaceC83974a<PackagesWebCheckoutFragmentViewModel> interfaceC83974a = this.webCheckoutFragmentViewModelProvider;
        if (interfaceC83974a != null) {
            return interfaceC83974a;
        }
        Intrinsics.m123828w("webCheckoutFragmentViewModelProvider");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.utils.FragmentBackPress
    public boolean onBackPressed() {
        return !getNavigationSource().navigateUp();
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) throws JSONException {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        PackagesWebCheckoutFragmentBinding packagesWebCheckoutFragmentBindingInflate = PackagesWebCheckoutFragmentBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(packagesWebCheckoutFragmentBindingInflate, "inflate(...)");
        final WebCheckoutView pkgWebCheckoutView = packagesWebCheckoutFragmentBindingInflate.pkgWebCheckoutView;
        Intrinsics.checkNotNullExpressionValue(pkgWebCheckoutView, "pkgWebCheckoutView");
        final PackagesWebCheckoutViewViewModel packagesWebCheckoutViewViewModel = getPkgWebCheckoutFragmentViewModel().getPackagesWebCheckoutViewViewModel();
        pkgWebCheckoutView.setViewModel(packagesWebCheckoutViewViewModel);
        InterfaceC83962c interfaceC83962cSubscribe = packagesWebCheckoutViewViewModel.getBackObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.checkout.PackagesWebCheckoutFragment.onCreateView.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                PackagesWebCheckoutFragment.this.onBackPressed();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe2 = packagesWebCheckoutViewViewModel.getBlankViewObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.checkout.PackagesWebCheckoutFragment.onCreateView.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                pkgWebCheckoutView.toggleLoading(true);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe3 = packagesWebCheckoutViewViewModel.getItinCheckoutObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.checkout.PackagesWebCheckoutFragment.onCreateView.3
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                ItinCheckoutUtil itinCheckoutUtil = PackagesWebCheckoutFragment.this.getItinCheckoutUtil();
                Context context = pkgWebCheckoutView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Intrinsics.m123812g(str);
                ItinCheckoutUtil.DefaultImpls.launchConfirmationWithTripId$default(itinCheckoutUtil, context, str, packagesWebCheckoutViewViewModel.getTripErrorId(), ItinConfirmationType.BUNDLE, null, false, null, null, 240, null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, this.compositeDisposable);
        clearWebViewHistory(pkgWebCheckoutView);
        openCkoWebview(packagesWebCheckoutViewViewModel);
        LinearLayout root = packagesWebCheckoutFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.compositeDisposable.m264282e();
        super.onDestroyView();
    }

    public final void setItinCheckoutUtil(@NotNull ItinCheckoutUtil itinCheckoutUtil) {
        Intrinsics.checkNotNullParameter(itinCheckoutUtil, "<set-?>");
        this.itinCheckoutUtil = itinCheckoutUtil;
    }

    public final void setNavigationSource(@NotNull PackagesNavigationSource packagesNavigationSource) {
        Intrinsics.checkNotNullParameter(packagesNavigationSource, "<set-?>");
        this.navigationSource = packagesNavigationSource;
    }

    public final void setViewModelFactory(@NotNull ViewModelFactory viewModelFactory) {
        Intrinsics.checkNotNullParameter(viewModelFactory, "<set-?>");
        this.viewModelFactory = viewModelFactory;
    }

    public final void setWebCheckoutFragmentViewModelProvider(@NotNull InterfaceC83974a<PackagesWebCheckoutFragmentViewModel> interfaceC83974a) {
        Intrinsics.checkNotNullParameter(interfaceC83974a, "<set-?>");
        this.webCheckoutFragmentViewModelProvider = interfaceC83974a;
    }
}

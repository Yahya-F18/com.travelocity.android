package com.expedia.shopping.flights.rateDetails.view;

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
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.FragmentBackPress;
import com.expedia.bookings.databinding.FlightWebCkoFragmentBinding;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.navigation.ItinCheckoutUtil;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expedia.shopping.flights.data.BundleKey;
import com.expedia.shopping.flights.rateDetails.p142vm.FlightWebCheckoutViewViewModel;
import com.expedia.shopping.flights.rateDetails.p142vm.FlightWebcheckoutFragmentViewModel;
import kotlin.C33736j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import p052c3.C7442c;
import p423m3.C46023c1;
import p423m3.C46032e2;
import p423m3.InterfaceC46050j0;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: FlightWebcheckoutFragment.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0004R\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R4\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020)0(8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b*\u0010+\u0012\u0004\b0\u0010\u0004\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001b\u00106\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u00108\u001a\u0002078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;¨\u0006<"}, m122960d2 = {"Lcom/expedia/shopping/flights/rateDetails/view/FlightWebcheckoutFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/expedia/bookings/androidcommon/utils/FragmentBackPress;", "<init>", "()V", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutView;", "webCheckoutView", "", "clearWebViewHistory", "(Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutView;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "onBackPressed", "()Z", "onDestroyView", "Lcom/expedia/shopping/flights/rateDetails/vm/FlightWebcheckoutFragmentViewModel;", "flightWebcheckoutFragmentViewModel", "Lcom/expedia/shopping/flights/rateDetails/vm/FlightWebcheckoutFragmentViewModel;", "getFlightWebcheckoutFragmentViewModel", "()Lcom/expedia/shopping/flights/rateDetails/vm/FlightWebcheckoutFragmentViewModel;", "setFlightWebcheckoutFragmentViewModel", "(Lcom/expedia/shopping/flights/rateDetails/vm/FlightWebcheckoutFragmentViewModel;)V", "Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;", "itinCheckoutUtil", "Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;", "getItinCheckoutUtil", "()Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;", "setItinCheckoutUtil", "(Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;)V", "Lkotlin/Function1;", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "navSource", "Lkotlin/jvm/functions/Function1;", "getNavSource", "()Lkotlin/jvm/functions/Function1;", "setNavSource", "(Lkotlin/jvm/functions/Function1;)V", "getNavSource$annotations", "Lcom/expedia/shopping/flights/rateDetails/view/FlightWebcheckoutFragmentArgs;", "deepLinkArgs$delegate", "Li7/j;", "getDeepLinkArgs", "()Lcom/expedia/shopping/flights/rateDetails/view/FlightWebcheckoutFragmentArgs;", "deepLinkArgs", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class FlightWebcheckoutFragment extends Fragment implements FragmentBackPress {
    public static final int $stable = 8;
    public FlightWebcheckoutFragmentViewModel flightWebcheckoutFragmentViewModel;
    public ItinCheckoutUtil itinCheckoutUtil;
    public Function1<Fragment, FlightsNavigationSource> navSource;

    /* renamed from: deepLinkArgs$delegate, reason: from kotlin metadata */
    @NotNull
    private final C33736j deepLinkArgs = new C33736j(Reflection.m123839c(FlightWebcheckoutFragmentArgs.class), new Function0<Bundle>() { // from class: com.expedia.shopping.flights.rateDetails.view.FlightWebcheckoutFragment$special$$inlined$navArgs$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Bundle invoke() {
            Bundle arguments = this.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this + " has null arguments");
        }
    });

    @NotNull
    private final C83961b compositeDisposable = new C83961b();

    private final void clearWebViewHistory(WebCheckoutView webCheckoutView) {
        webCheckoutView.getWebView().clearHistory();
        webCheckoutView.clearHistory();
        webCheckoutView.getViewModel().postUrl("about:blank");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final FlightWebcheckoutFragmentArgs getDeepLinkArgs() {
        return (FlightWebcheckoutFragmentArgs) this.deepLinkArgs.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C46032e2 onViewCreated$lambda$0(View v14, C46032e2 insets) {
        Intrinsics.checkNotNullParameter(v14, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        C7442c c7442cM145178f = insets.m145178f(C46032e2.l.m145242i());
        Intrinsics.checkNotNullExpressionValue(c7442cM145178f, "getInsets(...)");
        return C46023c1.m144993Z(v14, insets.m145187o(0, c7442cM145178f.f38453b, 0, 0));
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final FlightWebcheckoutFragmentViewModel getFlightWebcheckoutFragmentViewModel() {
        FlightWebcheckoutFragmentViewModel flightWebcheckoutFragmentViewModel = this.flightWebcheckoutFragmentViewModel;
        if (flightWebcheckoutFragmentViewModel != null) {
            return flightWebcheckoutFragmentViewModel;
        }
        Intrinsics.m123828w("flightWebcheckoutFragmentViewModel");
        return null;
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
    public final Function1<Fragment, FlightsNavigationSource> getNavSource() {
        Function1<Fragment, FlightsNavigationSource> function1 = this.navSource;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.m123828w("navSource");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.utils.FragmentBackPress
    public boolean onBackPressed() {
        return !getNavSource().invoke(this).navigateUp();
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) throws JSONException {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FlightWebCkoFragmentBinding flightWebCkoFragmentBindingInflate = FlightWebCkoFragmentBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(flightWebCkoFragmentBindingInflate, "inflate(...)");
        final WebCheckoutView flightWebCheckoutView = flightWebCkoFragmentBindingInflate.flightWebCheckoutView;
        Intrinsics.checkNotNullExpressionValue(flightWebCheckoutView, "flightWebCheckoutView");
        final FlightWebCheckoutViewViewModel flightWebCheckoutViewViewModel = getFlightWebcheckoutFragmentViewModel().getFlightWebCheckoutViewViewModel();
        flightWebCheckoutView.setViewModel(flightWebCheckoutViewViewModel);
        InterfaceC83962c interfaceC83962cSubscribe = flightWebCheckoutViewViewModel.getBlankViewObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.rateDetails.view.FlightWebcheckoutFragment.onCreateView.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                flightWebCheckoutView.toggleLoading(true);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe2 = flightWebCheckoutViewViewModel.getBackObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.rateDetails.view.FlightWebcheckoutFragment.onCreateView.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                FlightWebcheckoutFragment.this.onBackPressed();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.compositeDisposable);
        clearWebViewHistory(flightWebCheckoutView);
        AccessibilityUtil.setFocusToToolbarNavigationIcon(flightWebCheckoutView.getToolbar());
        if (Intrinsics.m123810e(getDeepLinkArgs().getUrl(), "null")) {
            EndpointProviderInterface endpointProvider = flightWebCheckoutViewViewModel.getEndpointProvider();
            Bundle arguments = getArguments();
            String e3EndpointUrlWithPath = endpointProvider.getE3EndpointUrlWithPath("FlightCheckout?tripid=" + (arguments != null ? arguments.getString(BundleKey.FLIGHT_WEBCKO_FRAGMENT_DATA) : null));
            flightWebCheckoutViewViewModel.log(Log.Level.INFO, new CheckoutLoggingEvent.CheckoutInitiated(false, true, "", flightWebCheckoutViewViewModel.getLOBString(), getDeepLinkArgs().getTripId(), e3EndpointUrlWithPath, null, 0, 0, 0, 0, false, 4032, null));
            flightWebCheckoutViewViewModel.postUrl(e3EndpointUrlWithPath);
        } else {
            C10637Ui.setFullScreen(getContext(), true);
            Log.Level level = Log.Level.INFO;
            String url = getDeepLinkArgs().getUrl();
            Intrinsics.m123812g(url);
            flightWebCheckoutViewViewModel.log(level, new CheckoutLoggingEvent.CheckoutInitiated(false, true, "", flightWebCheckoutViewViewModel.getLOBString(), getDeepLinkArgs().getTripId(), url, null, 0, 0, 0, 0, false, 4032, null));
            String url2 = getDeepLinkArgs().getUrl();
            Intrinsics.m123812g(url2);
            flightWebCheckoutViewViewModel.postUrl(url2);
        }
        InterfaceC83962c interfaceC83962cSubscribe3 = flightWebCheckoutViewViewModel.getShowNativeSearchObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.rateDetails.view.FlightWebcheckoutFragment.onCreateView.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                FlightWebcheckoutFragment.this.getNavSource().invoke(FlightWebcheckoutFragment.this).navigateToSearch();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe4 = flightWebCheckoutViewViewModel.getItinCheckoutObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.rateDetails.view.FlightWebcheckoutFragment.onCreateView.4
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                ItinCheckoutUtil itinCheckoutUtil = FlightWebcheckoutFragment.this.getItinCheckoutUtil();
                Context context = flightWebCheckoutView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Intrinsics.m123812g(str);
                ItinCheckoutUtil.DefaultImpls.launchConfirmationWithTripId$default(itinCheckoutUtil, context, str, flightWebCheckoutViewViewModel.getTripErrorId(), ItinConfirmationType.FLIGHT, null, false, null, null, 240, null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, this.compositeDisposable);
        LinearLayout root = flightWebCkoFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.compositeDisposable.dispose();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        C46023c1.m144960C0(view, new InterfaceC46050j0() { // from class: com.expedia.shopping.flights.rateDetails.view.a
            @Override // p423m3.InterfaceC46050j0
            public final C46032e2 onApplyWindowInsets(View view2, C46032e2 c46032e2) {
                return FlightWebcheckoutFragment.onViewCreated$lambda$0(view2, c46032e2);
            }
        });
    }

    public final void setFlightWebcheckoutFragmentViewModel(@NotNull FlightWebcheckoutFragmentViewModel flightWebcheckoutFragmentViewModel) {
        Intrinsics.checkNotNullParameter(flightWebcheckoutFragmentViewModel, "<set-?>");
        this.flightWebcheckoutFragmentViewModel = flightWebcheckoutFragmentViewModel;
    }

    public final void setItinCheckoutUtil(@NotNull ItinCheckoutUtil itinCheckoutUtil) {
        Intrinsics.checkNotNullParameter(itinCheckoutUtil, "<set-?>");
        this.itinCheckoutUtil = itinCheckoutUtil;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setNavSource(@NotNull Function1<? super Fragment, ? extends FlightsNavigationSource> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.navSource = function1;
    }

    @JvmSuppressWildcards
    public static /* synthetic */ void getNavSource$annotations() {
    }
}

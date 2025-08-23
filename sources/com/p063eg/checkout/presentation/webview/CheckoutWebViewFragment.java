package com.p063eg.checkout.presentation.webview;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.expedia.bookings.androidcommon.checkout.CheckoutUpsellOptions;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutView;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutViewViewModel;
import com.expedia.bookings.androidcommon.utils.WebViewCookieHandler;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import com.expedia.bookings.utils.navigation.ItinCheckoutUtil;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import lk0.C44153a;
import org.jetbrains.annotations.NotNull;
import sy.LodgingPrepareCheckoutAction;
import xk0.AbstractC83134h;
import xk0.C83130d;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: CheckoutWebViewFragment.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J!\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010.\u001a\u00020)8\u0000X\u0081\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R*\u0010\u0012\u001a\n\u0012\u0004\u0012\u000208\u0018\u0001078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006?"}, m122960d2 = {"Lcom/eg/checkout/presentation/webview/CheckoutWebViewFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onDestroyView", "", "url", "Lcom/expedia/bookings/androidcommon/checkout/CheckoutUpsellOptions;", "upsellOptions", "e", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/checkout/CheckoutUpsellOptions;)V", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutView;", "webCheckoutView", "clearWebViewHistory", "(Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutView;)V", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutViewViewModel;", "i", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutViewViewModel;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutViewViewModel;", "setCheckoutWebViewViewModel", "(Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutViewViewModel;)V", "checkoutWebViewViewModel", "Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;", "j", "Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;", "getItinCheckoutUtil", "()Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;", "setItinCheckoutUtil", "(Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;)V", "itinCheckoutUtil", "Lxs3/b;", "k", "Lxs3/b;", "getCompositeDisposable$checkout_release", "()Lxs3/b;", "compositeDisposable", "Lcom/expedia/bookings/androidcommon/utils/WebViewCookieHandler;", "l", "Lcom/expedia/bookings/androidcommon/utils/WebViewCookieHandler;", "getWebViewCookieHandler", "()Lcom/expedia/bookings/androidcommon/utils/WebViewCookieHandler;", "setWebViewCookieHandler", "(Lcom/expedia/bookings/androidcommon/utils/WebViewCookieHandler;)V", "webViewCookieHandler", "", "Lsy/b8$d;", "m", "Ljava/util/List;", "d", "()Ljava/util/List;", "setUpsellOptions", "(Ljava/util/List;)V", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class CheckoutWebViewFragment extends AbstractC83134h {

    /* renamed from: i, reason: from kotlin metadata */
    public WebCheckoutViewViewModel checkoutWebViewViewModel;

    /* renamed from: j, reason: from kotlin metadata */
    public ItinCheckoutUtil itinCheckoutUtil;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C83961b compositeDisposable = new C83961b();

    /* renamed from: l, reason: from kotlin metadata */
    public WebViewCookieHandler webViewCookieHandler;

    /* renamed from: m, reason: from kotlin metadata */
    public List<LodgingPrepareCheckoutAction.CheckoutOption> upsellOptions;

    /* compiled from: CheckoutWebViewFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.checkout.presentation.webview.CheckoutWebViewFragment$a */
    public static final class C8948a<T> implements InterfaceC88517g {

        /* renamed from: d */
        public final /* synthetic */ WebCheckoutView f44564d;

        public C8948a(WebCheckoutView webCheckoutView) {
            this.f44564d = webCheckoutView;
        }

        @Override // zs3.InterfaceC88517g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Unit unit) {
            this.f44564d.toggleLoading(true);
        }
    }

    /* compiled from: CheckoutWebViewFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.checkout.presentation.webview.CheckoutWebViewFragment$b */
    public static final class C8949b<T> implements InterfaceC88517g {

        /* renamed from: e */
        public final /* synthetic */ WebCheckoutView f44566e;

        public C8949b(WebCheckoutView webCheckoutView) {
            this.f44566e = webCheckoutView;
        }

        @Override // zs3.InterfaceC88517g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(String str) {
            ItinCheckoutUtil itinCheckoutUtil = CheckoutWebViewFragment.this.getItinCheckoutUtil();
            Context context = this.f44566e.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Intrinsics.m123812g(str);
            ItinCheckoutUtil.DefaultImpls.launchConfirmationWithTripId$default(itinCheckoutUtil, context, str, CheckoutWebViewFragment.this.m35664c().getTripErrorId(), ItinConfirmationType.HOTEL, null, false, null, CheckoutWebViewFragment.this.m35665d(), 112, null);
        }
    }

    @NotNull
    /* renamed from: c */
    public final WebCheckoutViewViewModel m35664c() {
        WebCheckoutViewViewModel webCheckoutViewViewModel = this.checkoutWebViewViewModel;
        if (webCheckoutViewViewModel != null) {
            return webCheckoutViewViewModel;
        }
        Intrinsics.m123828w("checkoutWebViewViewModel");
        return null;
    }

    public final void clearWebViewHistory(WebCheckoutView webCheckoutView) {
        webCheckoutView.getWebView().clearHistory();
        webCheckoutView.clearHistory();
        webCheckoutView.getViewModel().postUrl("about:blank");
    }

    /* renamed from: d */
    public final List<LodgingPrepareCheckoutAction.CheckoutOption> m35665d() {
        return this.upsellOptions;
    }

    /* renamed from: e */
    public final void m35666e(@NotNull String url, CheckoutUpsellOptions upsellOptions) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.upsellOptions = C83130d.m262344b(upsellOptions);
        WebViewCookieHandler.DefaultImpls.loadNativeAppCookieToCookieManagerIfEnabled$default(getWebViewCookieHandler(), false, 1, null);
        m35664c().postUrl(url);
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
    public final WebViewCookieHandler getWebViewCookieHandler() {
        WebViewCookieHandler webViewCookieHandler = this.webViewCookieHandler;
        if (webViewCookieHandler != null) {
            return webViewCookieHandler;
        }
        Intrinsics.m123828w("webViewCookieHandler");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C44153a c44153aM138986c = C44153a.m138986c(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(c44153aM138986c, "inflate(...)");
        WebCheckoutView checkoutWebView = c44153aM138986c.f177043b;
        Intrinsics.checkNotNullExpressionValue(checkoutWebView, "checkoutWebView");
        checkoutWebView.setViewModel(m35664c());
        InterfaceC83962c interfaceC83962cSubscribe = m35664c().getBlankViewObservable().subscribe(new C8948a(checkoutWebView));
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        clearWebViewHistory(checkoutWebView);
        InterfaceC83962c interfaceC83962cSubscribe2 = m35664c().getItinCheckoutObservable().subscribe(new C8949b(checkoutWebView));
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.compositeDisposable);
        FrameLayout root = c44153aM138986c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.compositeDisposable.dispose();
        super.onDestroyView();
    }
}

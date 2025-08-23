package com.expedia.profile.account;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.databinding.WidgetWebViewBinding;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expedia.bookings.androidcommon.utils.WebViewUtils;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.profile.account.VrbexProfileWebViewClient;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;

/* compiled from: VrbexProfileWebviewFragment.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 52\u00020\u00012\u00020\u0002:\u00015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001a\u001a\u00020\u00192\b\u0010\f\u001a\u0004\u0018\u00010\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010\nR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010(\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b(\u0010)\u0012\u0004\b.\u0010\u0004\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00066"}, m122960d2 = {"Lcom/expedia/profile/account/VrbexProfileWebviewFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/expedia/profile/account/VrbexProfileWebViewClient$VrbexProfileWebViewClientCallback;", "<init>", "()V", "", "initView", "Landroid/webkit/WebView;", CarsTestingTags.WEB_VIEW, "enableWebViewSettings", "(Landroid/webkit/WebView;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/webkit/WebResourceRequest;", ReqResponseLog.KEY_REQUEST, "", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z", "Landroid/webkit/WebView;", "getWebView", "()Landroid/webkit/WebView;", "setWebView", "Lcom/expedia/bookings/androidcommon/databinding/WidgetWebViewBinding;", "binding", "Lcom/expedia/bookings/androidcommon/databinding/WidgetWebViewBinding;", "getBinding", "()Lcom/expedia/bookings/androidcommon/databinding/WidgetWebViewBinding;", "setBinding", "(Lcom/expedia/bookings/androidcommon/databinding/WidgetWebViewBinding;)V", "Landroidx/lifecycle/g1$c;", "viewModelProvider", "Landroidx/lifecycle/g1$c;", "getViewModelProvider", "()Landroidx/lifecycle/g1$c;", "setViewModelProvider", "(Landroidx/lifecycle/g1$c;)V", "getViewModelProvider$annotations", "Lcom/expedia/profile/account/VrbexProfileViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/profile/account/VrbexProfileViewModel;", "viewModel", "Companion", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class VrbexProfileWebviewFragment extends Fragment implements VrbexProfileWebViewClient.VrbexProfileWebViewClientCallback {

    @NotNull
    private static final String PROFILE_PATH = "account";
    public WidgetWebViewBinding binding;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelProvider;
    public WebView webView;
    public static final int $stable = 8;

    public VrbexProfileWebviewFragment() {
        Function0 function0 = new Function0() { // from class: com.expedia.profile.account.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f54692d.getViewModelProvider();
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.expedia.profile.account.VrbexProfileWebviewFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new Function0<InterfaceC4101i1>() { // from class: com.expedia.profile.account.VrbexProfileWebviewFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC4101i1 invoke() {
                return (InterfaceC4101i1) function02.invoke();
            }
        });
        final Function0 function03 = null;
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(VrbexProfileViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.profile.account.VrbexProfileWebviewFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                C4098h1 viewModelStore = C4030r0.m18441c(lazyM122955a).getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "owner.viewModelStore");
                return viewModelStore;
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.profile.account.VrbexProfileWebviewFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function04 = function03;
                if (function04 != null && (abstractC78835a = (AbstractC78835a) function04.invoke()) != null) {
                    return abstractC78835a;
                }
                InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(lazyM122955a);
                InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
                AbstractC78835a defaultViewModelCreationExtras = interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : null;
                return defaultViewModelCreationExtras == null ? AbstractC78835a.a.f323498b : defaultViewModelCreationExtras;
            }
        }, function0);
    }

    private final void enableWebViewSettings(WebView webView) {
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setLoadWithOverviewMode(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setUseWideViewPort(true);
        webView.getSettings().setDisplayZoomControls(false);
        webView.getSettings().setBuiltInZoomControls(false);
        WebSettings settings = webView.getSettings();
        WebViewUtils.Companion companion = WebViewUtils.INSTANCE;
        String userAgentString = webView.getSettings().getUserAgentString();
        Intrinsics.checkNotNullExpressionValue(userAgentString, "getUserAgentString(...)");
        settings.setUserAgentString(companion.generateUserAgentStringWithDeviceType(userAgentString, DeviceUtils.isTablet(getContext())));
    }

    private final VrbexProfileViewModel getViewModel() {
        return (VrbexProfileViewModel) this.viewModel.getValue();
    }

    private final void initView() {
        setWebView(new WebView(requireContext()));
        getWebView().setWebViewClient(new VrbexProfileWebViewClient(this));
        getWebView().loadUrl(getViewModel().getEndpointUrl() + "account", getViewModel().getHeaders());
        enableWebViewSettings(getWebView());
        getBinding().webContainer.addView(getWebView(), 0);
        UDSToolbar uDSToolbar = getBinding().webViewToolbar;
        uDSToolbar.setNavIcon(null);
        uDSToolbar.setToolbarTitle(uDSToolbar.getContext().getString(C10001R.string.account_settings_account_slim_card_label));
    }

    @NotNull
    public final WidgetWebViewBinding getBinding() {
        WidgetWebViewBinding widgetWebViewBinding = this.binding;
        if (widgetWebViewBinding != null) {
            return widgetWebViewBinding;
        }
        Intrinsics.m123828w("binding");
        return null;
    }

    @NotNull
    public final C4095g1.c getViewModelProvider() {
        C4095g1.c cVar = this.viewModelProvider;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.m123828w("viewModelProvider");
        return null;
    }

    @NotNull
    public final WebView getWebView() {
        WebView webView = this.webView;
        if (webView != null) {
            return webView;
        }
        Intrinsics.m123828w(CarsTestingTags.WEB_VIEW);
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setBinding(WidgetWebViewBinding.inflate(inflater, container, false));
        return getBinding().getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
    }

    public final void setBinding(@NotNull WidgetWebViewBinding widgetWebViewBinding) {
        Intrinsics.checkNotNullParameter(widgetWebViewBinding, "<set-?>");
        this.binding = widgetWebViewBinding;
    }

    public final void setViewModelProvider(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelProvider = cVar;
    }

    public final void setWebView(@NotNull WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "<set-?>");
        this.webView = webView;
    }

    @Override // com.expedia.profile.account.VrbexProfileWebViewClient.VrbexProfileWebViewClientCallback
    public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
        if (!StringsKt.m130301U(String.valueOf(request != null ? request.getUrl() : null), "logout", false, 2, null)) {
            return false;
        }
        if (view != null) {
            view.stopLoading();
        }
        getWebView().clearHistory();
        getViewModel().getUserStateManager().signOut("VrbexProfileWebviewFragment shouldOverrideUrlLoading");
        return true;
    }

    public static /* synthetic */ void getViewModelProvider$annotations() {
    }
}

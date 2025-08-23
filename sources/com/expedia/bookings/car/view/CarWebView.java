package com.expedia.bookings.car.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Message;
import android.util.AttributeSet;
import android.view.Window;
import android.webkit.DownloadListener;
import android.webkit.WebBackForwardList;
import android.webkit.WebChromeClient;
import android.webkit.WebHistoryItem;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.activity.BaseExpediaBookingApp;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget;
import com.expedia.bookings.androidcommon.checkout.WebViewViewModel;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.loading.LoadingOverlayWidget;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expedia.bookings.androidcommon.utils.WebViewUtils;
import com.expedia.bookings.car.p072vm.CarWebViewViewModel;
import com.expedia.bookings.car.view.CarWebView;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.navigation.NavUtils;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.flights.pricedrop.dialog.PriceDropProtectionTermsFragment;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import ws3.AbstractC80849q;
import zs3.InterfaceC88517g;

/* compiled from: CarWebView.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\nJ\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\nJ\u000f\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\nJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010 J)\u0010%\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u000bH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\rH\u0016¢\u0006\u0004\b)\u0010\u0012R\u001b\u0010/\u001a\u00020*8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b2\u00103R%\u00107\u001a\u0010\u0012\f\u0012\n 6*\u0004\u0018\u00010\r0\r058\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\"\u0010\u0010\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010;\u001a\u0004\b<\u0010\u0012\"\u0004\b=\u0010 R+\u0010F\u001a\u00020>2\u0006\u0010?\u001a\u00020>8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0011\u0010J\u001a\u00020G8F¢\u0006\u0006\u001a\u0004\bH\u0010I¨\u0006K"}, m122960d2 = {"Lcom/expedia/bookings/car/view/CarWebView;", "Lcom/expedia/bookings/androidcommon/checkout/BaseWebViewWidget;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "setupView", "()V", "", "webViewUrl", "", "isNotConfirmationItinAndErrorPage", "(Ljava/lang/String;)Z", "clearHistory", "previousURLIsAboutBlank", "()Z", "enableSecureFlag", "disableSecureFlag", "Landroid/webkit/WebChromeClient;", "chromeClient", "()Landroid/webkit/WebChromeClient;", "Landroid/webkit/WebView;", CarsTestingTags.WEB_VIEW, "enableWebViewSettings", "(Landroid/webkit/WebView;)V", "onAttachedToWindow", "onDetachedFromWindow", IdentifiersLandingPage.TEST_TAG_LOADING, "toggleLoading", "(Z)V", "view", "url", "Landroid/graphics/Bitmap;", "favicon", "onWebPageStarted", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "onPageFinished", "(Ljava/lang/String;)V", PriceDropProtectionTermsFragment.KEY_EXIT_FULLY_ON_BACK, "Lcom/expedia/bookings/androidcommon/loading/LoadingOverlayWidget;", "loadingOverlay$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getLoadingOverlay", "()Lcom/expedia/bookings/androidcommon/loading/LoadingOverlayWidget;", "loadingOverlay", "Landroid/widget/LinearLayout;", "progressIndicatorLayout$delegate", "getProgressIndicatorLayout", "()Landroid/widget/LinearLayout;", "progressIndicatorLayout", "Lvt3/b;", "kotlin.jvm.PlatformType", "showLoadingIndicator", "Lvt3/b;", "getShowLoadingIndicator", "()Lvt3/b;", "Z", "getClearHistory", "setClearHistory", "Lcom/expedia/bookings/androidcommon/checkout/WebViewViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/bookings/androidcommon/checkout/WebViewViewModel;", "setViewModel", "(Lcom/expedia/bookings/androidcommon/checkout/WebViewViewModel;)V", "viewModel", "Lcom/expedia/bookings/car/vm/CarWebViewViewModel;", "getCarViewModel", "()Lcom/expedia/bookings/car/vm/CarWebViewViewModel;", "carViewModel", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class CarWebView extends BaseWebViewWidget {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(CarWebView.class, "loadingOverlay", "getLoadingOverlay()Lcom/expedia/bookings/androidcommon/loading/LoadingOverlayWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarWebView.class, "progressIndicatorLayout", "getProgressIndicatorLayout()Landroid/widget/LinearLayout;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(CarWebView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/androidcommon/checkout/WebViewViewModel;", 0))};
    public static final int $stable = 8;
    private boolean clearHistory;

    /* renamed from: loadingOverlay$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty loadingOverlay;

    /* renamed from: progressIndicatorLayout$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty progressIndicatorLayout;

    @NotNull
    private final C78332b<Boolean> showLoadingIndicator;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* compiled from: CarWebView.kt */
    @Metadata(m122959d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, m122960d2 = {"com/expedia/bookings/car/view/CarWebView$chromeClient$1", "Landroid/webkit/WebChromeClient;", "onCreateWindow", "", "view", "Landroid/webkit/WebView;", "isDialog", "isUserGesture", "resultMsg", "Landroid/os/Message;", "onProgressChanged", "", "loadProgress", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.car.view.CarWebView$chromeClient$1 */
    public static final class C106921 extends WebChromeClient {
        public C106921() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateWindow$lambda$1$lambda$0(WebView webView, CarWebView carWebView, String str, String str2, String str3, String str4, long j14) {
            webView.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            carWebView.hideWebViewPopUp();
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView view, boolean isDialog, boolean isUserGesture, Message resultMsg) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(resultMsg, "resultMsg");
            boolean zIsTablet = DeviceUtils.isTablet(CarWebView.this.getContext());
            WebSettings settings = view.getSettings();
            WebViewUtils.Companion companion = WebViewUtils.INSTANCE;
            String userAgentString = view.getSettings().getUserAgentString();
            Intrinsics.checkNotNullExpressionValue(userAgentString, "getUserAgentString(...)");
            settings.setUserAgentString(companion.generateUserAgentStringWithDeviceType(userAgentString, zIsTablet));
            CarWebView carWebView = CarWebView.this;
            final WebView webView = new WebView(CarWebView.this.getContext());
            final CarWebView carWebView2 = CarWebView.this;
            webView.setVerticalScrollBarEnabled(false);
            webView.setHorizontalScrollBarEnabled(false);
            webView.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
            webView.setWebViewClient(new BaseWebViewWidget.DefaultWebClient());
            carWebView2.enableWebViewSettings(carWebView2.getWebView());
            webView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            webView.setVisibility(8);
            webView.setDownloadListener(new DownloadListener() { // from class: com.expedia.bookings.car.view.a
                @Override // android.webkit.DownloadListener
                public final void onDownloadStart(String str, String str2, String str3, String str4, long j14) {
                    CarWebView.C106921.onCreateWindow$lambda$1$lambda$0(webView, carWebView2, str, str2, str3, str4, j14);
                }
            });
            carWebView.setWebViewPopUp(webView);
            CarWebView.this.getContainer().addView(CarWebView.this.getWebViewPopUp(), 0);
            Object obj = resultMsg.obj;
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type android.webkit.WebView.WebViewTransport");
            ((WebView.WebViewTransport) obj).setWebView(CarWebView.this.getWebViewPopUp());
            resultMsg.sendToTarget();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView view, int loadProgress) {
            super.onProgressChanged(view, loadProgress);
            if (loadProgress <= 33 || CarWebView.this.getLoadingOverlay().getVisibility() != 0) {
                return;
            }
            CarWebView.this.toggleLoading(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarWebView(@NotNull final Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.loadingOverlay = KotterKnifeKt.bindView(this, C10001R.id.web_details_loading_overlay);
        this.progressIndicatorLayout = KotterKnifeKt.bindView(this, C10001R.id.webview_loading_screen);
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.showLoadingIndicator = c78332bM246056c;
        this.viewModel = new NotNullObservableProperty<WebViewViewModel>() { // from class: com.expedia.bookings.car.view.CarWebView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(WebViewViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                super/*com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget*/.setViewModel(newValue);
                C78332b<String> reloadUrlObservable = this.this$0.getCarViewModel().getReloadUrlObservable();
                final CarWebView carWebView = this.this$0;
                reloadUrlObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.car.view.CarWebView$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        carWebView.getWebView().loadUrl(str);
                        carWebView.getWebView().clearHistory();
                    }
                });
                AbstractC80849q<String> webViewURLObservable = this.this$0.getCarViewModel().getWebViewURLObservable();
                final CarWebView carWebView2 = this.this$0;
                final Context context2 = context;
                webViewURLObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.car.view.CarWebView$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String url) {
                        Intrinsics.checkNotNullParameter(url, "url");
                        if (StringsKt.m130297S(url, "checkout", true) || StringsKt.m130297S(url, CarConstants.BOOK, true)) {
                            carWebView2.getToolbar().setToolbarTitle(context2.getString(C9869R.string.secure_checkout));
                        } else {
                            carWebView2.getToolbar().setToolbarTitle(context2.getString(C9869R.string.toolbar_label_car_rentals));
                        }
                    }
                });
                this.this$0.setupView();
            }
        };
    }

    private final void clearHistory() {
        this.clearHistory = true;
    }

    private final void disableSecureFlag() {
        Window window;
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        window.clearFlags(Segment.SIZE);
    }

    private final void enableSecureFlag() {
        Window window;
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        window.addFlags(Segment.SIZE);
    }

    private final boolean isNotConfirmationItinAndErrorPage(String webViewUrl) {
        return (getCarViewModel().isConfirmationPage(webViewUrl) || getCarViewModel().isItinPageUrl(webViewUrl) || getCarViewModel().isErrorPageUrl(webViewUrl)) ? false : true;
    }

    private final boolean previousURLIsAboutBlank() {
        int currentIndex;
        WebHistoryItem itemAtIndex;
        String url;
        WebBackForwardList webBackForwardListCopyBackForwardList = getWebView().copyBackForwardList();
        if (webBackForwardListCopyBackForwardList == null || (currentIndex = webBackForwardListCopyBackForwardList.getCurrentIndex()) <= 0 || (itemAtIndex = webBackForwardListCopyBackForwardList.getItemAtIndex(currentIndex - 1)) == null || (url = itemAtIndex.getUrl()) == null) {
            return false;
        }
        return StringsKt.m130301U(url, "about:blank", false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupView() {
        getToolbar().setVisibility(8);
        getToolbar().setNavIcon(getContext().getDrawable(C18515R.drawable.icon__arrow_back));
        getToolbar().setNavigationContentDescription(C9869R.string.toolbar_nav_icon_cont_desc);
        this.showLoadingIndicator.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.car.view.CarWebView.setupView.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                ViewExtensionsKt.setVisibility(CarWebView.this.getToolbar(), !bool.booleanValue());
                LinearLayout progressIndicatorLayout = CarWebView.this.getProgressIndicatorLayout();
                Intrinsics.m123812g(bool);
                ViewExtensionsKt.setVisibility(progressIndicatorLayout, bool.booleanValue());
                ViewExtensionsKt.setVisibility(CarWebView.this.getLoadingOverlay(), bool.booleanValue());
            }
        });
    }

    @Override // com.expedia.bookings.androidcommon.presenter.Presenter
    public boolean back() {
        if (getWebViewPopUp() != null) {
            hideWebViewPopUp();
            return true;
        }
        if (previousURLIsAboutBlank()) {
            return false;
        }
        String url = getWebView().getUrl();
        if (url == null) {
            url = "";
        }
        if (getWebView().canGoBack() && isNotConfirmationItinAndErrorPage(url)) {
            getWebView().goBack();
            return true;
        }
        if (getCarViewModel().isConfirmationPage(url) || getCarViewModel().isItinPageUrl(url)) {
            NavUtils.goToLaunchScreen(getContext());
        }
        if (!getCarViewModel().isErrorPageUrl(url)) {
            return false;
        }
        clearHistory();
        getWebView().loadUrl(getCarViewModel().getUrl());
        return true;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    @NotNull
    public WebChromeClient chromeClient() {
        return new C106921();
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    public void enableWebViewSettings(@NotNull WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        WebSettings settings = webView.getSettings();
        WebViewUtils.Companion companion = WebViewUtils.INSTANCE;
        String userAgentString = webView.getSettings().getUserAgentString();
        Intrinsics.checkNotNullExpressionValue(userAgentString, "getUserAgentString(...)");
        settings.setUserAgentString(companion.generateUserAgentStringWithDeviceType(userAgentString, DeviceUtils.isTablet(getContext())));
        webView.getSettings().setLoadWithOverviewMode(true);
        webView.getSettings().setUseWideViewPort(true);
        webView.getSettings().setBuiltInZoomControls(true);
        webView.getSettings().setDisplayZoomControls(false);
    }

    @NotNull
    public final CarWebViewViewModel getCarViewModel() {
        WebViewViewModel viewModel = getViewModel();
        Intrinsics.m123813h(viewModel, "null cannot be cast to non-null type com.expedia.bookings.car.vm.CarWebViewViewModel");
        return (CarWebViewViewModel) viewModel;
    }

    public final boolean getClearHistory() {
        return this.clearHistory;
    }

    @NotNull
    public final LoadingOverlayWidget getLoadingOverlay() {
        return (LoadingOverlayWidget) this.loadingOverlay.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final LinearLayout getProgressIndicatorLayout() {
        return (LinearLayout) this.progressIndicatorLayout.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final C78332b<Boolean> getShowLoadingIndicator() {
        return this.showLoadingIndicator;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    @NotNull
    public WebViewViewModel getViewModel() {
        return (WebViewViewModel) this.viewModel.getValue(this, $$delegatedProperties[2]);
    }

    @Override // com.expedia.bookings.androidcommon.presenter.Presenter, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws IllegalAccessException, IllegalArgumentException {
        super.onAttachedToWindow();
        enableSecureFlag();
    }

    @Override // com.expedia.bookings.androidcommon.presenter.Presenter, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        disableSecureFlag();
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    public void onPageFinished(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (getCarViewModel().isCarCreateTrip(url)) {
            getCarViewModel().setCreateTripUrl(url);
        }
        this.showLoadingIndicator.onNext(Boolean.FALSE);
        getViewModel().getWebViewPageLoaded().onNext(url);
        toggleLoading(false);
        if (StringsKt.m130301U(url, "about:blank", false, 2, null)) {
            getViewModel().getBlankViewObservable().onNext(Unit.f159932a);
        }
        getWebView().loadUrl(getCarViewModel().getNativeAppDownloadScript());
        getWebView().loadUrl(getCarViewModel().getStorefrontNavigationHeaderScript());
        if (getCarViewModel().isCheckoutPage(url)) {
            redirectSigninClick();
        }
        if (getCarViewModel().isRulesAndRestrictionPage(url)) {
            getWebView().loadUrl(getCarViewModel().getHideCloseButtonScript());
            getWebView().loadUrl(getCarViewModel().getHidePrintButtonScript());
        }
        if (this.clearHistory) {
            getWebView().clearHistory();
            this.clearHistory = false;
        }
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    public void onWebPageStarted(@NotNull WebView view, @NotNull String url, Bitmap favicon) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        this.showLoadingIndicator.onNext(Boolean.TRUE);
        if (StringsKt.m130297S(url, "checkout", true)) {
            getToolbar().setToolbarTitle(getContext().getString(C9869R.string.secure_checkout));
        } else {
            getToolbar().setToolbarTitle(getContext().getString(C9869R.string.toolbar_label_car_rentals));
        }
        if (getWebViewPopUp() == null) {
            getWebView().setVisibility(0);
        } else {
            getWebView().setVisibility(8);
            WebView webViewPopUp = getWebViewPopUp();
            if (webViewPopUp != null) {
                webViewPopUp.setVisibility(0);
            }
        }
        if (getCarViewModel().isConfirmationPage(url) && getCarViewModel().shouldShowNativeConfirmation(url)) {
            String queryParameter = Uri.parse(url).getQueryParameter("eid");
            String queryParameter2 = Uri.parse(url).getQueryParameter("tripid");
            if (queryParameter2 == null) {
                queryParameter2 = "";
            }
            getCarViewModel().goToNativeConfirmation(queryParameter2, queryParameter);
            view.stopLoading();
        }
    }

    public final void setClearHistory(boolean z14) {
        this.clearHistory = z14;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    public void setViewModel(@NotNull WebViewViewModel webViewViewModel) {
        Intrinsics.checkNotNullParameter(webViewViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[2], webViewViewModel);
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    public void toggleLoading(boolean loading) {
        if (BaseExpediaBookingApp.isInstrumentation()) {
            return;
        }
        this.showLoadingIndicator.onNext(Boolean.valueOf(loading));
    }
}

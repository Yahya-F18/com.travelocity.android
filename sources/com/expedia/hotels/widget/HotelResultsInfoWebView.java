package com.expedia.hotels.widget;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Message;
import android.util.AttributeSet;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.loading.LoadingOverlayWidget;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expedia.bookings.androidcommon.utils.WebViewUtils;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.hotels.widget.HotelResultsInfoWebView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: HotelResultsInfoWebView.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR!\u0010%\u001a\u00020\u001f8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b \u0010!\u0012\u0004\b$\u0010\u0012\u001a\u0004\b\"\u0010#R\u001b\u0010*\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b(\u0010)R\"\u0010-\u001a\u0010\u0012\f\u0012\n ,*\u0004\u0018\u00010\u001b0\u001b0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Lcom/expedia/hotels/widget/HotelResultsInfoWebView;", "Lcom/expedia/bookings/androidcommon/checkout/BaseWebViewWidget;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "url", "toolbarTitle", "", "loadUrl", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/webkit/WebChromeClient;", "chromeClient", "()Landroid/webkit/WebChromeClient;", "onFinishInflate", "()V", "Landroid/webkit/WebView;", "view", "Landroid/graphics/Bitmap;", "favicon", "onWebPageStarted", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "onPageFinished", "(Ljava/lang/String;)V", "", IdentifiersLandingPage.TEST_TAG_LOADING, "toggleLoading", "(Z)V", "Lcom/expedia/bookings/androidcommon/loading/LoadingOverlayWidget;", "loadingOverlay$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getLoadingOverlay", "()Lcom/expedia/bookings/androidcommon/loading/LoadingOverlayWidget;", "getLoadingOverlay$annotations", "loadingOverlay", "Landroid/widget/LinearLayout;", "progressIndicatorLayout$delegate", "getProgressIndicatorLayout", "()Landroid/widget/LinearLayout;", "progressIndicatorLayout", "Lvt3/b;", "kotlin.jvm.PlatformType", "showLoadingIndicator", "Lvt3/b;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelResultsInfoWebView extends BaseWebViewWidget {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HotelResultsInfoWebView.class, "loadingOverlay", "getLoadingOverlay()Lcom/expedia/bookings/androidcommon/loading/LoadingOverlayWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelResultsInfoWebView.class, "progressIndicatorLayout", "getProgressIndicatorLayout()Landroid/widget/LinearLayout;", 0))};
    public static final int $stable = 8;

    /* renamed from: loadingOverlay$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty loadingOverlay;

    /* renamed from: progressIndicatorLayout$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty progressIndicatorLayout;

    @NotNull
    private final C78332b<Boolean> showLoadingIndicator;

    /* compiled from: HotelResultsInfoWebView.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, m122960d2 = {"com/expedia/hotels/widget/HotelResultsInfoWebView$chromeClient$1", "Landroid/webkit/WebChromeClient;", "onCreateWindow", "", "view", "Landroid/webkit/WebView;", "isDialog", "isUserGesture", "resultMsg", "Landroid/os/Message;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.hotels.widget.HotelResultsInfoWebView$chromeClient$1 */
    public static final class C158531 extends WebChromeClient {
        public C158531() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateWindow$lambda$1$lambda$0(HotelResultsInfoWebView hotelResultsInfoWebView, WebView webView, String str, String str2, String str3, String str4, long j14) {
            Intrinsics.m123812g(str);
            Intrinsics.m123812g(str2);
            Intrinsics.m123812g(str3);
            Intrinsics.m123812g(str4);
            hotelResultsInfoWebView.performDownload(str, str2, str3, str4);
            webView.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            hotelResultsInfoWebView.hideWebViewPopUp();
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView view, boolean isDialog, boolean isUserGesture, Message resultMsg) {
            Intrinsics.checkNotNullParameter(view, "view");
            boolean zIsTablet = DeviceUtils.isTablet(HotelResultsInfoWebView.this.getContext());
            WebSettings settings = view.getSettings();
            WebViewUtils.Companion companion = WebViewUtils.INSTANCE;
            String userAgentString = view.getSettings().getUserAgentString();
            Intrinsics.checkNotNullExpressionValue(userAgentString, "getUserAgentString(...)");
            settings.setUserAgentString(companion.generateUserAgentStringWithDeviceType(userAgentString, zIsTablet));
            HotelResultsInfoWebView hotelResultsInfoWebView = HotelResultsInfoWebView.this;
            final WebView webView = new WebView(HotelResultsInfoWebView.this.getContext());
            final HotelResultsInfoWebView hotelResultsInfoWebView2 = HotelResultsInfoWebView.this;
            webView.setVerticalScrollBarEnabled(false);
            webView.setHorizontalScrollBarEnabled(false);
            webView.getSettings().setAllowContentAccess(false);
            webView.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
            webView.setWebViewClient(new BaseWebViewWidget.DefaultWebClient());
            hotelResultsInfoWebView2.enableWebViewSettings(hotelResultsInfoWebView2.getWebView());
            webView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            webView.setVisibility(8);
            webView.setDownloadListener(new DownloadListener() { // from class: com.expedia.hotels.widget.a
                @Override // android.webkit.DownloadListener
                public final void onDownloadStart(String str, String str2, String str3, String str4, long j14) {
                    HotelResultsInfoWebView.C158531.onCreateWindow$lambda$1$lambda$0(hotelResultsInfoWebView2, webView, str, str2, str3, str4, j14);
                }
            });
            hotelResultsInfoWebView.setWebViewPopUp(webView);
            HotelResultsInfoWebView.this.getContainer().addView(HotelResultsInfoWebView.this.getWebViewPopUp(), 0);
            Object obj = resultMsg != null ? resultMsg.obj : null;
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type android.webkit.WebView.WebViewTransport");
            ((WebView.WebViewTransport) obj).setWebView(HotelResultsInfoWebView.this.getWebViewPopUp());
            resultMsg.sendToTarget();
            return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelResultsInfoWebView(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        getWebView().getSettings().setDomStorageEnabled(true);
        this.loadingOverlay = KotterKnifeKt.bindView(this, C10001R.id.web_details_loading_overlay);
        this.progressIndicatorLayout = KotterKnifeKt.bindView(this, C10001R.id.webview_loading_screen);
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.showLoadingIndicator = c78332bM246056c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinearLayout getProgressIndicatorLayout() {
        return (LinearLayout) this.progressIndicatorLayout.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    @NotNull
    public WebChromeClient chromeClient() {
        return new C158531();
    }

    @NotNull
    public final LoadingOverlayWidget getLoadingOverlay() {
        return (LoadingOverlayWidget) this.loadingOverlay.getValue(this, $$delegatedProperties[0]);
    }

    public final void loadUrl(@NotNull String url, @NotNull String toolbarTitle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        getToolbar().setToolbarTitle(toolbarTitle);
        getWebView().loadUrl(url);
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget, android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        InterfaceC83962c interfaceC83962cSubscribe = this.showLoadingIndicator.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.widget.HotelResultsInfoWebView.onFinishInflate.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                ViewExtensionsKt.setVisibility(HotelResultsInfoWebView.this.getToolbar(), !bool.booleanValue() && HotelResultsInfoWebView.this.getViewModel().showToolbar());
                LinearLayout progressIndicatorLayout = HotelResultsInfoWebView.this.getProgressIndicatorLayout();
                Intrinsics.m123812g(bool);
                ViewExtensionsKt.setVisibility(progressIndicatorLayout, bool.booleanValue());
                ViewExtensionsKt.setVisibility(HotelResultsInfoWebView.this.getLoadingOverlay(), bool.booleanValue());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    public void onPageFinished(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.showLoadingIndicator.onNext(Boolean.FALSE);
        getViewModel().getWebViewPageLoaded().onNext(url);
        super.onPageFinished(url);
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    public void onWebPageStarted(@NotNull WebView view, @NotNull String url, Bitmap favicon) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        this.showLoadingIndicator.onNext(Boolean.TRUE);
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    public void toggleLoading(boolean loading) {
        if (getViewModel().getAppTestingStateSource().isInstrumentation()) {
            return;
        }
        this.showLoadingIndicator.onNext(Boolean.valueOf(loading));
    }

    public static /* synthetic */ void getLoadingOverlay$annotations() {
    }
}

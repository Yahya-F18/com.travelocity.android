package com.expedia.bookings.loyalty;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Message;
import android.util.AttributeSet;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.expedia.bookings.activity.UniversalLoginActivity;
import com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.navigation.NavUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoyaltyWebView.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u0019J\u0006\u0010\u001d\u001a\u00020\u0017J\u0006\u0010\u001e\u001a\u00020\u0019J\"\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u001b2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0010\u0010%\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u001bH\u0016J\u0018\u0010&\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020!H\u0016J\u0018\u0010'\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!2\u0006\u0010(\u001a\u00020)H\u0016R\u001a\u0010\b\u001a\u00020\tX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/LoyaltyWebView;", "Lcom/expedia/bookings/androidcommon/checkout/BaseWebViewWidget;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "getEndpointProvider", "()Lcom/expedia/bookings/server/EndpointProviderInterface;", "setEndpointProvider", "(Lcom/expedia/bookings/server/EndpointProviderInterface;)V", "errorCode", "", "getErrorCode", "()I", "setErrorCode", "(I)V", "chromeClient", "Landroid/webkit/WebChromeClient;", "hasPagesInStack", "", "goToPreviousPage", "", "getHomePageUrl", "", "clearError", "hasError", "reload", "onWebPageStarted", "view", "Landroid/webkit/WebView;", "url", "favicon", "Landroid/graphics/Bitmap;", "onPageFinished", "shouldOverrideUrlLoad", "onReceivedError", "error", "Landroid/webkit/WebResourceError;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LoyaltyWebView extends BaseWebViewWidget {
    public static final int $stable = 8;
    public EndpointProviderInterface endpointProvider;
    private int errorCode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoyaltyWebView(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        enableWebViewSettings(getWebView());
        getToolbar().setVisibility(8);
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    @NotNull
    public WebChromeClient chromeClient() {
        return new WebChromeClient() { // from class: com.expedia.bookings.loyalty.LoyaltyWebView.chromeClient.1
            @Override // android.webkit.WebChromeClient
            public boolean onCreateWindow(WebView view, boolean isDialog, boolean isUserGesture, Message resultMsg) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(resultMsg, "resultMsg");
                LoyaltyWebView loyaltyWebView = LoyaltyWebView.this;
                WebView webView = new WebView(LoyaltyWebView.this.getContext());
                webView.setWebViewClient(new BaseWebViewWidget.DefaultWebClient());
                webView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                loyaltyWebView.setWebViewPopUp(webView);
                LoyaltyWebView.this.getContainer().addView(LoyaltyWebView.this.getWebViewPopUp(), 0);
                Object obj = resultMsg.obj;
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type android.webkit.WebView.WebViewTransport");
                ((WebView.WebViewTransport) obj).setWebView(LoyaltyWebView.this.getWebViewPopUp());
                resultMsg.sendToTarget();
                return true;
            }
        };
    }

    public final void clearError() {
        this.errorCode = 0;
    }

    @NotNull
    public final EndpointProviderInterface getEndpointProvider() {
        EndpointProviderInterface endpointProviderInterface = this.endpointProvider;
        if (endpointProviderInterface != null) {
            return endpointProviderInterface;
        }
        Intrinsics.m123828w("endpointProvider");
        return null;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    @NotNull
    public final String getHomePageUrl() {
        return getEndpointProvider().getDomainUrl() + "/?";
    }

    public final void goToPreviousPage() {
        getWebView().goBack();
    }

    public final boolean hasError() {
        return this.errorCode != 0;
    }

    public final boolean hasPagesInStack() {
        return getWebView().canGoBack();
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    public void onPageFinished(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        super.onPageFinished(url);
        toggleLoading(false);
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    public void onReceivedError(@NotNull WebView view, @NotNull WebResourceError error) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(error, "error");
        super.onReceivedError(view, error);
        this.errorCode = error.getErrorCode();
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    public void onWebPageStarted(@NotNull WebView view, @NotNull String url, Bitmap favicon) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        super.onWebPageStarted(view, url, favicon);
        toggleLoading(true);
    }

    public final void reload() {
        getWebView().reload();
    }

    public final void setEndpointProvider(@NotNull EndpointProviderInterface endpointProviderInterface) {
        Intrinsics.checkNotNullParameter(endpointProviderInterface, "<set-?>");
        this.endpointProvider = endpointProviderInterface;
    }

    public final void setErrorCode(int i14) {
        this.errorCode = i14;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    public boolean shouldOverrideUrlLoad(@NotNull String url, @NotNull WebView view) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(view, "view");
        if (StringsKt.m130301U(url, "/login", false, 2, null)) {
            NavUtils.showAccountSignIn(getContext());
            return true;
        }
        if (StringsKt.m130301U(url, "/profile/signin", false, 2, null)) {
            NavUtils.showAccountSignIn(getContext());
            return true;
        }
        if (StringsKt.m130301U(url, "/profile/signup", false, 2, null)) {
            NavUtils.showLoginScreen(getContext(), UniversalLoginActivity.SIGN_UP_VIEW, "");
            return true;
        }
        if (StringsKt.m130301U(url, "/booking_details.html", false, 2, null) || StringsKt.m130301U(url, "/findbookings.html", false, 2, null)) {
            NavUtils.goToItinFromConfirmation(getContext());
            return true;
        }
        if (StringsKt.m130301U(url, getHomePageUrl(), false, 2, null)) {
            NavUtils.goToLaunchScreen(getContext(), true);
            return true;
        }
        hideWebViewPopUp();
        getWebView().loadUrl(url);
        return false;
    }
}

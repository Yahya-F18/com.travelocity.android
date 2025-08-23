package com.expedia.bookings.inbox;

import android.content.Context;
import android.graphics.Bitmap;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.deeplink.VrboTripsDeepLinkParserHelperImpl;
import com.expedia.bookings.webview.BaseWebViewClientViewModel;
import com.expedia.cars.utils.ReqResponseLog;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import wt2.C80866a;

/* compiled from: InboxWebViewClient.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u001c\u0010\f\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J&\u0010\u0010\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\"\u0010\u0013\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\"\u0010\u0018\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/inbox/InboxWebViewClient;", "Landroid/webkit/WebViewClient;", "inboxWebViewClientCallback", "Lcom/expedia/bookings/inbox/InboxWebViewClient$InboxWebViewClientCallback;", "<init>", "(Lcom/expedia/bookings/inbox/InboxWebViewClient$InboxWebViewClientCallback;)V", "shouldOverrideUrlLoading", "", "view", "Landroid/webkit/WebView;", ReqResponseLog.KEY_REQUEST, "Landroid/webkit/WebResourceRequest;", "onPageFinished", "", "url", "", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "checkUrlVrbo", "context", "Landroid/content/Context;", "webViewClientViewModel", "Lcom/expedia/bookings/webview/BaseWebViewClientViewModel;", "interceptRequest", "InboxWebViewClientCallback", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public class InboxWebViewClient extends WebViewClient {
    public static final int $stable = 8;

    @NotNull
    private final InboxWebViewClientCallback inboxWebViewClientCallback;

    /* compiled from: InboxWebViewClient.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u001c\u0010\b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J&\u0010\f\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/inbox/InboxWebViewClient$InboxWebViewClientCallback;", "", "shouldOverrideUrlLoading", "", "view", "Landroid/webkit/WebView;", ReqResponseLog.KEY_REQUEST, "Landroid/webkit/WebResourceRequest;", "onPageFinished", "", "url", "", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface InboxWebViewClientCallback {
        void onPageFinished(WebView view, String url);

        void onPageStarted(WebView view, String url, Bitmap favicon);

        boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request);
    }

    public InboxWebViewClient(@NotNull InboxWebViewClientCallback inboxWebViewClientCallback) {
        Intrinsics.checkNotNullParameter(inboxWebViewClientCallback, "inboxWebViewClientCallback");
        this.inboxWebViewClientCallback = inboxWebViewClientCallback;
    }

    public final boolean checkUrlVrbo(WebResourceRequest request, Context context, @NotNull BaseWebViewClientViewModel webViewClientViewModel) {
        Intrinsics.checkNotNullParameter(webViewClientViewModel, "webViewClientViewModel");
        try {
            interceptRequest(request, context, webViewClientViewModel);
            return false;
        } catch (Exception unused) {
            Log.m40552d(Reflection.m123839c(InboxWebViewClient.class).mo123794y(), String.valueOf(request));
            return false;
        }
    }

    public final boolean interceptRequest(WebResourceRequest request, Context context, @NotNull BaseWebViewClientViewModel webViewClientViewModel) {
        Intrinsics.checkNotNullParameter(webViewClientViewModel, "webViewClientViewModel");
        String strValueOf = String.valueOf(request != null ? request.getUrl() : null);
        if (!new VrboTripsDeepLinkParserHelperImpl().isVrboDeeplink(HttpUrl.INSTANCE.get(strValueOf))) {
            return false;
        }
        String string = webViewClientViewModel.parseInboxDeeplink(new URL(strValueOf)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (StringsKt.m130339n0(string) || context == null) {
            return false;
        }
        C80866a.m255859d(C80866a.f334067a, context, string, false, true, false, false, 32, null);
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        super.onPageFinished(view, url);
        this.inboxWebViewClientCallback.onPageFinished(view, url);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        super.onPageStarted(view, url, favicon);
        this.inboxWebViewClientCallback.onPageStarted(view, url, favicon);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
        return this.inboxWebViewClientCallback.shouldOverrideUrlLoading(view, request);
    }
}

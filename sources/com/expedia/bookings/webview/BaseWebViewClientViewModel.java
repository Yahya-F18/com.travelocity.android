package com.expedia.bookings.webview;

import android.net.Uri;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.expedia.bookings.fragment.WebViewFragment;
import com.expedia.cars.utils.ReqResponseLog;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.net.URL;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseWebViewClientViewModel.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0018\u0010\u0013\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0018\u0010\u0014\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0018\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H&J(\u0010\u001a\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\tH&J\u0012\u0010\u001d\u001a\u00020\u001e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u001fH&J\b\u0010 \u001a\u00020\tH&J$\u0010!\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\"\u001a\u00020\tH&R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/webview/BaseWebViewClientViewModel;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/expedia/bookings/fragment/WebViewFragment$WebViewFragmentListener;", "getListener", "()Lcom/expedia/bookings/fragment/WebViewFragment$WebViewFragmentListener;", "setListener", "(Lcom/expedia/bookings/fragment/WebViewFragment$WebViewFragmentListener;)V", "shouldOverrideUrlLoading", "", "view", "Landroid/webkit/WebView;", ReqResponseLog.KEY_REQUEST, "Landroid/webkit/WebResourceRequest;", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Ljava/lang/Boolean;", "onPageStarted", "", "url", "", "onPageFinished", "onLoadResource", "onReceivedSslError", "handler", "Landroid/webkit/SslErrorHandler;", "error", "Landroid/net/http/SslError;", "onReceivedError", "Landroid/webkit/WebResourceError;", "retryOnError", "parseInboxDeeplink", "Landroid/net/Uri;", "Ljava/net/URL;", "deleteAccountJSHandlerEnabled", "doUpdateVisitedHistory", "reload", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface BaseWebViewClientViewModel {
    boolean deleteAccountJSHandlerEnabled();

    void doUpdateVisitedHistory(WebView view, String url, boolean reload);

    WebViewFragment.WebViewFragmentListener getListener();

    void onLoadResource(@NotNull WebView view, @NotNull String url);

    void onPageFinished(@NotNull WebView view, @NotNull String url);

    void onPageStarted(@NotNull WebView view, @NotNull String url);

    void onReceivedError(@NotNull WebView view, @NotNull WebResourceRequest request, @NotNull WebResourceError error, boolean retryOnError);

    boolean onReceivedSslError(@NotNull SslErrorHandler handler, @NotNull SslError error);

    @NotNull
    Uri parseInboxDeeplink(URL url);

    void setListener(WebViewFragment.WebViewFragmentListener webViewFragmentListener);

    Boolean shouldOverrideUrlLoading(@NotNull WebView view, @NotNull WebResourceRequest request);
}

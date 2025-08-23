package com.p063eg.clickstream.android;

import android.webkit.WebView;
import android.webkit.WebViewClient;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClickstreamWebviewClient.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/eg/clickstream/android/ClickstreamWebViewClient;", "Landroid/webkit/WebViewClient;", "webviewDecorator", "Lcom/eg/clickstream/android/ClickstreamWebviewDecorator;", "(Lcom/eg/clickstream/android/ClickstreamWebviewDecorator;)V", "onPageFinished", "", "view", "Landroid/webkit/WebView;", "url", "", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public class ClickstreamWebViewClient extends WebViewClient {

    @NotNull
    private final ClickstreamWebviewDecorator webviewDecorator;

    public ClickstreamWebViewClient(@NotNull ClickstreamWebviewDecorator webviewDecorator) {
        Intrinsics.checkNotNullParameter(webviewDecorator, "webviewDecorator");
        this.webviewDecorator = webviewDecorator;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        if (view != null) {
            this.webviewDecorator.enableClickstream(view);
        }
        super.onPageFinished(view, url);
    }
}

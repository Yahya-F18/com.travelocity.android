package com.affirm.android;

import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.affirm.android.AffirmWebViewClient;

/* loaded from: classes12.dex */
final class TrackWebViewClient extends AffirmWebViewClient {
    public TrackWebViewClient(@NonNull AffirmWebViewClient.WebViewClientCallbacks webViewClientCallbacks) {
        super(webViewClientCallbacks);
    }

    @Override // com.affirm.android.AffirmWebViewClient
    public boolean hasCallbackUrl(WebView webView, String str) {
        return false;
    }
}

package com.affirm.android;

import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.affirm.android.AffirmWebViewClient;

/* loaded from: classes12.dex */
final class ModalWebViewClient extends AffirmWebViewClient {
    private final Callbacks callbacks;

    public interface Callbacks extends AffirmWebViewClient.WebViewClientCallbacks {
        void onWebViewCancellation();
    }

    public ModalWebViewClient(@NonNull Callbacks callbacks) {
        super(callbacks);
        this.callbacks = callbacks;
    }

    @Override // com.affirm.android.AffirmWebViewClient
    public boolean hasCallbackUrl(WebView webView, String str) {
        if (!str.contains("affirm://checkout/cancelled")) {
            return false;
        }
        this.callbacks.onWebViewCancellation();
        return true;
    }
}

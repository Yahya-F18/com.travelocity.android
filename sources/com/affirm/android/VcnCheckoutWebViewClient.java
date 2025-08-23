package com.affirm.android;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.affirm.android.AffirmWebViewClient;
import com.affirm.android.exception.ConnectionException;
import com.affirm.android.model.CardDetails;
import com.affirm.android.model.VcnReason;
import com.expedia.bookings.utils.Constants;
import com.google.gson.C19427e;

/* loaded from: classes12.dex */
final class VcnCheckoutWebViewClient extends AffirmWebViewClient {
    private static final String DEFAULT_CANCEL_REASON = "canceled";
    private static final String ENCODING_FORMAT = "UTF-8";
    private static final String VCN_CHECKOUT_REGEX = "data";
    private final Callbacks callbacks;
    private final C19427e gson;
    private final String receiveReasonCodes;

    public interface Callbacks extends AffirmWebViewClient.WebViewClientCallbacks {
        void onWebViewCancellation();

        void onWebViewCancellationReason(@NonNull VcnReason vcnReason);

        void onWebViewConfirmation(@NonNull CardDetails cardDetails);
    }

    public VcnCheckoutWebViewClient(@NonNull C19427e c19427e, @NonNull String str, @NonNull Callbacks callbacks) {
        super(callbacks);
        this.receiveReasonCodes = str;
        this.callbacks = callbacks;
        this.gson = c19427e;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0057 A[Catch: JsonSyntaxException | UnsupportedEncodingException -> 0x007b, TryCatch #1 {JsonSyntaxException | UnsupportedEncodingException -> 0x007b, blocks: (B:14:0x0042, B:16:0x0048, B:18:0x0065, B:20:0x006f, B:21:0x0075, B:17:0x0057), top: B:30:0x0042 }] */
    @Override // com.affirm.android.AffirmWebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean hasCallbackUrl(android.webkit.WebView r4, java.lang.String r5) throws java.io.UnsupportedEncodingException {
        /*
            r3 = this;
            java.lang.String r4 = "affirm://checkout/confirmed"
            boolean r4 = r5.contains(r4)
            r0 = 1
            java.lang.String r1 = "UTF-8"
            java.lang.String r2 = "data"
            if (r4 == 0) goto L30
            android.net.Uri r4 = android.net.Uri.parse(r5)
            java.lang.String r4 = r4.getQueryParameter(r2)
            java.lang.String r4 = java.net.URLDecoder.decode(r4, r1)     // Catch: java.lang.Throwable -> L29
            com.google.gson.e r5 = r3.gson     // Catch: java.lang.Throwable -> L29
            java.lang.Class<com.affirm.android.model.CardDetails> r1 = com.affirm.android.model.CardDetails.class
            java.lang.Object r4 = r5.m53906l(r4, r1)     // Catch: java.lang.Throwable -> L29
            com.affirm.android.model.CardDetails r4 = (com.affirm.android.model.CardDetails) r4     // Catch: java.lang.Throwable -> L29
            com.affirm.android.VcnCheckoutWebViewClient$Callbacks r3 = r3.callbacks     // Catch: java.lang.Throwable -> L29
            r3.onWebViewConfirmation(r4)     // Catch: java.lang.Throwable -> L29
            return r0
        L29:
            r3 = move-exception
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            r4.<init>(r3)
            throw r4
        L30:
            java.lang.String r4 = "affirm://checkout/cancelled"
            boolean r4 = r5.contains(r4)
            if (r4 == 0) goto L82
            android.net.Uri r4 = android.net.Uri.parse(r5)
            java.lang.String r4 = r4.getQueryParameter(r2)
            if (r4 == 0) goto L57
            boolean r5 = r4.isEmpty()     // Catch: java.lang.Throwable -> L7b
            if (r5 != 0) goto L57
            java.lang.String r4 = java.net.URLDecoder.decode(r4, r1)     // Catch: java.lang.Throwable -> L7b
            com.google.gson.e r5 = r3.gson     // Catch: java.lang.Throwable -> L7b
            java.lang.Class<com.affirm.android.model.VcnReason> r1 = com.affirm.android.model.VcnReason.class
            java.lang.Object r4 = r5.m53906l(r4, r1)     // Catch: java.lang.Throwable -> L7b
            com.affirm.android.model.VcnReason r4 = (com.affirm.android.model.VcnReason) r4     // Catch: java.lang.Throwable -> L7b
            goto L65
        L57:
            com.affirm.android.model.VcnReason$Builder r4 = com.affirm.android.model.VcnReason.builder()     // Catch: java.lang.Throwable -> L7b
            java.lang.String r5 = "canceled"
            com.affirm.android.model.VcnReason$Builder r4 = r4.setReason(r5)     // Catch: java.lang.Throwable -> L7b
            com.affirm.android.model.VcnReason r4 = r4.build()     // Catch: java.lang.Throwable -> L7b
        L65:
            java.lang.String r5 = r3.receiveReasonCodes     // Catch: java.lang.Throwable -> L7b
            java.lang.String r1 = "false"
            boolean r5 = r5.equals(r1)     // Catch: java.lang.Throwable -> L7b
            if (r5 == 0) goto L75
            com.affirm.android.VcnCheckoutWebViewClient$Callbacks r3 = r3.callbacks     // Catch: java.lang.Throwable -> L7b
            r3.onWebViewCancellation()     // Catch: java.lang.Throwable -> L7b
            goto L7a
        L75:
            com.affirm.android.VcnCheckoutWebViewClient$Callbacks r3 = r3.callbacks     // Catch: java.lang.Throwable -> L7b
            r3.onWebViewCancellationReason(r4)     // Catch: java.lang.Throwable -> L7b
        L7a:
            return r0
        L7b:
            r3 = move-exception
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            r4.<init>(r3)
            throw r4
        L82:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.affirm.android.VcnCheckoutWebViewClient.hasCallbackUrl(android.webkit.WebView, java.lang.String):boolean");
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (!webResourceRequest.getUrl().toString().equals(Constants.HTTPS_PREFIX + AffirmPlugins.get().invalidCheckoutRedirectUrl())) {
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
        this.callbacks.onWebViewError(new ConnectionException("Checkout status is in an invalid state."));
        return null;
    }
}

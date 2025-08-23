package com.affirm.android;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.webkit.CookieManager;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.affirm.android.AffirmWebChromeClient;
import com.affirm.android.AffirmWebViewClient;
import com.affirm.android.exception.ConnectionException;
import com.affirm.android.model.AffirmTrack;
import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import com.expedia.bookings.utils.Constants;
import com.google.gson.C19430h;
import com.google.gson.C19435m;
import com.google.gson.C19436n;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;

@SuppressLint({"ViewConstructor"})
/* loaded from: classes12.dex */
public class AffirmTrackView extends FrameLayout implements AffirmWebViewClient.WebViewClientCallbacks, AffirmWebChromeClient.Callbacks {
    private static final int DELAY_FINISH = 10000;
    private AffirmTrack affirmTrack;
    private AffirmTrackCallback affirmTrackCallback;
    private Handler handler;
    private AffirmWebView webView;

    public interface AffirmTrackCallback {
        void onFailed(AffirmTrackView affirmTrackView, String str);

        void onSuccess(AffirmTrackView affirmTrackView);
    }

    public AffirmTrackView(@NonNull Context context, @NonNull AffirmTrack affirmTrack, @NonNull AffirmTrackCallback affirmTrackCallback) {
        super(context, null, 0);
        this.handler = new Handler();
        this.affirmTrack = affirmTrack;
        this.affirmTrackCallback = affirmTrackCallback;
        setVisibility(8);
        initViews(context);
    }

    private C19435m buildOrderObject() {
        return new C19436n().m53979a(AffirmPlugins.get().gson().m53917x(this.affirmTrack.affirmTrackOrder())).m53956k();
    }

    private C19430h buildProductObject() {
        return new C19436n().m53979a(AffirmPlugins.get().gson().m53917x(this.affirmTrack.affirmTrackProducts())).m53955j();
    }

    private void initViews(Context context) {
        AffirmWebView affirmWebView = new AffirmWebView(context.getApplicationContext(), null);
        this.webView = affirmWebView;
        addView(affirmWebView);
    }

    private String initialHtml() throws IOException {
        InputStream inputStreamOpenRawResource = null;
        try {
            try {
                inputStreamOpenRawResource = getResources().openRawResource(C8555R.raw.affirm_track_order_confirmed);
                String inputStream = AffirmUtils.readInputStream(inputStreamOpenRawResource);
                AffirmUtils.closeInputStream(inputStreamOpenRawResource);
                String str = Constants.HTTPS_PREFIX + AffirmPlugins.get().jsUrl() + "/js/v2/affirm.js";
                HashMap map = new HashMap();
                map.put("API_KEY", AffirmPlugins.get().publicKey());
                map.put("JAVASCRIPT", str);
                map.put("LOCALE", AffirmPlugins.get().locale());
                map.put("COUNTRY_CODE", AffirmPlugins.get().countryCode());
                map.put("TRACK_ORDER_OBJECT", buildOrderObject().toString());
                map.put("TRACK_PRODUCT_OBJECT", buildProductObject().toString());
                return AffirmUtils.replacePlaceholders(inputStream, map);
            } catch (IOException e14) {
                throw new RuntimeException(e14);
            }
        } catch (Throwable th4) {
            AffirmUtils.closeInputStream(inputStreamOpenRawResource);
            throw th4;
        }
    }

    @Override // com.affirm.android.AffirmWebChromeClient.Callbacks
    public void chromeLoadCompleted() {
        AffirmLog.m34696v("AffirmTrackView has been loaded");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws IOException {
        super.onAttachedToWindow();
        AffirmLog.m34696v("AffirmTrackView attached to window");
        CookieManager.getInstance().setAcceptThirdPartyCookies(this.webView, true);
        AffirmUtils.debuggableWebView(getContext());
        this.webView.setWebViewClient(new TrackWebViewClient(this));
        this.webView.setWebChromeClient(new AffirmWebChromeClient(this));
        String strInitialHtml = initialHtml();
        this.webView.loadDataWithBaseURL(Constants.HTTPS_PREFIX + AffirmPlugins.get().promoUrl(), strInitialHtml, "text/html", "utf-8", null);
        this.handler.postDelayed(new Runnable() { // from class: com.affirm.android.AffirmTrackView.1
            @Override // java.lang.Runnable
            public void run() {
                AffirmTrackView.this.affirmTrackCallback.onSuccess(AffirmTrackView.this);
            }
        }, ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AffirmLog.m34696v("AffirmTrackView detached from window");
        this.webView.destroyWebView();
        this.webView = null;
        this.handler.removeCallbacksAndMessages(null);
    }

    @Override // com.affirm.android.AffirmWebViewClient.WebViewClientCallbacks
    public void onWebViewError(@NonNull ConnectionException connectionException) {
        this.affirmTrackCallback.onFailed(this, connectionException.toString());
    }
}

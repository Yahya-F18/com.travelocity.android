package p377kb;

import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import kotlin.jvm.internal.Reflection;
import p617tb.AbstractC72052b;

/* renamed from: kb.k */
/* loaded from: classes12.dex */
public final class C39030k extends WebViewClient {

    /* renamed from: a */
    public final /* synthetic */ C39035p f151320a;

    public C39030k(C39035p c39035p) {
        this.f151320a = c39035p;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        try {
            this.f151320a.f151336g.stopLoading();
            if (this.f151320a.f151336g.canGoBack()) {
                this.f151320a.f151336g.goBack();
            }
            this.f151320a.m116564d(webResourceError.getDescription().toString());
        } catch (Exception e14) {
            e14.printStackTrace();
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        String string = webResourceRequest.getUrl().toString();
        if (string.startsWith(CarSearchUrlQueryParams.SCHEME_HTTPS) && webView != null) {
            Reflection.m123839c(AbstractC72052b.class).mo123794y();
            AbstractC72052b.m224855a(string);
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }
}

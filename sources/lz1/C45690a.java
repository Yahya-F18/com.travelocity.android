package lz1;

import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kz1.InterfaceC42530a;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArkoseProtectWebView.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0017¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\tH\u0017¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\tH\u0017¢\u0006\u0004\b\u0010\u0010\rJ\u0019\u0010\u0011\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0017¢\u0006\u0004\b\u0011\u0010\u000bJ\u0019\u0010\u0012\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0017¢\u0006\u0004\b\u0012\u0010\u000bJ\u0019\u0010\u0013\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0017¢\u0006\u0004\b\u0013\u0010\u000bJ\u000f\u0010\u0014\u001a\u00020\tH\u0017¢\u0006\u0004\b\u0014\u0010\rJ\u000f\u0010\u0015\u001a\u00020\tH\u0017¢\u0006\u0004\b\u0015\u0010\rR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Llz1/a;", "Lkz1/a;", "arkoseEvents", "Landroid/webkit/WebView;", CarsTestingTags.WEB_VIEW, "<init>", "(Lkz1/a;Landroid/webkit/WebView;)V", "", ReqResponseLog.KEY_RESPONSE, "", "onCompleted", "(Ljava/lang/String;)V", "onReady", "()V", "onReset", "onHide", "onShow", "onError", "onFailed", "onResize", "onShown", "setInvisible", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkz1/a;", "b", "Landroid/webkit/WebView;", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lz1.a */
/* loaded from: classes18.dex */
public final class C45690a implements InterfaceC42530a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC42530a arkoseEvents;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final WebView webView;

    public C45690a(@NotNull InterfaceC42530a arkoseEvents, @NotNull WebView webView) {
        Intrinsics.checkNotNullParameter(arkoseEvents, "arkoseEvents");
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.arkoseEvents = arkoseEvents;
        this.webView = webView;
    }

    @Override // kz1.InterfaceC42530a
    @JavascriptInterface
    public void onCompleted(String response) {
        this.arkoseEvents.onCompleted(response);
    }

    @Override // kz1.InterfaceC42530a
    @JavascriptInterface
    public void onError(String response) {
        this.arkoseEvents.onError(response);
    }

    @Override // kz1.InterfaceC42530a
    @JavascriptInterface
    public void onFailed(String response) {
        this.arkoseEvents.onFailed(response);
    }

    @Override // kz1.InterfaceC42530a
    @JavascriptInterface
    public void onHide() {
        this.arkoseEvents.onHide();
    }

    @Override // kz1.InterfaceC42530a
    @JavascriptInterface
    public void onReady() {
        this.arkoseEvents.onReady();
        this.webView.setVisibility(0);
    }

    @Override // kz1.InterfaceC42530a
    @JavascriptInterface
    public void onReset() {
        this.arkoseEvents.onReset();
    }

    @Override // kz1.InterfaceC42530a
    @JavascriptInterface
    public void onResize(String response) {
        this.arkoseEvents.onResize(response);
    }

    @Override // kz1.InterfaceC42530a
    @JavascriptInterface
    public void onShow() {
        this.arkoseEvents.onShow();
    }

    @Override // kz1.InterfaceC42530a
    @JavascriptInterface
    public void onShown() {
        this.arkoseEvents.onShown();
    }

    @Override // kz1.InterfaceC42530a
    @JavascriptInterface
    public void setInvisible() {
        this.arkoseEvents.setInvisible();
    }
}

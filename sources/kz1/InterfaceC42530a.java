package kz1;

import android.webkit.JavascriptInterface;
import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;

/* compiled from: ArkoseEvents.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0004H'¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0004H'¢\u0006\u0004\b\u000b\u0010\bJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\f\u0010\u0006J\u0019\u0010\r\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\r\u0010\u0006J\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0004H'¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\u0004H'¢\u0006\u0004\b\u0010\u0010\b¨\u0006\u0011"}, m122960d2 = {"Lkz1/a;", "", "", ReqResponseLog.KEY_RESPONSE, "", "onCompleted", "(Ljava/lang/String;)V", "onReady", "()V", "onReset", "onHide", "onShow", "onError", "onFailed", "onResize", "onShown", "setInvisible", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kz1.a */
/* loaded from: classes18.dex */
public interface InterfaceC42530a {
    @JavascriptInterface
    void onCompleted(String response);

    @JavascriptInterface
    void onError(String response);

    @JavascriptInterface
    void onFailed(String response);

    @JavascriptInterface
    void onHide();

    @JavascriptInterface
    void onReady();

    @JavascriptInterface
    void onReset();

    @JavascriptInterface
    void onResize(String response);

    @JavascriptInterface
    void onShow();

    @JavascriptInterface
    void onShown();

    @JavascriptInterface
    void setInvisible();
}

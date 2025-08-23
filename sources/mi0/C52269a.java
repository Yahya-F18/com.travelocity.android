package mi0;

import android.webkit.JavascriptInterface;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.C19430h;
import if0.C34191f;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: DatadogEventBridge.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0012B+\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0011\u0010\u000fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lmi0/a;", "", "Lmi0/d;", "", "webViewEventConsumer", "", "allowedHosts", "privacyLevel", "<init>", "(Lmi0/d;Ljava/util/List;Ljava/lang/String;)V", "event", "", "send", "(Ljava/lang/String;)V", "getAllowedWebViewHosts", "()Ljava/lang/String;", "getPrivacyLevel", "getCapabilities", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmi0/d;", "getWebViewEventConsumer$dd_sdk_android_webview_release", "()Lmi0/d;", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "dd-sdk-android-webview_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mi0.a */
/* loaded from: classes17.dex */
public final class C52269a {

    /* renamed from: e */
    @NotNull
    public static final C19430h f209253e;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC52272d<String> webViewEventConsumer;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<String> allowedHosts;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String privacyLevel;

    static {
        C19430h c19430h = new C19430h();
        c19430h.m53952w("records");
        f209253e = c19430h;
    }

    public C52269a(@NotNull InterfaceC52272d<String> webViewEventConsumer, @NotNull List<String> allowedHosts, @NotNull String privacyLevel) {
        Intrinsics.checkNotNullParameter(webViewEventConsumer, "webViewEventConsumer");
        Intrinsics.checkNotNullParameter(allowedHosts, "allowedHosts");
        Intrinsics.checkNotNullParameter(privacyLevel, "privacyLevel");
        this.webViewEventConsumer = webViewEventConsumer;
        this.allowedHosts = allowedHosts;
        this.privacyLevel = privacyLevel;
    }

    @JavascriptInterface
    @NotNull
    public final String getAllowedWebViewHosts() {
        C19430h c19430h = new C19430h();
        Iterator<T> it = new C34191f().m101895a(this.allowedHosts, "WebView").iterator();
        while (it.hasNext()) {
            c19430h.m53952w((String) it.next());
        }
        String string = c19430h.toString();
        Intrinsics.checkNotNullExpressionValue(string, "origins.toString()");
        return string;
    }

    @JavascriptInterface
    @NotNull
    public final String getCapabilities() {
        String string = f209253e.toString();
        Intrinsics.checkNotNullExpressionValue(string, "capabilities.toString()");
        return string;
    }

    @JavascriptInterface
    @NotNull
    public final String getPrivacyLevel() {
        return this.privacyLevel;
    }

    @JavascriptInterface
    public final void send(@NotNull String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.webViewEventConsumer.mo164381a(event);
    }
}

package li0;

import af0.C0755b;
import android.webkit.WebView;
import bf0.InterfaceC6448a;
import bf0.InterfaceC6449b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.C19435m;
import df0.InterfaceC21724d;
import df0.InterfaceC21725e;
import df0.InterfaceC21726f;
import ff0.C27080e;
import ff0.InterfaceC27076a;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import mi0.C52269a;
import mi0.C52270b;
import mi0.C52271c;
import mi0.InterfaceC52272d;
import ni0.C55163a;
import ni0.C55164b;
import oi0.C57524a;
import oi0.C57525b;
import oi0.C57526c;
import org.jetbrains.annotations.NotNull;
import pi0.C60259a;
import pi0.C60260b;
import pi0.C60261c;
import pi0.C60262d;
import pi0.C60263e;
import qi0.C62434b;
import qi0.InterfaceC62433a;

/* compiled from: WebViewTracking.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0003\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0012\u001a\u00020\u00072\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J/\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u001d2\u0006\u0010\f\u001a\u00020\u001b2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\f\u001a\u00020\u001bH\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\f\u001a\u00020\u001bH\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\f\u001a\u00020\u001bH\u0002¢\u0006\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lli0/a;", "", "<init>", "()V", "Landroid/webkit/WebView;", CarsTestingTags.WEB_VIEW, "", "", "allowedHosts", "", "logsSampleRate", "Lbf0/b;", "sdkCore", "", "b", "(Landroid/webkit/WebView;Ljava/util/List;FLbf0/b;)V", "", "featureContext", "g", "(Ljava/util/Map;)Ljava/lang/String;", "imagePrivacy", "touchPrivacy", "textAndInputPrivacy", "", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", "d", "Ldf0/e;", "webViewId", "Lmi0/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ldf0/e;FLjava/lang/String;)Lmi0/d;", "Lpi0/e;", "i", "(Ldf0/e;)Lpi0/e;", "Loi0/c;", "h", "(Ldf0/e;)Loi0/c;", "Lni0/b;", PhoneLaunchActivity.TAG, "(Ldf0/e;)Lni0/b;", "dd-sdk-android-webview_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: li0.a */
/* loaded from: classes17.dex */
public final class C44030a {

    /* renamed from: a */
    @NotNull
    public static final C44030a f176621a = new C44030a();

    /* compiled from: WebViewTracking.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: li0.a$a */
    public static final class a extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final a f176622d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "You are trying to enable the WebViewtracking but the java script capability was not enabled for the given WebView.";
        }
    }

    /* compiled from: WebViewTracking.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: li0.a$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f176623d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Logs feature is not registered, will ignore Log events from WebView.";
        }
    }

    /* compiled from: WebViewTracking.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: li0.a$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final c f176624d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Session replay feature is not registered, will ignore replay records from WebView.";
        }
    }

    /* compiled from: WebViewTracking.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: li0.a$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final d f176625d = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "RUM feature is not registered, will ignore RUM events from WebView.";
        }
    }

    @JvmStatic
    @JvmOverloads
    /* renamed from: b */
    public static final void m138428b(@NotNull WebView webView, @NotNull List<String> allowedHosts, float logsSampleRate, @NotNull InterfaceC6449b sdkCore) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(allowedHosts, "allowedHosts");
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        if (!webView.getSettings().getJavaScriptEnabled()) {
            InterfaceC6448a.b.m28025a(((InterfaceC21725e) sdkCore).getInternalLogger(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, a.f176622d, null, false, null, 56, null);
        }
        InterfaceC21725e interfaceC21725e = (InterfaceC21725e) sdkCore;
        Map<String, ? extends Object> mapMo63810a = interfaceC21725e.mo63810a("session-replay");
        C44030a c44030a = f176621a;
        webView.addJavascriptInterface(new C52269a(c44030a.m138430a(interfaceC21725e, logsSampleRate, String.valueOf(System.identityHashCode(webView))), allowedHosts, c44030a.m138434g(mapMo63810a)), "DatadogEventBridge");
    }

    /* renamed from: c */
    public static /* synthetic */ void m138429c(WebView webView, List list, float f14, InterfaceC6449b interfaceC6449b, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            f14 = 100.0f;
        }
        if ((i14 & 8) != 0) {
            interfaceC6449b = C0755b.m2488b(null, 1, null);
        }
        m138428b(webView, list, f14, interfaceC6449b);
    }

    /* renamed from: a */
    public final InterfaceC52272d<String> m138430a(InterfaceC21725e sdkCore, float logsSampleRate, String webViewId) {
        InterfaceC62433a c62434b;
        InterfaceC27076a<C19435m> c27080e;
        InterfaceC52272d c52271c;
        InterfaceC27076a<C19435m> c27080e2;
        InterfaceC27076a<C19435m> c27080e3;
        C60263e c60263eM138436i = m138436i(sdkCore);
        C55164b c55164bM138433f = m138433f(sdkCore);
        C57526c c57526cM138435h = m138435h(sdkCore);
        if (c55164bM138433f == null && c60263eM138436i == null) {
            return new C52271c();
        }
        C60259a c60259a = new C60259a(sdkCore.getInternalLogger());
        C60261c c60261c = new C60261c(sdkCore.getInternalLogger());
        if (c60263eM138436i == null || (c62434b = c60263eM138436i.getNativeRumViewsCache()) == null) {
            c62434b = new C62434b();
        }
        if (c60263eM138436i == null || (c27080e = c60263eM138436i.m188163f()) == null) {
            c27080e = new C27080e<>();
        }
        C60260b c60260b = new C60260b(sdkCore, c27080e, c60259a, new C60262d(c62434b), c60261c);
        if (webViewId != null) {
            if (c57526cM138435h == null || (c27080e3 = c57526cM138435h.m179706e()) == null) {
                c27080e3 = new C27080e<>();
            }
            c52271c = new C57524a(sdkCore, c27080e3, c60261c, new C57525b(webViewId, c60259a));
        } else {
            c52271c = new C52271c();
        }
        if (c55164bM138433f == null || (c27080e2 = c55164bM138433f.m171695e()) == null) {
            c27080e2 = new C27080e<>();
        }
        return new C52270b(c60260b, c52271c, new C55163a(sdkCore, c27080e2, c60261c, logsSampleRate), sdkCore.getInternalLogger());
    }

    /* renamed from: d */
    public final boolean m138431d(String imagePrivacy, String touchPrivacy, String textAndInputPrivacy) {
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = touchPrivacy.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!Intrinsics.m123810e(lowerCase, "show")) {
            return false;
        }
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase2 = imagePrivacy.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        if (!Intrinsics.m123810e(lowerCase2, "mask_none")) {
            return false;
        }
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase3 = textAndInputPrivacy.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        return Intrinsics.m123810e(lowerCase3, "mask_all_inputs");
    }

    /* renamed from: e */
    public final boolean m138432e(String imagePrivacy, String touchPrivacy, String textAndInputPrivacy) {
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = touchPrivacy.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!Intrinsics.m123810e(lowerCase, "show")) {
            return false;
        }
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase2 = imagePrivacy.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        if (!Intrinsics.m123810e(lowerCase2, "mask_none")) {
            return false;
        }
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase3 = textAndInputPrivacy.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        return Intrinsics.m123810e(lowerCase3, "mask_sensitive_inputs");
    }

    /* renamed from: f */
    public final C55164b m138433f(InterfaceC21725e sdkCore) {
        InterfaceC21724d feature = sdkCore.getFeature("web-logs");
        InterfaceC21726f interfaceC21726f = feature != null ? (InterfaceC21726f) feature.mo63806b() : null;
        C55164b c55164b = interfaceC21726f instanceof C55164b ? (C55164b) interfaceC21726f : null;
        if (c55164b != null) {
            return c55164b;
        }
        InterfaceC21724d feature2 = sdkCore.getFeature("logs");
        InterfaceC21726f interfaceC21726f2 = feature2 != null ? (InterfaceC21726f) feature2.mo63806b() : null;
        if (interfaceC21726f2 == null) {
            InterfaceC6448a.b.m28025a(sdkCore.getInternalLogger(), InterfaceC6448a.c.INFO, InterfaceC6448a.d.USER, b.f176623d, null, false, null, 56, null);
            return null;
        }
        C55164b c55164b2 = new C55164b(sdkCore, interfaceC21726f2.getRequestFactory());
        sdkCore.mo63817p(c55164b2);
        return c55164b2;
    }

    /* renamed from: g */
    public final String m138434g(Map<String, ? extends Object> featureContext) {
        Object obj = featureContext.get("session_replay_image_privacy");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "mask_all";
        }
        Object obj2 = featureContext.get("session_replay_touch_privacy");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (str2 == null) {
            str2 = "hide";
        }
        Object obj3 = featureContext.get("session_replay_text_and_input_privacy");
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        String str4 = str3 != null ? str3 : "mask_all";
        return m138432e(str, str2, str4) ? "allow" : m138431d(str, str2, str4) ? "mask_user_input" : "mask";
    }

    /* renamed from: h */
    public final C57526c m138435h(InterfaceC21725e sdkCore) {
        InterfaceC21724d feature = sdkCore.getFeature("web-replay");
        InterfaceC21726f interfaceC21726f = feature != null ? (InterfaceC21726f) feature.mo63806b() : null;
        C57526c c57526c = interfaceC21726f instanceof C57526c ? (C57526c) interfaceC21726f : null;
        if (c57526c != null) {
            return c57526c;
        }
        InterfaceC21724d feature2 = sdkCore.getFeature("session-replay");
        InterfaceC21726f interfaceC21726f2 = feature2 != null ? (InterfaceC21726f) feature2.mo63806b() : null;
        if (interfaceC21726f2 == null) {
            InterfaceC6448a.b.m28025a(sdkCore.getInternalLogger(), InterfaceC6448a.c.INFO, InterfaceC6448a.d.USER, c.f176624d, null, false, null, 56, null);
            return null;
        }
        C57526c c57526c2 = new C57526c(sdkCore, interfaceC21726f2.getRequestFactory());
        sdkCore.mo63817p(c57526c2);
        return c57526c2;
    }

    /* renamed from: i */
    public final C60263e m138436i(InterfaceC21725e sdkCore) {
        InterfaceC21724d feature = sdkCore.getFeature("web-rum");
        InterfaceC21726f interfaceC21726f = feature != null ? (InterfaceC21726f) feature.mo63806b() : null;
        C60263e c60263e = interfaceC21726f instanceof C60263e ? (C60263e) interfaceC21726f : null;
        if (c60263e != null) {
            return c60263e;
        }
        InterfaceC21724d feature2 = sdkCore.getFeature("rum");
        InterfaceC21726f interfaceC21726f2 = feature2 != null ? (InterfaceC21726f) feature2.mo63806b() : null;
        if (interfaceC21726f2 == null) {
            InterfaceC6448a.b.m28025a(sdkCore.getInternalLogger(), InterfaceC6448a.c.INFO, InterfaceC6448a.d.USER, d.f176625d, null, false, null, 56, null);
            return null;
        }
        C60263e c60263e2 = new C60263e(sdkCore, interfaceC21726f2.getRequestFactory(), null, 4, null);
        sdkCore.mo63817p(c60263e2);
        return c60263e2;
    }
}

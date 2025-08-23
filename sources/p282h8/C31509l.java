package p282h8;

import androidx.annotation.NonNull;
import androidx.webkit.C4874e;
import androidx.webkit.C4875f;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Pattern;
import p282h8.AbstractC31498a;
import p282h8.AbstractC31507j;

/* compiled from: WebViewFeatureInternal.java */
/* renamed from: h8.l */
/* loaded from: classes12.dex */
public class C31509l {

    /* renamed from: a */
    public static final AbstractC31498a.b f118123a = new AbstractC31498a.b("VISUAL_STATE_CALLBACK", "VISUAL_STATE_CALLBACK");

    /* renamed from: b */
    public static final AbstractC31498a.b f118125b = new AbstractC31498a.b("OFF_SCREEN_PRERASTER", "OFF_SCREEN_PRERASTER");

    /* renamed from: c */
    public static final AbstractC31498a.e f118127c = new AbstractC31498a.e("SAFE_BROWSING_ENABLE", "SAFE_BROWSING_ENABLE");

    /* renamed from: d */
    public static final AbstractC31498a.c f118129d = new AbstractC31498a.c("DISABLED_ACTION_MODE_MENU_ITEMS", "DISABLED_ACTION_MODE_MENU_ITEMS");

    /* renamed from: e */
    public static final AbstractC31498a.f f118131e = new AbstractC31498a.f("START_SAFE_BROWSING", "START_SAFE_BROWSING");

    /* renamed from: f */
    @Deprecated
    public static final AbstractC31498a.f f118133f = new AbstractC31498a.f("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_WHITELIST");

    /* renamed from: g */
    @Deprecated
    public static final AbstractC31498a.f f118135g = new AbstractC31498a.f("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_ALLOWLIST");

    /* renamed from: h */
    public static final AbstractC31498a.f f118137h = new AbstractC31498a.f("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_WHITELIST");

    /* renamed from: i */
    public static final AbstractC31498a.f f118139i = new AbstractC31498a.f("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_ALLOWLIST");

    /* renamed from: j */
    public static final AbstractC31498a.f f118141j = new AbstractC31498a.f("SAFE_BROWSING_PRIVACY_POLICY_URL", "SAFE_BROWSING_PRIVACY_POLICY_URL");

    /* renamed from: k */
    public static final AbstractC31498a.c f118142k = new AbstractC31498a.c("SERVICE_WORKER_BASIC_USAGE", "SERVICE_WORKER_BASIC_USAGE");

    /* renamed from: l */
    public static final AbstractC31498a.c f118143l = new AbstractC31498a.c("SERVICE_WORKER_CACHE_MODE", "SERVICE_WORKER_CACHE_MODE");

    /* renamed from: m */
    public static final AbstractC31498a.c f118144m = new AbstractC31498a.c("SERVICE_WORKER_CONTENT_ACCESS", "SERVICE_WORKER_CONTENT_ACCESS");

    /* renamed from: n */
    public static final AbstractC31498a.c f118145n = new AbstractC31498a.c("SERVICE_WORKER_FILE_ACCESS", "SERVICE_WORKER_FILE_ACCESS");

    /* renamed from: o */
    public static final AbstractC31498a.c f118146o = new AbstractC31498a.c("SERVICE_WORKER_BLOCK_NETWORK_LOADS", "SERVICE_WORKER_BLOCK_NETWORK_LOADS");

    /* renamed from: p */
    public static final AbstractC31498a.c f118147p = new AbstractC31498a.c("SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST", "SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST");

    /* renamed from: q */
    public static final AbstractC31498a.b f118148q = new AbstractC31498a.b("RECEIVE_WEB_RESOURCE_ERROR", "RECEIVE_WEB_RESOURCE_ERROR");

    /* renamed from: r */
    public static final AbstractC31498a.b f118149r = new AbstractC31498a.b("RECEIVE_HTTP_ERROR", "RECEIVE_HTTP_ERROR");

    /* renamed from: s */
    public static final AbstractC31498a.c f118150s = new AbstractC31498a.c("SHOULD_OVERRIDE_WITH_REDIRECTS", "SHOULD_OVERRIDE_WITH_REDIRECTS");

    /* renamed from: t */
    public static final AbstractC31498a.f f118151t = new AbstractC31498a.f("SAFE_BROWSING_HIT", "SAFE_BROWSING_HIT");

    /* renamed from: u */
    public static final AbstractC31498a.c f118152u = new AbstractC31498a.c("WEB_RESOURCE_REQUEST_IS_REDIRECT", "WEB_RESOURCE_REQUEST_IS_REDIRECT");

    /* renamed from: v */
    public static final AbstractC31498a.b f118153v = new AbstractC31498a.b("WEB_RESOURCE_ERROR_GET_DESCRIPTION", "WEB_RESOURCE_ERROR_GET_DESCRIPTION");

    /* renamed from: w */
    public static final AbstractC31498a.b f118154w = new AbstractC31498a.b("WEB_RESOURCE_ERROR_GET_CODE", "WEB_RESOURCE_ERROR_GET_CODE");

    /* renamed from: x */
    public static final AbstractC31498a.f f118155x = new AbstractC31498a.f("SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY", "SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY");

    /* renamed from: y */
    public static final AbstractC31498a.f f118156y = new AbstractC31498a.f("SAFE_BROWSING_RESPONSE_PROCEED", "SAFE_BROWSING_RESPONSE_PROCEED");

    /* renamed from: z */
    public static final AbstractC31498a.f f118157z = new AbstractC31498a.f("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL", "SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL");

    /* renamed from: A */
    public static final AbstractC31498a.b f118097A = new AbstractC31498a.b("WEB_MESSAGE_PORT_POST_MESSAGE", "WEB_MESSAGE_PORT_POST_MESSAGE");

    /* renamed from: B */
    public static final AbstractC31498a.b f118098B = new AbstractC31498a.b("WEB_MESSAGE_PORT_CLOSE", "WEB_MESSAGE_PORT_CLOSE");

    /* renamed from: C */
    public static final AbstractC31498a.d f118099C = new AbstractC31498a.d("WEB_MESSAGE_ARRAY_BUFFER", "WEB_MESSAGE_ARRAY_BUFFER");

    /* renamed from: D */
    public static final AbstractC31498a.b f118100D = new AbstractC31498a.b("WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK", "WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK");

    /* renamed from: E */
    public static final AbstractC31498a.b f118101E = new AbstractC31498a.b("CREATE_WEB_MESSAGE_CHANNEL", "CREATE_WEB_MESSAGE_CHANNEL");

    /* renamed from: F */
    public static final AbstractC31498a.b f118102F = new AbstractC31498a.b("POST_WEB_MESSAGE", "POST_WEB_MESSAGE");

    /* renamed from: G */
    public static final AbstractC31498a.b f118103G = new AbstractC31498a.b("WEB_MESSAGE_CALLBACK_ON_MESSAGE", "WEB_MESSAGE_CALLBACK_ON_MESSAGE");

    /* renamed from: H */
    public static final AbstractC31498a.e f118104H = new AbstractC31498a.e("GET_WEB_VIEW_CLIENT", "GET_WEB_VIEW_CLIENT");

    /* renamed from: I */
    public static final AbstractC31498a.e f118105I = new AbstractC31498a.e("GET_WEB_CHROME_CLIENT", "GET_WEB_CHROME_CLIENT");

    /* renamed from: J */
    public static final AbstractC31498a.h f118106J = new AbstractC31498a.h("GET_WEB_VIEW_RENDERER", "GET_WEB_VIEW_RENDERER");

    /* renamed from: K */
    public static final AbstractC31498a.h f118107K = new AbstractC31498a.h("WEB_VIEW_RENDERER_TERMINATE", "WEB_VIEW_RENDERER_TERMINATE");

    /* renamed from: L */
    public static final AbstractC31498a.g f118108L = new AbstractC31498a.g("TRACING_CONTROLLER_BASIC_USAGE", "TRACING_CONTROLLER_BASIC_USAGE");

    /* renamed from: M */
    public static final AbstractC31507j.b f118109M = new AbstractC31507j.b("STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX", "STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX");

    /* renamed from: N */
    public static final AbstractC31507j.a f118110N = new AbstractC31507j.a("STARTUP_FEATURE_SET_DIRECTORY_BASE_PATHS", "STARTUP_FEATURE_SET_DIRECTORY_BASE_PATH");

    /* renamed from: O */
    public static final AbstractC31498a.h f118111O = new AbstractC31498a.h("WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE", "WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE");

    /* renamed from: P */
    public static final AbstractC31498a.i f118112P = new a("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");

    /* renamed from: Q */
    public static final AbstractC31498a.d f118113Q = new AbstractC31498a.d("PROXY_OVERRIDE", "PROXY_OVERRIDE:3");

    /* renamed from: R */
    public static final AbstractC31498a.d f118114R = new AbstractC31498a.d("MULTI_PROCESS", "MULTI_PROCESS_QUERY");

    /* renamed from: S */
    public static final AbstractC31498a.h f118115S = new AbstractC31498a.h("FORCE_DARK", "FORCE_DARK");

    /* renamed from: T */
    public static final AbstractC31498a.d f118116T = new AbstractC31498a.d("FORCE_DARK_STRATEGY", "FORCE_DARK_BEHAVIOR");

    /* renamed from: U */
    public static final AbstractC31498a.d f118117U = new AbstractC31498a.d("WEB_MESSAGE_LISTENER", "WEB_MESSAGE_LISTENER");

    /* renamed from: V */
    public static final AbstractC31498a.d f118118V = new AbstractC31498a.d("DOCUMENT_START_SCRIPT", "DOCUMENT_START_SCRIPT:1");

    /* renamed from: W */
    public static final AbstractC31498a.d f118119W = new AbstractC31498a.d("PROXY_OVERRIDE_REVERSE_BYPASS", "PROXY_OVERRIDE_REVERSE_BYPASS");

    /* renamed from: X */
    public static final AbstractC31498a.d f118120X = new AbstractC31498a.d("GET_VARIATIONS_HEADER", "GET_VARIATIONS_HEADER");

    /* renamed from: Y */
    public static final AbstractC31498a.d f118121Y = new AbstractC31498a.d("ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY", "ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY");

    /* renamed from: Z */
    public static final AbstractC31498a.d f118122Z = new AbstractC31498a.d("GET_COOKIE_INFO", "GET_COOKIE_INFO");

    /* renamed from: a0 */
    public static final AbstractC31498a.d f118124a0 = new AbstractC31498a.d("REQUESTED_WITH_HEADER_ALLOW_LIST", "REQUESTED_WITH_HEADER_ALLOW_LIST");

    /* renamed from: b0 */
    public static final AbstractC31498a.d f118126b0 = new AbstractC31498a.d("USER_AGENT_METADATA", "USER_AGENT_METADATA");

    /* renamed from: c0 */
    public static final AbstractC31498a.d f118128c0 = new b("MULTI_PROFILE", "MULTI_PROFILE");

    /* renamed from: d0 */
    public static final AbstractC31498a.d f118130d0 = new AbstractC31498a.d("ATTRIBUTION_REGISTRATION_BEHAVIOR", "ATTRIBUTION_BEHAVIOR");

    /* renamed from: e0 */
    public static final AbstractC31498a.d f118132e0 = new AbstractC31498a.d("WEBVIEW_MEDIA_INTEGRITY_API_STATUS", "WEBVIEW_INTEGRITY_API_STATUS");

    /* renamed from: f0 */
    public static final AbstractC31498a.d f118134f0 = new AbstractC31498a.d("MUTE_AUDIO", "MUTE_AUDIO");

    /* renamed from: g0 */
    public static final AbstractC31498a.d f118136g0 = new AbstractC31498a.d("WEB_AUTHENTICATION", "WEB_AUTHENTICATION");

    /* renamed from: h0 */
    public static final AbstractC31498a.d f118138h0 = new AbstractC31498a.d("SPECULATIVE_LOADING_STATUS", "SPECULATIVE_LOADING");

    /* renamed from: i0 */
    public static final AbstractC31498a.d f118140i0 = new AbstractC31498a.d("BACK_FORWARD_CACHE", "BACK_FORWARD_CACHE");

    /* compiled from: WebViewFeatureInternal.java */
    /* renamed from: h8.l$a */
    public class a extends AbstractC31498a.i {

        /* renamed from: d */
        public final Pattern f118158d;

        public a(String str, String str2) {
            super(str, str2);
            this.f118158d = Pattern.compile("\\A\\d+");
        }

        @Override // p282h8.AbstractC31498a
        /* renamed from: c */
        public boolean mo93692c() {
            return super.mo93692c();
        }
    }

    /* compiled from: WebViewFeatureInternal.java */
    /* renamed from: h8.l$b */
    public class b extends AbstractC31498a.d {
        public b(String str, String str2) {
            super(str, str2);
        }

        @Override // p282h8.AbstractC31498a
        /* renamed from: c */
        public boolean mo93692c() {
            if (super.mo93692c() && C4875f.m23268a("MULTI_PROCESS")) {
                return C4874e.m23266g();
            }
            return false;
        }
    }

    @NonNull
    /* renamed from: a */
    public static UnsupportedOperationException m93701a() {
        return new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
    }

    /* renamed from: b */
    public static boolean m93702b(@NonNull String str) {
        return m93703c(str, AbstractC31498a.m93689d());
    }

    /* renamed from: c */
    public static <T extends InterfaceC31502e> boolean m93703c(@NonNull String str, @NonNull Collection<T> collection) {
        HashSet hashSet = new HashSet();
        for (T t14 : collection) {
            if (t14.mo93690a().equals(str)) {
                hashSet.add(t14);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException("Unknown feature " + str);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((InterfaceC31502e) it.next()).isSupported()) {
                return true;
            }
        }
        return false;
    }
}

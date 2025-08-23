package com.quantummetric.instrument.internal;

import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.expedia.bookings.utils.Constants;
import com.quantummetric.instrument.QuantumMetric;
import com.quantummetric.instrument.SessionCookieOnChangeListener;
import com.quantummetric.instrument.internal.C19916al;
import com.quantummetric.instrument.internal.C20043s;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.lang.ref.WeakReference;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.t */
/* loaded from: classes11.dex */
public final class C20044t {

    /* renamed from: a */
    public static String f68039a = null;

    /* renamed from: b */
    public static boolean f68040b = true;

    /* renamed from: g */
    private static boolean f68045g;

    /* renamed from: i */
    private static boolean f68047i;

    /* renamed from: k */
    private static int f68049k;

    /* renamed from: o */
    private static String f68053o;

    /* renamed from: p */
    private static String f68054p;

    /* renamed from: q */
    private static String f68055q;

    /* renamed from: B */
    private final AnonymousClass2 f68056B;

    /* renamed from: r */
    private final C19985cy f68057r;

    /* renamed from: t */
    private c f68059t;

    /* renamed from: u */
    private final WeakReference<WebView> f68060u;

    /* renamed from: v */
    private a f68061v;

    /* renamed from: x */
    private boolean f68063x;

    /* renamed from: y */
    private boolean f68064y;

    /* renamed from: z */
    private boolean f68065z;

    /* renamed from: c */
    static ConcurrentHashMap<Integer, C20044t> f68041c = new ConcurrentHashMap<>();

    /* renamed from: d */
    private static final List<String> f68042d = new ArrayList();

    /* renamed from: e */
    private static final Set<String> f68043e = new HashSet();

    /* renamed from: f */
    private static boolean f68044f = true;

    /* renamed from: h */
    private static int f68046h = Constants.LX_LAST_PAGE_INDEX;

    /* renamed from: j */
    private static boolean f68048j = true;

    /* renamed from: l */
    private static boolean f68050l = true;

    /* renamed from: m */
    private static boolean f68051m = true;

    /* renamed from: n */
    private static boolean f68052n = false;

    /* renamed from: A */
    private static String f68038A = "if (window.location.href !== 'about:blank'){(function() {var doc = window.document.documentElement; function callback() { var head = doc.querySelector('head'); console.log(head.querySelectorAll('*')); if (!doc.querySelector('#qtm-webview-instrumentation')) { var qtm = document.createElement('script'); qtm.type = 'text/javascript'; qtm.defer = true; qtm.src = '%1$s'; qtm.async = 1; qtm.id = 'qtm-webview-instrumentation';  head.appendChild(qtm); console.log('Injected qtm-webview-instrumentation'); } } if (window.document.readyState == 'complete') { callback(); } else {let counter=0;const intervalId=setInterval(()=>{'complete'==window.document.readyState&&(callback(),clearInterval(intervalId)),6==++counter&&clearInterval(intervalId)},1e3);} })();window['QMFrameId']='%2$s';%3$swindow.QMFrameId;}";

    /* renamed from: s */
    private String f68058s = "";

    /* renamed from: w */
    private int f68062w = 0;

    /* renamed from: com.quantummetric.instrument.internal.t$10, reason: invalid class name */
    public class AnonymousClass10 implements Runnable {

        /* renamed from: a */
        boolean f68066a;

        /* renamed from: b */
        final /* synthetic */ WebView f68067b;

        /* renamed from: c */
        final /* synthetic */ String f68068c;

        public AnonymousClass10(WebView webView, String str) {
            this.f68067b = webView;
            this.f68068c = str;
        }

        @Override // java.lang.Runnable
        public final void run() throws InterruptedException {
            for (int i14 = 0; i14 < 13; i14++) {
                try {
                    if (this.f68066a) {
                        return;
                    }
                    C19911ag.m56200c(new Runnable() { // from class: com.quantummetric.instrument.internal.t.10.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (AnonymousClass10.this.f68067b.getProgress() < 100) {
                                AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                                if (!anonymousClass10.f68066a) {
                                    anonymousClass10.f68067b.evaluateJavascript("window['QMFrameId']='" + AnonymousClass10.this.f68068c + "';", null);
                                }
                            }
                            if (AnonymousClass10.this.f68067b.getProgress() == 100) {
                                AnonymousClass10.this.f68066a = true;
                            }
                        }
                    });
                    Thread.sleep(300L);
                } catch (Exception unused) {
                    return;
                }
            }
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.t$2, reason: invalid class name */
    public class AnonymousClass2 extends SessionCookieOnChangeListener {
        public AnonymousClass2() {
        }

        @Override // com.quantummetric.instrument.SessionCookieOnChangeListener
        public final void onChange(String str, String str2) {
            final WebView webView = (WebView) C20044t.this.f68060u.get();
            if (webView != null) {
                if (C20044t.f68050l) {
                    if (C20044t.this.f68064y) {
                        C20044t.m57474j(C20044t.this);
                        C20044t.this.f68064y = false;
                    } else {
                        C20044t.m57476l(C20044t.this);
                    }
                }
                if (C20044t.this.f68065z && C20044t.m57465g(webView)) {
                    C19911ag.m56200c(new Runnable() { // from class: com.quantummetric.instrument.internal.m0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f67948d.m57482a(webView);
                        }
                    });
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m57482a(WebView webView) {
            C20044t.m57429a(C20044t.this, webView);
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.t$a */
    public interface a {
        void onLoad();
    }

    /* renamed from: com.quantummetric.instrument.internal.t$b */
    public class b {
        public b() {
        }

        @JavascriptInterface
        public final void onBeforeUnload() {
            C19911ag.m56200c(new Runnable() { // from class: com.quantummetric.instrument.internal.t.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    WebView webView = (WebView) C20044t.this.f68060u.get();
                    if (webView != null) {
                        C20044t c20044t = C20044t.this;
                        boolean zM57452d = C20044t.m57452d(webView.getUrl());
                        C20044t c20044t2 = C20044t.this;
                        if (zM57452d) {
                            C20044t.m57460f(c20044t2);
                        } else {
                            C20044t.m57430a(c20044t2, true);
                        }
                    }
                }
            });
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.t$c */
    public class c extends Thread {

        /* renamed from: a */
        private final AtomicBoolean f68087a = new AtomicBoolean(true);

        /* renamed from: b */
        private final AtomicBoolean f68088b = new AtomicBoolean(false);

        /* renamed from: c */
        private final C19931b f68089c;

        public c(C19931b c19931b) {
            this.f68089c = c19931b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public /* synthetic */ void m57485b() {
            WebView webView = (WebView) C20044t.this.f68060u.get();
            if (this.f68088b.get()) {
                return;
            }
            boolean zM57451d = C20044t.m57451d(webView);
            this.f68088b.set(zM57451d);
            if (zM57451d || C20044t.this.f68058s.equals(webView.getUrl())) {
                return;
            }
            C20044t.m57430a(C20044t.this, true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() throws InterruptedException {
            while (this.f68087a.get() && C20044t.this.f68060u.get() != null && !C20014dz.m57169b() && this.f68089c.m56449a() && !this.f68088b.get()) {
                try {
                    C19911ag.m56200c(new Runnable() { // from class: com.quantummetric.instrument.internal.n0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f67968d.m57485b();
                        }
                    });
                    Thread.sleep(C20044t.f68046h);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                } catch (Exception unused2) {
                }
            }
            this.f68087a.set(false);
        }

        /* renamed from: a */
        public final void m57486a() {
            this.f68087a.set(false);
            interrupt();
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.t$d */
    public class d {
        public d() {
        }

        @JavascriptInterface
        public final String sync() {
            try {
                return C20044t.m57462f() ? C20044t.this.m57473j() : "false";
            } catch (Exception unused) {
                return "false";
            }
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.t$e */
    public class e {
        public e() {
        }

        @JavascriptInterface
        public final void postMessage(String str) {
            try {
                if (C20044t.m57462f()) {
                    C20044t.m57474j(C20044t.this);
                } else {
                    C20044t.this.f68064y = true;
                    QuantumMetric.addSessionCookieOnChangeListener(C20044t.this.f68056B);
                }
            } catch (Exception unused) {
            }
        }
    }

    private C20044t(WebView webView) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        this.f68056B = anonymousClass2;
        this.f68057r = C19985cy.m56806a();
        this.f68060u = new WeakReference<>(webView);
        if (webView != null) {
            if (f68048j) {
                webView.addJavascriptInterface(new b(), "QM");
            }
            if (f68050l) {
                webView.addJavascriptInterface(new d(), "QMSDK");
                webView.addJavascriptInterface(new e(), "QMSDKv4");
                if (webView.getUrl() != null && webView.getProgress() == 100) {
                    QuantumMetric.addSessionCookieOnChangeListener(anonymousClass2);
                }
            }
            if (f68045g) {
                CookieManager.setAcceptFileSchemeCookies(true);
            }
            if (f68044f && !webView.getSettings().getJavaScriptEnabled()) {
                webView.getSettings().setJavaScriptEnabled(true);
            } else {
                if (f68044f) {
                    return;
                }
                webView.getSettings().getJavaScriptEnabled();
            }
        }
    }

    /* renamed from: a */
    public static C20044t m57425a(WebView webView) {
        if (webView == null) {
            return null;
        }
        C20044t c20044t = f68041c.get(Integer.valueOf(webView.hashCode()));
        if (c20044t != null) {
            return c20044t;
        }
        C20044t c20044t2 = new C20044t(webView);
        f68041c.put(Integer.valueOf(webView.hashCode()), c20044t2);
        return c20044t2;
    }

    /* renamed from: b */
    public static C20044t m57435b(WebView webView) {
        if (webView != null) {
            return f68041c.get(Integer.valueOf(webView.hashCode()));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public String m57473j() throws JSONException {
        try {
            WebView webView = this.f68060u.get();
            if (webView == null) {
                return "";
            }
            String str = C19971ck.f67141a;
            return new JSONObject().put("sessionId", C19998dj.f67551a).put("userId", C19998dj.f67552b).put("frameId", C19989da.m56866b(webView)).put("config", new JSONObject().put("reportURL", str).put("syncURL", C19971ck.f67142b)).toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    /* renamed from: l */
    public static /* synthetic */ void m57476l(final C20044t c20044t) {
        final WebView webView = c20044t.f68060u.get();
        if (webView != null) {
            C19911ag.m56200c(new Runnable() { // from class: com.quantummetric.instrument.internal.k0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f67908d.m57472i(webView);
                }
            });
        }
    }

    /* renamed from: c */
    public final void m57480c() {
        C19911ag.m56200c(new Runnable() { // from class: com.quantummetric.instrument.internal.t.7
            @Override // java.lang.Runnable
            public final void run() {
                WebView webView = (WebView) C20044t.this.f68060u.get();
                if (webView != null) {
                    boolean zM57452d = C20044t.m57452d(webView.getUrl());
                    C20044t c20044t = C20044t.this;
                    if (zM57452d) {
                        C20044t.m57460f(c20044t);
                    } else {
                        C20044t.m57430a(c20044t, true);
                    }
                }
            }
        });
    }

    /* renamed from: e */
    public static /* synthetic */ int m57453e(C20044t c20044t) {
        c20044t.f68062w = 0;
        return 0;
    }

    /* renamed from: f */
    private static String m57458f(String str) {
        try {
            return new URL(str).getHost();
        } catch (MalformedURLException unused) {
            return "";
        }
    }

    /* renamed from: h */
    private static String m57468h(WebView webView) {
        String str = "domain=" + m57458f(webView.getUrl()) + ";";
        return "document.cookie='" + f68054p + "=" + C19998dj.f67551a + ";path=/;" + str + "';document.cookie='" + f68055q + "=" + C19998dj.f67552b + ";path=/;" + str + "';";
    }

    /* renamed from: j */
    public static /* synthetic */ void m57474j(C20044t c20044t) {
        final WebView webView = c20044t.f68060u.get();
        if (webView != null) {
            final String str = String.format("window.QMSDKv4.start(%s)", c20044t.m57473j());
            C19911ag.m56200c(new Runnable() { // from class: com.quantummetric.instrument.internal.i0
                @Override // java.lang.Runnable
                public final void run() {
                    webView.evaluateJavascript(str, null);
                }
            });
        }
    }

    /* renamed from: b */
    public final void m57479b() {
        WebView webView = this.f68060u.get();
        if (m57465g(webView)) {
            webView.evaluateJavascript("if (window.QuantumMetricAPI) window.QuantumMetricAPI.stopSession()", null);
            this.f68063x = true;
        }
        this.f68064y = false;
        this.f68065z = false;
        QuantumMetric.removeSessionCookieOnChangeListener(this.f68056B);
    }

    /* renamed from: c */
    public final void m57481c(WebView webView) {
        if (webView != null) {
            webView.evaluateJavascript(m57468h(webView) + "if(window.QuantumMetricAPI) window.QuantumMetricAPI.startSession()", null);
            this.f68063x = false;
        }
    }

    /* renamed from: a */
    public static void m57427a() {
        if (f68041c != null) {
            C19911ag.m56200c(new Runnable() { // from class: com.quantummetric.instrument.internal.t.1
                @Override // java.lang.Runnable
                public final void run() {
                    for (Map.Entry<Integer, C20044t> entry : C20044t.f68041c.entrySet()) {
                        C20044t value = entry.getValue();
                        if (value == null || value.f68060u.get() == null) {
                            C20044t.f68041c.remove(entry.getKey());
                        } else {
                            value.m57479b();
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m57442c(WebView webView, String str) {
        if (C20020ed.m57232b(str) || str.equals("false")) {
            m57459f(webView);
            return;
        }
        c cVar = this.f68059t;
        if (cVar == null || !cVar.isAlive()) {
            return;
        }
        this.f68059t.m57486a();
    }

    /* renamed from: d */
    public static void m57448d() {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        for (String str : f68042d) {
            String strM57458f = m57458f(str);
            if (!C20020ed.m57232b(strM57458f)) {
                CookieManager.getInstance().setCookie(str, "QuantumMetricSessionID=" + C19998dj.f67551a + ";path=/;domain=" + strM57458f + ";");
            }
        }
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        if (!c19985cyM56806a.m56817c() || (jSONObjectOptJSONObject = c19985cyM56806a.m56820f().optJSONObject("webview")) == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("set_cookie")) == null) {
            return;
        }
        for (int i14 = 0; i14 < jSONArrayOptJSONArray.length(); i14++) {
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i14);
            if (jSONObjectOptJSONObject2 != null) {
                String strOptString = jSONObjectOptJSONObject2.optString("url");
                String strOptString2 = jSONObjectOptJSONObject2.optString("cookie");
                if (!C20020ed.m57220a(strOptString, strOptString2)) {
                    CookieManager.getInstance().setCookie(strOptString, strOptString2.replace("%SESSION_ID%", C19998dj.f67551a).replace("%USER_ID%", C19998dj.f67552b));
                }
            }
        }
    }

    /* renamed from: e */
    private static void m57455e(String str) {
        CookieManager.getInstance().setCookie(str, "s".concat("=;path=/;expires=Thu, 01 Jan 1970 00:00:01 GMT"));
        CookieManager.getInstance().setCookie(str, "U".concat("=;path=/;expires=Thu, 01 Jan 1970 00:00:01 GMT"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m57459f(WebView webView) {
        this.f68058s = webView.getUrl();
        c cVar = this.f68059t;
        if (cVar == null || !cVar.isAlive()) {
            c cVar2 = new c(this.f68057r.m56829o());
            this.f68059t = cVar2;
            cVar2.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static boolean m57465g(WebView webView) {
        if (webView == null || C20020ed.m57232b(webView.getUrl())) {
            return false;
        }
        for (String str : f68043e) {
            if (!C20020ed.m57232b(str) && Pattern.compile(str, 2).matcher(webView.getUrl()).find()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public /* synthetic */ void m57472i(final WebView webView) {
        webView.evaluateJavascript("window['QMSDKv4']", new ValueCallback() { // from class: com.quantummetric.instrument.internal.l0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                this.f67920a.m57428a(webView, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m57428a(WebView webView, String str) {
        if ((C20020ed.m57232b(str) || str.contains("undefined") || str.equals("null")) && !C20020ed.m57232b(C19998dj.f67551a)) {
            webView.evaluateJavascript(String.format("window.QMSDKv4 = { postMessage() { this.start(%s); } }", m57473j()), null);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m57437b(C20044t c20044t) {
        WebView webView = c20044t.f68060u.get();
        if (webView != null) {
            webView.evaluateJavascript(String.format("if (window.QuantumMetricAPI) {window['QMFrameId']='%s';%swindow['QMFrameId'];}", C19989da.m56866b(webView), c20044t.f68063x ? "" : "window.QuantumMetricAPI.newPage();"), new ValueCallback<String>() { // from class: com.quantummetric.instrument.internal.t.6
                @Override // android.webkit.ValueCallback
                public final /* bridge */ /* synthetic */ void onReceiveValue(String str) {
                }
            });
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m57450d(C20044t c20044t, final WebView webView) {
        String str;
        if (!c20044t.f68057r.m56816b() || webView == null) {
            str = "";
        } else {
            str = String.format(f68038A, f68053o, C19989da.m56866b(webView), m57468h(webView), C19998dj.f67551a);
        }
        if (webView == null || C20020ed.m57232b(str)) {
            return;
        }
        C20020ed.m57203a("Webview initialization JS: ".concat(str));
        webView.evaluateJavascript(str, new ValueCallback<String>() { // from class: com.quantummetric.instrument.internal.t.9
            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(String str2) {
                try {
                    if (C20044t.f68047i) {
                        webView.evaluateJavascript(String.format("window.addEventListener(\"QM-PAGE-READY\",function(e){ window.addEventListener(\"message\",function(e){try{if(e.data.indexOf(\"QM_GET_SESSION_ID\")>-1)e.source.window.postMessage(JSON.stringify({QM_SESSION_ID:\"%s\"}),\"*\")}catch(e){console.error(\"Error handling request for session id:\",e)}},!1);  });", C19998dj.f67551a), new ValueCallback<String>() { // from class: com.quantummetric.instrument.internal.t.9.1
                            @Override // android.webkit.ValueCallback
                            public final /* bridge */ /* synthetic */ void onReceiveValue(String str3) {
                            }
                        });
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* renamed from: f */
    public static /* synthetic */ void m57460f(C20044t c20044t) {
        WebView webView = c20044t.f68060u.get();
        if (webView != null) {
            new Thread(c20044t.new AnonymousClass10(webView, C19989da.m56874d(webView.hashCode()))).start();
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m57438b(final C20044t c20044t, final WebView webView) {
        webView.evaluateJavascript("if (typeof window.QM !== 'undefined') { window.addEventListener(\"beforeunload\", function(event) {QM.onBeforeUnload(); return undefined;}); true; } else { false; }", new ValueCallback() { // from class: com.quantummetric.instrument.internal.j0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                this.f67904a.m57442c(webView, (String) obj);
            }
        });
    }

    /* renamed from: d */
    public static /* synthetic */ boolean m57451d(WebView webView) {
        if (webView != null) {
            return webView.getTitle() == null && webView.getUrl() == null;
        }
        return true;
    }

    /* renamed from: f */
    public static /* synthetic */ boolean m57462f() {
        return !C20020ed.m57232b(C19998dj.f67551a);
    }

    /* renamed from: a */
    public final void m57478a(a aVar) {
        this.f68061v = aVar;
    }

    /* renamed from: a */
    public static /* synthetic */ void m57429a(C20044t c20044t, final WebView webView) {
        webView.evaluateJavascript("window['QMFrameId']", new ValueCallback<String>() { // from class: com.quantummetric.instrument.internal.t.8
            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(String str) {
                try {
                    if (C20044t.m57446c(str)) {
                        if (C20044t.m57462f()) {
                            C20044t.this.f68065z = false;
                            C20044t.m57450d(C20044t.this, webView);
                        } else {
                            if (C20044t.this.f68065z) {
                                return;
                            }
                            C20044t.this.f68065z = true;
                            QuantumMetric.addSessionCookieOnChangeListener(C20044t.this.f68056B);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        });
    }

    /* renamed from: b */
    public static void m57439b(String str) {
        m57432a("QuantumMetricBlockPage", str);
    }

    /* renamed from: d */
    public static /* synthetic */ boolean m57452d(String str) {
        if (C20020ed.m57232b(str)) {
            return false;
        }
        Iterator<String> it = f68042d.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static /* synthetic */ void m57430a(C20044t c20044t, boolean z14) {
        if (c20044t.f68060u.get() != null) {
            if (!z14 || c20044t.f68062w <= 0) {
                int i14 = c20044t.f68062w;
                if (i14 > f68049k) {
                    c20044t.f68062w = 0;
                } else {
                    c20044t.f68062w = i14 + 1;
                    C19911ag.m56198b(new Runnable() { // from class: com.quantummetric.instrument.internal.t.5
                        @Override // java.lang.Runnable
                        public final void run() {
                            final WebView webView = (WebView) C20044t.this.f68060u.get();
                            if (webView == null || C20044t.m57451d(webView)) {
                                return;
                            }
                            if (!C20044t.m57465g(webView)) {
                                C20044t.m57430a(C20044t.this, false);
                            } else if (webView.getProgress() < 100) {
                                C20044t.m57430a(C20044t.this, false);
                            } else {
                                webView.evaluateJavascript("window['QMFrameId']", new ValueCallback<String>() { // from class: com.quantummetric.instrument.internal.t.5.1
                                    @Override // android.webkit.ValueCallback
                                    public final /* synthetic */ void onReceiveValue(String str) {
                                        AnonymousClass5 anonymousClass5;
                                        String str2 = str;
                                        try {
                                            C20044t c20044t2 = C20044t.this;
                                            if (!C20044t.m57446c(str2)) {
                                                C20020ed.m57203a("WebView injection " + webView.getUrl());
                                                boolean zContains = str2.contains(C19989da.m56866b(webView));
                                                if (!zContains) {
                                                    C20044t.m57437b(C20044t.this);
                                                }
                                                if (C20044t.this.f68063x) {
                                                    if (C20020ed.m57232b(C19998dj.f67551a)) {
                                                        anonymousClass5 = AnonymousClass5.this;
                                                    } else {
                                                        C20044t.this.m57481c(webView);
                                                    }
                                                }
                                                if (zContains && C20044t.this.f68061v != null) {
                                                    C20044t.this.f68061v.onLoad();
                                                }
                                                C20044t.m57453e(C20044t.this);
                                                if (C20044t.f68048j) {
                                                    C20044t.m57438b(C20044t.this, webView);
                                                    return;
                                                } else {
                                                    C20044t.this.m57459f(webView);
                                                    return;
                                                }
                                            }
                                            C20044t.m57429a(C20044t.this, webView);
                                            anonymousClass5 = AnonymousClass5.this;
                                            C20044t.m57430a(C20044t.this, false);
                                        } catch (Throwable unused) {
                                        }
                                    }
                                });
                            }
                        }
                    }, 1000);
                }
            }
        }
    }

    /* renamed from: b */
    public static void m57440b(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(C20312i.a.f69510m);
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i14 = 0; i14 < jSONArrayOptJSONArray.length(); i14++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i14);
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optString("url");
                            String strOptString2 = jSONObjectOptJSONObject.optString("cookie");
                            if (!C20020ed.m57220a(strOptString, strOptString2)) {
                                CookieManager.getInstance().setCookie(strOptString, strOptString2);
                            }
                        }
                    }
                }
                if (!jSONObject.optBoolean("clear_default") || C20020ed.m57232b(C19971ck.f67141a)) {
                    return;
                }
                m57455e(C19971ck.f67141a);
                if (C19971ck.f67141a.equals(C19971ck.f67142b)) {
                    return;
                }
                m57455e(C19971ck.f67142b);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: c */
    public static /* synthetic */ boolean m57446c(String str) {
        return C20020ed.m57232b(str) || !str.matches("\"?q\\d+-\\d+\"?");
    }

    /* renamed from: a */
    public static void m57431a(String str) {
        m57432a("QuantumMetricScrubPatterns", str);
    }

    /* renamed from: a */
    private static void m57432a(String str, String str2) {
        if (f68038A.contains(str)) {
            return;
        }
        f68038A = ("window['" + str + "']=" + str2 + ";") + f68038A;
    }

    /* renamed from: a */
    public static void m57433a(Set<String> set) {
        Set<String> set2 = f68043e;
        set2.clear();
        set2.addAll(set);
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [com.quantummetric.instrument.internal.t$3] */
    /* renamed from: a */
    public static void m57434a(JSONObject jSONObject) {
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        if (c19985cyM56806a.m56816b()) {
            C20011dw c20011dwM56819e = c19985cyM56806a.m56819e();
            f68040b = jSONObject.optBoolean("enable_inject", true);
            f68044f = jSONObject.optBoolean("start_js", true);
            f68045g = jSONObject.optBoolean("enable_local_cookies", true);
            f68046h = jSONObject.optInt("inject_interval", Constants.LX_LAST_PAGE_INDEX);
            f68047i = jSONObject.optBoolean("iframe_comms", false);
            f68048j = jSONObject.optBoolean("new_page_listener", true);
            f68049k = jSONObject.optInt("max_inject_attempts", 20);
            f68050l = jSONObject.optBoolean("set_sdk_sync", true);
            f68051m = jSONObject.optBoolean("hook_factory", true);
            HashSet hashSet = new HashSet(C19973cm.m56649a(jSONObject, "webview_injection_urls"));
            Set<String> set = f68043e;
            set.clear();
            set.addAll(hashSet);
            List<String> listM56649a = C19973cm.m56649a(jSONObject, "update_cookie");
            List<String> list = f68042d;
            list.clear();
            list.addAll(listM56649a);
            f68053o = jSONObject.optString("instrumentationURL", "");
            f68054p = jSONObject.optString("session_cookie_id", "QuantumMetricSessionID");
            f68055q = jSONObject.optString("user_cookie_id", "QuantumMetricUserID");
            if (!C20020ed.m57232b(f68039a)) {
                f68053o = f68039a;
            }
            if (C20020ed.m57232b(f68053o)) {
                String strM57148d = c20011dwM56819e.m57148d();
                if (c20011dwM56819e.m57149e()) {
                    strM57148d = strM57148d + "-test";
                }
                f68053o = String.format("https://cdn.quantummetric.com/qscripts/quantum-%s.js", strM57148d);
            }
            final boolean zOptBoolean = jSONObject.optBoolean("clear_cookies");
            final boolean zOptBoolean2 = jSONObject.optBoolean("clear_session_cookies");
            if (zOptBoolean || zOptBoolean2) {
                C19911ag.m56200c(new Runnable() { // from class: com.quantummetric.instrument.internal.t.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (zOptBoolean) {
                            CookieManager.getInstance().removeAllCookies(null);
                        }
                        if (zOptBoolean2) {
                            CookieManager.getInstance().removeSessionCookies(new ValueCallback<Boolean>() { // from class: com.quantummetric.instrument.internal.t.4.1
                                @Override // android.webkit.ValueCallback
                                public final /* bridge */ /* synthetic */ void onReceiveValue(Boolean bool) {
                                }
                            });
                        }
                    }
                });
            }
            if (f68040b && f68051m && !f68052n) {
                C19916al.m56297a(new C19916al.a() { // from class: com.quantummetric.instrument.internal.t.3
                    @Override // com.quantummetric.instrument.internal.C19916al.a
                    /* renamed from: a */
                    public final void mo56300a(WebView webView) {
                        if (!(webView instanceof C20043s.c) && C20014dz.m57170c() == QuantumMetric.State.Running) {
                            C20044t.m57425a(webView);
                        }
                    }
                });
                f68052n = true;
            }
        }
    }
}

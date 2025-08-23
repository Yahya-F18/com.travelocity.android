package com.quantummetric.instrument.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.NonNull;
import com.quantummetric.instrument.internal.C20008dt;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.s */
/* loaded from: classes11.dex */
public final class C20043s {

    /* renamed from: a */
    boolean f68011a;

    /* renamed from: b */
    private final C19931b f68012b;

    /* renamed from: c */
    private final Context f68013c;

    /* renamed from: d */
    private c f68014d;

    /* renamed from: e */
    private final Map<InterfaceC19990db<String>, String> f68015e = new LinkedHashMap();

    /* renamed from: com.quantummetric.instrument.internal.s$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {

        /* renamed from: a */
        private /* synthetic */ String f68017a;

        /* renamed from: b */
        private /* synthetic */ InterfaceC19990db f68018b;

        public AnonymousClass2(String str, InterfaceC19990db interfaceC19990db) {
            this.f68017a = str;
            this.f68018b = interfaceC19990db;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (C20043s.this.f68014d == null) {
                C20043s c20043s = C20043s.this;
                C20043s.m57414a(c20043s, c20043s.f68013c);
            }
            if (C20043s.this.f68014d == null) {
                return;
            }
            C20043s c20043s2 = C20043s.this;
            if (c20043s2.f68011a) {
                c20043s2.m57416a(this.f68017a, (InterfaceC19990db<String>) this.f68018b);
            } else {
                c20043s2.f68015e.put(this.f68018b, this.f68017a);
            }
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.s$6, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass6 {

        /* renamed from: a */
        static final /* synthetic */ int[] f68024a;

        static {
            int[] iArr = new int[b.values().length];
            f68024a = iArr;
            try {
                iArr[b.requestBody.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f68024a[b.responseBody.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f68024a[b.url.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f68024a[b.requestType.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f68024a[b.responseCode.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f68024a[b.responseTime.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f68024a[b.requestHeaders.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f68024a[b.responseHeaders.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f68024a[b.currentActivity.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f68024a[b.currentPageName.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f68024a[b.sessionID.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f68024a[b.userID.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.s$a */
    public static class a {
        private a() {
        }

        /* renamed from: a */
        private static void m57424a(int i14, String str, String str2, int i15) {
            try {
                if (C20014dz.m57169b()) {
                    return;
                }
                C19991dc[] c19991dcArrM57003b = C19999dk.m57003b(i15, C19999dk.f67600f);
                if (str2 != null) {
                    C20012dx.m57161a(i14, str, new JSONObject(str2), c19991dcArrM57003b);
                } else {
                    C20012dx.m57161a(i14, str, null, c19991dcArrM57003b);
                }
            } catch (Exception unused) {
            }
        }

        @JavascriptInterface
        public final void sendEvent(int i14, String str, int i15) {
            m57424a(i14, str, null, i15);
        }

        @JavascriptInterface
        public final void sendMultidimensionalEvent(int i14, String str, String str2, int i15) {
            m57424a(i14, str, str2, i15);
        }

        public /* synthetic */ a(byte b14) {
            this();
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.s$b */
    public enum b {
        requestBody,
        responseBody,
        requestType,
        url,
        responseCode,
        responseTime,
        requestHeaders,
        responseHeaders,
        currentActivity,
        currentPageName,
        sessionID,
        userID
    }

    /* renamed from: com.quantummetric.instrument.internal.s$c */
    public static class c extends WebView {
        public c(@NonNull Context context) {
            super(context);
        }
    }

    public C20043s(C19931b c19931b, Context context) {
        this.f68012b = c19931b;
        this.f68013c = context;
    }

    /* renamed from: d */
    public static /* synthetic */ void m57419d(C20043s c20043s) {
        for (Map.Entry<InterfaceC19990db<String>, String> entry : c20043s.f68015e.entrySet()) {
            c20043s.m57416a(entry.getValue(), entry.getKey());
        }
    }

    /* renamed from: e */
    public static /* synthetic */ WebView m57420e(C20043s c20043s) {
        c20043s.f68014d = null;
        return null;
    }

    /* renamed from: a */
    private String m57410a(b bVar) {
        switch (AnonymousClass6.f68024a[bVar.ordinal()]) {
            case 9:
                return this.f68012b.m56455d();
            case 10:
                boolean zM57220a = C20020ed.m57220a(this.f68012b.m56457e());
                C19931b c19931b = this.f68012b;
                return !zM57220a ? c19931b.m56457e() : c19931b.m56455d();
            case 11:
                return C19998dj.f67551a;
            case 12:
                return C19998dj.f67552b;
            default:
                return "";
        }
    }

    /* renamed from: a */
    private String m57411a(b bVar, C20008dt.c cVar) {
        switch (AnonymousClass6.f68024a[bVar.ordinal()]) {
            case 1:
                return m57412a((String) cVar.f67692f);
            case 2:
                return m57412a((String) cVar.f67693g);
            case 3:
                return cVar.f67687a;
            case 4:
                return cVar.f67688b;
            case 5:
                return Integer.toString(cVar.f67691e);
            case 6:
                return Long.toString(cVar.f67689c);
            case 7:
                return C20020ed.m57201a(cVar.f67695i).toString();
            case 8:
                return C20020ed.m57201a(cVar.f67696j).toString();
            default:
                return m57410a(bVar);
        }
    }

    /* renamed from: a */
    private static String m57412a(String str) {
        return str.replace("\\", "\\\\").replace("\t", "\\t").replace("\n", "\\n").replace("\r", "\\r").replace("</", "<\\/").replace("'", "\\'");
    }

    /* renamed from: a */
    public final void m57421a() {
        if (this.f68014d != null) {
            C19911ag.m56200c(new Runnable() { // from class: com.quantummetric.instrument.internal.s.5
                @Override // java.lang.Runnable
                public final void run() {
                    if (C20043s.this.f68014d != null) {
                        C20043s.this.f68014d.destroy();
                        C20043s.m57420e(C20043s.this);
                        C20043s.this.f68015e.clear();
                        C20043s.this.f68011a = false;
                    }
                }
            });
        }
    }

    /* renamed from: a */
    private void m57413a(C20001dm c20001dm, String str, C20008dt.c cVar, Boolean bool) {
        b[] bVarArrValues = b.values();
        int length = bVarArrValues.length;
        for (int i14 = 0; i14 < length; i14++) {
            b bVar = bVarArrValues[i14];
            if (str.contains(bVar.name())) {
                boolean z14 = (bVar == b.requestHeaders || bVar == b.responseHeaders || bVar == b.responseCode || bVar == b.responseTime) ? false : true;
                c20001dm.m57008a((C20001dm) bVar).m57008a((C20001dm) "=").m57013a("'", z14).m57008a((C20001dm) (bool.booleanValue() ? m57411a(bVar, cVar) : m57410a(bVar))).m57013a("'", z14).m57008a((C20001dm) ";");
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m57414a(C20043s c20043s, Context context) {
        if (c20043s.f68014d == null) {
            c cVar = new c(context);
            c20043s.f68014d = cVar;
            cVar.addJavascriptInterface(new a((byte) 0), "QM");
            c20043s.f68014d.setWillNotDraw(true);
            c20043s.f68014d.getSettings().setJavaScriptEnabled(true);
            c20043s.f68014d.setWebViewClient(new WebViewClient() { // from class: com.quantummetric.instrument.internal.s.4
                @Override // android.webkit.WebViewClient
                public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    super.onPageStarted(webView, str, bitmap);
                    C20043s.this.f68011a = true;
                    try {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("function init(){");
                        for (b bVar : b.values()) {
                            sb4.append(bVar.name());
                            sb4.append("='';");
                        }
                        sb4.append("}; init();");
                        sb4.append("function sendEvent(a, b, c = 0){QM.sendEvent(a, b, c)};");
                        sb4.append("function sendMultidimensionalEvent(a, b, c, d = 0){QM.sendMultidimensionalEvent(a, b, c, d)};");
                        sb4.append("class Event{constructor(t){let s=JSON.parse(t);this.i=s.i,this.v=s.v,this.f=s.f,this.t=s.t}}");
                        webView.evaluateJavascript(sb4.toString(), null);
                        C20043s.m57419d(C20043s.this);
                        C20043s.this.f68015e.clear();
                    } catch (Exception unused) {
                    }
                }
            });
            c20043s.f68014d.loadUrl("https://cdn.quantummetric.com/helpers/blank");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m57416a(String str, @NonNull final InterfaceC19990db<String> interfaceC19990db) {
        if (C19911ag.m56197a()) {
            this.f68014d.evaluateJavascript(str, new ValueCallback<String>() { // from class: com.quantummetric.instrument.internal.s.3
                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(String str2) {
                    String strSubstring = str2;
                    try {
                        if (!C20020ed.m57232b(strSubstring) && strSubstring.length() > 1 && strSubstring.startsWith("\"") && strSubstring.endsWith("\"")) {
                            strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
                        }
                        interfaceC19990db.mo56149a(strSubstring);
                    } catch (Exception unused) {
                    }
                }
            });
            this.f68014d.evaluateJavascript("init()", null);
        }
    }

    /* renamed from: a */
    public final void m57422a(String str, C20008dt.c cVar, InterfaceC19990db<String> interfaceC19990db) {
        C20001dm c20001dm = new C20001dm();
        m57413a(c20001dm, str, cVar, Boolean.TRUE);
        c20001dm.m57008a((C20001dm) str);
        String string = c20001dm.toString();
        if (C20014dz.m57169b()) {
            return;
        }
        C19911ag.m56200c(new AnonymousClass2(string, interfaceC19990db));
    }

    /* renamed from: a */
    public final void m57423a(String str, JSONObject jSONObject) {
        C20001dm c20001dm = new C20001dm();
        m57413a(c20001dm, str, null, Boolean.FALSE);
        c20001dm.m57008a((C20001dm) "lastEvent=new Event('").m57008a((C20001dm) jSONObject.toString()).m57008a((C20001dm) "');").m57008a((C20001dm) str).m57008a((C20001dm) ";lastEvent=new Event('{}');");
        String string = c20001dm.toString();
        InterfaceC19990db<String> interfaceC19990db = new InterfaceC19990db<String>() { // from class: com.quantummetric.instrument.internal.s.1
            @Override // com.quantummetric.instrument.internal.InterfaceC19990db
            /* renamed from: a */
            public final /* bridge */ /* synthetic */ void mo56149a(String str2) {
            }
        };
        if (C20014dz.m57169b()) {
            return;
        }
        C19911ag.m56200c(new AnonymousClass2(string, interfaceC19990db));
    }
}

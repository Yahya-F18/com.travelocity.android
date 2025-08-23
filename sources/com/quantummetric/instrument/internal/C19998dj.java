package com.quantummetric.instrument.internal;

import android.provider.Settings;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.quantummetric.instrument.EventType;
import com.quantummetric.instrument.SessionCookieOnChangeListener;
import com.quantummetric.instrument.internal.C19911ag;
import com.quantummetric.instrument.internal.C20011dw;
import io.ably.lib.transport.Defaults;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.dj */
/* loaded from: classes11.dex */
public final class C19998dj {

    /* renamed from: a */
    public static String f67551a = "";

    /* renamed from: b */
    public static String f67552b = "";

    /* renamed from: f */
    private final String f67556f;

    /* renamed from: g */
    private a f67557g;

    /* renamed from: h */
    private b f67558h;

    /* renamed from: k */
    private C20011dw.AnonymousClass1 f67561k;

    /* renamed from: l */
    private int f67562l;

    /* renamed from: n */
    private long f67564n;

    /* renamed from: o */
    private boolean f67565o;

    /* renamed from: p */
    private boolean f67566p;

    /* renamed from: q */
    private boolean f67567q;

    /* renamed from: t */
    private boolean f67570t;

    /* renamed from: v */
    private int f67572v;

    /* renamed from: c */
    private final List<C20009du> f67553c = new ArrayList();

    /* renamed from: d */
    private final Set<SessionCookieOnChangeListener> f67554d = new HashSet();

    /* renamed from: i */
    private final C20009du f67559i = new C20009du("cache", 0, new C20007ds(), new C20006dr());

    /* renamed from: j */
    private long f67560j = 0;

    /* renamed from: m */
    private int f67563m = 3;

    /* renamed from: r */
    private boolean f67568r = false;

    /* renamed from: s */
    private float f67569s = 1.0f;

    /* renamed from: u */
    private volatile Set<Integer> f67571u = new HashSet();

    /* renamed from: x */
    private boolean f67574x = true;

    /* renamed from: y */
    private boolean f67575y = false;

    /* renamed from: e */
    private final C19985cy f67555e = C19985cy.m56806a();

    /* renamed from: w */
    private boolean f67573w = true;

    /* renamed from: com.quantummetric.instrument.internal.dj$a */
    public static class a {

        /* renamed from: a */
        private final ConcurrentHashMap<Integer, C89604a> f67588a = new ConcurrentHashMap<>();

        /* renamed from: b */
        private boolean f67589b;

        /* renamed from: com.quantummetric.instrument.internal.dj$a$a, reason: collision with other inner class name */
        public static class C89604a {

            /* renamed from: a */
            String f67590a;

            /* renamed from: b */
            private String f67591b;

            public C89604a(JSONObject jSONObject) {
                if (jSONObject != null) {
                    this.f67590a = jSONObject.optString("regex");
                    this.f67591b = jSONObject.optString("replacement");
                }
            }

            /* renamed from: a */
            public static /* synthetic */ String m56995a(C89604a c89604a, String str) {
                return str.replaceAll(c89604a.f67590a, c89604a.f67591b);
            }
        }

        public a(C19973cm c19973cm) {
            this.f67589b = false;
            if (c19973cm != null) {
                try {
                    JSONObject jSONObjectOptJSONObject = c19973cm.optJSONObject("event_sanitizers");
                    if (jSONObjectOptJSONObject != null) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            C89604a c89604a = new C89604a(jSONObjectOptJSONObject.optJSONObject(next));
                            if (!C20020ed.m57232b(c89604a.f67590a)) {
                                try {
                                    this.f67588a.put(Integer.valueOf(Integer.parseInt(next)), c89604a);
                                    this.f67589b = true;
                                } catch (NumberFormatException unused) {
                                }
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public String m56992a(int i14, String str) {
            try {
                C89604a c89604a = this.f67588a.get(Integer.valueOf(i14));
                if (c89604a != null && str != null) {
                    return C89604a.m56995a(c89604a, str);
                }
            } catch (Throwable unused) {
            }
            return str;
        }

        /* renamed from: a */
        public static /* synthetic */ boolean m56994a(a aVar, int i14) {
            return aVar.f67589b && aVar.f67588a.containsKey(Integer.valueOf(i14));
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.dj$b */
    public static class b {

        /* renamed from: a */
        private final Map<Integer, String> f67592a = new HashMap();

        /* renamed from: b */
        private String f67593b;

        /* renamed from: c */
        private final C19997di f67594c;

        public b(C19973cm c19973cm, C19997di c19997di) {
            JSONObject jSONObjectOptJSONObject = c19973cm.optJSONObject("js_listeners_native");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString = jSONObjectOptJSONObject.optString(next);
                    if (!C20020ed.m57232b(strOptString)) {
                        if (C20020ed.m57249e(next)) {
                            this.f67592a.put(Integer.valueOf(Integer.parseInt(next)), strOptString);
                        } else if ("*".equals(next)) {
                            this.f67593b = strOptString;
                        }
                    }
                }
            }
            this.f67594c = c19997di;
        }

        /* renamed from: a */
        public final void m56996a(int i14, String str, C19991dc[] c19991dcArr, C20006dr c20006dr) {
            try {
                if (!this.f67592a.isEmpty()) {
                    String str2 = this.f67592a.get(Integer.valueOf(i14));
                    if (!C20020ed.m57232b(str2) && C19999dk.m57001a(c19991dcArr)) {
                        this.f67594c.m56916a().m57423a(str2, C20020ed.m57201a((Map<String, ?>) c20006dr).put(Defaults.ABLY_VERSION_PARAM, str));
                    }
                }
                if (C20020ed.m57232b(this.f67593b) || !C19999dk.m57001a(c19991dcArr)) {
                    return;
                }
                this.f67594c.m56916a().m57423a(this.f67593b, C20020ed.m57201a((Map<String, ?>) c20006dr).put(Defaults.ABLY_VERSION_PARAM, str));
            } catch (Throwable unused) {
            }
        }
    }

    public C19998dj(String str, final C20011dw.AnonymousClass1 anonymousClass1) {
        this.f67556f = str;
        new Thread(new C19911ag.a(new Runnable() { // from class: com.quantummetric.instrument.internal.dj.1
            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                while (!C19998dj.this.f67566p) {
                    if (!C19998dj.this.f67555e.m56816b() && !C19998dj.this.f67573w && C19998dj.this.f67553c.size() == 0) {
                        return;
                    }
                    if (C19998dj.this.f67555e.m56817c()) {
                        if (C19998dj.this.f67561k == null) {
                            C19998dj.this.f67561k = anonymousClass1;
                            anonymousClass1.mo56883a();
                            C19998dj.this.m56991e();
                        }
                        try {
                            synchronized (C19998dj.this.f67553c) {
                                try {
                                    Iterator it = C19998dj.this.f67553c.iterator();
                                    while (it.hasNext()) {
                                        C19998dj.this.m56961a((C20009du) it.next());
                                    }
                                } catch (Throwable th4) {
                                    throw th4;
                                }
                            }
                        } catch (Exception e14) {
                            C19998dj.m56959a(EnumC20002dn.EVENT_ENGINE_MAIN_LOOP_EXCEPTION, e14);
                        }
                    }
                    try {
                        Thread.sleep(C19998dj.this.f67563m * 1000);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        })).start();
    }

    /* renamed from: a */
    private long m56954a(long j14, C20009du c20009du) {
        if (c20009du != this.f67559i) {
            long j15 = this.f67560j;
            j = j15 != 0 ? j14 - j15 : 0L;
            this.f67560j = j14;
        }
        return j;
    }

    /* renamed from: c */
    public static void m56969c() {
        f67552b = "";
    }

    /* renamed from: g */
    public static /* synthetic */ boolean m56976g(C19998dj c19998dj) {
        c19998dj.f67565o = false;
        return false;
    }

    /* renamed from: i */
    public static /* synthetic */ boolean m56978i(C19998dj c19998dj) {
        c19998dj.f67570t = true;
        return true;
    }

    /* renamed from: j */
    public static /* synthetic */ void m56979j(C19998dj c19998dj) {
        C19911ag.m56200c(new Runnable() { // from class: com.quantummetric.instrument.internal.dj.4
            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = C19998dj.this.f67554d.iterator();
                while (it.hasNext()) {
                    SessionCookieOnChangeListener sessionCookieOnChangeListener = (SessionCookieOnChangeListener) it.next();
                    if (sessionCookieOnChangeListener != null) {
                        try {
                            sessionCookieOnChangeListener.onComplete(C19998dj.f67551a, C19998dj.f67552b);
                        } catch (Exception unused) {
                        }
                    }
                    it.remove();
                }
            }
        });
    }

    /* renamed from: b */
    public static void m56966b() {
        f67551a = "";
    }

    /* renamed from: f */
    private C20009du m56975f() {
        if (this.f67553c.size() <= 0) {
            return this.f67559i;
        }
        return this.f67553c.get(r1.size() - 1);
    }

    /* renamed from: d */
    public final void m56990d() {
        this.f67567q = true;
        this.f67564n = System.currentTimeMillis();
        this.f67555e.m56836v().m57403a();
    }

    /* renamed from: e */
    public final void m56991e() {
        try {
            this.f67567q = false;
            if (this.f67564n != 0 && System.currentTimeMillis() - this.f67564n > this.f67572v) {
                this.f67553c.clear();
                if (!this.f67568r) {
                    f67551a = "";
                    WindowCallbackC19917am.m56301a();
                } else if (this.f67555e.m56816b()) {
                    this.f67555e.m56819e().m57143a(false);
                }
            }
            this.f67555e.m56836v().m57404b();
            float f14 = Settings.System.getFloat(this.f67555e.m56826l().getContentResolver(), "font_scale", 1.0f);
            if (f14 != this.f67569s) {
                this.f67569s = f14;
                if (f14 < 1.0d || f14 > 1.0d) {
                    C20012dx.m57161a(-54, "Font Scale: " + Float.toString(f14), null, new C19991dc[0]);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m56967b(C19998dj c19998dj, C20009du c20009du) {
        if (c20009du != null) {
            C20009du c20009du2 = c19998dj.f67559i;
            c20009du2.f67699a = c20009du.f67699a;
            c20009du2.f67700b = c20009du.f67700b;
            c20009du2.f67703e = c20009du.f67703e;
            c20009du2.f67701c = c20009du.f67701c;
            c20009du2.f67702d = c20009du.f67702d;
        }
    }

    /* renamed from: a */
    public final void m56981a() {
        ArrayList arrayList;
        try {
            if (C20020ed.m57232b(f67551a) && this.f67565o) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            synchronized (this.f67553c) {
                arrayList = new ArrayList(this.f67553c);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C20009du c20009du = (C20009du) it.next();
                m56961a(c20009du);
                String str = c20009du.f67700b;
                arrayList2.add(c20009du);
            }
            synchronized (this.f67553c) {
                try {
                    Iterator it4 = arrayList2.iterator();
                    while (it4.hasNext()) {
                        this.f67553c.remove((C20009du) it4.next());
                    }
                } finally {
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m56968b(C20009du c20009du) {
        if (c20009du != null) {
            try {
                if (C20020ed.m57232b(c20009du.f67700b)) {
                    return;
                }
                if (this.f67567q) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - this.f67564n > this.f67572v) {
                        c20009du.m57118g();
                        return;
                    }
                    this.f67564n = jCurrentTimeMillis;
                }
                if (c20009du.m57115d().size() > 0) {
                    C19971ck.m56640a(c20009du, (InterfaceC19972cl) c20009du.m57115d(), false, true, (InterfaceC20018eb<String>) null);
                    c20009du.m57115d().clear();
                }
                if (c20009du.m57116e().size() > 0) {
                    Iterator<C20006dr> it = c20009du.m57116e().iterator();
                    while (it.hasNext()) {
                        C20006dr next = it.next();
                        if (this.f67574x && next.containsKey("t") && "xhr".equals(next.get("t"))) {
                            Cipher cipherM57117f = c20009du.m57117f();
                            if (next.containsKey("req")) {
                                next.put("req_enc", C19995dg.m56892a((String) next.get("req"), cipherM57117f));
                                next.remove("req");
                            }
                            if (next.containsKey("reqHeaders")) {
                                next.put("reqHeaders_enc", C19995dg.m56892a((String) next.get("reqHeaders"), cipherM57117f));
                                next.remove("reqHeaders");
                            }
                            if (next.containsKey("res")) {
                                next.put("res_enc", C19995dg.m56892a((String) next.get("res"), cipherM57117f));
                                next.remove("res");
                            }
                            if (next.containsKey("resHeaders")) {
                                next.put("resHeaders_enc", C19995dg.m56892a((String) next.get("resHeaders"), cipherM57117f));
                                next.remove("resHeaders");
                            }
                        }
                        if (next.m57077d()) {
                            next.put("t", "oe");
                        }
                    }
                    C19971ck.m56640a(c20009du, (InterfaceC19972cl) c20009du.m57116e(), false, false, this.f67555e.m56816b() ? this.f67555e.m56828n().m57373c() : null);
                    c20009du.m57116e().clear();
                }
            } catch (Exception unused) {
            } catch (OutOfMemoryError e14) {
                m56963a(e14);
            }
        }
    }

    /* renamed from: a */
    public final void m56982a(int i14, String str, JSONObject jSONObject, C19991dc... c19991dcArr) {
        try {
            if (this.f67571u.contains(Integer.valueOf(i14))) {
                return;
            }
            synchronized (this.f67553c) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C20009du c20009duM56975f = m56975f();
                    if (c20009duM56975f != null) {
                        C20006dr c20006drM57076c = new C20006dr().m57076c();
                        c20006drM57076c.put("i", Integer.valueOf(i14));
                        c20006drM57076c.put(PhoneLaunchActivity.TAG, Integer.valueOf(C19999dk.m57002b(c19991dcArr)));
                        c20006drM57076c.put("t", Long.valueOf(System.currentTimeMillis()));
                        c20006drM57076c.put("d", Long.valueOf(m56954a(jCurrentTimeMillis, c20009duM56975f)));
                        if (C19999dk.m57000a(EventType.Encrypted, c19991dcArr) || C19999dk.m57000a(C19999dk.f67595a, c19991dcArr)) {
                            c20006drM57076c.put("fenc", "");
                        } else if (C19999dk.m57000a(EventType.Conversion, c19991dcArr) || C19999dk.m57000a(EventType.CartValue, c19991dcArr)) {
                            if (str != null && str.contains(TypeaheadConstants.DOT_VALUE) && C20020ed.m57246d(str)) {
                                str = Integer.toString((int) (Double.parseDouble(str) * 100.0d));
                            }
                        }
                        b bVar = this.f67558h;
                        if (bVar != null) {
                            bVar.m56996a(i14, str, c19991dcArr, c20006drM57076c);
                        }
                        a aVar = this.f67557g;
                        if (aVar != null && a.m56994a(aVar, i14)) {
                            str = this.f67557g.m56992a(i14, str);
                        }
                        int i15 = 0;
                        if (!C20020ed.m57232b(str) && c20006drM57076c.containsKey(PhoneLaunchActivity.TAG) && !c20006drM57076c.containsKey("qenc") && (c20006drM57076c.containsKey("fenc") || C19999dk.m56999a(((Integer) c20006drM57076c.get(PhoneLaunchActivity.TAG)).intValue(), EventType.EmailAddress, EventType.Login, EventType.FirstName, EventType.LastName))) {
                            if (C19995dg.m56895a()) {
                                c20006drM57076c.put("qenc", C19995dg.m56892a(str, c20009duM56975f.m57117f()));
                                str = C19995dg.m56896b(str.toLowerCase());
                            } else if (c20009duM56975f == this.f67559i) {
                                c20006drM57076c.put("cache_enc", "");
                            }
                        }
                        c20006drM57076c.put(Defaults.ABLY_VERSION_PARAM, str);
                        if (jSONObject != null) {
                            c20006drM57076c.put("ev", jSONObject);
                        }
                        C19991dc c19991dc = C19999dk.f67601g;
                        int length = c19991dcArr.length;
                        while (true) {
                            if (i15 >= length) {
                                break;
                            }
                            if (c19991dcArr[i15] == c19991dc) {
                                c20006drM57076c.put("k", "m");
                                break;
                            }
                            i15++;
                        }
                        C20007ds c20007ds = (C20007ds) c20009duM56975f.m57115d().get("E");
                        if (c20007ds == null) {
                            c20007ds = new C20007ds();
                            c20009duM56975f.m57115d().put("E", c20007ds);
                        }
                        c20007ds.add(c20006drM57076c);
                        c20009duM56975f.m57116e().add(c20006drM57076c);
                    }
                } finally {
                }
            }
        } catch (Exception e14) {
            C19989da.m56864a(EnumC20002dn.EVENT_ENGINE_LOG_OUT_OF_BAND_EVENT_EXCEPTION.f67615h, e14);
        }
    }

    /* renamed from: a */
    public final void m56983a(final SessionCookieOnChangeListener sessionCookieOnChangeListener) {
        this.f67554d.add(sessionCookieOnChangeListener);
        if (C20020ed.m57232b(f67551a) || C20020ed.m57232b(f67552b)) {
            return;
        }
        C19911ag.m56200c(new Runnable() { // from class: com.quantummetric.instrument.internal.dj.2
            @Override // java.lang.Runnable
            public final void run() {
                if (sessionCookieOnChangeListener == null || C20020ed.m57232b(C19998dj.f67551a) || C20020ed.m57232b(C19998dj.f67552b)) {
                    return;
                }
                try {
                    sessionCookieOnChangeListener.onComplete(C19998dj.f67551a, C19998dj.f67552b);
                } catch (Exception unused) {
                }
            }
        });
    }

    /* renamed from: b */
    public final boolean m56989b(SessionCookieOnChangeListener sessionCookieOnChangeListener) {
        return this.f67554d.remove(sessionCookieOnChangeListener);
    }

    /* renamed from: a */
    public final void m56984a(C19973cm c19973cm) {
        int iOptInt;
        this.f67573w = false;
        this.f67574x = c19973cm.m56659e();
        boolean zM57371a = this.f67555e.m56816b() && c19973cm.optBoolean("master_switch", false) && c19973cm.m56655a() && !C20020ed.m57233b("i.QMopt", this.f67555e.m56826l());
        if (zM57371a) {
            c19973cm.m56660f();
            zM57371a = this.f67555e.m56828n().m57371a();
            if (!zM57371a) {
                C20020ed.m57203a("Potential QM caused crash. QM will not restart");
            }
        }
        if (!zM57371a) {
            C20012dx.m57163a("Capture is not enabled. Stopping Quantum Metric SDK");
            return;
        }
        this.f67557g = new a(c19973cm);
        this.f67558h = new b(c19973cm, this.f67555e.m56831q());
        this.f67563m = c19973cm.optInt("send_interval_seconds", 10);
        JSONObject jSONObjectOptJSONObject = c19973cm.optJSONObject("timeout");
        this.f67568r = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optBoolean("restart", false) : false;
        JSONObject jSONObjectOptJSONObject2 = c19973cm.optJSONObject("timeout");
        int i14 = 30;
        if (jSONObjectOptJSONObject2 != null && (iOptInt = jSONObjectOptJSONObject2.optInt("timeout_minutes", 30)) <= 30) {
            i14 = iOptInt;
        }
        this.f67572v = i14 * 60000;
        this.f67571u = C19973cm.m56650a((JSONObject) c19973cm, "block_event_ids");
        JSONObject jSONObjectOptJSONObject3 = c19973cm.optJSONObject("start");
        this.f67575y = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optBoolean("session_expiration") : false;
        if (!C19994df.f67412t && this.f67555e.m56816b()) {
            String strM57253g = C20020ed.m57253g(C19994df.m56889e(this.f67556f));
            if (!C20020ed.m57232b(strM57253g)) {
                try {
                    JSONObject jSONObject = new JSONObject(strM57253g);
                    f67552b = jSONObject.optString("u");
                    long jOptLong = jSONObject.optLong("t");
                    JSONObject jSONObjectOptJSONObject4 = c19973cm.optJSONObject("start");
                    if ((jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optBoolean("session_expiration") : false) && jOptLong > 0 && System.currentTimeMillis() - jOptLong < this.f67572v) {
                        f67551a = jSONObject.optString("s");
                    }
                } catch (JSONException unused) {
                    if (strM57253g.length() == 32) {
                        f67552b = strM57253g;
                    }
                }
            }
        }
        if (C19994df.f67412t) {
            f67551a = "sessionId";
            f67552b = "userId";
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m56958a(C19998dj c19998dj, boolean z14) {
        c19998dj.m56981a();
        c19998dj.f67567q = true;
        c19998dj.f67564n = System.currentTimeMillis();
        c19998dj.f67555e.m56836v().m57403a();
        c19998dj.f67566p = true;
        if (!z14 && !C20020ed.m57232b(f67552b) && c19998dj.f67575y) {
            c19998dj.m56962a("", f67552b);
        }
        f67551a = "";
        f67552b = "";
    }

    /* renamed from: a */
    public static void m56959a(EnumC20002dn enumC20002dn, Throwable th4) {
        C19989da.m56864a(enumC20002dn.f67615h, th4);
        C20012dx.m57162a(enumC20002dn);
    }

    /* renamed from: a */
    public final void m56985a(C20006dr c20006dr) {
        try {
            int iHashCode = c20006dr.hashCode();
            int i14 = this.f67562l;
            if (i14 == 0 || iHashCode != i14 || "S".equals(c20006dr.get("t"))) {
                this.f67562l = iHashCode;
                synchronized (this.f67553c) {
                    try {
                        C20009du c20009duM56975f = m56975f();
                        c20006dr.put("d", Long.valueOf(m56954a(System.currentTimeMillis(), c20009duM56975f)));
                        if (c20009duM56975f != this.f67559i || c20006dr.containsValue("<HEAD") || c20006dr.containsValue("xhr") || c20006dr.containsKey("sdk_err") || c20006dr.containsKey("sdk_inf")) {
                            C20007ds c20007dsM57116e = c20009duM56975f.m57116e();
                            c20007dsM57116e.add(c20006dr);
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        } catch (Exception unused) {
            C20012dx.m57162a(EnumC20002dn.EVENT_ENGINE_LOG_EVENT_EXCEPTION);
        }
    }

    /* renamed from: a */
    private static void m56960a(C20006dr c20006dr, Cipher cipher) {
        if (!C19995dg.m56895a() || cipher == null || !c20006dr.containsKey("cache_enc") || c20006dr.containsKey("qenc")) {
            return;
        }
        Object obj = c20006dr.get(Defaults.ABLY_VERSION_PARAM);
        if (obj instanceof String) {
            String str = (String) obj;
            c20006dr.put("qenc", C19995dg.m56892a(str, cipher));
            c20006dr.put(Defaults.ABLY_VERSION_PARAM, C19995dg.m56896b(str.toLowerCase()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m56961a(final C20009du c20009du) throws UnsupportedEncodingException {
        if (c20009du != null) {
            try {
                if (c20009du.m57116e().size() <= 0 && c20009du.m57115d().size() <= 0) {
                    return;
                }
                if (C20020ed.m57232b(f67551a) && this.f67565o) {
                    return;
                }
                if (!C20020ed.m57232b(c20009du.f67700b)) {
                    m56968b(c20009du);
                    return;
                }
                C20007ds c20007dsM57116e = c20009du.m57116e();
                if (c20007dsM57116e.size() <= 0 || c20007dsM57116e.get(0).get("t") != "s") {
                    return;
                }
                if (C19994df.f67412t) {
                    this.f67565o = false;
                    c20009du.f67700b = "hitId";
                } else if (C20020ed.m57232b(f67551a)) {
                    this.f67565o = true;
                }
                C20012dx.m57161a(-9999, this.f67555e.m56827m().mo56575h(), null, C19999dk.f67599e);
                c20009du.f67701c = f67551a;
                c20009du.f67702d = f67552b;
                C20007ds c20007ds = new C20007ds();
                c20007ds.add(c20007dsM57116e.remove(0));
                final String str = f67551a;
                final String str2 = f67552b;
                C19971ck.m56640a(c20009du, (InterfaceC19972cl) c20007ds, true, false, new InterfaceC20018eb<String>() { // from class: com.quantummetric.instrument.internal.dj.3
                    @Override // com.quantummetric.instrument.internal.InterfaceC20018eb
                    /* renamed from: a */
                    public final /* synthetic */ void mo56291a(String str3) {
                        String str4 = str3;
                        try {
                            C19998dj.m56976g(C19998dj.this);
                            String[] strArrSplit = str4.split(AgentHeaderCreator.AGENT_DIVIDER);
                            C20012dx.m57161a(-9997, "native", null, C19999dk.f67598d);
                            C20012dx.m57161a(-9998, C19998dj.this.f67555e.m56827m().mo56572e(), null, C19999dk.f67597c);
                            if (!C19994df.f67412t && strArrSplit.length == 3) {
                                C20009du c20009du2 = c20009du;
                                c20009du2.f67701c = strArrSplit[0];
                                c20009du2.f67702d = strArrSplit[1];
                                c20009du2.f67700b = strArrSplit[2];
                                C19998dj.m56967b(C19998dj.this, c20009du2);
                                if (!str2.equals(strArrSplit[1])) {
                                    C19998dj.f67552b = strArrSplit[1];
                                }
                                if (!C19998dj.this.f67570t || !str.equals(strArrSplit[0])) {
                                    String str5 = strArrSplit[0];
                                    C19998dj.f67551a = str5;
                                    C19998dj.this.m56962a(str5, C19998dj.f67552b);
                                    if (!C19998dj.this.f67570t) {
                                        C19998dj.m56978i(C19998dj.this);
                                        if (C20020ed.m57254g()) {
                                            C19998dj.this.f67555e.m56809C().m56707a(C19998dj.f67552b);
                                        }
                                    }
                                    C19906ab.m56170a();
                                    C19911ag.m56200c(new Runnable() { // from class: com.quantummetric.instrument.internal.dj.3.1
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            if (C19998dj.this.f67555e.m56816b()) {
                                                C19998dj.this.f67555e.m56819e().m57135a(C19998dj.this.f67555e);
                                            }
                                            C20044t.m57448d();
                                            C19998dj.m56979j(C19998dj.this);
                                        }
                                    });
                                }
                            }
                            if (c20009du.m57116e().size() > 0) {
                                synchronized (C19998dj.this.f67553c) {
                                    C19998dj.this.m56968b(c20009du);
                                }
                            }
                        } catch (Exception e14) {
                            C19998dj.m56959a(EnumC20002dn.EVENT_ENGINE_GET_START_EVENT_CALLBACK_EXCEPTION, e14);
                        }
                    }
                });
            } catch (OutOfMemoryError e14) {
                m56963a(e14);
            }
        }
    }

    /* renamed from: a */
    public final void m56986a(String str, C20006dr c20006dr) {
        try {
            synchronized (this.f67553c) {
                try {
                    C20009du c20009duM56975f = m56975f();
                    if (c20009duM56975f != null) {
                        ArrayList arrayList = (ArrayList) c20009duM56975f.m57115d().get(str);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            c20009duM56975f.m57115d().put(str, arrayList);
                        }
                        arrayList.add(c20006dr);
                    }
                } finally {
                }
            }
        } catch (Exception e14) {
            C19989da.m56864a(EnumC20002dn.EVENT_ENGINE_LOG_OUT_OF_BAND_DATA_TO_ARRAY_EXCEPTION.f67615h, e14);
        }
    }

    /* renamed from: a */
    public final void m56987a(String str, Object obj) {
        try {
            synchronized (this.f67553c) {
                try {
                    C20009du c20009duM56975f = m56975f();
                    if (c20009duM56975f != null) {
                        c20009duM56975f.m57115d().put(str, obj);
                    }
                } finally {
                }
            }
        } catch (Exception e14) {
            C19989da.m56864a(EnumC20002dn.EVENT_ENGINE_LOG_OUT_OF_BAND_DATA_EXCEPTION.f67615h, e14);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m56962a(String str, String str2) {
        String strM56889e = C19994df.m56889e(this.f67556f);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("s", str).put("u", str2).put("t", System.currentTimeMillis());
            C20020ed.m57244d(strM56889e, jSONObject.toString());
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public final void m56988a(String str, String str2, String str3) {
        C19959c c19959cM56827m = this.f67555e.m56827m();
        String strM57260j = C20020ed.m57260j(str);
        String strM57251f = C20020ed.m57251f();
        int iM57222b = C20020ed.m57222b(C20020ed.m57185a());
        int iM57222b2 = C20020ed.m57222b(C20020ed.m57221b());
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C19971ck.m56642a(strM57260j, strM57251f, str2, jCurrentTimeMillis);
            C20006dr c20006dr = new C20006dr();
            c20006dr.put("t", "s");
            c20006dr.put("o", 0);
            c20006dr.put("w", Integer.valueOf(iM57222b));
            c20006dr.put("h", Integer.valueOf(iM57222b2));
            c20006dr.put("x", Integer.valueOf(iM57222b));
            c20006dr.put("y", Integer.valueOf(iM57222b2));
            c20006dr.put("r", str3);
            c20006dr.put(")", strM57251f);
            c20006dr.put("s", 0);
            c20006dr.put("pt", str);
            c20006dr.put("qmnative_version", c19959cM56827m.mo56568a());
            c20006dr.put("@", c19959cM56827m.mo56579l());
            c20006dr.put("test_config", Boolean.valueOf(C19994df.f67415w));
            c20006dr.put("g-c", c19959cM56827m.mo56570c());
            c20006dr.put("g-t", c19959cM56827m.mo56571d());
            c20006dr.put("url", strM57260j);
            c20006dr.put("z", Boolean.TRUE);
            c20006dr.put("d", Long.valueOf(jCurrentTimeMillis));
            c20006dr.put("ekey", C19995dg.m56898c());
            C20007ds c20007ds = new C20007ds();
            c20007ds.add(c20006dr);
            C20009du c20009du = new C20009du(strM57260j, jCurrentTimeMillis, c20007ds, new C20006dr());
            try {
                Cipher cipherM57117f = c20009du.m57117f();
                if (this.f67559i.m57115d().get("E") != null) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    C20007ds c20007ds2 = (C20007ds) this.f67559i.m57115d().get("E");
                    if (c20007ds2 != null) {
                        for (int i14 = 0; i14 < c20007ds2.size(); i14++) {
                            C20006dr c20006dr2 = c20007ds2.get(i14);
                            m56960a(c20006dr2, cipherM57117f);
                            c20006dr2.put("t", Long.valueOf(jCurrentTimeMillis2));
                            c20006dr2.put("d", 0);
                        }
                        c20009du.m57115d().putAll(this.f67559i.m57115d());
                    }
                }
                if (this.f67559i.m57116e() != null) {
                    Iterator<C20006dr> it = this.f67559i.m57116e().iterator();
                    while (it.hasNext()) {
                        C20006dr next = it.next();
                        m56960a(next, cipherM57117f);
                        c20009du.m57116e().add(next);
                    }
                }
                this.f67559i.m57118g();
            } catch (Exception unused) {
            }
            this.f67560j = jCurrentTimeMillis;
            if (this.f67553c.size() == 0) {
                this.f67553c.add(c20009du);
                m56961a(c20009du);
            } else {
                m56981a();
                synchronized (this.f67553c) {
                    this.f67553c.add(c20009du);
                }
            }
        } catch (Exception e14) {
            EnumC20002dn enumC20002dn = EnumC20002dn.EVENT_ENGINE_LOG_PAGE_EXCEPTION;
            C19989da.m56864a(enumC20002dn.f67615h, e14);
            C20012dx.m57162a(enumC20002dn);
        }
    }

    /* renamed from: a */
    private void m56963a(Throwable th4) {
        try {
            C20009du c20009du = this.f67553c.size() > 0 ? this.f67553c.get(0) : null;
            synchronized (this.f67553c) {
                try {
                    this.f67553c.clear();
                    if (c20009du != null) {
                        C20007ds c20007dsM57116e = c20009du.m57116e();
                        c20009du.m57118g();
                        if (c20007dsM57116e.size() > 0 && c20007dsM57116e.get(0).get("t") == "s") {
                            c20009du.m57116e().add(c20007dsM57116e.get(0));
                        }
                        this.f67553c.add(c20009du);
                        C20012dx.m57161a(-34, "Stop capture to prevent OutOfMemoryException", null, new C19991dc[0]);
                        C20012dx.m57161a(-20505, th4 + " " + Arrays.asList(th4.getStackTrace()), null, new C19991dc[0]);
                    }
                } finally {
                }
            }
        } catch (Exception unused) {
        }
        C20012dx.m57163a("Received OutOfMemory error. Stopping Quantum Metric SDK");
    }
}

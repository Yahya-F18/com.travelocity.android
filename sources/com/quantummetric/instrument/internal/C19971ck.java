package com.quantummetric.instrument.internal;

import android.os.Build;
import android.util.Base64;
import com.quantummetric.instrument.internal.RunnableC19976cp;
import io.ably.lib.transport.Defaults;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.ck */
/* loaded from: classes11.dex */
public final class C19971ck {

    /* renamed from: a */
    public static String f67141a;

    /* renamed from: b */
    public static String f67142b;

    /* renamed from: c */
    private static C20006dr f67143c;

    /* renamed from: a */
    public static void m56640a(C20009du c20009du, InterfaceC19972cl interfaceC19972cl, boolean z14, boolean z15, InterfaceC20018eb<String> interfaceC20018eb) throws UnsupportedEncodingException {
        C20006dr c20006dr = new C20006dr();
        c20006dr.put("T", "B");
        c20006dr.put("u", c20009du.m57111a());
        c20006dr.put("t", Long.valueOf(c20009du.m57114c()));
        c20006dr.put(Defaults.ABLY_VERSION_PARAM, Long.valueOf(System.currentTimeMillis()));
        c20006dr.put("z", 1);
        if (z15) {
            c20006dr.put("Q", 2);
        }
        if (!C19994df.f67412t) {
            String strM57113b = c20009du.m57113b();
            if (!z14) {
                c20006dr.put("H", strM57113b);
            }
            String str = c20009du.f67701c;
            if (!C20020ed.m57232b(str)) {
                c20006dr.put("s", str);
            }
            String str2 = c20009du.f67702d;
            if (!C20020ed.m57232b(str2)) {
                c20006dr.put("U", str2);
            }
        }
        byte[] bArrMo56647a = interfaceC19972cl.mo56647a();
        c20009du.m57112a(c20006dr, interfaceC19972cl, z15, bArrMo56647a.length);
        String strM57196a = C20020ed.m57196a(c20006dr);
        String str3 = f67141a + "?" + strM57196a;
        C19979cs c19979csM56809C = C19985cy.m56806a().m56809C();
        if (C19994df.f67412t) {
            c19979csM56809C.m56710a(bArrMo56647a, strM57196a, c20009du.m57114c(), z14, interfaceC20018eb);
        } else {
            m56644a(str3, bArrMo56647a, interfaceC20018eb);
        }
        if (c19979csM56809C.m56713b()) {
            c19979csM56809C.m56712b(interfaceC19972cl.mo56648b());
        }
    }

    /* renamed from: a */
    public static void m56641a(String str, String str2) {
        String str3 = String.format("https://%1$s-app.quantummetric.com/", str);
        C19973cm c19973cmM56820f = C19985cy.m56806a().m56820f();
        String strM56656b = c19973cmM56820f.m56656b();
        String strM56657c = c19973cmM56820f.m56657c();
        if (C20020ed.m57232b(strM56656b)) {
            f67141a = str3;
        } else {
            f67141a = strM56656b;
        }
        if (C20020ed.m57232b(strM56657c)) {
            f67142b = f67141a;
        } else {
            f67142b = strM56657c;
        }
        C19959c c19959cM56827m = C19985cy.m56806a().m56827m();
        if (C20020ed.m57232b(str2)) {
            str2 = c19959cM56827m.mo56578k();
        }
        C20006dr c20006dr = new C20006dr();
        c20006dr.put("browser", str2);
        c20006dr.put("browserMajorVersion", c19959cM56827m.m56882n());
        c20006dr.put("deviceName", C20020ed.m57238c());
        c20006dr.put("deviceType", "Android");
        c20006dr.put("os", Build.VERSION.RELEASE);
        c20006dr.put("osType", "Android");
        c20006dr.put("qmnative", c19959cM56827m.mo56568a());
        c20006dr.put("Content-Encoding", "deflate");
        f67143c = c20006dr;
    }

    /* renamed from: a */
    public static void m56642a(String str, String str2, String str3, long j14) throws IOException {
        C20006dr c20006dr = new C20006dr();
        c20006dr.put("Q", 1);
        c20006dr.put("Y", 1);
        c20006dr.put("X", str2);
        c20006dr.put("z", 1);
        c20006dr.put(Defaults.ABLY_VERSION_PARAM, Long.valueOf(j14));
        c20006dr.put("T", "B");
        c20006dr.put("u", str);
        String strM57196a = C20020ed.m57196a(c20006dr);
        byte[] bArrM57252f = C20020ed.m57252f(str3);
        C19979cs c19979csM56809C = C19985cy.m56806a().m56809C();
        if (C19994df.f67412t) {
            c19979csM56809C.m56709a(bArrM57252f, strM57196a, j14);
        } else {
            m56643a(strM57196a, bArrM57252f);
        }
        if (c19979csM56809C.m56713b()) {
            c19979csM56809C.m56712b(str3);
        }
    }

    /* renamed from: a */
    private static void m56643a(String str, byte[] bArr) {
        new RunnableC19976cp(f67142b + "?" + str, null).m56684a("POST").m56685a(bArr).m56687b();
    }

    /* renamed from: a */
    private static void m56644a(String str, byte[] bArr, final InterfaceC20018eb<String> interfaceC20018eb) {
        new RunnableC19976cp(str, new InterfaceC20018eb<RunnableC19976cp.a>() { // from class: com.quantummetric.instrument.internal.ck.1
            @Override // com.quantummetric.instrument.internal.InterfaceC20018eb
            /* renamed from: a */
            public final /* bridge */ /* synthetic */ void mo56291a(RunnableC19976cp.a aVar) {
                RunnableC19976cp.a aVar2 = aVar;
                InterfaceC20018eb interfaceC20018eb2 = interfaceC20018eb;
                if (interfaceC20018eb2 != null) {
                    interfaceC20018eb2.mo56291a(aVar2.f67181b);
                }
            }
        }).m56684a("POST").m56683a(f67143c).m56685a(bArr).m56687b();
    }

    /* renamed from: a */
    public static void m56645a(JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("q");
        String string2 = jSONObject.getString("p");
        if (C20020ed.m57220a(string2, string)) {
            return;
        }
        m56643a(string, Base64.decode(string2, 0));
    }

    /* renamed from: a */
    public static void m56646a(JSONObject jSONObject, String str, String str2, String str3, InterfaceC20018eb<String> interfaceC20018eb) throws JSONException {
        String string = jSONObject.getString("e");
        String string2 = jSONObject.getString("q");
        C20006dr c20006dr = new C20006dr();
        if (!C20020ed.m57232b(str3)) {
            c20006dr.put("H", str3);
        }
        if (!C20020ed.m57232b(str)) {
            c20006dr.put("s", str);
        }
        if (!C20020ed.m57232b(str2)) {
            c20006dr.put("U", str2);
        }
        if (c20006dr.size() > 0) {
            string2 = string2 + "&" + C20020ed.m57196a(c20006dr);
        }
        m56644a(f67141a + "?" + string2, Base64.decode(string, 0), interfaceC20018eb);
    }
}

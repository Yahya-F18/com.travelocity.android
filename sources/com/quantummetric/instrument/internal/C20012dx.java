package com.quantummetric.instrument.internal;

import android.util.Log;
import com.quantummetric.instrument.CriticalErrorListener;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.dx */
/* loaded from: classes11.dex */
public final class C20012dx {
    /* renamed from: a */
    public static void m57160a() {
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        if (c19985cyM56806a.m56816b()) {
            c19985cyM56806a.m56819e().m57159o();
        }
    }

    /* renamed from: a */
    public static void m57161a(int i14, String str, JSONObject jSONObject, C19991dc... c19991dcArr) {
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        if (c19985cyM56806a.m56816b()) {
            c19985cyM56806a.m56831q().m56917a(i14, str, jSONObject, c19991dcArr);
            return;
        }
        C19991dc c19991dc = C19999dk.f67601g;
        for (C19991dc c19991dc2 : c19991dcArr) {
            if (c19991dc2 == c19991dc) {
                Log.w("QM Native SDK", "Capture is currently uninitialized. Please call initialize and start first.");
                return;
            }
        }
    }

    /* renamed from: a */
    public static void m57162a(EnumC20002dn enumC20002dn) {
        m57163a("Internal Error. Stopping Quantum Metric SDK. Error Code: " + enumC20002dn.f67615h);
    }

    /* renamed from: a */
    public static void m57163a(String str) {
        CriticalErrorListener criticalErrorListenerM56825k;
        if (str != null && (criticalErrorListenerM56825k = C19985cy.m56806a().m56825k()) != null) {
            try {
                criticalErrorListenerM56825k.onError(str);
            } catch (Exception unused) {
            }
        }
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        if (c19985cyM56806a.m56816b()) {
            c19985cyM56806a.m56819e().m57159o();
        }
    }
}

package com.quantummetric.instrument.internal;

import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.e */
/* loaded from: classes11.dex */
public final class C20015e extends JSONObject {

    /* renamed from: com.quantummetric.instrument.internal.e$a */
    public enum a {
        l,
        w,
        p,
        c
    }

    private C20015e() {
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.quantummetric.instrument.internal.C20015e m57171a(android.view.View r1) {
        /*
            int r0 = com.quantummetric.instrument.internal.C19994df.f67405m
            if (r0 == 0) goto Lf
            java.lang.Object r1 = r1.getTag(r0)
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto Lf
            java.lang.String r1 = (java.lang.String) r1
            goto L11
        Lf:
            java.lang.String r1 = ""
        L11:
            boolean r0 = com.quantummetric.instrument.internal.C20020ed.m57232b(r1)
            if (r0 != 0) goto L25
            java.lang.String r0 = "{"
            boolean r0 = r1.startsWith(r0)
            if (r0 == 0) goto L25
            com.quantummetric.instrument.internal.e r0 = new com.quantummetric.instrument.internal.e     // Catch: java.lang.Throwable -> L25
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L25
            return r0
        L25:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C20015e.m57171a(android.view.View):com.quantummetric.instrument.internal.e");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0011  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m57173b(android.view.View r2) {
        /*
            int r0 = com.quantummetric.instrument.internal.C19994df.f67405m
            java.lang.String r1 = ""
            if (r0 == 0) goto L11
            java.lang.Object r2 = r2.getTag(r0)
            boolean r0 = r2 instanceof java.lang.String
            if (r0 == 0) goto L11
            java.lang.String r2 = (java.lang.String) r2
            goto L12
        L11:
            r2 = r1
        L12:
            boolean r0 = com.quantummetric.instrument.internal.C20020ed.m57232b(r2)
            if (r0 != 0) goto L21
            java.lang.String r0 = "{"
            boolean r0 = r2.startsWith(r0)
            if (r0 != 0) goto L21
            return r2
        L21:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C20015e.m57173b(android.view.View):java.lang.String");
    }

    private C20015e(@NonNull String str) throws JSONException {
        super(str);
    }

    /* renamed from: a */
    public static C20015e m57172a(JSONObject jSONObject) {
        C20015e c20015e = null;
        try {
            for (a aVar : a.values()) {
                String strOptString = jSONObject.optString("rn_".concat(String.valueOf(aVar.name())));
                if (!C20020ed.m57232b(strOptString)) {
                    if (c20015e == null) {
                        c20015e = new C20015e();
                    }
                    c20015e.put(aVar.name(), strOptString);
                }
            }
        } catch (Throwable unused) {
        }
        return c20015e;
    }

    /* renamed from: a */
    public final void m57174a(C20001dm c20001dm) {
        for (a aVar : a.values()) {
            String strName = aVar.name();
            c20001dm.m57020a("rn-".concat(String.valueOf(strName)), optString(strName));
        }
    }

    /* renamed from: a */
    public final boolean m57175a(C20015e c20015e) {
        boolean zEquals = c20015e != null;
        if (zEquals) {
            for (a aVar : a.values()) {
                String strOptString = optString(aVar.name());
                if (!C20020ed.m57232b(strOptString) && !(zEquals = strOptString.equals(c20015e.optString(aVar.name())))) {
                    return zEquals;
                }
            }
        }
        return zEquals;
    }
}

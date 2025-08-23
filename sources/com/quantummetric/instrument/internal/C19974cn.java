package com.quantummetric.instrument.internal;

import androidx.annotation.NonNull;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.cn */
/* loaded from: classes11.dex */
public final class C19974cn {

    /* renamed from: a */
    final boolean f67162a;

    /* renamed from: b */
    private final JSONObject f67163b;

    /* renamed from: c */
    private final C20013dy f67164c;

    public C19974cn(JSONObject jSONObject, C20013dy c20013dy) throws JSONException {
        this.f67163b = m56665b(jSONObject);
        this.f67164c = c20013dy;
        this.f67162a = !jSONObject.equals(r0);
    }

    @NonNull
    /* renamed from: d */
    private JSONArray m56666d() throws JSONException {
        if (!this.f67163b.has("fontsArray")) {
            this.f67163b.put("fontsArray", new JSONArray());
        }
        return this.f67163b.getJSONArray("fontsArray");
    }

    /* renamed from: a */
    public final String m56667a(JSONObject jSONObject) throws JSONException {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("@font-face { font-family: \"");
        sb4.append(jSONObject.getString("fontFamily"));
        sb4.append("\"; src: url(\"");
        sb4.append(this.f67164c.m57166a(Long.valueOf(jSONObject.getLong("fontHash"))));
        sb4.append("\") format(\"");
        sb4.append(jSONObject.optString("fontFormat", "opentype"));
        sb4.append("\"); ");
        if (jSONObject.has("fontWeight")) {
            sb4.append("font-weight: ");
            sb4.append(jSONObject.getInt("fontWeight"));
            sb4.append(";");
        }
        if (jSONObject.has("fontStyle")) {
            sb4.append("font-style: ");
            sb4.append(jSONObject.getString("fontStyle"));
            sb4.append(";");
        }
        sb4.append("}");
        return sb4.toString();
    }

    /* renamed from: b */
    public final StringBuilder m56671b() throws JSONException {
        StringBuilder sb4 = new StringBuilder();
        JSONArray jSONArrayM56666d = m56666d();
        for (int i14 = 0; i14 < jSONArrayM56666d.length(); i14++) {
            sb4.append(m56667a(jSONArrayM56666d.getJSONObject(i14)));
            sb4.append("\n");
        }
        return sb4;
    }

    /* renamed from: c */
    public final int m56673c() {
        try {
            return m56666d().length();
        } catch (JSONException unused) {
            return 0;
        }
    }

    @NonNull
    public final String toString() {
        return this.f67163b.toString();
    }

    /* renamed from: b */
    private static JSONObject m56665b(JSONObject jSONObject) throws JSONException {
        try {
            Iterator<String> itKeys = jSONObject.keys();
            if (itKeys.hasNext() && "fontsArray".equals(itKeys.next())) {
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            Iterator<String> itKeys2 = jSONObject.keys();
            while (itKeys2.hasNext()) {
                String next = itKeys2.next();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("fontFamily", next);
                jSONObject3.put("fontHash", jSONObject.getLong(next));
                jSONArray.put(jSONObject3);
            }
            jSONObject2.put("fontsArray", jSONArray);
            return jSONObject2;
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    /* renamed from: a */
    public final JSONObject m56668a() {
        return this.f67163b;
    }

    /* renamed from: a */
    public final JSONObject m56669a(String str, long j14) throws JSONException {
        return m56663a(str, j14, null, null, null);
    }

    /* renamed from: b */
    public final void m56672b(String str) throws JSONException, NumberFormatException {
        JSONObject jSONObject = new JSONObject(str);
        m56663a(jSONObject.getString("fontFamily"), jSONObject.getLong("fontHash"), jSONObject.has("fontFormat") ? jSONObject.getString("fontFormat") : null, jSONObject.has("fontWeight") ? Integer.valueOf(jSONObject.getInt("fontWeight")) : null, jSONObject.has("fontStyle") ? jSONObject.getString("fontStyle") : null);
    }

    /* renamed from: a */
    private JSONObject m56663a(String str, long j14, String str2, Integer num, String str3) throws JSONException {
        JSONObject jSONObjectM56664a = m56664a(str, Long.valueOf(j14), num, str3);
        if (jSONObjectM56664a != null) {
            return jSONObjectM56664a;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontFamily", str);
        jSONObject.put("fontHash", j14);
        if (str2 == null) {
            str2 = "opentype";
        }
        jSONObject.put("fontFormat", str2);
        if (num != null) {
            jSONObject.put("fontWeight", num.intValue());
        }
        if (str3 != null) {
            jSONObject.put("fontStyle", str3);
        }
        m56666d().put(jSONObject);
        return jSONObject;
    }

    /* renamed from: a */
    private JSONObject m56664a(String str, Long l14, Integer num, String str2) throws JSONException {
        JSONArray jSONArrayM56666d = m56666d();
        int i14 = 0;
        while (true) {
            if (i14 >= jSONArrayM56666d.length()) {
                return null;
            }
            JSONObject jSONObject = jSONArrayM56666d.getJSONObject(i14);
            Long lValueOf = jSONObject.has("fontHash") ? Long.valueOf(jSONObject.getLong("fontHash")) : null;
            if (l14 == null || l14.equals(lValueOf)) {
                String string = jSONObject.has("fontStyle") ? jSONObject.getString("fontStyle") : null;
                if ((str2 == null || str2.equals(string)) && (str2 != null || string == null)) {
                    Integer numValueOf = jSONObject.has("fontWeight") ? Integer.valueOf(jSONObject.getInt("fontWeight")) : null;
                    if ((num == null || num.equals(numValueOf)) && ((num != null || numValueOf == null) && jSONObject.getString("fontFamily").equals(str))) {
                        return jSONObject;
                    }
                }
            }
            i14++;
        }
    }

    /* renamed from: a */
    public final boolean m56670a(String str) throws JSONException {
        return m56664a(str, null, null, null) != null;
    }
}

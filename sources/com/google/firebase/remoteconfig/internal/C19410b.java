package com.google.firebase.remoteconfig.internal;

import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ConfigContainer.java */
/* renamed from: com.google.firebase.remoteconfig.internal.b */
/* loaded from: classes10.dex */
public class C19410b {

    /* renamed from: h */
    public static final Date f64139h = new Date(0);

    /* renamed from: a */
    public JSONObject f64140a;

    /* renamed from: b */
    public JSONObject f64141b;

    /* renamed from: c */
    public Date f64142c;

    /* renamed from: d */
    public JSONArray f64143d;

    /* renamed from: e */
    public JSONObject f64144e;

    /* renamed from: f */
    public long f64145f;

    /* renamed from: g */
    public JSONArray f64146g;

    /* compiled from: ConfigContainer.java */
    /* renamed from: com.google.firebase.remoteconfig.internal.b$b */
    public static class b {

        /* renamed from: a */
        public JSONObject f64147a;

        /* renamed from: b */
        public Date f64148b;

        /* renamed from: c */
        public JSONArray f64149c;

        /* renamed from: d */
        public JSONObject f64150d;

        /* renamed from: e */
        public long f64151e;

        /* renamed from: f */
        public JSONArray f64152f;

        /* renamed from: a */
        public C19410b m53762a() throws JSONException {
            return new C19410b(this.f64147a, this.f64148b, this.f64149c, this.f64150d, this.f64151e, this.f64152f);
        }

        /* renamed from: b */
        public b m53763b(JSONObject jSONObject) {
            try {
                this.f64147a = new JSONObject(jSONObject.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        /* renamed from: c */
        public b m53764c(JSONArray jSONArray) {
            try {
                this.f64149c = new JSONArray(jSONArray.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        /* renamed from: d */
        public b m53765d(Date date) {
            this.f64148b = date;
            return this;
        }

        /* renamed from: e */
        public b m53766e(JSONObject jSONObject) {
            try {
                this.f64150d = new JSONObject(jSONObject.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        /* renamed from: f */
        public b m53767f(JSONArray jSONArray) {
            try {
                this.f64152f = new JSONArray(jSONArray.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        /* renamed from: g */
        public b m53768g(long j14) {
            this.f64151e = j14;
            return this;
        }

        public b() {
            this.f64147a = new JSONObject();
            this.f64148b = C19410b.f64139h;
            this.f64149c = new JSONArray();
            this.f64150d = new JSONObject();
            this.f64151e = 0L;
            this.f64152f = new JSONArray();
        }
    }

    /* renamed from: b */
    public static C19410b m53751b(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("personalization_metadata_key");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rollout_metadata_key");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        return new C19410b(jSONObject.getJSONObject("configs_key"), new Date(jSONObject.getLong("fetch_time_key")), jSONObject.getJSONArray("abt_experiments_key"), jSONObject2, jSONObject.optLong("template_version_number_key"), jSONArrayOptJSONArray);
    }

    /* renamed from: d */
    public static C19410b m53752d(JSONObject jSONObject) throws JSONException {
        return m53751b(new JSONObject(jSONObject.toString()));
    }

    /* renamed from: l */
    public static b m53753l() {
        return new b();
    }

    /* renamed from: c */
    public final Map<String, Map<String, String>> m53754c() throws JSONException {
        HashMap map = new HashMap();
        for (int i14 = 0; i14 < m53760j().length(); i14++) {
            JSONObject jSONObject = m53760j().getJSONObject(i14);
            String string = jSONObject.getString("rolloutId");
            String string2 = jSONObject.getString("variantId");
            JSONArray jSONArray = jSONObject.getJSONArray("affectedParameterKeys");
            for (int i15 = 0; i15 < jSONArray.length(); i15++) {
                String string3 = jSONArray.getString(i15);
                if (!map.containsKey(string3)) {
                    map.put(string3, new HashMap());
                }
                Map map2 = (Map) map.get(string3);
                if (map2 != null) {
                    map2.put(string, string2);
                }
            }
        }
        return map;
    }

    /* renamed from: e */
    public JSONArray m53755e() {
        return this.f64143d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19410b) {
            return this.f64140a.toString().equals(((C19410b) obj).toString());
        }
        return false;
    }

    /* renamed from: f */
    public Set<String> m53756f(C19410b c19410b) throws JSONException {
        JSONObject jSONObjectM53757g = m53752d(c19410b.f64140a).m53757g();
        Map<String, Map<String, String>> mapM53754c = m53754c();
        Map<String, Map<String, String>> mapM53754c2 = c19410b.m53754c();
        HashSet hashSet = new HashSet();
        Iterator<String> itKeys = m53757g().keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!c19410b.m53757g().has(next)) {
                hashSet.add(next);
            } else if (!m53757g().get(next).equals(c19410b.m53757g().get(next))) {
                hashSet.add(next);
            } else if ((m53759i().has(next) && !c19410b.m53759i().has(next)) || (!m53759i().has(next) && c19410b.m53759i().has(next))) {
                hashSet.add(next);
            } else if (m53759i().has(next) && c19410b.m53759i().has(next) && !m53759i().getJSONObject(next).toString().equals(c19410b.m53759i().getJSONObject(next).toString())) {
                hashSet.add(next);
            } else if (mapM53754c.containsKey(next) != mapM53754c2.containsKey(next)) {
                hashSet.add(next);
            } else if (mapM53754c.containsKey(next) && mapM53754c2.containsKey(next) && !mapM53754c.get(next).equals(mapM53754c2.get(next))) {
                hashSet.add(next);
            } else {
                jSONObjectM53757g.remove(next);
            }
        }
        Iterator<String> itKeys2 = jSONObjectM53757g.keys();
        while (itKeys2.hasNext()) {
            hashSet.add(itKeys2.next());
        }
        return hashSet;
    }

    /* renamed from: g */
    public JSONObject m53757g() {
        return this.f64141b;
    }

    /* renamed from: h */
    public Date m53758h() {
        return this.f64142c;
    }

    public int hashCode() {
        return this.f64140a.hashCode();
    }

    /* renamed from: i */
    public JSONObject m53759i() {
        return this.f64144e;
    }

    /* renamed from: j */
    public JSONArray m53760j() {
        return this.f64146g;
    }

    /* renamed from: k */
    public long m53761k() {
        return this.f64145f;
    }

    public String toString() {
        return this.f64140a.toString();
    }

    public C19410b(JSONObject jSONObject, Date date, JSONArray jSONArray, JSONObject jSONObject2, long j14, JSONArray jSONArray2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("configs_key", jSONObject);
        jSONObject3.put("fetch_time_key", date.getTime());
        jSONObject3.put("abt_experiments_key", jSONArray);
        jSONObject3.put("personalization_metadata_key", jSONObject2);
        jSONObject3.put("template_version_number_key", j14);
        jSONObject3.put("rollout_metadata_key", jSONArray2);
        this.f64141b = jSONObject;
        this.f64142c = date;
        this.f64143d = jSONArray;
        this.f64144e = jSONObject2;
        this.f64145f = j14;
        this.f64146g = jSONArray2;
        this.f64140a = jSONObject3;
    }
}

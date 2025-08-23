package com.google.firebase.remoteconfig.internal;

import android.content.SharedPreferences;
import ep3.C25408j;
import ep3.InterfaceC25407i;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ConfigSharedPrefsClient.java */
/* renamed from: com.google.firebase.remoteconfig.internal.e */
/* loaded from: classes10.dex */
public class C19413e {

    /* renamed from: f */
    public static final Date f64192f = new Date(-1);

    /* renamed from: g */
    public static final Date f64193g = new Date(-1);

    /* renamed from: a */
    public final SharedPreferences f64194a;

    /* renamed from: b */
    public final Object f64195b = new Object();

    /* renamed from: c */
    public final Object f64196c = new Object();

    /* renamed from: d */
    public final Object f64197d = new Object();

    /* renamed from: e */
    public final Object f64198e = new Object();

    /* compiled from: ConfigSharedPrefsClient.java */
    /* renamed from: com.google.firebase.remoteconfig.internal.e$a */
    public static class a {

        /* renamed from: a */
        public int f64199a;

        /* renamed from: b */
        public Date f64200b;

        public a(int i14, Date date) {
            this.f64199a = i14;
            this.f64200b = date;
        }

        /* renamed from: a */
        public Date m53849a() {
            return this.f64200b;
        }

        /* renamed from: b */
        public int m53850b() {
            return this.f64199a;
        }
    }

    /* compiled from: ConfigSharedPrefsClient.java */
    /* renamed from: com.google.firebase.remoteconfig.internal.e$b */
    public static class b {

        /* renamed from: a */
        public int f64201a;

        /* renamed from: b */
        public Date f64202b;

        public b(int i14, Date date) {
            this.f64201a = i14;
            this.f64202b = date;
        }

        /* renamed from: a */
        public Date m53851a() {
            return this.f64202b;
        }

        /* renamed from: b */
        public int m53852b() {
            return this.f64201a;
        }
    }

    public C19413e(SharedPreferences sharedPreferences) {
        this.f64194a = sharedPreferences;
    }

    /* renamed from: a */
    public a m53831a() {
        a aVar;
        synchronized (this.f64196c) {
            aVar = new a(this.f64194a.getInt("num_failed_fetches", 0), new Date(this.f64194a.getLong("backoff_end_time_in_millis", -1L)));
        }
        return aVar;
    }

    /* renamed from: b */
    public Map<String, String> m53832b() {
        try {
            JSONObject jSONObject = new JSONObject(this.f64194a.getString("customSignals", "{}"));
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next));
            }
            return map;
        } catch (JSONException unused) {
            return new HashMap();
        }
    }

    /* renamed from: c */
    public long m53833c() {
        return this.f64194a.getLong("fetch_timeout_in_seconds", 60L);
    }

    /* renamed from: d */
    public InterfaceC25407i m53834d() {
        C19414f c19414fM53855a;
        synchronized (this.f64195b) {
            long j14 = this.f64194a.getLong("last_fetch_time_in_millis", -1L);
            int i14 = this.f64194a.getInt("last_fetch_status", 0);
            c19414fM53855a = C19414f.m53853b().m53857c(i14).m53858d(j14).m53856b(new C25408j.b().m75346d(this.f64194a.getLong("fetch_timeout_in_seconds", 60L)).m75347e(this.f64194a.getLong("minimum_fetch_interval_in_seconds", C19411c.f64153j)).m75345c()).m53855a();
        }
        return c19414fM53855a;
    }

    /* renamed from: e */
    public String m53835e() {
        return this.f64194a.getString("last_fetch_etag", null);
    }

    /* renamed from: f */
    public Date m53836f() {
        return new Date(this.f64194a.getLong("last_fetch_time_in_millis", -1L));
    }

    /* renamed from: g */
    public long m53837g() {
        return this.f64194a.getLong("last_template_version", 0L);
    }

    /* renamed from: h */
    public long m53838h() {
        return this.f64194a.getLong("minimum_fetch_interval_in_seconds", C19411c.f64153j);
    }

    /* renamed from: i */
    public b m53839i() {
        b bVar;
        synchronized (this.f64197d) {
            bVar = new b(this.f64194a.getInt("num_failed_realtime_streams", 0), new Date(this.f64194a.getLong("realtime_backoff_end_time_in_millis", -1L)));
        }
        return bVar;
    }

    /* renamed from: j */
    public void m53840j() {
        m53842l(0, f64193g);
    }

    /* renamed from: k */
    public void m53841k() {
        m53845o(0, f64193g);
    }

    /* renamed from: l */
    public void m53842l(int i14, Date date) {
        synchronized (this.f64196c) {
            this.f64194a.edit().putInt("num_failed_fetches", i14).putLong("backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    /* renamed from: m */
    public void m53843m(String str) {
        synchronized (this.f64195b) {
            this.f64194a.edit().putString("last_fetch_etag", str).apply();
        }
    }

    /* renamed from: n */
    public void m53844n(long j14) {
        synchronized (this.f64195b) {
            this.f64194a.edit().putLong("last_template_version", j14).apply();
        }
    }

    /* renamed from: o */
    public void m53845o(int i14, Date date) {
        synchronized (this.f64197d) {
            this.f64194a.edit().putInt("num_failed_realtime_streams", i14).putLong("realtime_backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    /* renamed from: p */
    public void m53846p() {
        synchronized (this.f64195b) {
            this.f64194a.edit().putInt("last_fetch_status", 1).apply();
        }
    }

    /* renamed from: q */
    public void m53847q(Date date) {
        synchronized (this.f64195b) {
            this.f64194a.edit().putInt("last_fetch_status", -1).putLong("last_fetch_time_in_millis", date.getTime()).apply();
        }
    }

    /* renamed from: r */
    public void m53848r() {
        synchronized (this.f64195b) {
            this.f64194a.edit().putInt("last_fetch_status", 2).apply();
        }
    }
}

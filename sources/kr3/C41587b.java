package kr3;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ApiRequest.java */
/* renamed from: kr3.b */
/* loaded from: classes11.dex */
public class C41587b {

    /* renamed from: a */
    public final c f165305a;

    /* renamed from: b */
    public final String f165306b;

    /* renamed from: c */
    public final Map<String, String> f165307c;

    /* renamed from: d */
    public final JSONObject f165308d;

    /* compiled from: ApiRequest.java */
    /* renamed from: kr3.b$b */
    public static class b {

        /* renamed from: a */
        public final c f165309a;

        /* renamed from: b */
        public final String f165310b;

        /* renamed from: c */
        public Map<String, String> f165311c = new HashMap();

        /* renamed from: d */
        public JSONObject f165312d = new JSONObject();

        public b(c cVar, String str) {
            this.f165309a = cVar;
            this.f165310b = str;
        }

        /* renamed from: e */
        public C41587b m131072e() {
            return new C41587b(this);
        }

        /* renamed from: f */
        public b m131073f(JSONObject jSONObject) {
            this.f165312d = jSONObject;
            return this;
        }
    }

    /* compiled from: ApiRequest.java */
    /* renamed from: kr3.b$c */
    public enum c {
        POST("POST");


        /* renamed from: d */
        public final String f165315d;

        c(String str) {
            this.f165315d = str;
        }

        /* renamed from: b */
        public String m131075b() {
            return this.f165315d;
        }
    }

    /* renamed from: a */
    public JSONObject m131064a() {
        return this.f165308d;
    }

    /* renamed from: b */
    public Map<String, String> m131065b() {
        return this.f165307c;
    }

    /* renamed from: c */
    public String m131066c() {
        return this.f165306b;
    }

    /* renamed from: d */
    public c m131067d() {
        return this.f165305a;
    }

    public C41587b(b bVar) {
        this.f165305a = bVar.f165309a;
        this.f165306b = bVar.f165310b;
        this.f165307c = bVar.f165311c;
        this.f165308d = bVar.f165312d;
    }
}

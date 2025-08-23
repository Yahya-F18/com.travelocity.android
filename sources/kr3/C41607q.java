package kr3;

import android.util.Log;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Event.java */
/* renamed from: kr3.q */
/* loaded from: classes11.dex */
public class C41607q {

    /* renamed from: g */
    public static final String f165394g = "q";

    /* renamed from: a */
    public final UUID f165395a;

    /* renamed from: b */
    public final long f165396b;

    /* renamed from: c */
    public final String f165397c;

    /* renamed from: d */
    public final c f165398d;

    /* renamed from: e */
    public final String f165399e;

    /* renamed from: f */
    public final JSONObject f165400f;

    /* compiled from: Event.java */
    /* renamed from: kr3.q$a */
    public enum a {
        DEEPLINK_OPENED("btn:deeplink-opened");


        /* renamed from: d */
        public final String f165403d;

        a(String str) {
            this.f165403d = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f165403d;
        }
    }

    /* compiled from: Event.java */
    /* renamed from: kr3.q$b */
    public enum b {
        URL("url");


        /* renamed from: d */
        public final String f165406d;

        b(String str) {
            this.f165406d = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f165406d;
        }
    }

    /* compiled from: Event.java */
    /* renamed from: kr3.q$c */
    public enum c {
        BUTTON("button"),
        CUSTOM(C20312i.a.f69510m);


        /* renamed from: d */
        public final String f165410d;

        c(String str) {
            this.f165410d = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f165410d;
        }
    }

    public C41607q(a aVar, String str) {
        this(aVar.f165403d, c.BUTTON, str, null);
    }

    /* renamed from: a */
    public final void m131165a(String str, String str2) throws JSONException {
        try {
            this.f165400f.put(str, str2);
        } catch (JSONException e14) {
            Log.e(f165394g, String.format("Error adding property [%s] to event [%s]", str, this.f165397c), e14);
        }
    }

    /* renamed from: b */
    public void m131166b(b bVar, String str) throws JSONException {
        m131165a(bVar.f165406d, str);
    }

    /* renamed from: c */
    public String m131167c() {
        return this.f165397c;
    }

    /* renamed from: d */
    public JSONObject m131168d() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", this.f165397c);
        jSONObject.put("source", this.f165398d.f165410d);
        jSONObject.put("source_token", this.f165399e);
        jSONObject.put("time", C41602l.m131138b(this.f165396b));
        jSONObject.put("uuid", this.f165395a.toString());
        jSONObject.put("value", this.f165400f);
        if (this.f165398d == c.CUSTOM && this.f165400f.length() > 0) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("extra", this.f165400f);
            jSONObject.put("value", jSONObject2);
        }
        return jSONObject;
    }

    public C41607q(String str, c cVar, String str2, Map<String, String> map) throws JSONException {
        this.f165395a = UUID.randomUUID();
        this.f165396b = System.currentTimeMillis();
        this.f165397c = str;
        this.f165398d = cVar;
        this.f165399e = str2;
        this.f165400f = new JSONObject();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                m131165a(entry.getKey(), entry.getValue());
            }
        }
    }
}

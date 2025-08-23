package kr3;

import org.json.JSONObject;

/* compiled from: NetworkResponse.java */
/* renamed from: kr3.x */
/* loaded from: classes11.dex */
public class C41614x {

    /* renamed from: a */
    public int f165428a;

    /* renamed from: b */
    public JSONObject f165429b;

    public C41614x(int i14, JSONObject jSONObject) {
        this.f165428a = i14;
        this.f165429b = jSONObject;
    }

    /* renamed from: a */
    public JSONObject m131187a() {
        return this.f165429b;
    }

    public String toString() {
        return "[Status Code]: " + this.f165428a + "\n[Body]: " + this.f165429b.toString();
    }
}

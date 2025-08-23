package lb;

import android.content.Context;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p668vb.C77523a;

/* renamed from: lb.g */
/* loaded from: classes12.dex */
public final class C43352g {

    /* renamed from: b */
    public final C43374v f173382b;

    /* renamed from: d */
    public final C43354h f173384d;

    /* renamed from: e */
    public final C43358j f173385e;

    /* renamed from: f */
    public final C43349e0 f173386f;

    /* renamed from: g */
    public final C43346d f173387g;

    /* renamed from: h */
    public final C43376x f173388h;

    /* renamed from: a */
    public final C43365m0 f173381a = new C43365m0();

    /* renamed from: c */
    public final C43361k0 f173383c = new C43361k0();

    public C43352g(Context context) {
        this.f173382b = new C43374v(context);
        this.f173384d = new C43354h(context);
        this.f173385e = new C43358j(context);
        this.f173386f = new C43349e0(context);
        this.f173387g = new C43346d(context);
        this.f173388h = new C43376x(context);
    }

    /* renamed from: a */
    public final JSONObject m136761a() throws JSONException {
        C77523a.f316094b.m243260b(4, "DeviceFingerprint", "Collecting fingerprint signals", new Throwable[0]);
        InterfaceC43353g0[] interfaceC43353g0Arr = {this.f173381a, this.f173382b, this.f173383c, this.f173384d, this.f173385e, this.f173386f, this.f173387g, this.f173388h};
        JSONObject jSONObject = new JSONObject();
        try {
            AbstractC43350f.f173378a = "";
            jSONObject.put("mobile_sdk__build_version", "2.11.0(1)");
            for (int i14 = 0; i14 < 8; i14++) {
                Iterator it = interfaceC43353g0Arr[i14].mo136749a().iterator();
                while (it.hasNext()) {
                    C43351f0 c43351f0 = (C43351f0) it.next();
                    Object obj = c43351f0.f173380b;
                    if (obj instanceof List) {
                        jSONObject.put(c43351f0.f173379a, new JSONArray((Collection) c43351f0.f173380b));
                    } else {
                        jSONObject.put(c43351f0.f173379a, obj);
                    }
                }
            }
            String str = AbstractC43350f.f173378a;
            if (!str.isEmpty()) {
                jSONObject.put("mobile_sdk__errors", str);
            }
            return jSONObject;
        } catch (Exception e14) {
            C77523a.f316094b.m243260b(6, "DeviceFingerprint", "Error collecting signals", e14);
            return jSONObject;
        }
    }
}

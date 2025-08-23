package fp3;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.firebase.remoteconfig.internal.C19410b;
import en3.InterfaceC25292a;
import go3.InterfaceC30523b;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Personalization.java */
/* renamed from: fp3.r */
/* loaded from: classes10.dex */
public class C27829r {

    /* renamed from: a */
    public final InterfaceC30523b<InterfaceC25292a> f103026a;

    /* renamed from: b */
    public final Map<String, String> f103027b = Collections.synchronizedMap(new HashMap());

    public C27829r(InterfaceC30523b<InterfaceC25292a> interfaceC30523b) {
        this.f103026a = interfaceC30523b;
    }

    /* renamed from: a */
    public void m82941a(@NonNull String str, @NonNull C19410b c19410b) {
        JSONObject jSONObjectOptJSONObject;
        InterfaceC25292a interfaceC25292a = this.f103026a.get();
        if (interfaceC25292a == null) {
            return;
        }
        JSONObject jSONObjectM53759i = c19410b.m53759i();
        if (jSONObjectM53759i.length() < 1) {
            return;
        }
        JSONObject jSONObjectM53757g = c19410b.m53757g();
        if (jSONObjectM53757g.length() >= 1 && (jSONObjectOptJSONObject = jSONObjectM53759i.optJSONObject(str)) != null) {
            String strOptString = jSONObjectOptJSONObject.optString("choiceId");
            if (strOptString.isEmpty()) {
                return;
            }
            synchronized (this.f103027b) {
                try {
                    if (strOptString.equals(this.f103027b.get(str))) {
                        return;
                    }
                    this.f103027b.put(str, strOptString);
                    Bundle bundle = new Bundle();
                    bundle.putString("arm_key", str);
                    bundle.putString("arm_value", jSONObjectM53757g.optString(str));
                    bundle.putString("personalization_id", jSONObjectOptJSONObject.optString("personalizationId"));
                    bundle.putInt("arm_index", jSONObjectOptJSONObject.optInt("armIndex", -1));
                    bundle.putString("group", jSONObjectOptJSONObject.optString("group"));
                    interfaceC25292a.mo75059a("fp", "personalization_assignment", bundle);
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("_fpid", strOptString);
                    interfaceC25292a.mo75059a("fp", "_fpc", bundle2);
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }
}

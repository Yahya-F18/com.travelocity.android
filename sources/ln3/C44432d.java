package ln3;

import android.os.Bundle;
import androidx.annotation.NonNull;
import kn3.C40948g;
import mn3.InterfaceC52639a;
import mn3.InterfaceC52640b;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BreadcrumbAnalyticsEventReceiver.java */
/* renamed from: ln3.d */
/* loaded from: classes10.dex */
public class C44432d implements InterfaceC44430b, InterfaceC52640b {

    /* renamed from: a */
    public InterfaceC52639a f178342a;

    @NonNull
    /* renamed from: c */
    public static String m139883c(@NonNull String str, @NonNull Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    @Override // mn3.InterfaceC52640b
    /* renamed from: a */
    public void mo111577a(InterfaceC52639a interfaceC52639a) {
        this.f178342a = interfaceC52639a;
        C40948g.m122788f().m122790b("Registered Firebase Analytics event receiver for breadcrumbs");
    }

    @Override // ln3.InterfaceC44430b
    /* renamed from: b */
    public void mo139882b(@NonNull String str, @NonNull Bundle bundle) {
        InterfaceC52639a interfaceC52639a = this.f178342a;
        if (interfaceC52639a != null) {
            try {
                interfaceC52639a.mo165381a("$A$:" + m139883c(str, bundle));
            } catch (JSONException unused) {
                C40948g.m122788f().m122798k("Unable to serialize Firebase Analytics event to breadcrumb.");
            }
        }
    }
}

package kr3;

import android.util.Log;
import com.expedia.bookings.utils.Constants;
import com.p063eg.clickstream.serde.Key;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import com.usebutton.merchant.exception.ButtonNetworkException;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kr3.C41587b;
import kr3.C41588b0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ButtonApiImpl.java */
/* renamed from: kr3.d */
/* loaded from: classes11.dex */
public final class C41591d implements InterfaceC41589c {

    /* renamed from: b */
    public static final String f165323b = "d";

    /* renamed from: c */
    public static InterfaceC41589c f165324c;

    /* renamed from: a */
    public final InterfaceC41603m f165325a;

    public C41591d(InterfaceC41603m interfaceC41603m) {
        this.f165325a = interfaceC41603m;
    }

    /* renamed from: f */
    public static InterfaceC41589c m131087f(InterfaceC41603m interfaceC41603m) {
        if (f165324c == null) {
            f165324c = new C41591d(interfaceC41603m);
        }
        return f165324c;
    }

    @Override // kr3.InterfaceC41589c
    /* renamed from: a */
    public String mo131080a() {
        return this.f165325a.mo131140a();
    }

    @Override // kr3.InterfaceC41589c
    /* renamed from: b */
    public void mo131081b(String str) {
        this.f165325a.mo131141b(str);
    }

    @Override // kr3.InterfaceC41589c
    /* renamed from: c */
    public Void mo131082c(String str, List<InterfaceC41598h> list, String str2, String str3) throws JSONException, ButtonNetworkException {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put("ifa", str3);
            jSONObject.put("btn_ref", str2);
            jSONObject2.put("name", str);
            if (!list.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                for (int i14 = 0; i14 < list.size(); i14++) {
                    InterfaceC41598h interfaceC41598h = list.get(i14);
                    List<String> listM131118c = interfaceC41598h.m131118c();
                    Map<String, String> attributes = interfaceC41598h.getAttributes();
                    JSONObject jSONObject3 = new JSONObject();
                    JSONArray jSONArray2 = new JSONArray();
                    if (listM131118c != null) {
                        for (int i15 = 0; i15 < listM131118c.size(); i15++) {
                            jSONArray2.put(i15, listM131118c.get(i15));
                        }
                        jSONObject3.put(Constants.DEEPLINK_CATEGORIES_KEY, jSONArray2);
                    }
                    JSONObject jSONObject4 = new JSONObject();
                    if (attributes != null) {
                        for (Map.Entry<String, String> entry : attributes.entrySet()) {
                            jSONObject4.putOpt(entry.getKey(), entry.getValue());
                        }
                        jSONObject3.put(C20314k.a.f69536h, jSONObject4);
                    }
                    jSONObject3.put("id", interfaceC41598h.getId());
                    jSONObject3.put("upc", interfaceC41598h.m131117b());
                    jSONObject3.put("name", interfaceC41598h.getName());
                    jSONObject3.put("currency", interfaceC41598h.getCurrency());
                    jSONObject3.put("value", interfaceC41598h.getValue());
                    jSONObject3.put("quantity", interfaceC41598h.m131116a());
                    jSONObject3.put("url", interfaceC41598h.getUrl());
                    jSONArray.put(i14, jSONObject3);
                }
                jSONObject2.put("products", jSONArray);
            }
            jSONObject.put("activity_data", jSONObject2);
            this.f165325a.mo131142c(new C41587b.b(C41587b.c.POST, "/v1/app/activity").m131073f(jSONObject).m131072e());
            return null;
        } catch (JSONException e14) {
            Log.e(f165323b, "Error creating request body", e14);
            throw new ButtonNetworkException(e14);
        }
    }

    @Override // kr3.InterfaceC41589c
    /* renamed from: d */
    public Void mo131083d(List<C41607q> list, String str) throws JSONException, ButtonNetworkException {
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i14 = 0; i14 < list.size(); i14++) {
                jSONArray.put(i14, list.get(i14).m131168d());
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ifa", str);
            jSONObject.put("current_time", C41602l.m131137a(new Date()));
            jSONObject.put(Key.EVENTS, jSONArray);
            this.f165325a.mo131142c(new C41587b.b(C41587b.c.POST, "/v1/app/events").m131073f(jSONObject).m131072e());
            return null;
        } catch (JSONException e14) {
            Log.e(f165323b, "Error creating request body", e14);
            throw new ButtonNetworkException(e14);
        }
    }

    @Override // kr3.InterfaceC41589c
    /* renamed from: e */
    public C41588b0 mo131084e(String str, String str2, Map<String, String> map) throws JSONException, ButtonNetworkException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("application_id", str);
            jSONObject.put("ifa", str2);
            jSONObject.put("signals", new JSONObject(map));
            JSONObject jSONObjectOptJSONObject = this.f165325a.mo131142c(new C41587b.b(C41587b.c.POST, "/v1/app/deferred-deeplink").m131073f(jSONObject).m131072e()).m131187a().optJSONObject("object");
            if (jSONObjectOptJSONObject == null) {
                return null;
            }
            boolean z14 = jSONObjectOptJSONObject.getBoolean("match");
            String string = jSONObjectOptJSONObject.getString("id");
            String string2 = jSONObjectOptJSONObject.getString("action");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("attribution");
            return new C41588b0(z14, string, string2, jSONObjectOptJSONObject2 != null ? new C41588b0.a(jSONObjectOptJSONObject2.getString("btn_ref"), jSONObjectOptJSONObject2.optString("utm_source", null)) : null);
        } catch (JSONException e14) {
            Log.e(f165323b, "Error creating request body", e14);
            throw new ButtonNetworkException(e14);
        }
    }
}

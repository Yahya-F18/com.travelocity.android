package com.salesforce.marketingcloud.analytics.stats;

import androidx.annotation.NonNull;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.salesforce.marketingcloud.config.C20116a;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import com.salesforce.marketingcloud.util.C20354j;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.salesforce.marketingcloud.analytics.stats.d */
/* loaded from: classes11.dex */
public class C20107d {

    /* renamed from: a */
    final JSONObject f68419a;

    private C20107d(String str) throws JSONException {
        this.f68419a = new JSONObject(str);
    }

    /* renamed from: b */
    public static C20107d m57727b(String str, String str2, Date date, String str3, String str4) throws JSONException {
        C20107d c20107d = new C20107d(str, str2, date);
        c20107d.m57735f(str3);
        c20107d.m57729b(str4);
        return c20107d;
    }

    /* renamed from: c */
    private void m57731c(String str) throws JSONException {
        this.f68419a.put("buttonId", str);
    }

    /* renamed from: d */
    private void m57733d(String str) throws JSONException {
        if (str == null) {
            return;
        }
        this.f68419a.put(C20116a.f68527e, str);
    }

    /* renamed from: e */
    private void m57734e(String str) throws JSONException {
        this.f68419a.put("id", str);
    }

    /* renamed from: f */
    private void m57735f(String str) throws JSONException {
        this.f68419a.put("messageId", str);
    }

    /* renamed from: g */
    private void m57736g(String str) throws JSONException {
        this.f68419a.put("name", str);
    }

    /* renamed from: h */
    private void m57737h(String str) throws JSONException {
        this.f68419a.put("outcomeType", str);
    }

    /* renamed from: i */
    private void m57738i(String str) throws JSONException {
        this.f68419a.put("triggerId", str);
    }

    @NonNull
    /* renamed from: a */
    public String m57739a() {
        return this.f68419a.toString();
    }

    private C20107d(String str, String str2, Date date) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        this.f68419a = jSONObject;
        jSONObject.put("applicationId", str);
        jSONObject.put("deviceId", str2);
        jSONObject.put("eventDateUtc", C20354j.m59071a(date));
    }

    /* renamed from: a */
    public static C20107d m57717a(String str, String str2, Date date, String str3, String str4) throws JSONException {
        C20107d c20107d = new C20107d(str, str2, date);
        c20107d.m57735f(str3);
        c20107d.m57729b(str4);
        return c20107d;
    }

    /* renamed from: b */
    private void m57729b(String str) throws JSONException {
        if (str != null) {
            this.f68419a.put("activityInstanceId", str);
        }
    }

    /* renamed from: c */
    private void m57732c(JSONObject jSONObject) throws JSONException {
        this.f68419a.put("metaData", jSONObject);
    }

    @NonNull
    /* renamed from: a */
    public static C20107d m57716a(@NonNull String str) throws JSONException {
        return new C20107d(str);
    }

    /* renamed from: b */
    private void m57730b(JSONObject jSONObject) throws JSONException {
        this.f68419a.put("information", jSONObject);
    }

    /* renamed from: a */
    public static C20107d m57718a(String str, String str2, Date date, String str3, String str4, long j14, int i14, String str5) throws JSONException {
        C20107d c20107d = new C20107d(str, str2, date);
        c20107d.m57735f(str3);
        c20107d.m57729b(str4);
        c20107d.m57740a(j14);
        c20107d.m57724a(i14);
        c20107d.m57731c(str5);
        return c20107d;
    }

    /* renamed from: b */
    private void m57728b() throws JSONException {
        this.f68419a.put(C20314k.a.f69530b, "Android");
    }

    /* renamed from: a */
    public static C20107d m57721a(String str, String str2, Date date, String str3, String str4, JSONObject jSONObject) throws JSONException {
        C20107d c20107d = new C20107d(str, str2, date);
        c20107d.m57730b(jSONObject);
        c20107d.m57728b();
        if (str3 != null) {
            c20107d.m57735f(str3);
        }
        if (str4 != null) {
            c20107d.m57729b(str4);
        }
        return c20107d;
    }

    /* renamed from: b */
    public void m57741b(int i14) throws JSONException {
        this.f68419a.put("timeInApp", i14);
    }

    /* renamed from: a */
    private void m57726a(JSONObject jSONObject) throws JSONException {
        this.f68419a.put(C20314k.a.f69536h, jSONObject);
    }

    /* renamed from: a */
    private void m57724a(int i14) throws JSONException {
        this.f68419a.put("dismissReason", i14);
    }

    /* renamed from: a */
    public void m57740a(long j14) throws JSONException {
        this.f68419a.put(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, j14);
    }

    /* renamed from: a */
    private void m57725a(List<String> list) throws JSONException {
        this.f68419a.put("reasons", new JSONArray((Collection) list));
    }

    /* renamed from: a */
    public static C20107d m57723a(String str, String str2, Date date, JSONObject jSONObject) throws JSONException {
        C20107d c20107d = new C20107d(str, str2, date);
        c20107d.m57730b(jSONObject);
        c20107d.m57728b();
        return c20107d;
    }

    /* renamed from: a */
    public static C20107d m57722a(String str, String str2, Date date, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2, String str5) throws JSONException {
        C20107d c20107d = new C20107d(str, str2, date);
        c20107d.m57734e(str4);
        c20107d.m57736g(str3);
        c20107d.m57726a(jSONObject);
        c20107d.m57732c(jSONObject2);
        c20107d.m57733d(str5);
        return c20107d;
    }

    /* renamed from: a */
    public static C20107d m57719a(String str, String str2, Date date, String str3, String str4, String str5, String str6) throws JSONException {
        C20107d c20107d = new C20107d(str, str2, date);
        c20107d.m57735f(str3);
        c20107d.m57729b(str4);
        c20107d.m57738i(str5);
        c20107d.m57737h(str6);
        return c20107d;
    }

    /* renamed from: a */
    public static C20107d m57720a(String str, String str2, Date date, String str3, String str4, List<String> list) throws JSONException {
        C20107d c20107d = new C20107d(str, str2, date);
        c20107d.m57735f(str3);
        c20107d.m57729b(str4);
        c20107d.m57725a(list);
        c20107d.m57728b();
        return c20107d;
    }
}

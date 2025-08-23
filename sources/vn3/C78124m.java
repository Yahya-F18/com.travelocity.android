package vn3;

import nn3.InterfaceC55691e0;
import org.joda.time.DateTimeConstants;
import org.json.JSONException;
import org.json.JSONObject;
import vn3.C78115d;

/* compiled from: SettingsV3JsonTransform.java */
/* renamed from: vn3.m */
/* loaded from: classes10.dex */
public class C78124m implements InterfaceC78120i {
    /* renamed from: b */
    public static C78115d.a m245441b(JSONObject jSONObject) {
        return new C78115d.a(jSONObject.optBoolean("collect_reports", true), jSONObject.optBoolean("collect_anrs", false), jSONObject.optBoolean("collect_build_ids", false));
    }

    /* renamed from: c */
    public static C78115d.b m245442c(JSONObject jSONObject) {
        return new C78115d.b(jSONObject.optInt("max_custom_exception_events", 8), 4);
    }

    /* renamed from: d */
    public static long m245443d(InterfaceC55691e0 interfaceC55691e0, long j14, JSONObject jSONObject) {
        return jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : interfaceC55691e0.mo173651a() + (j14 * 1000);
    }

    @Override // vn3.InterfaceC78120i
    /* renamed from: a */
    public C78115d mo245408a(InterfaceC55691e0 interfaceC55691e0, JSONObject jSONObject) throws JSONException {
        int iOptInt = jSONObject.optInt("settings_version", 0);
        int iOptInt2 = jSONObject.optInt("cache_duration", DateTimeConstants.SECONDS_PER_HOUR);
        return new C78115d(m245443d(interfaceC55691e0, iOptInt2, jSONObject), jSONObject.has("session") ? m245442c(jSONObject.getJSONObject("session")) : m245442c(new JSONObject()), m245441b(jSONObject.getJSONObject("features")), iOptInt, iOptInt2, jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d), jSONObject.optDouble("on_demand_backoff_base", 1.2d), jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60));
    }
}

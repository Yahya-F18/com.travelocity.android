package com.facebook.gamingservices.cloudgaming;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.facebook.C18593b0;
import com.facebook.FacebookRequestError;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class DaemonReceiver {

    /* renamed from: a */
    public static ConcurrentHashMap<String, CompletableFuture<C18593b0>> f60602a;

    public static class DaemonBroadcastReceiver extends BroadcastReceiver {
        private DaemonBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws JSONException {
            CompletableFuture completableFuture;
            try {
                JSONObject jSONObject = new JSONObject(intent.getStringExtra("returnPayload"));
                String string = jSONObject.getString("requestID");
                if (!DaemonReceiver.f60602a.containsKey(string) || (completableFuture = (CompletableFuture) DaemonReceiver.f60602a.remove(string)) == null) {
                    return;
                }
                completableFuture.complete(DaemonReceiver.m48929g(jSONObject, string));
            } catch (JSONException unused) {
            }
        }
    }

    /* renamed from: c */
    public static C18593b0 m48925c(String str) {
        return m48926d(new FacebookRequestError(20, "UNSUPPORTED_FORMAT", "The response format is invalid."), str);
    }

    /* renamed from: d */
    public static C18593b0 m48926d(FacebookRequestError facebookRequestError, String str) {
        throw null;
    }

    /* renamed from: e */
    public static C18593b0 m48927e(JSONObject jSONObject, String str) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
        return jSONObjectOptJSONObject != null ? m48926d(new FacebookRequestError(jSONObjectOptJSONObject.optInt(UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE), jSONObjectOptJSONObject.optString("type"), jSONObjectOptJSONObject.optString(GrowthMobileProviderImpl.MESSAGE)), str) : m48925c(str);
    }

    /* renamed from: f */
    public static C18593b0 m48928f(JSONObject jSONObject, String str) {
        if (jSONObject.optJSONObject("success") == null && jSONObject.optJSONArray("success") == null) {
            return m48925c(str);
        }
        throw null;
    }

    /* renamed from: g */
    public static C18593b0 m48929g(JSONObject jSONObject, String str) {
        return !jSONObject.isNull("success") ? m48928f(jSONObject, str) : !jSONObject.isNull("error") ? m48927e(jSONObject, str) : m48925c(str);
    }
}

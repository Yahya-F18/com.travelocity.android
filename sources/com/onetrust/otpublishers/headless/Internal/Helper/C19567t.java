package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Network.InterfaceC19578a;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Public.OTNetworkRequestCallback;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.t */
/* loaded from: classes11.dex */
public class C19567t {

    /* renamed from: a */
    public final Context f64841a;

    /* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.t$a */
    public class a implements Callback<String> {

        /* renamed from: d */
        public final /* synthetic */ OTNetworkRequestCallback f64842d;

        public a(OTNetworkRequestCallback oTNetworkRequestCallback) {
            this.f64842d = oTNetworkRequestCallback;
        }

        @Override // retrofit2.Callback
        public void onFailure(Call<String> call, Throwable th4) {
            OTLogger.m55341a(6, "GoogleVendorHelper", "Google Vendor list Api Failed :  " + th4.getMessage());
            OTNetworkRequestCallback oTNetworkRequestCallback = this.f64842d;
            if (oTNetworkRequestCallback != null) {
                oTNetworkRequestCallback.onCompletion(false);
            }
        }

        @Override // retrofit2.Callback
        public void onResponse(@NonNull Call<String> call, @NonNull Response<String> response) throws JSONException {
            C19567t c19567t = C19567t.this;
            OTNetworkRequestCallback oTNetworkRequestCallback = this.f64842d;
            c19567t.getClass();
            OTLogger.m55341a(4, "GoogleVendorHelper", "Google Vendor list Api Success : " + response.body());
            long jReceivedResponseAtMillis = response.raw().receivedResponseAtMillis();
            long jSentRequestAtMillis = response.raw().sentRequestAtMillis();
            OTLogger.m55341a(2, "GoogleVendorHelper", "Google vendor api response time : " + jReceivedResponseAtMillis + "," + jSentRequestAtMillis);
            long j14 = jReceivedResponseAtMillis - jSentRequestAtMillis;
            OTLogger.m55341a(3, "OneTrust", String.format("%s %d.%d s", "Time taken for Google Vendor data fetch: ", Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(j14)), Long.valueOf(j14 % 1000)));
            c19567t.m55263d(c19567t.f64841a, response.body());
            if (oTNetworkRequestCallback != null) {
                oTNetworkRequestCallback.onCompletion(true);
            }
        }
    }

    public C19567t(@NonNull Context context) {
        this.f64841a = context;
    }

    /* renamed from: g */
    public static void m55259g(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str) throws JSONException {
        JSONArray jSONArrayNames = jSONObject2.names();
        if (jSONArrayNames != null) {
            for (int i14 = 0; i14 < jSONArrayNames.length(); i14++) {
                String string = jSONArrayNames.getString(i14);
                JSONObject jSONObject3 = jSONObject2.getJSONObject(string);
                if (jSONObject.has(string)) {
                    jSONObject3.put(OTVendorUtils.CONSENT_TYPE, jSONObject.getJSONObject(string).getInt(OTVendorUtils.CONSENT_TYPE));
                } else {
                    jSONObject3.put(OTVendorUtils.CONSENT_TYPE, str);
                }
                jSONObject2.put(string, jSONObject3);
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public String m55260a(@NonNull Context context) throws JSONException {
        String string;
        try {
            string = new C19593d(context, "OTT_DEFAULT_USER").m55392a().getString("OT_MOBILE_DATA", "");
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "error while getting mobile data json, err: " + e14.getMessage());
        }
        JSONObject jSONObject = !C19598b.m55455u(string) ? new JSONObject(string) : new JSONObject();
        if (!jSONObject.has("preferenceCenterData")) {
            return "";
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("preferenceCenterData");
        if (!jSONObject2.has("googleVendors")) {
            return "";
        }
        JSONObject jSONObject3 = jSONObject2.getJSONObject("googleVendors");
        return jSONObject3.has(OTVendorListMode.GENERAL) ? jSONObject3.getJSONObject(OTVendorListMode.GENERAL).getString(TextNodeElement.JSON_PROPERTY_TEXT) : "";
    }

    @NonNull
    /* renamed from: b */
    public String m55261b(@NonNull JSONObject jSONObject) {
        return jSONObject.has("PCIABVendorsText") ? jSONObject.getString("PCIABVendorsText") : jSONObject.has("PCenterVendorsListText") ? jSONObject.getString("PCenterVendorsListText") : "";
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00aa A[Catch: JSONException -> 0x0055, TryCatch #0 {JSONException -> 0x0055, blocks: (B:3:0x000b, B:5:0x0011, B:8:0x0048, B:14:0x005d, B:22:0x008f, B:24:0x009a, B:26:0x00a0, B:27:0x00a4, B:29:0x00aa, B:30:0x00ae, B:34:0x00bb, B:36:0x00c7, B:38:0x00cd, B:40:0x00d7, B:42:0x00e3, B:43:0x00e6, B:44:0x00e9, B:21:0x008a, B:20:0x0072, B:16:0x0069), top: B:50:0x000b, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c7 A[Catch: JSONException -> 0x0055, LOOP:0: B:36:0x00c7->B:43:0x00e6, LOOP_START, PHI: r6
  0x00c7: PHI (r6v3 int) = (r6v2 int), (r6v4 int) binds: [B:35:0x00c5, B:43:0x00e6] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {JSONException -> 0x0055, blocks: (B:3:0x000b, B:5:0x0011, B:8:0x0048, B:14:0x005d, B:22:0x008f, B:24:0x009a, B:26:0x00a0, B:27:0x00a4, B:29:0x00aa, B:30:0x00ae, B:34:0x00bb, B:36:0x00c7, B:38:0x00cd, B:40:0x00d7, B:42:0x00e3, B:43:0x00e6, B:44:0x00e9, B:21:0x008a, B:20:0x0072, B:16:0x0069), top: B:50:0x000b, inners: #1 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m55262c(@androidx.annotation.NonNull android.content.Context r10, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.Internal.Preferences.C19593d r11, @androidx.annotation.NonNull org.json.JSONObject r12, @androidx.annotation.NonNull org.json.JSONObject r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19567t.m55262c(android.content.Context, com.onetrust.otpublishers.headless.Internal.Preferences.d, org.json.JSONObject, org.json.JSONObject):void");
    }

    /* renamed from: d */
    public void m55263d(@NonNull Context context, String str) throws JSONException {
        JSONObject jSONObject;
        OTLogger.m55341a(3, "GoogleVendorHelper", "Parsing Google vendor list.");
        if (C19598b.m55455u(str)) {
            return;
        }
        C19593d c19593d = new C19593d(context, "OTT_DEFAULT_USER");
        String string = c19593d.m55392a().getString("OT_GOOGLE_ACTIVE_VENDOR_LIST", null);
        JSONObject jSONObject2 = new JSONObject();
        if (!C19598b.m55455u(string)) {
            try {
                jSONObject2 = new JSONObject(string);
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "GoogleVendorHelper", "Error on parsing google vendors on savedGoogleActiveVendorList, error = " + e14.getMessage());
            }
        }
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject = new JSONObject(str);
            try {
                m55264e(c19593d.m55392a(), jSONObject.toString(), "OT_GOOGLE_GVL_COMPLETE_OBJECT");
            } catch (JSONException e15) {
                e = e15;
                jSONObject3 = jSONObject;
                OTLogger.m55341a(6, "GoogleVendorHelper", "Error on parsing google vendors on newGoogleActiveVendorList, error = " + e.getMessage());
                jSONObject = jSONObject3;
                m55262c(context, c19593d, jSONObject2, jSONObject);
            }
        } catch (JSONException e16) {
            e = e16;
        }
        m55262c(context, c19593d, jSONObject2, jSONObject);
    }

    /* renamed from: e */
    public void m55264e(@NonNull SharedPreferences sharedPreferences, String str, @NonNull String str2) {
        sharedPreferences.edit().putString(str2, str).apply();
    }

    /* renamed from: f */
    public void m55265f(@NonNull String str, OTNetworkRequestCallback oTNetworkRequestCallback) {
        OTLogger.m55341a(3, "GoogleVendorHelper", "Google Vendor list Api called ");
        ((InterfaceC19578a) new Retrofit.Builder().baseUrl("https://geolocation.1trust.app/").addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(InterfaceC19578a.class)).m55356a(str).enqueue(new a(oTNetworkRequestCallback));
    }
}

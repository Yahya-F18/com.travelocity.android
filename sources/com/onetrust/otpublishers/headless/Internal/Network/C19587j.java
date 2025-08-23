package com.onetrust.otpublishers.headless.Internal.Network;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19821y2;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Network.j */
/* loaded from: classes11.dex */
public class C19587j implements Callback<String> {

    /* renamed from: d */
    public final /* synthetic */ JSONObject[] f64920d;

    /* renamed from: e */
    public final /* synthetic */ ViewOnClickListenerC19821y2.a f64921e;

    public C19587j(C19584g c19584g, JSONObject[] jSONObjectArr, ViewOnClickListenerC19821y2.a aVar) {
        this.f64920d = jSONObjectArr;
        this.f64921e = aVar;
    }

    @Override // retrofit2.Callback
    public void onFailure(Call<String> call, Throwable th4) {
        OTLogger.m55341a(6, "NetworkRequestHandler", "IAB Vendor Disclosure API Failed :  " + th4.getMessage());
        this.f64921e.mo55994a(new JSONObject());
    }

    @Override // retrofit2.Callback
    public void onResponse(Call<String> call, Response<String> response) {
        this.f64920d[0] = new JSONObject();
        OTLogger.m55341a(4, "NetworkRequestHandler", "IAB Vendor Disclosure API Success : " + response.body());
        try {
            if (response.body() != null) {
                this.f64920d[0] = new JSONObject(response.body());
                this.f64921e.mo55994a(this.f64920d[0]);
            }
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "NetworkRequestHandler", "Error while fetching IAB Vendor Disclosure details:  " + e14.getMessage());
            this.f64921e.mo55994a(new JSONObject());
        }
    }
}

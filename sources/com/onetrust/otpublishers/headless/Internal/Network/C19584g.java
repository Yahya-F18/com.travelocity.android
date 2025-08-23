package com.onetrust.otpublishers.headless.Internal.Network;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.view.InterfaceC4106k0;
import androidx.work.AbstractC4905h0;
import androidx.work.C4898e;
import androidx.work.C4902g;
import androidx.work.C4903g0;
import androidx.work.C4960y;
import androidx.work.EnumC4890a;
import androidx.work.EnumC4958w;
import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import com.expedia.android.maps.logger.LogExceptionEvents;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.google.android.gms.common.Scopes;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19568u;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Internal.authenticatedconsent.C19597a;
import com.onetrust.otpublishers.headless.Internal.profile.C19602d;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProxyType;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTNetworkRequestCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseType;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Network.g */
/* loaded from: classes11.dex */
public class C19584g {

    /* renamed from: a */
    public final Context f64894a;

    /* renamed from: b */
    public String f64895b;

    /* renamed from: c */
    public C19593d f64896c;

    /* renamed from: d */
    public C19598b f64897d = new C19598b();

    /* renamed from: com.onetrust.otpublishers.headless.Internal.Network.g$a */
    public class a implements OTCallback {

        /* renamed from: a */
        public final /* synthetic */ OTCallback f64898a;

        public a(OTCallback oTCallback) {
            this.f64898a = oTCallback;
        }

        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public void onFailure(@NonNull OTResponse oTResponse) {
            new C19602d(C19584g.this.f64894a).m55481b();
            this.f64898a.onFailure(oTResponse);
        }

        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public void onSuccess(@NonNull OTResponse oTResponse) {
            this.f64898a.onSuccess(oTResponse);
        }
    }

    /* renamed from: com.onetrust.otpublishers.headless.Internal.Network.g$b */
    public class b implements OTCallback {

        /* renamed from: a */
        public final /* synthetic */ OTCallback f64900a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC19578a f64901b;

        /* renamed from: c */
        public final /* synthetic */ String f64902c;

        /* renamed from: d */
        public final /* synthetic */ OTCallback f64903d;

        /* renamed from: e */
        public final /* synthetic */ OTPublishersHeadlessSDK f64904e;

        public b(OTCallback oTCallback, InterfaceC19578a interfaceC19578a, String str, OTCallback oTCallback2, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
            this.f64900a = oTCallback;
            this.f64901b = interfaceC19578a;
            this.f64902c = str;
            this.f64903d = oTCallback2;
            this.f64904e = oTPublishersHeadlessSDK;
        }

        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public void onFailure(@NonNull OTResponse oTResponse) {
            C19584g c19584g = C19584g.this;
            c19584g.m55366h(c19584g.f64895b, this.f64901b, this.f64902c, this.f64903d, this.f64904e);
        }

        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public void onSuccess(@NonNull OTResponse oTResponse) {
            this.f64900a.onSuccess(oTResponse);
        }
    }

    /* renamed from: com.onetrust.otpublishers.headless.Internal.Network.g$c */
    public class c implements Callback<String> {

        /* renamed from: d */
        public final /* synthetic */ String f64906d;

        /* renamed from: e */
        public final /* synthetic */ OTCallback f64907e;

        /* renamed from: f */
        public final /* synthetic */ OTPublishersHeadlessSDK f64908f;

        public c(String str, OTCallback oTCallback, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
            this.f64906d = str;
            this.f64907e = oTCallback;
            this.f64908f = oTPublishersHeadlessSDK;
        }

        @Override // retrofit2.Callback
        public void onFailure(@NonNull Call<String> call, @NonNull Throwable th4) {
            OTLogger.m55341a(6, "NetworkRequestHandler", " network call response error out = " + th4.getMessage());
            OTCallback oTCallback = this.f64907e;
            OTResponse oTResponse = new OTResponse(OTResponseType.OT_ERROR, 7, C19584g.this.f64894a.getResources().getString(C19617R.string.err_ott_callback_failure), "");
            if (oTCallback != null) {
                oTCallback.onFailure(oTResponse);
            }
        }

        @Override // retrofit2.Callback
        public void onResponse(@NonNull Call<String> call, @NonNull Response<String> response) throws Resources.NotFoundException {
            OTResponse oTResponse;
            String strBody = response.body();
            OTLogger.m55341a(4, "NetworkRequestHandler", " OTT response? = " + strBody);
            if (response.raw() != null) {
                long jReceivedResponseAtMillis = response.raw().receivedResponseAtMillis() - response.raw().sentRequestAtMillis();
                OTLogger.m55341a(3, "OneTrust", String.format("%s %d.%d s", "Time taken for OT SDK setup data fetch: ", Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(jReceivedResponseAtMillis)), Long.valueOf(jReceivedResponseAtMillis % 1000)));
            }
            String str = this.f64906d;
            String string = C19584g.this.f64894a.getResources().getString(C19617R.string.warn_ot_failure);
            if (C19598b.m55455u(strBody)) {
                oTResponse = new OTResponse(OTResponseType.OT_ERROR, 2, string.replace(LogExceptionEvents.SDK_VERSION, str), "");
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(strBody);
                    if (jSONObject.has("culture") && jSONObject.has("domain") && jSONObject.has(Scopes.PROFILE)) {
                        oTResponse = null;
                    } else {
                        OTLogger.m55341a(6, "OneTrust", "SDK Initialization failed, Cannot parse the data received from Server because it is corrupted");
                        oTResponse = new OTResponse(OTResponseType.OT_ERROR, 7, "SDK Initialization failed, Cannot parse the data received from Server because it is corrupted", "");
                    }
                } catch (JSONException e14) {
                    OTLogger.m55341a(6, "OneTrust", "SDK Initialization failed, Cannot parse the data received from Server because it is corrupted" + e14.toString());
                    oTResponse = new OTResponse(OTResponseType.OT_ERROR, 7, "SDK Initialization failed, Cannot parse the data received from Server because it is corrupted", "");
                }
            }
            if (oTResponse == null) {
                C19584g.this.m55375q(response, strBody, this.f64907e, this.f64908f);
                return;
            }
            OTCallback oTCallback = this.f64907e;
            if (oTCallback != null) {
                oTCallback.onFailure(oTResponse);
            }
        }
    }

    /* renamed from: com.onetrust.otpublishers.headless.Internal.Network.g$d */
    public class d implements Callback<String> {

        /* renamed from: d */
        public final /* synthetic */ OTCallback f64910d;

        /* renamed from: e */
        public final /* synthetic */ OTResponse f64911e;

        public d(OTCallback oTCallback, OTResponse oTResponse) {
            this.f64910d = oTCallback;
            this.f64911e = oTResponse;
        }

        /* renamed from: c */
        public final void m55380c(Response response, final OTCallback oTCallback, Handler handler, final OTResponse oTResponse) throws JSONException {
            OTLogger.m55341a(4, "NetworkRequestHandler", "Parsing IAB data in BG thread.");
            Context context = C19584g.this.f64894a;
            new C19568u(context).m55282k(context, (String) response.body());
            if (oTCallback != null) {
                OTLogger.m55341a(3, "NetworkRequestHandler", "Parsing IAB data complete, sending app callback.");
                new C19597a(C19584g.this.f64894a).m55432b();
                new C19602d(C19584g.this.f64894a).m55481b();
                handler.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.Internal.Network.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        oTCallback.onSuccess(oTResponse);
                    }
                });
            }
        }

        @Override // retrofit2.Callback
        public void onFailure(Call<String> call, Throwable th4) {
            OTLogger.m55341a(6, "NetworkRequestHandler", " IAB Vendorlist Api Failed  :  " + th4.getMessage());
            if (this.f64910d != null) {
                new C19602d(C19584g.this.f64894a).m55481b();
                this.f64910d.onFailure(new OTResponse(OTResponseType.OT_ERROR, 102, " IAB Vendorlist Api Failed ", ""));
            }
        }

        @Override // retrofit2.Callback
        public void onResponse(Call<String> call, final Response<String> response) {
            OTLogger.m55341a(4, "NetworkRequestHandler", " IAB Vendorlist Api Success : " + response.body());
            if (response.raw() != null) {
                long jReceivedResponseAtMillis = response.raw().receivedResponseAtMillis() - response.raw().sentRequestAtMillis();
                OTLogger.m55341a(3, "OneTrust", String.format("%s %d.%d s", "Time taken for IAB Vendor data fetch: ", Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(jReceivedResponseAtMillis)), Long.valueOf(jReceivedResponseAtMillis % 1000)));
            }
            final Handler handler = new Handler(Looper.getMainLooper());
            final OTCallback oTCallback = this.f64910d;
            final OTResponse oTResponse = this.f64911e;
            new Thread(new Runnable() { // from class: com.onetrust.otpublishers.headless.Internal.Network.h
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.f64913d.m55380c(response, oTCallback, handler, oTResponse);
                }
            }).start();
        }
    }

    public C19584g(@NonNull Context context) {
        this.f64894a = context;
        this.f64896c = new C19593d(context, "OTT_DEFAULT_USER");
    }

    /* renamed from: g */
    public static /* synthetic */ void m55363g(OTNetworkRequestCallback oTNetworkRequestCallback, C4903g0 c4903g0) {
        if (c4903g0 != null) {
            C4903g0.c state = c4903g0.getState();
            if (state.m23404b()) {
                oTNetworkRequestCallback.onCompletion(state == C4903g0.c.SUCCEEDED);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0075  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String m55364d() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Network.C19584g.m55364d():java.lang.String");
    }

    /* renamed from: e */
    public final okhttp3.Response m55365e(String str, String str2, String str3, String str4, OTSdkParams oTSdkParams, Interceptor.Chain chain) {
        Request.Builder builderHeader;
        String str5;
        Request request = chain.request();
        Request.Builder builderHeader2 = request.newBuilder().header("location", str).header("application", str2).header("lang", str3).header("sdkVersion", str4);
        String string = this.f64896c.m55392a().contains("OT_SDK_API_FETCH_TIMESTAMP") ? this.f64896c.m55392a().getString("OT_SDK_API_FETCH_TIMESTAMP", null) : null;
        OTLogger.m55341a(3, "NetworkRequestHandler", "Last launch timestamp : " + string);
        if (!C19598b.m55455u(string)) {
            builderHeader2 = builderHeader2.header("x-onetrust-lastlaunch", string);
            OTLogger.m55341a(3, "NetworkRequestHandler", "Added Last launch timestamp to header");
        }
        if (!C19598b.m55455u(oTSdkParams.getOTRegionCode())) {
            builderHeader2 = builderHeader2.header("OT-Region-Code", oTSdkParams.getOTRegionCode());
        }
        if (!C19598b.m55455u(oTSdkParams.getOTCountryCode())) {
            builderHeader2 = builderHeader2.header("OT-Country-Code", oTSdkParams.getOTCountryCode());
        }
        OTProfileSyncParams otProfileSyncParams = oTSdkParams.getOtProfileSyncParams();
        if (otProfileSyncParams == null || C19598b.m55455u(otProfileSyncParams.getSyncProfile()) || !Boolean.parseBoolean(otProfileSyncParams.getSyncProfile())) {
            OTLogger.m55341a(4, "NetworkRequestHandler", "OT Profile Sync params not set, sending syncProfile false.");
            builderHeader = builderHeader2.header("fetchType", "APP_DATA_ONLY");
        } else {
            builderHeader = builderHeader2.header("fetchType", "APP_DATA_AND_SYNC_PROFILE");
            if (!C19598b.m55455u(otProfileSyncParams.getIdentifier())) {
                builderHeader = builderHeader.header(ConditionArgument.JSON_PROPERTY_IDENTIFIER, otProfileSyncParams.getIdentifier());
            }
            if (!C19598b.m55455u(otProfileSyncParams.getSyncProfileAuth())) {
                builderHeader = builderHeader.header("syncProfileAuth", otProfileSyncParams.getSyncProfileAuth());
            }
            if (!C19598b.m55455u(otProfileSyncParams.getTenantId())) {
                builderHeader = builderHeader.header("tenantId", otProfileSyncParams.getTenantId());
            }
            if (!C19598b.m55455u(otProfileSyncParams.getSyncGroupId())) {
                builderHeader = builderHeader.header("syncGroupId", otProfileSyncParams.getSyncGroupId());
            }
            String string2 = this.f64896c.m55392a().getString("OT_ProfileSyncETag", null);
            if (C19598b.m55455u(string2)) {
                str5 = "Empty ETag.";
            } else {
                builderHeader = builderHeader.header("profileSyncETag", string2);
                str5 = "ETag set to Header = " + string2;
            }
            OTLogger.m55341a(3, "NetworkRequestHandler", str5);
        }
        builderHeader.method(request.method(), request.body());
        return chain.proceed(builderHeader.build());
    }

    /* renamed from: h */
    public final void m55366h(String str, InterfaceC19578a interfaceC19578a, String str2, OTCallback oTCallback, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        OTLogger.m55341a(4, "NetworkRequestHandler", "Requesting OTT data from : " + str);
        OTLogger.m55341a(4, "NetworkRequestHandler", " OTT data Download : Download OTT data started");
        interfaceC19578a.m55358b(str).enqueue(new c(str2, oTCallback, oTPublishersHeadlessSDK));
    }

    /* renamed from: i */
    public void m55367i(@NonNull String str, OTCallback oTCallback, @NonNull OTResponse oTResponse) {
        OTLogger.m55341a(3, "NetworkRequestHandler", "IAB Vendor list Api called " + str);
        ((InterfaceC19578a) new Retrofit.Builder().baseUrl("https://geolocation.1trust.app/").addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(InterfaceC19578a.class)).m55356a(str).enqueue(new d(oTCallback, oTResponse));
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02f2 A[Catch: JSONException -> 0x02ed, TRY_LEAVE, TryCatch #11 {JSONException -> 0x02ed, blocks: (B:99:0x02e9, B:102:0x02f2), top: B:171:0x02e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0370 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0262 A[Catch: JSONException -> 0x00d5, TRY_LEAVE, TryCatch #10 {JSONException -> 0x00d5, blocks: (B:20:0x00bb, B:23:0x00cb, B:33:0x00e5, B:35:0x00f7, B:37:0x0118, B:39:0x0146, B:41:0x0154, B:42:0x016f, B:43:0x0175, B:36:0x0112, B:44:0x0193, B:47:0x01a9, B:51:0x01cb, B:55:0x01dc, B:59:0x0209, B:64:0x021e, B:68:0x0229, B:76:0x025c, B:78:0x0262, B:81:0x026e, B:87:0x029c, B:94:0x02cd, B:93:0x02c8, B:92:0x02af, B:95:0x02d6, B:75:0x0257, B:74:0x023e, B:71:0x0237, B:89:0x02a8), top: B:169:0x00bb, inners: #3, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02e8  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m55368j(@androidx.annotation.NonNull java.lang.String r23, @androidx.annotation.NonNull java.lang.String r24, @androidx.annotation.NonNull java.lang.String r25, int r26) {
        /*
            Method dump skipped, instructions count: 946
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Network.C19584g.m55368j(java.lang.String, java.lang.String, java.lang.String, int):void");
    }

    /* renamed from: k */
    public final void m55369k(@NonNull final String str, @NonNull final String str2, @NonNull final String str3, final OTSdkParams oTSdkParams, OkHttpClient.Builder builder, final String str4) {
        builder.addInterceptor(new Interceptor() { // from class: com.onetrust.otpublishers.headless.Internal.Network.e
            @Override // okhttp3.Interceptor
            public final okhttp3.Response intercept(Interceptor.Chain chain) {
                return this.f64887a.m55365e(str, str2, str3, str4, oTSdkParams, chain);
            }
        });
    }

    /* renamed from: l */
    public void m55370l(@NonNull String str, @NonNull String str2, @NonNull String str3, OTCallback oTCallback, String str4, String str5, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        String string;
        String str6;
        C19584g c19584g;
        String str7;
        String str8;
        String str9;
        String str10;
        OTSdkParams oTSdkParamsM55453s = C19598b.m55453s(this.f64894a);
        if (C19598b.m55455u(str5)) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("https://mobile-data.");
            String str11 = str4 == null ? "" : str4;
            str10 = "onetrust.io";
            if (!C19598b.m55455u(str11)) {
                String strTrim = str11.trim();
                if (!C19598b.m55455u(strTrim)) {
                    str10 = "qa".equals(strTrim) ? "1trust.app" : "onetrust.io";
                    if ("dev".equals(strTrim)) {
                        str10 = "onetrust.dev";
                    }
                }
            }
            sb4.append(str10);
            sb4.append("/bannersdk/v2/applicationdata");
            string = sb4.toString();
        } else {
            string = str5;
        }
        this.f64895b = string;
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        String oTSdkAPIVersion = oTSdkParamsM55453s.getOTSdkAPIVersion();
        if (C19598b.m55455u(oTSdkAPIVersion) || "202402.1.0".equals(oTSdkAPIVersion)) {
            OTLogger.m55341a(4, "NetworkRequestHandler", "SDK api version not overridden, using SDK version = 202402.1.0");
            str6 = "202402.1.0";
            c19584g = this;
            str7 = str;
            str8 = str3;
            str9 = str2;
        } else {
            OTLogger.m55341a(5, "OneTrust", "API version has been overridden. This feature is for testing only. Do not go live with an overridden API version.");
            str6 = oTSdkAPIVersion;
            c19584g = this;
            str7 = str;
            str9 = str2;
            str8 = str3;
        }
        c19584g.m55369k(str7, str9, str8, oTSdkParamsM55453s, builder, str6);
        String str12 = str6;
        InterfaceC19578a interfaceC19578a = (InterfaceC19578a) new Retrofit.Builder().baseUrl("https://mobile-data.onetrust.io/").addConverterFactory(ScalarsConverterFactory.create()).client(builder.build()).build().create(InterfaceC19578a.class);
        StringBuilder sb5 = new StringBuilder();
        sb5.append("Requesting OTT data parameters : ");
        sb5.append(str);
        sb5.append(", ");
        sb5.append(str2);
        sb5.append(", ");
        sb5.append(str3);
        sb5.append(",");
        sb5.append(oTSdkParamsM55453s.getOTCountryCode());
        sb5.append(",");
        sb5.append(oTSdkParamsM55453s.getOTRegionCode());
        sb5.append(", ");
        sb5.append(str12);
        sb5.append(", Profile : ");
        sb5.append(oTSdkParamsM55453s.getOtProfileSyncParams() == null ? null : oTSdkParamsM55453s.getOtProfileSyncParams().toString());
        OTLogger.m55341a(3, "NetworkRequestHandler", sb5.toString());
        try {
            OTCallback aVar = new a(oTCallback);
            String proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.SDKDataDownload(new URL(this.f64895b)));
            if (proxyDomainURLString.isEmpty()) {
                proxyDomainURLString = this.f64895b;
            } else {
                aVar = new b(oTCallback, interfaceC19578a, str12, aVar, oTPublishersHeadlessSDK);
            }
            m55366h(proxyDomainURLString, interfaceC19578a, str12, aVar, oTPublishersHeadlessSDK);
        } catch (MalformedURLException e14) {
            OTLogger.m55341a(6, "NetworkRequestHandler", "Error while checking for proxy during fetch of SDK data: " + e14.getMessage());
            OTResponse oTResponse = new OTResponse(OTResponseType.OT_ERROR, 7, this.f64894a.getResources().getString(C19617R.string.err_ott_callback_failure), "");
            if (oTCallback != null) {
                oTCallback.onFailure(oTResponse);
            }
        }
    }

    /* renamed from: m */
    public final /* synthetic */ void m55371m(String str, String str2, String str3, boolean z14) throws Throwable {
        if (z14) {
            return;
        }
        m55372n(str, str2, str3, false, null);
    }

    /* renamed from: n */
    public final void m55372n(@NonNull String str, @NonNull String str2, @NonNull String str3, boolean z14, final OTNetworkRequestCallback oTNetworkRequestCallback) throws Throwable {
        C4902g c4902gM23396a = new C4902g.a().m23400e("ott_consent_log_base_url", str).m23400e("ott_consent_log_end_point", str2).m23400e("ott_payload_id", str3).m23399d("ott_consent_isProxy", z14).m23396a();
        C4960y c4960yM23426b = new C4960y.a(ConsentUploadWorker.class).m23435m(c4902gM23396a).m23432j(new C4898e.a().m23378b(EnumC4958w.CONNECTED).m23377a()).m23431i(EnumC4890a.EXPONENTIAL, ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY, TimeUnit.MILLISECONDS).m23426b();
        AbstractC4905h0 abstractC4905h0M23405j = AbstractC4905h0.m23405j(this.f64894a);
        abstractC4905h0M23405j.m23412e(c4960yM23426b);
        if (oTNetworkRequestCallback != null) {
            abstractC4905h0M23405j.mo23417k(c4960yM23426b.getId()).m18670k(new InterfaceC4106k0() { // from class: com.onetrust.otpublishers.headless.Internal.Network.f
                @Override // androidx.view.InterfaceC4106k0
                public final void onChanged(Object obj) {
                    C19584g.m55363g(oTNetworkRequestCallback, (C4903g0) obj);
                }
            });
        }
    }

    /* renamed from: o */
    public final void m55373o(Response response, String str, OTCallback oTCallback, Handler handler, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) throws JSONException {
        OTLogger.m55341a(4, "NetworkRequestHandler", "parsing appdata in BG thread");
        m55374p(response, str, oTCallback, handler, oTPublishersHeadlessSDK, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x05ff A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0715  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x071f  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x079c  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x07c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0919  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0985  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x09ae  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0a1f  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0ab4  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0ab7  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0ac2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0b25  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0b8e  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0b99  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0b9d  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0bb3 A[Catch: JSONException -> 0x0bc4, TRY_LEAVE, TryCatch #2 {JSONException -> 0x0bc4, blocks: (B:358:0x0bab, B:360:0x0bb3), top: B:390:0x0bab }] */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0be9  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0c3f  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0c48  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0c5d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0c85 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:431:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0312  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m55374p(retrofit2.Response<java.lang.String> r39, java.lang.String r40, final com.onetrust.otpublishers.headless.Public.OTCallback r41, android.os.Handler r42, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r43, boolean r44) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 3260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Network.C19584g.m55374p(retrofit2.Response, java.lang.String, com.onetrust.otpublishers.headless.Public.OTCallback, android.os.Handler, com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK, boolean):void");
    }

    /* renamed from: q */
    public final void m55375q(@NonNull final Response<String> response, final String str, final OTCallback oTCallback, @NonNull final OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        final Handler handler = new Handler(Looper.getMainLooper());
        new Thread(new Runnable() { // from class: com.onetrust.otpublishers.headless.Internal.Network.c
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.f64877d.m55373o(response, str, oTCallback, handler, oTPublishersHeadlessSDK);
            }
        }).start();
    }

    /* renamed from: r */
    public final boolean m55376r() {
        if (m55377s()) {
            return false;
        }
        if (new C19594e(this.f64894a).m55398E()) {
            return !new C19593d(this.f64894a, "OTT_DEFAULT_USER").m55393b();
        }
        return true;
    }

    /* renamed from: s */
    public final boolean m55377s() {
        OTProfileSyncParams otProfileSyncParams = C19598b.m55453s(this.f64894a).getOtProfileSyncParams();
        return (otProfileSyncParams == null || C19598b.m55455u(otProfileSyncParams.getSyncProfile()) || !Boolean.parseBoolean(otProfileSyncParams.getSyncProfile()) || C19598b.m55455u(otProfileSyncParams.getSyncProfileAuth()) || !new C19593d(this.f64894a, "OTT_DEFAULT_USER").m55393b()) ? false : true;
    }
}

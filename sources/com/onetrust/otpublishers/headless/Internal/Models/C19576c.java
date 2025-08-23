package com.onetrust.otpublishers.headless.Internal.Models;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.TypeAheadRepository;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Models.c */
/* loaded from: classes11.dex */
public class C19576c {

    /* renamed from: a */
    public JSONObject f64869a = new JSONObject();

    /* renamed from: b */
    public C19593d f64870b;

    /* renamed from: c */
    public Context f64871c;

    public C19576c(@NonNull Context context) {
        this.f64870b = new C19593d(context, "OTT_DEFAULT_USER");
        this.f64871c = context;
    }

    /* renamed from: a */
    public void m55348a(@NonNull String str, String str2) throws JSONException {
        if (C19598b.m55455u(str2)) {
            return;
        }
        this.f64869a.put(str, str2);
    }

    /* renamed from: b */
    public void m55349b(@NonNull JSONObject jSONObject, @NonNull String str, String str2, String str3) throws JSONException {
        String str4;
        m55348a("InteractionType", str);
        m55348a("Country", str2);
        if (!C19598b.m55455u(str3)) {
            JSONObject jSONObject2 = new JSONObject(str3);
            if (jSONObject2.has("InteractionType") || jSONObject2.has("Country")) {
                jSONObject2.remove("InteractionType");
                jSONObject2.remove("Country");
            }
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    this.f64869a.put(next, jSONObject2.get(next));
                } catch (JSONException e14) {
                    OTLogger.m55341a(6, "DsDataElementPayload", "Error on merging appendedCustomDSElements. Error msg = " + e14.getMessage());
                }
            }
        }
        StringBuilder sb4 = new StringBuilder();
        Context context = this.f64871c;
        sb4.append(context.getApplicationInfo().loadLabel(context.getPackageManager()).toString());
        sb4.append(AgentHeaderCreator.AGENT_DIVIDER);
        Context context2 = this.f64871c;
        try {
            str4 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 1).versionName;
        } catch (PackageManager.NameNotFoundException e15) {
            OTLogger.m55341a(6, "DsDataElementPayload", "Error on getting Application versionName. Error msg = " + e15.getMessage());
            str4 = "";
        }
        sb4.append(str4);
        m55348a("UserAgent", sb4.toString() + " " + System.getProperty(TypeAheadRepository.OS_AGENT_KEY));
        jSONObject.put("dsDataElements", this.f64869a);
        OTLogger.m55341a(4, "DsDataElementPayload", "DS DataElement Object : " + jSONObject.getJSONObject("dsDataElements"));
    }
}

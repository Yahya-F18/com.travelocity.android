package com.onetrust.otpublishers.headless.p157UI.mobiledatautils;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19642b0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19668z;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.UI.mobiledatautils.f */
/* loaded from: classes11.dex */
public class C19830f {

    /* renamed from: a */
    public C19668z f66311a;

    /* renamed from: b */
    public JSONObject f66312b;

    /* renamed from: d */
    public static void m56070d(@NonNull JSONArray jSONArray, @NonNull JSONArray jSONArray2, int i14, @NonNull JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i14);
        if (!jSONObject2.has("ShowSDKListLink") || jSONObject2.getBoolean("ShowSDKListLink")) {
            if ((jSONObject2.getString("Type").equals("COOKIE") && jSONObject2.getJSONArray("FirstPartyCookies").length() > 0) || !jSONObject2.optBoolean("ShowSubgroup", false)) {
                String strOptString = jSONObject2.optString("GroupNameMobile");
                if (C19598b.m55455u(strOptString)) {
                    strOptString = jSONObject2.optString("GroupName");
                }
                jSONObject.put("GroupName", strOptString);
                jSONObject.put("CustomGroupId", jSONObject2.getString("CustomGroupId"));
                jSONArray2.put(jSONObject);
            }
            if (jSONObject2.has("SubGroups") && jSONObject2.optBoolean("ShowSubgroup", false)) {
                JSONArray jSONArray3 = jSONObject2.getJSONArray("SubGroups");
                for (int i15 = 0; i15 < jSONArray3.length(); i15++) {
                    JSONObject jSONObject3 = new JSONObject();
                    if (jSONArray3.getJSONObject(i15).getString("Type").equals("COOKIE") && jSONArray3.getJSONObject(i15).getJSONArray("FirstPartyCookies").length() > 0) {
                        JSONObject jSONObject4 = jSONArray3.getJSONObject(i15);
                        String strOptString2 = jSONObject4.optString("GroupNameMobile");
                        if (C19598b.m55455u(strOptString2)) {
                            strOptString2 = jSONObject4.optString("GroupName");
                        }
                        jSONObject3.put("GroupName", strOptString2);
                        jSONObject3.put("CustomGroupId", jSONArray3.getJSONObject(i15).getString("CustomGroupId"));
                        jSONArray2.put(jSONObject3);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public C19668z m56071a() {
        return this.f66311a;
    }

    @NonNull
    /* renamed from: b */
    public List<String> m56072b(@NonNull JSONArray jSONArray) throws JSONException {
        JSONArray jSONArrayM56074e = m56074e(jSONArray);
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < jSONArrayM56074e.length(); i14++) {
            try {
                JSONObject jSONObject = jSONArrayM56074e.getJSONObject(i14);
                if (jSONObject.has("CustomGroupId")) {
                    arrayList.add(jSONObject.getString("CustomGroupId"));
                }
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OTSDKListFilter", "Error on parsing Categories list to get category string list. Error msg = " + e14.getMessage());
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public void m56073c(@NonNull Context context, @NonNull int i14, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        try {
            this.f66312b = oTPublishersHeadlessSDK.getPreferenceCenterData();
            C19668z c19668zM55625e = new C19642b0(context).m55625e(i14);
            this.f66311a = c19668zM55625e;
            String str = c19668zM55625e.f65427a;
            String strOptString = this.f66312b.optString("PcBackgroundColor");
            String str2 = "#FFFFFF";
            if (C19598b.m55455u(str)) {
                str = !C19598b.m55455u(strOptString) ? strOptString : i14 == 11 ? "#2F2F2F" : "#FFFFFF";
            }
            c19668zM55625e.f65427a = str;
            C19668z c19668z = this.f66311a;
            String str3 = c19668z.f65436j;
            String strOptString2 = this.f66312b.optString("PcButtonColor");
            if (C19598b.m55455u(str3)) {
                str3 = !C19598b.m55455u(strOptString2) ? strOptString2 : i14 == 11 ? "#80BE5A" : "#6CC04A";
            }
            c19668z.f65436j = str3;
            C19643c c19643c = this.f66311a.f65438l;
            String str4 = c19643c.f65262c;
            String strOptString3 = this.f66312b.optString("PcTextColor");
            if (!C19598b.m55455u(str4)) {
                str2 = str4;
            } else if (!C19598b.m55455u(strOptString3)) {
                str2 = strOptString3;
            } else if (i14 != 11) {
                str2 = "#696969";
            }
            c19643c.f65262c = str2;
            C19648f c19648f = this.f66311a.f65439m;
            c19648f.f65304g = this.f66312b.optString("PCenterApplyFiltersText");
            if (C19598b.m55455u(c19648f.mo55576c())) {
                c19648f.f65300c = this.f66312b.optString("PcButtonTextColor");
            }
            if (C19598b.m55455u(c19648f.f65299b)) {
                c19648f.f65299b = this.f66312b.optString("PcButtonColor");
            }
            C19643c c19643c2 = this.f66311a.f65437k;
            if (C19598b.m55455u(c19643c2.f65264e)) {
                c19643c2.f65264e = this.f66312b.optString("PCenterCancelFiltersText");
            }
            if (C19598b.m55455u(c19643c2.f65262c)) {
                c19643c2.f65262c = this.f66312b.optString("PcTextColor");
            }
            C19643c c19643c3 = this.f66311a.f65438l;
            if (C19598b.m55455u(c19643c3.f65262c)) {
                c19643c3.f65262c = this.f66312b.optString("PcTextColor");
            }
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OTSDKListFilter", "failed to initialize SDK list filter data, e: " + e14);
        }
    }

    @NonNull
    /* renamed from: e */
    public JSONArray m56074e(@NonNull JSONArray jSONArray) {
        JSONArray jSONArray2 = new JSONArray();
        for (int i14 = 0; i14 < jSONArray.length(); i14++) {
            try {
                m56070d(jSONArray, jSONArray2, i14, new JSONObject());
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OTSDKListFilter", "Error on parsing Categories list. Error msg = " + e14.getMessage());
                return jSONArray2;
            }
        }
        return jSONArray2;
    }
}

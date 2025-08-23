package com.onetrust.otpublishers.headless.gcm;

import android.content.Context;
import android.content.SharedPreferences;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesEditorC19592c;
import com.onetrust.otpublishers.headless.Internal.profile.C19602d;
import com.onetrust.otpublishers.headless.gcm.consent.OTGCMConsentStatus;
import kotlin.Metadata;
import kotlin.text.C41405k;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J(\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\nH\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\nJ\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011H\u0002¨\u0006\u0015"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/gcm/GCMDataHandler;", "", "()V", "createGoogleConsentModeData", "Lcom/onetrust/otpublishers/headless/gcm/consent/OTGoogleConsentModeData;", "context", "Landroid/content/Context;", "getConsentStatus", "Lcom/onetrust/otpublishers/headless/gcm/consent/OTGCMConsentStatus;", "mappingData", "Lorg/json/JSONObject;", "keyName", "", "validGrpData", "getGCMPurposeMappingData", "mobileData", "isGCMEnabled", "", "parseGCMData", "", "saveGCMEnabledFlag", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: com.onetrust.otpublishers.headless.gcm.a, reason: from Kotlin metadata */
/* loaded from: classes11.dex */
public final class GCMDataHandler {
    /* renamed from: a */
    public final OTGCMConsentStatus m56109a(Context context, JSONObject jSONObject, String str, String str2) throws JSONException {
        String string;
        int i14;
        if (!jSONObject.has(str)) {
            return OTGCMConsentStatus.UNDEFINED;
        }
        if (C41405k.m130417v(jSONObject.getString(str), "DNAC", true) || (string = jSONObject.getString(str)) == null || string.length() == 0) {
            return OTGCMConsentStatus.UNASSIGNED;
        }
        String string2 = jSONObject.getString(str);
        if (!C19598b.m55452r(string2, str2)) {
            return OTGCMConsentStatus.UNDEFINED;
        }
        JSONObject jSONObject2 = new JSONObject();
        new JSONObject();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        Boolean bool = Boolean.FALSE;
        if (C19573z.m55339y(sharedPreferences2.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            new SharedPreferencesEditorC19592c(sharedPreferences, context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new C19602d(context).m55492p(sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "")), 0));
        }
        C19594e c19594e = new C19594e(context);
        new JSONObject();
        SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            new SharedPreferencesC19595f(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
        }
        new C19594e(context);
        try {
            i14 = jSONObject2.has(string2) ? jSONObject2.getInt(string2) : c19594e.m55400a(string2);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "CustomGroupDetails", "Error while getting updated value of Purpose Consent " + e14.getMessage());
            i14 = -1;
        }
        return i14 == 1 ? OTGCMConsentStatus.GRANTED : OTGCMConsentStatus.DENIED;
    }
}

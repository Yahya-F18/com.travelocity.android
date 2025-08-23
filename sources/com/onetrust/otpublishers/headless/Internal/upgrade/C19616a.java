package com.onetrust.otpublishers.headless.Internal.upgrade;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Internal.profile.C19602d;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.upgrade.a */
/* loaded from: classes11.dex */
public class C19616a {

    /* renamed from: a */
    public final Context f64993a;

    public C19616a(@NonNull Context context) {
        this.f64993a = context;
    }

    /* renamed from: a */
    public void m55524a() throws JSONException {
        if (m55529f()) {
            SharedPreferences sharedPreferences = this.f64993a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            JSONArray jSONArray = new JSONArray(sharedPreferences.getString("OT_MULTI_PROFILE_ID_MAP", null));
            JSONObject jSONObject = new JSONObject();
            for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                String string = jSONArray.getString(i14);
                try {
                    this.f64993a.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + string, 0);
                    jSONObject.put(string, string);
                } catch (IllegalArgumentException e14) {
                    OTLogger.m55341a(6, "OneTrust", "Error on file creation, file name = " + string);
                    OTLogger.m55341a(6, "OneTrust", "Error on file creation, error = " + e14.getMessage());
                    jSONObject.put(string, UUID.randomUUID().toString());
                }
            }
            sharedPreferences.edit().putString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", jSONObject.toString()).apply();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008b A[Catch: Exception -> 0x0064, TRY_LEAVE, TryCatch #1 {Exception -> 0x0064, blocks: (B:9:0x0052, B:11:0x005e, B:18:0x0085, B:20:0x008b, B:17:0x0080, B:16:0x0067), top: B:152:0x0052, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a8  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m55525b(@androidx.annotation.NonNull android.content.SharedPreferences r18) {
        /*
            Method dump skipped, instructions count: 1083
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.upgrade.C19616a.m55525b(android.content.SharedPreferences):void");
    }

    /* renamed from: c */
    public void m55526c() throws NumberFormatException {
        SharedPreferences sharedPreferences = this.f64993a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (!sharedPreferences.contains("OT_SDK_VERSION_CODE") || Long.parseLong(this.f64993a.getString(C19617R.string.ot_sdk_version_code)) > sharedPreferences.getLong("OT_SDK_VERSION_CODE", 0L)) {
            try {
                SharedPreferences sharedPreferences2 = this.f64993a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                long j14 = Long.parseLong(this.f64993a.getString(C19617R.string.ot_sdk_version_code));
                long j15 = sharedPreferences2.getLong("OT_SDK_VERSION_CODE", 0L);
                if (j15 < 63500) {
                    if (1 == sharedPreferences2.getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1)) {
                        String string = sharedPreferences2.getString("OTT_DATA_SUBJECT_IDENTIFIER", null);
                        if (!C19598b.m55455u(string) && !sharedPreferences2.contains("OT_GENERIC_PROFILE_IDENTIFIER")) {
                            this.f64993a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", string).apply();
                        }
                    }
                    m55525b(sharedPreferences2);
                }
                if (j15 < 202310100 && new C19594e(this.f64993a).m55397D()) {
                    m55528e();
                }
                if (j15 < 202402100) {
                    m55527d(sharedPreferences2);
                }
                OTLogger.m55341a(3, "OTSDKUpgrade", "Setting SDK version code = " + j14);
                sharedPreferences2.edit().putLong("OT_SDK_VERSION_CODE", j14).apply();
            } catch (Exception e14) {
                OTLogger.m55341a(6, "OTSDKExceptions", "Error on handleSDKUpgradeIfNeeded,Error = " + e14.getMessage());
            }
        }
        try {
            m55524a();
        } catch (JSONException unused) {
            OTLogger.m55341a(6, "OneTrust", "Error on handling upgrade case for multiprofile file name change.");
        }
    }

    /* renamed from: d */
    public void m55527d(@NonNull SharedPreferences sharedPreferences) {
        boolean z14;
        String string = this.f64993a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ACTIVE_PROFILE_ID", "");
        if (C19598b.m55455u(string)) {
            return;
        }
        SharedPreferences sharedPreferences2 = this.f64993a.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new C19602d(this.f64993a).m55492p(string.toLowerCase(Locale.US)), 0);
        SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
        boolean z15 = true;
        if (!sharedPreferences.contains("OT_GPP_DATA_BACKUP") || sharedPreferences2.contains("OT_GPP_DATA_BACKUP")) {
            z14 = false;
        } else {
            editorEdit.putString("OT_GPP_DATA_BACKUP", sharedPreferences.getString("OT_GPP_DATA_BACKUP", ""));
            z14 = true;
        }
        if (!sharedPreferences.contains("OT_GPP_IS_ENABLED") || sharedPreferences2.contains("OT_GPP_IS_ENABLED")) {
            z15 = z14;
        } else {
            editorEdit.putBoolean("OT_GPP_IS_ENABLED", sharedPreferences.getBoolean("OT_GPP_IS_ENABLED", false));
        }
        if (z15) {
            editorEdit.apply();
        }
    }

    /* renamed from: e */
    public void m55528e() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f64993a);
        SharedPreferences.Editor editorEdit = defaultSharedPreferences.edit();
        if (defaultSharedPreferences.contains(OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS)) {
            OTLogger.m55341a(3, "UpgradeHelper", "Migrating IABTCF_USENONSTANDARDSTACKS - > IABTCF_USENONSTANDARDTEXTS");
            int i14 = defaultSharedPreferences.getInt(OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS, 0);
            editorEdit.remove(OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS);
            editorEdit.putInt(OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS, i14);
            editorEdit.apply();
        }
        if (defaultSharedPreferences.contains(OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS)) {
            OTLogger.m55341a(3, "UpgradeHelper", "Migrating IAB_GPP_USENONSTANDARDSTACKS - > IAB_GPP_USENONSTANDARDTEXTS");
            int i15 = defaultSharedPreferences.getInt(OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS, 0);
            editorEdit.remove(OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS);
            editorEdit.putInt(OTGppKeys.IAB_GPP_USENONSTANDARDTEXTS, i15);
            editorEdit.apply();
        }
    }

    /* renamed from: f */
    public boolean m55529f() {
        SharedPreferences sharedPreferences = this.f64993a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        return !C19598b.m55455u(sharedPreferences.getString("OT_MULTI_PROFILE_ID_MAP", null)) && C19598b.m55455u(sharedPreferences.getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null));
    }
}

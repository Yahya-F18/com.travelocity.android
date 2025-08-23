package com.onetrust.otpublishers.headless.Internal.profile;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABCCPAKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.gpp.C19846b;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* renamed from: com.onetrust.otpublishers.headless.Internal.profile.a */
/* loaded from: classes11.dex */
public class C19599a {

    /* renamed from: a */
    public final Context f64936a;

    public C19599a(@NonNull Context context) {
        this.f64936a = context;
    }

    /* renamed from: a */
    public final void m55468a(@NonNull SharedPreferences sharedPreferences, @NonNull SharedPreferences.Editor editor, SharedPreferences.Editor editor2) {
        Map<String, Integer> map = new C19846b(this.f64936a).f66454b;
        if (map.keySet().isEmpty()) {
            return;
        }
        for (String str : map.keySet()) {
            if (!C19598b.m55455u(str)) {
                Integer num = map.get(str);
                if (Objects.equals(num, C19846b.f66451d)) {
                    if (sharedPreferences.contains(str)) {
                        editor.putInt(str, sharedPreferences.getInt(str, -1));
                        if (editor2 != null) {
                            editor2.remove(str);
                        }
                    }
                } else if (Objects.equals(num, C19846b.f66452e) && sharedPreferences.contains(str)) {
                    editor.putString(str, sharedPreferences.getString(str, ""));
                    if (editor2 != null) {
                        editor2.remove(str);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public final void m55469b(@NonNull SharedPreferences sharedPreferences, @NonNull SharedPreferences.Editor editor, SharedPreferences.Editor editor2, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18) {
        if (z14) {
            if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_CMPSDKID)) {
                editor.putInt(OTIABTCFKeys.IABTCF_CMPSDKID, sharedPreferences.getInt(OTIABTCFKeys.IABTCF_CMPSDKID, -1));
                if (editor2 != null) {
                    editor2.remove(OTIABTCFKeys.IABTCF_CMPSDKID);
                }
            }
            if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_CMPSDKVERSION)) {
                editor.putInt(OTIABTCFKeys.IABTCF_CMPSDKVERSION, sharedPreferences.getInt(OTIABTCFKeys.IABTCF_CMPSDKVERSION, -1));
                if (editor2 != null) {
                    editor2.remove(OTIABTCFKeys.IABTCF_CMPSDKVERSION);
                }
            }
            if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_POLICYVERSION)) {
                editor.putInt(OTIABTCFKeys.IABTCF_POLICYVERSION, sharedPreferences.getInt(OTIABTCFKeys.IABTCF_POLICYVERSION, -1));
                if (editor2 != null) {
                    editor2.remove(OTIABTCFKeys.IABTCF_POLICYVERSION);
                }
            }
            if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_GDPRAPPLIES)) {
                editor.putInt(OTIABTCFKeys.IABTCF_GDPRAPPLIES, sharedPreferences.getInt(OTIABTCFKeys.IABTCF_GDPRAPPLIES, -1));
                if (editor2 != null) {
                    editor2.remove(OTIABTCFKeys.IABTCF_GDPRAPPLIES);
                }
            }
            if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_PURPOSEONETREATMENT)) {
                editor.putInt(OTIABTCFKeys.IABTCF_PURPOSEONETREATMENT, sharedPreferences.getInt(OTIABTCFKeys.IABTCF_PURPOSEONETREATMENT, -1));
                if (editor2 != null) {
                    editor2.remove(OTIABTCFKeys.IABTCF_PURPOSEONETREATMENT);
                }
            }
            if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_PUBLISHERCC)) {
                editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCC, sharedPreferences.getString(OTIABTCFKeys.IABTCF_PUBLISHERCC, ""));
                if (editor2 != null) {
                    editor2.remove(OTIABTCFKeys.IABTCF_PUBLISHERCC);
                }
            }
            if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_PUBLISHERCC)) {
                editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCC, sharedPreferences.getString(OTIABTCFKeys.IABTCF_PUBLISHERCC, ""));
                if (editor2 != null) {
                    editor2.remove(OTIABTCFKeys.IABTCF_PUBLISHERCC);
                }
            }
            if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_TCSTRING)) {
                editor.putString(OTIABTCFKeys.IABTCF_TCSTRING, sharedPreferences.getString(OTIABTCFKeys.IABTCF_TCSTRING, ""));
                if (editor2 != null) {
                    editor2.remove(OTIABTCFKeys.IABTCF_TCSTRING);
                }
            }
            if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_VENDORCONSENTS)) {
                editor.putString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, sharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, ""));
                if (editor2 != null) {
                    editor2.remove(OTIABTCFKeys.IABTCF_VENDORCONSENTS);
                }
            }
            if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS)) {
                editor.putString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, sharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, ""));
                if (editor2 != null) {
                    editor2.remove(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS);
                }
            }
            if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_PURPOSECONSENTS)) {
                editor.putString(OTIABTCFKeys.IABTCF_PURPOSECONSENTS, sharedPreferences.getString(OTIABTCFKeys.IABTCF_PURPOSECONSENTS, ""));
                if (editor2 != null) {
                    editor2.remove(OTIABTCFKeys.IABTCF_PURPOSECONSENTS);
                }
            }
            if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS)) {
                editor.putString(OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS, sharedPreferences.getString(OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS, ""));
                if (editor2 != null) {
                    editor2.remove(OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS);
                }
            }
            if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS)) {
                editor.putString(OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS, sharedPreferences.getString(OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS, ""));
                if (editor2 != null) {
                    editor2.remove(OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS);
                }
            }
            if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_PUBLISHERCONSENT)) {
                editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCONSENT, sharedPreferences.getString(OTIABTCFKeys.IABTCF_PUBLISHERCONSENT, ""));
                if (editor2 != null) {
                    editor2.remove(OTIABTCFKeys.IABTCF_PUBLISHERCONSENT);
                }
            }
            if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_PUBLISHERLEGITIMATEINTERESTS)) {
                editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERLEGITIMATEINTERESTS, sharedPreferences.getString(OTIABTCFKeys.IABTCF_PUBLISHERLEGITIMATEINTERESTS, ""));
                if (editor2 != null) {
                    editor2.remove(OTIABTCFKeys.IABTCF_PUBLISHERLEGITIMATEINTERESTS);
                }
            }
            if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS)) {
                editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS, sharedPreferences.getString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS, ""));
                if (editor2 != null) {
                    editor2.remove(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESCONSENTS);
                }
            }
            if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS)) {
                editor.putString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS, sharedPreferences.getString(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS, ""));
                if (editor2 != null) {
                    editor2.remove(OTIABTCFKeys.IABTCF_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS);
                }
            }
            if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT)) {
                editor.putString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, sharedPreferences.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, ""));
                if (editor2 != null) {
                    editor2.remove(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT);
                }
            }
            for (int i14 = 1; i14 <= 11; i14++) {
                String str = OTIABTCFKeys.IABTCF_PUBLISHERRESTRICTIONS + String.valueOf(i14);
                if (sharedPreferences.contains(str)) {
                    editor.putString(str, sharedPreferences.getString(str, ""));
                    if (editor2 != null) {
                        editor2.remove(str);
                    }
                }
            }
            if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS)) {
                editor.putInt(OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS, sharedPreferences.getInt(OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS, -1));
                if (editor2 != null) {
                    editor2.remove(OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS);
                }
            }
            if (sharedPreferences.contains(OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS)) {
                editor.putInt(OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS, sharedPreferences.getInt(OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS, -1));
                if (editor2 != null) {
                    editor2.remove(OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS);
                }
            }
        }
        if (z15 && sharedPreferences.contains(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING)) {
            editor.putString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, sharedPreferences.getString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, ""));
            if (editor2 != null) {
                editor2.remove(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING);
            }
        }
        if (z16) {
            m55468a(sharedPreferences, editor, editor2);
        } else if (z17) {
            if (z18) {
                m55474g(sharedPreferences, editor, editor2);
            } else {
                m55474g(sharedPreferences, editor, null);
            }
        }
    }

    /* renamed from: c */
    public void m55470c(@NonNull String str, boolean z14) {
        try {
            m55472e(str, z14, true, true, true, false);
        } catch (Exception e14) {
            OTLogger.m55341a(6, "OTSDKExceptions", "Error on restoreDataWithExceptionHandling,Error = " + e14.getMessage());
        }
    }

    /* renamed from: d */
    public void m55471d(String str, boolean z14, boolean z15) {
        try {
            m55473f(str, z14, z15, true, true, true, false, false);
        } catch (Exception e14) {
            OTLogger.m55341a(6, "OTSDKExceptions", "Error on backupDataWithExceptionHandling,Error = " + e14.getMessage());
        }
    }

    /* renamed from: e */
    public void m55472e(@NonNull String str, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18) {
        if (z14) {
            OTLogger.m55341a(3, "DefaultSPHelper", "Restore of default shared preference data, profile id = " + str);
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f64936a);
            SharedPreferences sharedPreferences = this.f64936a.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new C19602d(this.f64936a).m55492p(str.toLowerCase(Locale.US)), 0);
            SharedPreferences.Editor editorEdit = defaultSharedPreferences.edit();
            m55469b(sharedPreferences, editorEdit, null, z15, z16, z17, z18, z18);
            if (z17) {
                m55468a(sharedPreferences, editorEdit, null);
            } else if (z18) {
                m55474g(sharedPreferences, editorEdit, null);
            }
            editorEdit.apply();
        }
    }

    /* renamed from: f */
    public void m55473f(String str, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z24) {
        if (str == null || C19598b.m55455u(str)) {
            OTLogger.m55341a(3, "DefaultSPHelper", "backupData called with empty currentActiveProfileId, back up failed.");
            return;
        }
        if (z14) {
            OTLogger.m55341a(3, "DefaultSPHelper", "Taking backup of default shared preference data, profile id = " + str);
            OTLogger.m55341a(3, "DefaultSPHelper", "Clearing default shared preference keys after the back up completes. Flag = " + z15);
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f64936a);
            SharedPreferences.Editor editorEdit = this.f64936a.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new C19602d(this.f64936a).m55492p(str.toLowerCase(Locale.US)), 0).edit();
            SharedPreferences.Editor editorEdit2 = z15 ? defaultSharedPreferences.edit() : null;
            m55469b(defaultSharedPreferences, editorEdit, editorEdit2, z16, z17, z18, z19, z24);
            editorEdit.apply();
            if (editorEdit2 != null) {
                editorEdit2.apply();
            }
        }
    }

    /* renamed from: g */
    public final void m55474g(@NonNull SharedPreferences sharedPreferences, @NonNull SharedPreferences.Editor editor, SharedPreferences.Editor editor2) {
        Map<String, Integer> map = new C19846b(this.f64936a).f66454b;
        if (map.keySet().isEmpty()) {
            return;
        }
        for (String str : map.keySet()) {
            if (!C19598b.m55455u(str) && C19846b.m56111e(str)) {
                Integer num = map.get(str);
                if (Objects.equals(num, C19846b.f66451d)) {
                    if (sharedPreferences.contains(str)) {
                        editor.putInt(str, sharedPreferences.getInt(str, -1));
                        if (editor2 != null) {
                            editor2.remove(str);
                        }
                    }
                } else if (Objects.equals(num, C19846b.f66452e) && sharedPreferences.contains(str)) {
                    editor.putString(str, sharedPreferences.getString(str, ""));
                    if (editor2 != null) {
                        editor2.remove(str);
                    }
                }
            }
        }
    }
}

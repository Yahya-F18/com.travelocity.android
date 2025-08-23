package com.onetrust.otpublishers.headless.p157UI.UIProperty;

import androidx.annotation.NonNull;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.onetrust.otpublishers.headless.p157UI.DataModels.C19619b;
import com.onetrust.otpublishers.headless.p157UI.DataModels.C19620c;
import com.onetrust.otpublishers.headless.p157UI.DataModels.C19621d;
import com.onetrust.otpublishers.headless.p157UI.DataModels.C19622e;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.UI.UIProperty.e */
/* loaded from: classes11.dex */
public class C19647e {
    /* renamed from: a */
    public static void m55629a(@NonNull C19620c c19620c, @NonNull JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("customPreferences")) {
            ArrayList<C19619b> arrayList = new ArrayList<>();
            JSONArray jSONArray = jSONObject.getJSONArray("customPreferences");
            for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                C19619b c19619b = new C19619b();
                JSONObject jSONObject2 = jSONArray.getJSONObject(i14);
                if (jSONObject2.has("id")) {
                    c19619b.f65125d = jSONObject2.optString("id");
                }
                if (jSONObject2.has("name")) {
                    c19619b.f65126e = jSONObject2.optString("name");
                }
                if (jSONObject2.has("description")) {
                    c19619b.f65127f = jSONObject2.optString("description");
                }
                if (jSONObject2.has("selectionType")) {
                    c19619b.f65128g = jSONObject2.optString("selectionType");
                }
                if (jSONObject2.has("purposeId")) {
                    jSONObject2.optString("purposeId");
                }
                if (jSONObject2.has("customPreferenceOptions")) {
                    ArrayList<C19621d> arrayList2 = new ArrayList<>();
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("customPreferenceOptions");
                    for (int i15 = 0; i15 < jSONArray2.length(); i15++) {
                        C19621d c19621d = new C19621d();
                        JSONObject jSONObject3 = jSONArray2.getJSONObject(i15);
                        if (jSONObject3.has("id")) {
                            c19621d.f65142a = jSONObject3.optString("id");
                        }
                        if (jSONObject3.has(PillElement.JSON_PROPERTY_LABEL)) {
                            c19621d.f65146e = jSONObject3.optString(PillElement.JSON_PROPERTY_LABEL);
                        }
                        if (jSONObject3.has("order")) {
                            c19621d.f65147f = jSONObject3.optString("order");
                        }
                        if (jSONObject3.has("isDefault")) {
                            c19621d.f65148g = jSONObject3.optString("isDefault");
                        }
                        if (jSONObject3.has("canDelete")) {
                            c19621d.f65143b = jSONObject3.optString("canDelete");
                        }
                        if (jSONObject3.has("purposeOptionsId")) {
                            c19621d.f65150i = jSONObject3.optString("purposeOptionsId");
                        }
                        if (jSONObject3.has("purposeId")) {
                            c19621d.f65151j = jSONObject3.optString("purposeId");
                        }
                        if (jSONObject3.has("userConsentStatus")) {
                            c19621d.f65149h = jSONObject3.optString("userConsentStatus");
                        }
                        if (jSONObject3.has("customPreferenceId")) {
                            c19621d.f65152k = jSONObject3.optString("customPreferenceId");
                        }
                        arrayList2.add(c19621d);
                    }
                    c19619b.f65130i = arrayList2;
                }
                arrayList.add(c19619b);
            }
            c19620c.f65140j = arrayList;
        }
    }

    /* renamed from: b */
    public static void m55630b(@NonNull C19620c c19620c, @NonNull JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("topics")) {
            ArrayList<C19622e> arrayList = new ArrayList<>();
            JSONArray jSONArray = jSONObject.getJSONArray("topics");
            for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                C19622e c19622e = new C19622e();
                JSONObject jSONObject2 = jSONArray.getJSONObject(i14);
                if (jSONObject2.has("name")) {
                    c19622e.f65154d = jSONObject2.optString("name");
                }
                if (jSONObject2.has(UrlParamsAndKeys.optionsParam)) {
                    ArrayList<C19621d> arrayList2 = new ArrayList<>();
                    JSONArray jSONArray2 = jSONObject2.getJSONArray(UrlParamsAndKeys.optionsParam);
                    for (int i15 = 0; i15 < jSONArray2.length(); i15++) {
                        C19621d c19621d = new C19621d();
                        JSONObject jSONObject3 = jSONArray2.getJSONObject(i15);
                        if (jSONObject3.has("id")) {
                            c19621d.f65142a = jSONObject3.optString("id");
                        }
                        if (jSONObject3.has("name")) {
                            c19621d.f65144c = jSONObject3.optString("name");
                        }
                        if (jSONObject3.has("integrationKey")) {
                            c19621d.f65145d = jSONObject3.optString("integrationKey");
                        }
                        if (jSONObject3.has("customPreferenceId")) {
                            c19621d.f65150i = jSONObject3.optString("customPreferenceId");
                        }
                        if (jSONObject3.has("purposeId")) {
                            c19621d.f65151j = jSONObject3.optString("purposeId");
                        }
                        if (jSONObject3.has("userConsentStatus")) {
                            c19621d.f65149h = jSONObject3.optString("userConsentStatus");
                        }
                        if (jSONObject3.has("purposeTopicId")) {
                            c19621d.f65153l = jSONObject3.optString("purposeTopicId");
                        }
                        arrayList2.add(c19621d);
                    }
                    c19622e.f65155e = arrayList2;
                }
                arrayList.add(c19622e);
            }
            c19620c.f65139i = arrayList;
        }
    }

    /* renamed from: c */
    public static void m55631c(C19620c c19620c, JSONObject jSONObject) {
        if (jSONObject.has("id")) {
            c19620c.f65131a = jSONObject.optString("id");
        }
        if (jSONObject.has(PillElement.JSON_PROPERTY_LABEL)) {
            c19620c.f65132b = jSONObject.optString(PillElement.JSON_PROPERTY_LABEL);
        }
        if (jSONObject.has("description")) {
            c19620c.f65133c = jSONObject.optString("description");
        }
        if (jSONObject.has("status")) {
            c19620c.f65134d = jSONObject.optString("status");
        }
        if (jSONObject.has("newVersionAvailable")) {
            c19620c.f65135e = jSONObject.optString("newVersionAvailable");
        }
        if (jSONObject.has("type")) {
            c19620c.f65136f = jSONObject.optString("type");
        }
        if (jSONObject.has("consentLifeSpan")) {
            c19620c.f65137g = jSONObject.optString("consentLifeSpan");
        }
        if (jSONObject.has("version")) {
            c19620c.f65138h = jSONObject.optString("version");
        }
        if (jSONObject.has("userConsentStatus")) {
            c19620c.f65141k = jSONObject.optString("userConsentStatus");
        }
    }
}

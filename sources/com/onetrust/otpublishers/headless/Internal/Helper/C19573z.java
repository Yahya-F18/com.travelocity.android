package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.Fragment;
import androidx.view.AbstractC4088e0;
import com.bumptech.glide.ComponentCallbacks2C8780b;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.p157UI.DataModels.VendorItem;
import com.onetrust.otpublishers.headless.p157UI.DataModels.VendorItemConsentState;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19630b;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import com.onetrust.otpublishers.headless.p157UI.extensions.C19716b;
import com.onetrust.otpublishers.headless.p157UI.extensions.C19718d;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p005a3.C0149a;
import p264g8.InterfaceC29070a;
import te0.C72488g;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.z */
/* loaded from: classes11.dex */
public final class C19573z {
    /* renamed from: A */
    public static /* synthetic */ boolean m55308A(JSONObject jSONObject, String str, boolean z14, int i14) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return m55340z(jSONObject, str, z14);
    }

    /* renamed from: B */
    public static boolean m55309B(boolean z14, @NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2, String str3, String str4) throws JSONException {
        if (!str3.equalsIgnoreCase(str4)) {
            OTLogger.m55341a(5, "UCPurposesDataHandler", "Invalid ID passed to update UCP Consent values");
            return false;
        }
        if (!z14) {
            str = str2;
        }
        jSONObject.put("userConsentStatus", str);
        return true;
    }

    /* renamed from: C */
    public static boolean m55310C(boolean z14, @NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2, JSONObject jSONObject2, String str3) throws JSONException {
        if (!jSONObject2.has(str3)) {
            OTLogger.m55341a(5, "UCPurposesDataHandler", "Invalid ID passed to update UCP Consent values");
            return false;
        }
        if (!z14) {
            str = str2;
        }
        jSONObject.put("userConsentStatus", str);
        return true;
    }

    /* renamed from: D */
    public static final String m55311D(@NotNull JSONObject jSONObject, @NotNull String key) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return jSONObject.getString(key);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: E */
    public static final void m55312E(@NotNull ImageView imageView, String str) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (str == null || str.length() == 0) {
            return;
        }
        imageView.setColorFilter(Color.parseColor(str), PorterDuff.Mode.SRC_IN);
    }

    /* renamed from: F */
    public static final void m55313F(ImageView this_loadLogo, String str, int i14, int i15, String navigatedFrom) {
        Intrinsics.checkNotNullParameter(this_loadLogo, "$this_loadLogo");
        Intrinsics.checkNotNullParameter(navigatedFrom, "$navigatedFrom");
        m55331q(this_loadLogo, str, i14, i15, navigatedFrom);
    }

    /* renamed from: G */
    public static boolean m55314G(@NonNull Context context) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z14;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z14 = true;
        } else {
            sharedPreferencesC19595f = null;
            z14 = false;
        }
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        return sharedPreferences.getBoolean("OT_USE_RTL", false);
    }

    /* renamed from: a */
    public static int m55315a(@NonNull JSONObject jSONObject, @NonNull String str) {
        if (!jSONObject.has(str)) {
            return -1;
        }
        String strOptString = jSONObject.optJSONObject(str).optString("userConsentStatus");
        return ("ACTIVE".equalsIgnoreCase(strOptString) || "OPT_IN".equalsIgnoreCase(strOptString)) ? 1 : 0;
    }

    @NotNull
    /* renamed from: b */
    public static final <T extends InterfaceC29070a> C19630b<T> m55316b(@NotNull Fragment fragment, @NotNull Function1<? super View, ? extends T> viewBindingFactory) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(viewBindingFactory, "viewBindingFactory");
        return new C19630b<>(fragment, viewBindingFactory);
    }

    /* renamed from: c */
    public static final <T> T m55317c(@NotNull AbstractC4088e0<T> abstractC4088e0) {
        Intrinsics.checkNotNullParameter(abstractC4088e0, "<this>");
        if (abstractC4088e0.m18665f() == null) {
            throw new IllegalStateException("LiveData does not have any value");
        }
        T tM18665f = abstractC4088e0.m18665f();
        Intrinsics.m123812g(tM18665f);
        return tM18665f;
    }

    /* renamed from: d */
    public static String m55318d(int i14) {
        ArrayList arrayList = new ArrayList();
        if (i14 >= 1) {
            arrayList.add(1);
            int i15 = 2;
            if (i14 >= 2) {
                arrayList.add(2);
                while (true) {
                    int i16 = i15 - 1;
                    int i17 = i15 - 2;
                    if (i14 < ((Integer) arrayList.get(i16)).intValue() + ((Integer) arrayList.get(i17)).intValue()) {
                        break;
                    }
                    arrayList.add(Integer.valueOf(((Integer) arrayList.get(i16)).intValue() + ((Integer) arrayList.get(i17)).intValue()));
                    i15++;
                }
            }
        }
        StringBuilder sb4 = new StringBuilder("1");
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            int iIntValue = ((Integer) arrayList.get(size)).intValue();
            if (i14 >= iIntValue) {
                sb4.insert(0, "1");
                i14 -= iIntValue;
            } else {
                sb4.insert(0, "0");
            }
        }
        return sb4.toString();
    }

    @NonNull
    /* renamed from: e */
    public static String m55319e(@NonNull C19593d c19593d) throws JSONException {
        JSONObject jSONObject;
        String string;
        String string2;
        JSONObject jSONObject2 = new JSONObject();
        try {
            string2 = c19593d.m55392a().getString("OT_API_FETCH_STATUS_DATA", "");
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "error while getting status data json, err: " + e14.getMessage());
        }
        JSONObject jSONObject3 = !C19598b.m55455u(string2) ? new JSONObject(string2) : new JSONObject();
        String string3 = c19593d.m55392a().getString("OTT_DOMAIN_DATA", "");
        if (C19598b.m55455u(string3)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(string3);
            } catch (JSONException e15) {
                OTLogger.m55341a(6, "OneTrust", "error while returning domain data, err: " + e15.getMessage());
            }
        }
        try {
            string = c19593d.m55392a().getString("OT_CULTURE_DATA", "");
        } catch (JSONException e16) {
            OTLogger.m55341a(6, "OneTrust", "Error while getting culture data json on getCultureData, err: " + e16.getMessage());
        }
        JSONObject jSONObject4 = !C19598b.m55455u(string) ? new JSONObject(string) : new JSONObject();
        m55336v(jSONObject2, jSONObject3, "status");
        m55336v(jSONObject2, jSONObject, "domain");
        m55336v(jSONObject2, jSONObject4, "culture");
        return jSONObject2.toString();
    }

    @NotNull
    /* renamed from: f */
    public static final String m55320f(JSONObject jSONObject, @NotNull String key, @NotNull String defaultValue) throws JSONException {
        String string;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (jSONObject != null) {
            try {
                string = jSONObject.getString(key);
            } catch (Exception unused) {
                string = defaultValue;
            }
        } else {
            string = null;
        }
        return string == null ? defaultValue : string;
    }

    /* renamed from: g */
    public static /* synthetic */ String m55321g(JSONObject jSONObject, String str, String str2, int i14) {
        return m55320f(jSONObject, str, (i14 & 2) != 0 ? "" : null);
    }

    @NotNull
    /* renamed from: h */
    public static final List<VendorItem> m55322h(JSONObject jSONObject, boolean z14) throws JSONException {
        JSONArray jSONArrayNames;
        VendorItem vendorItem;
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null && (jSONArrayNames = jSONObject.names()) != null) {
            int length = jSONArrayNames.length();
            for (int i14 = 0; i14 < length; i14++) {
                JSONObject itemJson = jSONObject.getJSONObject(jSONArrayNames.get(i14).toString());
                int i15 = -1;
                if (z14) {
                    Intrinsics.checkNotNullExpressionValue(itemJson, "itemJson");
                    String string = jSONArrayNames.get(i14).toString();
                    String strM55321g = m55321g(itemJson, "Name", null, 2);
                    Intrinsics.checkNotNullParameter(itemJson, "<this>");
                    Intrinsics.checkNotNullParameter(OTVendorUtils.CONSENT_TYPE, Element.JSON_PROPERTY_KEY);
                    try {
                        i15 = itemJson.getInt(OTVendorUtils.CONSENT_TYPE);
                    } catch (Exception unused) {
                    }
                    vendorItem = new VendorItem(string, strM55321g, i15 != 0 ? i15 != 1 ? i15 != 2 ? VendorItemConsentState.NoToggle : VendorItemConsentState.AlwaysActive : VendorItemConsentState.Grant : VendorItemConsentState.Deny);
                } else {
                    Intrinsics.checkNotNullExpressionValue(itemJson, "itemJson");
                    String strM55320f = m55320f(itemJson, "id", "-1");
                    String strM55321g2 = m55321g(itemJson, "name", null, 2);
                    Intrinsics.checkNotNullParameter(itemJson, "<this>");
                    Intrinsics.checkNotNullParameter(OTVendorUtils.CONSENT_TYPE, Element.JSON_PROPERTY_KEY);
                    try {
                        i15 = itemJson.getInt(OTVendorUtils.CONSENT_TYPE);
                    } catch (Exception unused2) {
                    }
                    vendorItem = new VendorItem(strM55320f, strM55321g2, i15 != 0 ? i15 != 1 ? i15 != 2 ? VendorItemConsentState.NoToggle : VendorItemConsentState.AlwaysActive : VendorItemConsentState.Grant : VendorItemConsentState.Deny);
                }
                arrayList.add(vendorItem);
            }
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: i */
    public static JSONArray m55323i(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("Groups");
        return jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray : new JSONArray();
    }

    @NotNull
    /* renamed from: j */
    public static final JSONObject m55324j(@NotNull JSONObject jSONObject, @NotNull String searchQuery, @NotNull JSONObject vendorObject, boolean z14) throws JSONException {
        JSONArray jSONArrayNames;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(searchQuery, "searchQuery");
        Intrinsics.checkNotNullParameter(vendorObject, "vendorObject");
        JSONObject jSONObject2 = new JSONObject();
        if (searchQuery.length() == 0 || (jSONArrayNames = vendorObject.names()) == null) {
            return vendorObject;
        }
        String str = z14 ? "Name" : "name";
        int length = jSONArrayNames.length();
        for (int i14 = 0; i14 < length; i14++) {
            String string = jSONArrayNames.getString(i14);
            JSONObject jSONObject3 = vendorObject.getJSONObject(string);
            String string2 = jSONObject3.getString(str);
            Intrinsics.checkNotNullExpressionValue(string2, "vendor.getString(nameKey)");
            Locale ENGLISH = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
            String lowerCase = string2.toLowerCase(ENGLISH);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (StringsKt.m130297S(lowerCase, searchQuery, true)) {
                jSONObject2.put(string, jSONObject3);
            }
        }
        return jSONObject2;
    }

    /* renamed from: k */
    public static void m55325k(@NonNull Context context, @NonNull JSONObject jSONObject) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        if (C19596a.m55428d(jSONObject) || !jSONObject.has(OTVendorListMode.GENERAL)) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(OTVendorListMode.GENERAL);
        if (C19596a.m55428d(jSONObjectOptJSONObject)) {
            return;
        }
        boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("useRTL");
        boolean z14 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z14 = true;
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            sharedPreferencesC19595f = null;
        }
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        sharedPreferences.edit().putBoolean("OT_USE_RTL", zOptBoolean).apply();
        OTLogger.m55341a(3, "OTTemplateUtils", "saveUseRTLFlag: " + zOptBoolean);
    }

    /* renamed from: l */
    public static final void m55326l(@NotNull View view, String str) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (str == null || str.length() == 0) {
            return;
        }
        view.setBackgroundColor(Color.parseColor(str));
    }

    /* renamed from: m */
    public static final void m55327m(@NotNull Button button, @NotNull C19648f buttonProperty, String str, String str2, String str3, OTConfiguration oTConfiguration) {
        Intrinsics.checkNotNullParameter(button, "<this>");
        Intrinsics.checkNotNullParameter(buttonProperty, "buttonProperty");
        C19655m c19655m = buttonProperty.f65298a;
        Intrinsics.checkNotNullExpressionValue(c19655m, "buttonProperty.fontProperty");
        m55328n(button, c19655m, oTConfiguration);
        String str4 = c19655m.f65321b;
        if (str4 != null && str4.length() != 0) {
            String str5 = c19655m.f65321b;
            Intrinsics.m123812g(str5);
            button.setTextSize(Float.parseFloat(str5));
        }
        m55329o(button, str2);
        C19638j.m55596k(button.getContext(), button, buttonProperty, str, str3);
    }

    /* renamed from: n */
    public static final void m55328n(@NotNull Button button, @NotNull C19655m titleFontProperty, OTConfiguration oTConfiguration) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        Intrinsics.checkNotNullParameter(button, "<this>");
        Intrinsics.checkNotNullParameter(titleFontProperty, "titleFontProperty");
        String str = titleFontProperty.f65323d;
        if (str != null && str.length() != 0 && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            button.setTypeface(otTypeFaceMap);
            return;
        }
        int style = titleFontProperty.f65322c;
        if (style == -1 && (typeface = button.getTypeface()) != null) {
            style = typeface.getStyle();
        }
        String str2 = titleFontProperty.f65320a;
        button.setTypeface((str2 == null || str2.length() == 0) ? Typeface.create(button.getTypeface(), style) : Typeface.create(titleFontProperty.f65320a, style));
    }

    /* renamed from: o */
    public static final void m55329o(@NotNull Button button, String str) {
        Intrinsics.checkNotNullParameter(button, "<this>");
        if (str == null || str.length() == 0) {
            return;
        }
        button.setTextColor(Color.parseColor(str));
    }

    /* renamed from: p */
    public static final void m55330p(@NotNull ImageView imageView, String str) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (str == null || str.length() == 0) {
            return;
        }
        imageView.getDrawable().setTint(Color.parseColor(str));
    }

    /* renamed from: q */
    public static final void m55331q(ImageView imageView, String str, int i14, int i15, String str2) {
        ComponentCallbacks2C8780b.m35163u(imageView).m35227r(str).m226571j().mo35203a(new C72488g().m226568h0(i15)).m35196B0(new C19716b(str2, str, imageView, i14)).m35217z0(imageView);
    }

    /* renamed from: r */
    public static final void m55332r(@NotNull final ImageView imageView, String str, final String str2, final int i14, final int i15, @NotNull final String navigatedFrom) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(navigatedFrom, "navigatedFrom");
        C19718d c19718d = new C19718d(navigatedFrom, str, str2, imageView, i14, i15);
        if (str == null || str.length() == 0) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.onetrust.otpublishers.headless.Internal.Helper.y
                @Override // java.lang.Runnable
                public final void run() {
                    C19573z.m55313F(imageView, str2, i14, i15, navigatedFrom);
                }
            });
        } else {
            ComponentCallbacks2C8780b.m35163u(imageView).m35227r(str).m226571j().mo35203a(new C72488g().m226568h0(i15)).m35196B0(c19718d).m35217z0(imageView);
        }
    }

    /* renamed from: s */
    public static final void m55333s(@NotNull SwitchCompat switchCompat, String str, String str2) {
        Intrinsics.checkNotNullParameter(switchCompat, "<this>");
        if (str == null || str.length() == 0) {
            switchCompat.getTrackDrawable().setTint(C0149a.getColor(switchCompat.getContext(), C19617R.color.light_greyOT));
        } else {
            switchCompat.getTrackDrawable().setTint(Color.parseColor(str));
        }
        if (str2 == null || str2.length() == 0) {
            switchCompat.getThumbDrawable().setTint(C0149a.getColor(switchCompat.getContext(), C19617R.color.contentTextColorOT));
        } else {
            switchCompat.getThumbDrawable().setTint(Color.parseColor(str2));
        }
    }

    /* renamed from: t */
    public static void m55334t(C19593d c19593d, @NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull JSONObject jSONObject3) {
        SharedPreferences.Editor editorEdit = c19593d.m55392a().edit();
        editorEdit.putString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", String.valueOf(jSONObject));
        editorEdit.putString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", String.valueOf(jSONObject2));
        editorEdit.putString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", String.valueOf(jSONObject3));
        editorEdit.apply();
    }

    /* renamed from: u */
    public static void m55335u(@NonNull JSONArray jSONArray, SharedPreferences sharedPreferences) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObject = new JSONObject();
            for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                jSONObject.put(jSONArray.optJSONObject(i14).optString("CustomGroupId"), jSONArray.optJSONObject(i14).optString("Type"));
                if (jSONArray.optJSONObject(i14).has("SubGroups") && (jSONArrayOptJSONArray = jSONArray.optJSONObject(i14).optJSONArray("SubGroups")) != null) {
                    for (int i15 = 0; i15 < jSONArrayOptJSONArray.length(); i15++) {
                        jSONObject.put(jSONArrayOptJSONArray.optJSONObject(i15).optString("CustomGroupId"), jSONArrayOptJSONArray.optJSONObject(i15).optString("Type"));
                    }
                }
            }
            OTLogger.m55341a(3, "OTTemplateUtils", "Groups configured: " + jSONObject);
            sharedPreferences.edit().putString("OT_GROUP_ID_OBJECT", jSONObject.toString()).apply();
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OTTemplateUtils", "Error while saving groups in template,err: " + e14);
        }
    }

    /* renamed from: v */
    public static void m55336v(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str) throws JSONException {
        try {
            jSONObject.put(str, jSONObject2);
        } catch (JSONException e14) {
            OTLogger.m55341a(3, "OTSharedPreferenceHelper", "Exception thrown while constructing ott data, err : " + e14.getMessage());
        }
    }

    /* renamed from: w */
    public static boolean m55337w(@NonNull Context context) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z14;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z14 = true;
        } else {
            sharedPreferencesC19595f = null;
            z14 = false;
        }
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        String string = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_TCFEU2_STRING, "");
        if (C19598b.m55455u(string)) {
            string = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_TCSTRING, "");
        }
        if (C19598b.m55455u(C19598b.m55455u(string) ? "" : string)) {
            return true;
        }
        return sharedPreferences.getBoolean("OT_SAVED_TC_STRING_TYPE_DEFAULT", false);
    }

    /* renamed from: x */
    public static final boolean m55338x(@NotNull C19643c c19643c) {
        String str;
        Intrinsics.checkNotNullParameter(c19643c, "<this>");
        return (!c19643c.m55628a() || (str = c19643c.f65264e) == null || str.length() == 0) ? false : true;
    }

    /* renamed from: y */
    public static boolean m55339y(String str, boolean z14) {
        return C19598b.m55455u(str) ? z14 : InterfaceC20301b.a.f69438p.equalsIgnoreCase(str);
    }

    /* renamed from: z */
    public static final boolean m55340z(JSONObject jSONObject, @NotNull String key, boolean z14) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (jSONObject != null) {
            try {
                return jSONObject.getBoolean(key);
            } catch (Exception unused) {
            }
        }
        return z14;
    }
}

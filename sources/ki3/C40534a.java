package ki3;

import android.util.Patterns;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.io.File;
import java.io.FileInputStream;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ti3.C72602a;

/* compiled from: FeatureExtractor.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J7\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010$\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\f2\u0006\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010(J+\u0010,\u001a\u00020\u00042\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\f0)2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\f0)H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00100\u001a\u00020\u0014H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b3\u00104J/\u0010:\u001a\u00020\t2\u0006\u00105\u001a\u00020\u00122\n\u00108\u001a\u000606j\u0002`72\n\u00109\u001a\u000606j\u0002`7H\u0002¢\u0006\u0004\b:\u0010;J\u0019\u00100\u001a\u0004\u0018\u00010\u00122\u0006\u00105\u001a\u00020\u0012H\u0002¢\u0006\u0004\b0\u0010<R\"\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u0010>R\"\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010>R\"\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\n\u0010>R\u0016\u0010C\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u0010BR\u0016\u0010E\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010D¨\u0006F"}, m122960d2 = {"Lki3/a;", "", "<init>", "()V", "", PhoneLaunchActivity.TAG, "()Z", "Ljava/io/File;", "file", "", "d", "(Ljava/io/File;)V", "", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "activityName", "appName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lorg/json/JSONObject;", "viewHierarchy", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lorg/json/JSONObject;Ljava/lang/String;)[F", "node", "i", "(Lorg/json/JSONObject;)[F", "Lorg/json/JSONArray;", "siblings", "screenName", "formFieldsJSON", "h", "(Lorg/json/JSONObject;Lorg/json/JSONArray;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)[F", "language", "event", "textType", "matchText", "l", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", "pattern", "k", "(Ljava/lang/String;Ljava/lang/String;)Z", "", "indicators", "values", "g", "([Ljava/lang/String;[Ljava/lang/String;)Z", "j", "(Lorg/json/JSONObject;Lorg/json/JSONArray;)Z", "b", "m", "([F[F)V", "e", "(Lorg/json/JSONObject;)Z", "view", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "textSB", "hintSB", "n", "(Lorg/json/JSONObject;Ljava/lang/StringBuilder;Ljava/lang/StringBuilder;)V", "(Lorg/json/JSONObject;)Lorg/json/JSONObject;", "", "Ljava/util/Map;", "languageInfo", "eventInfo", "textTypeInfo", "Lorg/json/JSONObject;", "rules", "Z", "initialized", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ki3.a */
/* loaded from: classes7.dex */
public final class C40534a {

    /* renamed from: a */
    @NotNull
    public static final C40534a f157794a = new C40534a();

    /* renamed from: b, reason: from kotlin metadata */
    public static Map<String, String> languageInfo;

    /* renamed from: c, reason: from kotlin metadata */
    public static Map<String, String> eventInfo;

    /* renamed from: d, reason: from kotlin metadata */
    public static Map<String, String> textTypeInfo;

    /* renamed from: e, reason: from kotlin metadata */
    public static JSONObject rules;

    /* renamed from: f, reason: from kotlin metadata */
    public static boolean initialized;

    @JvmStatic
    /* renamed from: a */
    public static final float[] m121743a(@NotNull JSONObject viewHierarchy, @NotNull String appName) {
        String lowerCase;
        JSONObject jSONObject;
        String screenName;
        JSONArray jSONArray;
        C40534a c40534a;
        JSONObject jSONObjectM121747b;
        if (C72602a.m228783d(C40534a.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(viewHierarchy, "viewHierarchy");
            Intrinsics.checkNotNullParameter(appName, "appName");
            if (!initialized) {
                return null;
            }
            float[] fArr = new float[30];
            for (int i14 = 0; i14 < 30; i14++) {
                fArr[i14] = 0.0f;
            }
            try {
                lowerCase = appName.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                jSONObject = new JSONObject(viewHierarchy.optJSONObject("view").toString());
                screenName = viewHierarchy.optString("screenname");
                jSONArray = new JSONArray();
                c40534a = f157794a;
                c40534a.m121752j(jSONObject, jSONArray);
                c40534a.m121755m(fArr, c40534a.m121751i(jSONObject));
                jSONObjectM121747b = c40534a.m121747b(jSONObject);
            } catch (JSONException unused) {
            }
            if (jSONObjectM121747b == null) {
                return null;
            }
            Intrinsics.checkNotNullExpressionValue(screenName, "screenName");
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "viewTree.toString()");
            c40534a.m121755m(fArr, c40534a.m121750h(jSONObjectM121747b, jSONArray, screenName, string, lowerCase));
            return fArr;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C40534a.class);
            return null;
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: c */
    public static final String m121744c(@NotNull String buttonText, @NotNull String activityName, @NotNull String appName) {
        if (C72602a.m228783d(C40534a.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            Intrinsics.checkNotNullParameter(appName, "appName");
            String str = appName + " | " + activityName + ", " + buttonText;
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = str.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            return lowerCase;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C40534a.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: d */
    public static final void m121745d(File file) {
        if (C72602a.m228783d(C40534a.class)) {
            return;
        }
        try {
            try {
                rules = new JSONObject();
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                rules = new JSONObject(new String(bArr, Charsets.UTF_8));
                languageInfo = C41077t.m123594n(TuplesKt.m122991a("ENGLISH", "1"), TuplesKt.m122991a("GERMAN", "2"), TuplesKt.m122991a("SPANISH", Constants.PROMOTION_ID), TuplesKt.m122991a("JAPANESE", "4"));
                eventInfo = C41077t.m123594n(TuplesKt.m122991a("VIEW_CONTENT", "0"), TuplesKt.m122991a("SEARCH", "1"), TuplesKt.m122991a("ADD_TO_CART", "2"), TuplesKt.m122991a("ADD_TO_WISHLIST", Constants.PROMOTION_ID), TuplesKt.m122991a("INITIATE_CHECKOUT", "4"), TuplesKt.m122991a("ADD_PAYMENT_INFO", "5"), TuplesKt.m122991a("PURCHASE", "6"), TuplesKt.m122991a("LEAD", "7"), TuplesKt.m122991a("COMPLETE_REGISTRATION", "8"));
                textTypeInfo = C41077t.m123594n(TuplesKt.m122991a("BUTTON_TEXT", "1"), TuplesKt.m122991a("PAGE_TITLE", "2"), TuplesKt.m122991a("RESOLVED_DOCUMENT_LINK", Constants.PROMOTION_ID), TuplesKt.m122991a("BUTTON_ID", "4"));
                initialized = true;
            } catch (Exception unused) {
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C40534a.class);
        }
    }

    @JvmStatic
    /* renamed from: f */
    public static final boolean m121746f() {
        if (C72602a.m228783d(C40534a.class)) {
            return false;
        }
        try {
            return initialized;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C40534a.class);
            return false;
        }
    }

    /* renamed from: b */
    public final JSONObject m121747b(JSONObject view) {
        int length;
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
        } catch (JSONException unused) {
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
        if (view.optBoolean("is_interacted")) {
            return view;
        }
        JSONArray jSONArrayOptJSONArray = view.optJSONArray("childviews");
        if (jSONArrayOptJSONArray != null && (length = jSONArrayOptJSONArray.length()) > 0) {
            int i14 = 0;
            while (true) {
                int i15 = i14 + 1;
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i14);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "children.getJSONObject(i)");
                JSONObject jSONObjectM121747b = m121747b(jSONObject);
                if (jSONObjectM121747b != null) {
                    return jSONObjectM121747b;
                }
                if (i15 >= length) {
                    break;
                }
                i14 = i15;
            }
        }
        return null;
    }

    /* renamed from: e */
    public final boolean m121748e(JSONObject node) {
        if (C72602a.m228783d(this)) {
            return false;
        }
        try {
            return ((node.optInt("classtypebitmask") & 1) << 5) > 0;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return false;
        }
    }

    /* renamed from: g */
    public final boolean m121749g(String[] indicators, String[] values) {
        if (C72602a.m228783d(this)) {
            return false;
        }
        try {
            int length = indicators.length;
            int i14 = 0;
            while (i14 < length) {
                String str = indicators[i14];
                i14++;
                int length2 = values.length;
                int i15 = 0;
                while (i15 < length2) {
                    String str2 = values[i15];
                    i15++;
                    if (StringsKt.m130301U(str2, str, false, 2, null)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return false;
        }
    }

    /* renamed from: h */
    public final float[] m121750h(JSONObject node, JSONArray siblings, String screenName, String formFieldsJSON, String appName) {
        float f14;
        int length;
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            for (int i14 = 0; i14 < 30; i14++) {
                fArr[i14] = 0.0f;
            }
            int length2 = siblings.length();
            float f15 = 1.0f;
            fArr[3] = length2 > 1 ? length2 - 1.0f : 0.0f;
            try {
                length = siblings.length();
            } catch (JSONException unused) {
            }
            if (length > 0) {
                int i15 = 0;
                while (true) {
                    int i16 = i15 + 1;
                    JSONObject jSONObject = siblings.getJSONObject(i15);
                    f14 = f15;
                    try {
                        Intrinsics.checkNotNullExpressionValue(jSONObject, "siblings.getJSONObject(i)");
                        if (m121748e(jSONObject)) {
                            fArr[9] = fArr[9] + f14;
                        }
                        if (i16 >= length) {
                            break;
                        }
                        i15 = i16;
                        f15 = f14;
                    } catch (JSONException unused2) {
                    }
                }
            } else {
                f14 = f15;
            }
            fArr[13] = -1.0f;
            fArr[14] = -1.0f;
            String str = screenName + '|' + appName;
            StringBuilder sb4 = new StringBuilder();
            StringBuilder sb5 = new StringBuilder();
            m121756n(node, sb5, sb4);
            String string = sb4.toString();
            Intrinsics.checkNotNullExpressionValue(string, "hintSB.toString()");
            String string2 = sb5.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "textSB.toString()");
            fArr[15] = m121754l("ENGLISH", "COMPLETE_REGISTRATION", "BUTTON_TEXT", string2) ? f14 : 0.0f;
            fArr[16] = m121754l("ENGLISH", "COMPLETE_REGISTRATION", "PAGE_TITLE", str) ? f14 : 0.0f;
            fArr[17] = m121754l("ENGLISH", "COMPLETE_REGISTRATION", "BUTTON_ID", string) ? f14 : 0.0f;
            fArr[18] = StringsKt.m130301U(formFieldsJSON, "password", false, 2, null) ? f14 : 0.0f;
            fArr[19] = m121753k("(?i)(confirm.*password)|(password.*(confirmation|confirm)|confirmation)", formFieldsJSON) ? f14 : 0.0f;
            fArr[20] = m121753k("(?i)(sign in)|login|signIn", formFieldsJSON) ? f14 : 0.0f;
            fArr[21] = m121753k("(?i)(sign.*(up|now)|registration|register|(create|apply).*(profile|account)|open.*account|account.*(open|creation|application)|enroll|join.*now)", formFieldsJSON) ? f14 : 0.0f;
            fArr[22] = m121754l("ENGLISH", "PURCHASE", "BUTTON_TEXT", string2) ? f14 : 0.0f;
            fArr[24] = m121754l("ENGLISH", "PURCHASE", "PAGE_TITLE", str) ? f14 : 0.0f;
            fArr[25] = m121753k("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart", string2) ? f14 : 0.0f;
            fArr[27] = m121753k("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart|shop|buy", str) ? f14 : 0.0f;
            fArr[28] = m121754l("ENGLISH", "LEAD", "BUTTON_TEXT", string2) ? f14 : 0.0f;
            fArr[29] = m121754l("ENGLISH", "LEAD", "PAGE_TITLE", str) ? f14 : 0.0f;
            return fArr;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: i */
    public final float[] m121751i(JSONObject node) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            int i14 = 0;
            for (int i15 = 0; i15 < 30; i15++) {
                fArr[i15] = 0.0f;
            }
            String strOptString = node.optString(TextNodeElement.JSON_PROPERTY_TEXT);
            Intrinsics.checkNotNullExpressionValue(strOptString, "node.optString(TEXT_KEY)");
            String lowerCase = strOptString.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            String strOptString2 = node.optString("hint");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "node.optString(HINT_KEY)");
            String lowerCase2 = strOptString2.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "(this as java.lang.String).toLowerCase()");
            String strOptString3 = node.optString("classname");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "node.optString(CLASS_NAME_KEY)");
            String lowerCase3 = strOptString3.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "(this as java.lang.String).toLowerCase()");
            int iOptInt = node.optInt("inputtype", -1);
            String[] strArr = {lowerCase, lowerCase2};
            if (m121749g(new String[]{"$", "amount", AppsFlyerConstants.PRICE, "total"}, strArr)) {
                fArr[0] = fArr[0] + 1.0f;
            }
            if (m121749g(new String[]{"password", "pwd"}, strArr)) {
                fArr[1] = fArr[1] + 1.0f;
            }
            if (m121749g(new String[]{"tel", ULScreensKt.PHONE}, strArr)) {
                fArr[2] = fArr[2] + 1.0f;
            }
            if (m121749g(new String[]{ClickstreamConstants.SEARCH_CATEGORY}, strArr)) {
                fArr[4] = fArr[4] + 1.0f;
            }
            if (iOptInt >= 0) {
                fArr[5] = fArr[5] + 1.0f;
            }
            if (iOptInt == 3 || iOptInt == 2) {
                fArr[6] = fArr[6] + 1.0f;
            }
            if (iOptInt == 32 || Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                fArr[7] = fArr[7] + 1.0f;
            }
            if (StringsKt.m130301U(lowerCase3, "checkbox", false, 2, null)) {
                fArr[8] = fArr[8] + 1.0f;
            }
            if (m121749g(new String[]{"complete", "confirm", "done", "submit"}, new String[]{lowerCase})) {
                fArr[10] = fArr[10] + 1.0f;
            }
            if (StringsKt.m130301U(lowerCase3, "radio", false, 2, null) && StringsKt.m130301U(lowerCase3, "button", false, 2, null)) {
                fArr[12] = fArr[12] + 1.0f;
            }
            try {
                JSONArray jSONArrayOptJSONArray = node.optJSONArray("childviews");
                int length = jSONArrayOptJSONArray.length();
                if (length > 0) {
                    while (true) {
                        int i16 = i14 + 1;
                        JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i14);
                        Intrinsics.checkNotNullExpressionValue(jSONObject, "childViews.getJSONObject(i)");
                        m121755m(fArr, m121751i(jSONObject));
                        if (i16 >= length) {
                            break;
                        }
                        i14 = i16;
                    }
                }
            } catch (JSONException unused) {
            }
            return fArr;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: j */
    public final boolean m121752j(JSONObject node, JSONArray siblings) {
        boolean z14;
        if (C72602a.m228783d(this)) {
            return false;
        }
        try {
            if (node.optBoolean("is_interacted")) {
                return true;
            }
            JSONArray jSONArrayOptJSONArray = node.optJSONArray("childviews");
            int length = jSONArrayOptJSONArray.length();
            if (length > 0) {
                int i14 = 0;
                while (true) {
                    int i15 = i14 + 1;
                    if (jSONArrayOptJSONArray.getJSONObject(i14).optBoolean("is_interacted")) {
                        z14 = true;
                        break;
                    }
                    if (i15 >= length) {
                        break;
                    }
                    i14 = i15;
                }
                z14 = false;
            } else {
                z14 = false;
            }
            boolean z15 = z14;
            JSONArray jSONArray = new JSONArray();
            if (z14) {
                int length2 = jSONArrayOptJSONArray.length();
                if (length2 > 0) {
                    int i16 = 0;
                    while (true) {
                        int i17 = i16 + 1;
                        siblings.put(jSONArrayOptJSONArray.getJSONObject(i16));
                        if (i17 >= length2) {
                            break;
                        }
                        i16 = i17;
                    }
                }
                return z15;
            }
            int length3 = jSONArrayOptJSONArray.length();
            if (length3 > 0) {
                int i18 = 0;
                while (true) {
                    int i19 = i18 + 1;
                    JSONObject child = jSONArrayOptJSONArray.getJSONObject(i18);
                    Intrinsics.checkNotNullExpressionValue(child, "child");
                    if (m121752j(child, siblings)) {
                        jSONArray.put(child);
                        z15 = true;
                    }
                    if (i19 >= length3) {
                        break;
                    }
                    i18 = i19;
                }
            }
            node.put("childviews", jSONArray);
            return z15;
        } catch (JSONException unused) {
            return false;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return false;
        }
    }

    /* renamed from: k */
    public final boolean m121753k(String pattern, String matchText) {
        if (C72602a.m228783d(this)) {
            return false;
        }
        try {
            return Pattern.compile(pattern).matcher(matchText).find();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return false;
        }
    }

    /* renamed from: l */
    public final boolean m121754l(String language, String event, String textType, String matchText) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        if (C72602a.m228783d(this)) {
            return false;
        }
        try {
            JSONObject jSONObject = rules;
            String strOptString = null;
            if (jSONObject == null) {
                Intrinsics.m123828w("rules");
                throw null;
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("rulesForLanguage");
            if (jSONObjectOptJSONObject5 == null) {
                jSONObjectOptJSONObject = null;
            } else {
                Map<String, String> map = languageInfo;
                if (map == null) {
                    Intrinsics.m123828w("languageInfo");
                    throw null;
                }
                jSONObjectOptJSONObject = jSONObjectOptJSONObject5.optJSONObject(map.get(language));
            }
            if (jSONObjectOptJSONObject == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rulesForEvent")) == null) {
                jSONObjectOptJSONObject3 = null;
            } else {
                Map<String, String> map2 = eventInfo;
                if (map2 == null) {
                    Intrinsics.m123828w("eventInfo");
                    throw null;
                }
                jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(map2.get(event));
            }
            if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("positiveRules")) != null) {
                Map<String, String> map3 = textTypeInfo;
                if (map3 == null) {
                    Intrinsics.m123828w("textTypeInfo");
                    throw null;
                }
                strOptString = jSONObjectOptJSONObject4.optString(map3.get(textType));
            }
            if (strOptString == null) {
                return false;
            }
            return m121753k(strOptString, matchText);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return false;
        }
    }

    /* renamed from: m */
    public final void m121755m(float[] a14, float[] b14) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            int length = a14.length - 1;
            if (length < 0) {
                return;
            }
            int i14 = 0;
            while (true) {
                int i15 = i14 + 1;
                a14[i14] = a14[i14] + b14[i14];
                if (i15 > length) {
                    return;
                } else {
                    i14 = i15;
                }
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: n */
    public final void m121756n(JSONObject view, StringBuilder textSB, StringBuilder hintSB) {
        int length;
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            String strOptString = view.optString(TextNodeElement.JSON_PROPERTY_TEXT, "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "view.optString(TEXT_KEY, \"\")");
            String lowerCase = strOptString.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            String strOptString2 = view.optString("hint", "");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "view.optString(HINT_KEY, \"\")");
            String lowerCase2 = strOptString2.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "(this as java.lang.String).toLowerCase()");
            if (lowerCase.length() > 0) {
                textSB.append(lowerCase);
                textSB.append(" ");
            }
            if (lowerCase2.length() > 0) {
                hintSB.append(lowerCase2);
                hintSB.append(" ");
            }
            JSONArray jSONArrayOptJSONArray = view.optJSONArray("childviews");
            if (jSONArrayOptJSONArray == null || (length = jSONArrayOptJSONArray.length()) <= 0) {
                return;
            }
            int i14 = 0;
            while (true) {
                int i15 = i14 + 1;
                try {
                    JSONObject currentChildView = jSONArrayOptJSONArray.getJSONObject(i14);
                    Intrinsics.checkNotNullExpressionValue(currentChildView, "currentChildView");
                    m121756n(currentChildView, textSB, hintSB);
                } catch (JSONException unused) {
                }
                if (i15 >= length) {
                    return;
                } else {
                    i14 = i15;
                }
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }
}

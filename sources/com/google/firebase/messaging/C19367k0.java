package com.google.firebase.messaging;

import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import java.util.Arrays;
import java.util.MissingFormatArgumentException;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: NotificationParams.java */
/* renamed from: com.google.firebase.messaging.k0 */
/* loaded from: classes10.dex */
public class C19367k0 {

    /* renamed from: a */
    @NonNull
    public final Bundle f63998a;

    public C19367k0(@NonNull Bundle bundle) {
        if (bundle == null) {
            throw new NullPointerException("data");
        }
        this.f63998a = new Bundle(bundle);
    }

    /* renamed from: d */
    public static int m53540d(String str) {
        int color = Color.parseColor(str);
        if (color != -16777216) {
            return color;
        }
        throw new IllegalArgumentException("Transparent color is invalid");
    }

    /* renamed from: s */
    public static boolean m53541s(String str) {
        return str.startsWith("google.c.a.") || str.equals(UrlParamsAndKeys.originKey);
    }

    /* renamed from: t */
    public static boolean m53542t(Bundle bundle) {
        return "1".equals(bundle.getString("gcm.n.e")) || "1".equals(bundle.getString(m53544v("gcm.n.e")));
    }

    /* renamed from: u */
    public static boolean m53543u(String str) {
        return str.startsWith("google.c.") || str.startsWith("gcm.n.") || str.startsWith("gcm.notification.");
    }

    /* renamed from: v */
    public static String m53544v(String str) {
        return !str.startsWith("gcm.n.") ? str : str.replace("gcm.n.", "gcm.notification.");
    }

    /* renamed from: z */
    public static String m53545z(String str) {
        return str.startsWith("gcm.n.") ? str.substring(6) : str;
    }

    /* renamed from: a */
    public boolean m53546a(String str) {
        String strM53560p = m53560p(str);
        return "1".equals(strM53560p) || Boolean.parseBoolean(strM53560p);
    }

    /* renamed from: b */
    public Integer m53547b(String str) {
        String strM53560p = m53560p(str);
        if (TextUtils.isEmpty(strM53560p)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(strM53560p));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + m53545z(str) + "(" + strM53560p + ") into an int");
            return null;
        }
    }

    /* renamed from: c */
    public JSONArray m53548c(String str) {
        String strM53560p = m53560p(str);
        if (TextUtils.isEmpty(strM53560p)) {
            return null;
        }
        try {
            return new JSONArray(strM53560p);
        } catch (JSONException unused) {
            Log.w("NotificationParams", "Malformed JSON for key " + m53545z(str) + ": " + strM53560p + ", falling back to default");
            return null;
        }
    }

    /* renamed from: e */
    public int[] m53549e() throws JSONException {
        JSONArray jSONArrayM53548c = m53548c("gcm.n.light_settings");
        if (jSONArrayM53548c == null) {
            return null;
        }
        int[] iArr = new int[3];
        try {
            if (jSONArrayM53548c.length() != 3) {
                throw new JSONException("lightSettings don't have all three fields");
            }
            iArr[0] = m53540d(jSONArrayM53548c.optString(0));
            iArr[1] = jSONArrayM53548c.optInt(1);
            iArr[2] = jSONArrayM53548c.optInt(2);
            return iArr;
        } catch (IllegalArgumentException e14) {
            Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayM53548c + ". " + e14.getMessage() + ". Skipping setting LightSettings");
            return null;
        } catch (JSONException unused) {
            Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayM53548c + ". Skipping setting LightSettings");
            return null;
        }
    }

    /* renamed from: f */
    public Uri m53550f() {
        String strM53560p = m53560p("gcm.n.link_android");
        if (TextUtils.isEmpty(strM53560p)) {
            strM53560p = m53560p("gcm.n.link");
        }
        if (TextUtils.isEmpty(strM53560p)) {
            return null;
        }
        return Uri.parse(strM53560p);
    }

    /* renamed from: g */
    public Object[] m53551g(String str) {
        JSONArray jSONArrayM53548c = m53548c(str + "_loc_args");
        if (jSONArrayM53548c == null) {
            return null;
        }
        int length = jSONArrayM53548c.length();
        String[] strArr = new String[length];
        for (int i14 = 0; i14 < length; i14++) {
            strArr[i14] = jSONArrayM53548c.optString(i14);
        }
        return strArr;
    }

    /* renamed from: h */
    public String m53552h(String str) {
        return m53560p(str + "_loc_key");
    }

    /* renamed from: i */
    public String m53553i(Resources resources, String str, String str2) {
        String strM53552h = m53552h(str2);
        if (TextUtils.isEmpty(strM53552h)) {
            return null;
        }
        int identifier = resources.getIdentifier(strM53552h, "string", str);
        if (identifier == 0) {
            Log.w("NotificationParams", m53545z(str2 + "_loc_key") + " resource not found: " + str2 + " Default value will be used.");
            return null;
        }
        Object[] objArrM53551g = m53551g(str2);
        if (objArrM53551g == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, objArrM53551g);
        } catch (MissingFormatArgumentException e14) {
            Log.w("NotificationParams", "Missing format argument for " + m53545z(str2) + ": " + Arrays.toString(objArrM53551g) + " Default value will be used.", e14);
            return null;
        }
    }

    /* renamed from: j */
    public Long m53554j(String str) {
        String strM53560p = m53560p(str);
        if (TextUtils.isEmpty(strM53560p)) {
            return null;
        }
        try {
            return Long.valueOf(Long.parseLong(strM53560p));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + m53545z(str) + "(" + strM53560p + ") into a long");
            return null;
        }
    }

    /* renamed from: k */
    public String m53555k() {
        return m53560p("gcm.n.android_channel_id");
    }

    /* renamed from: l */
    public Integer m53556l() {
        Integer numM53547b = m53547b("gcm.n.notification_count");
        if (numM53547b == null) {
            return null;
        }
        if (numM53547b.intValue() >= 0) {
            return numM53547b;
        }
        Log.w("FirebaseMessaging", "notificationCount is invalid: " + numM53547b + ". Skipping setting notificationCount.");
        return null;
    }

    /* renamed from: m */
    public Integer m53557m() {
        Integer numM53547b = m53547b("gcm.n.notification_priority");
        if (numM53547b == null) {
            return null;
        }
        if (numM53547b.intValue() >= -2 && numM53547b.intValue() <= 2) {
            return numM53547b;
        }
        Log.w("FirebaseMessaging", "notificationPriority is invalid " + numM53547b + ". Skipping setting notificationPriority.");
        return null;
    }

    /* renamed from: n */
    public String m53558n(Resources resources, String str, String str2) {
        String strM53560p = m53560p(str2);
        return !TextUtils.isEmpty(strM53560p) ? strM53560p : m53553i(resources, str, str2);
    }

    /* renamed from: o */
    public String m53559o() {
        String strM53560p = m53560p("gcm.n.sound2");
        return TextUtils.isEmpty(strM53560p) ? m53560p("gcm.n.sound") : strM53560p;
    }

    /* renamed from: p */
    public String m53560p(String str) {
        return this.f63998a.getString(m53563w(str));
    }

    /* renamed from: q */
    public long[] m53561q() throws JSONException {
        JSONArray jSONArrayM53548c = m53548c("gcm.n.vibrate_timings");
        if (jSONArrayM53548c == null) {
            return null;
        }
        try {
            if (jSONArrayM53548c.length() <= 1) {
                throw new JSONException("vibrateTimings have invalid length");
            }
            int length = jSONArrayM53548c.length();
            long[] jArr = new long[length];
            for (int i14 = 0; i14 < length; i14++) {
                jArr[i14] = jSONArrayM53548c.optLong(i14);
            }
            return jArr;
        } catch (NumberFormatException | JSONException unused) {
            Log.w("NotificationParams", "User defined vibrateTimings is invalid: " + jSONArrayM53548c + ". Skipping setting vibrateTimings.");
            return null;
        }
    }

    /* renamed from: r */
    public Integer m53562r() {
        Integer numM53547b = m53547b("gcm.n.visibility");
        if (numM53547b == null) {
            return null;
        }
        if (numM53547b.intValue() >= -1 && numM53547b.intValue() <= 1) {
            return numM53547b;
        }
        Log.w("NotificationParams", "visibility is invalid: " + numM53547b + ". Skipping setting visibility.");
        return null;
    }

    /* renamed from: w */
    public final String m53563w(String str) {
        if (!this.f63998a.containsKey(str) && str.startsWith("gcm.n.")) {
            String strM53544v = m53544v(str);
            if (this.f63998a.containsKey(strM53544v)) {
                return strM53544v;
            }
        }
        return str;
    }

    /* renamed from: x */
    public Bundle m53564x() {
        Bundle bundle = new Bundle(this.f63998a);
        for (String str : this.f63998a.keySet()) {
            if (!m53541s(str)) {
                bundle.remove(str);
            }
        }
        return bundle;
    }

    /* renamed from: y */
    public Bundle m53565y() {
        Bundle bundle = new Bundle(this.f63998a);
        for (String str : this.f63998a.keySet()) {
            if (m53543u(str)) {
                bundle.remove(str);
            }
        }
        return bundle;
    }
}

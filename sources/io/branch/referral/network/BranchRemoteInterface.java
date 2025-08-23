package io.branch.referral.network;

import android.text.TextUtils;
import com.expedia.flights.shared.FlightsConstants;
import io.branch.referral.C35122c;
import io.branch.referral.C35134i;
import io.branch.referral.C35141l0;
import io.branch.referral.EnumC35159v;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public abstract class BranchRemoteInterface {

    public static class BranchRemoteException extends Exception {

        /* renamed from: d */
        public int f133843d;

        /* renamed from: e */
        public String f133844e;

        public BranchRemoteException(int i14, String str) {
            this.f133843d = i14;
            this.f133844e = str;
        }
    }

    /* renamed from: io.branch.referral.network.BranchRemoteInterface$a */
    public static class C35146a {

        /* renamed from: a */
        public final String f133845a;

        /* renamed from: b */
        public final int f133846b;

        /* renamed from: c */
        public String f133847c;

        public C35146a(String str, int i14) {
            this.f133845a = str;
            this.f133846b = i14;
        }
    }

    /* renamed from: a */
    public final boolean m105165a(JSONObject jSONObject, String str) throws JSONException {
        try {
            if (!jSONObject.has(EnumC35159v.UserData.m105251b())) {
                jSONObject.put(EnumC35159v.SDK.m105251b(), "android" + C35122c.m104880Y());
            }
            if (str.equals("bnc_no_value")) {
                return false;
            }
            jSONObject.put(EnumC35159v.BranchKey.m105251b(), str);
            return true;
        } catch (JSONException e14) {
            C35134i.m105077m("Caught JSONException " + e14.getMessage());
            return false;
        }
    }

    /* renamed from: b */
    public final String m105166b(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayNames;
        StringBuilder sb4 = new StringBuilder();
        if (jSONObject != null && (jSONArrayNames = jSONObject.names()) != null) {
            int length = jSONArrayNames.length();
            boolean z14 = true;
            for (int i14 = 0; i14 < length; i14++) {
                try {
                    String string = jSONArrayNames.getString(i14);
                    if (z14) {
                        sb4.append("?");
                        z14 = false;
                    } else {
                        sb4.append("&");
                    }
                    String string2 = jSONObject.getString(string);
                    sb4.append(string);
                    sb4.append("=");
                    sb4.append(string2);
                } catch (JSONException e14) {
                    C35134i.m105077m("Caught JSONException " + e14.getMessage());
                    return null;
                }
            }
        }
        return sb4.toString();
    }

    /* renamed from: c */
    public abstract C35146a mo105167c(String str) throws BranchRemoteException;

    /* renamed from: d */
    public abstract C35146a mo105168d(String str, JSONObject jSONObject) throws BranchRemoteException;

    /* renamed from: e */
    public final C35141l0 m105169e(String str, JSONObject jSONObject, String str2, String str3) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (!m105165a(jSONObject, str3)) {
            return new C35141l0(str2, -114, "", "");
        }
        String str4 = str + m105166b(jSONObject);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C35134i.m105076l("getting " + str4);
        try {
            try {
                C35146a c35146aMo105167c = mo105167c(str4);
                C35141l0 c35141l0M105171g = m105171g(c35146aMo105167c, str2, c35146aMo105167c.f133847c);
                if (C35122c.m104877S() != null) {
                    int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                    C35122c.m104877S().f133702h.m105086b(str2 + FlightsConstants.MINUS_OPERATOR + EnumC35159v.Branch_Round_Trip_Time.m105251b(), String.valueOf(iCurrentTimeMillis));
                }
                return c35141l0M105171g;
            } catch (BranchRemoteException e14) {
                C35141l0 c35141l0 = new C35141l0(str2, e14.f133843d, "", e14.f133844e);
                if (C35122c.m104877S() != null) {
                    int iCurrentTimeMillis2 = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                    C35122c.m104877S().f133702h.m105086b(str2 + FlightsConstants.MINUS_OPERATOR + EnumC35159v.Branch_Round_Trip_Time.m105251b(), String.valueOf(iCurrentTimeMillis2));
                }
                return c35141l0;
            }
        } catch (Throwable th4) {
            if (C35122c.m104877S() != null) {
                int iCurrentTimeMillis3 = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                C35122c.m104877S().f133702h.m105086b(str2 + FlightsConstants.MINUS_OPERATOR + EnumC35159v.Branch_Round_Trip_Time.m105251b(), String.valueOf(iCurrentTimeMillis3));
            }
            throw th4;
        }
    }

    /* renamed from: f */
    public final C35141l0 m105170f(JSONObject jSONObject, String str, String str2, String str3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (!m105165a(jSONObject, str3)) {
            return new C35141l0(str2, -114, "", "");
        }
        C35134i.m105076l("posting to " + str);
        C35134i.m105076l("Post value = " + jSONObject.toString());
        try {
            try {
                C35146a c35146aMo105168d = mo105168d(str, jSONObject);
                C35141l0 c35141l0M105171g = m105171g(c35146aMo105168d, str2, c35146aMo105168d.f133847c);
                if (C35122c.m104877S() != null) {
                    int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                    C35122c.m104877S().f133702h.m105086b(str2 + FlightsConstants.MINUS_OPERATOR + EnumC35159v.Branch_Round_Trip_Time.m105251b(), String.valueOf(iCurrentTimeMillis));
                }
                return c35141l0M105171g;
            } catch (BranchRemoteException e14) {
                C35141l0 c35141l0 = new C35141l0(str2, e14.f133843d, "", e14.f133844e);
                if (C35122c.m104877S() != null) {
                    int iCurrentTimeMillis2 = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                    C35122c.m104877S().f133702h.m105086b(str2 + FlightsConstants.MINUS_OPERATOR + EnumC35159v.Branch_Round_Trip_Time.m105251b(), String.valueOf(iCurrentTimeMillis2));
                }
                return c35141l0;
            }
        } catch (Throwable th4) {
            if (C35122c.m104877S() != null) {
                int iCurrentTimeMillis3 = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                C35122c.m104877S().f133702h.m105086b(str2 + FlightsConstants.MINUS_OPERATOR + EnumC35159v.Branch_Round_Trip_Time.m105251b(), String.valueOf(iCurrentTimeMillis3));
            }
            throw th4;
        }
    }

    /* renamed from: g */
    public final C35141l0 m105171g(C35146a c35146a, String str, String str2) throws JSONException {
        String str3 = c35146a.f133845a;
        int i14 = c35146a.f133846b;
        C35141l0 c35141l0 = new C35141l0(str, i14, str2, "");
        if (TextUtils.isEmpty(str2)) {
            C35134i.m105076l(String.format("returned %s", str3));
        } else {
            C35134i.m105076l(String.format(Locale.getDefault(), "Server returned: [%s] Status: [%d]; Data: %s", str2, Integer.valueOf(i14), str3));
        }
        if (str3 != null) {
            try {
                try {
                    c35141l0.m105126e(new JSONObject(str3));
                    return c35141l0;
                } catch (JSONException unused) {
                    c35141l0.m105126e(new JSONArray(str3));
                }
            } catch (JSONException e14) {
                if (str.contains(EnumC35159v.QRCodeTag.m105251b())) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(EnumC35159v.QRCodeResponseString.m105251b(), str3);
                        c35141l0.m105126e(jSONObject);
                    } catch (JSONException e15) {
                        C35134i.m105077m("Caught JSONException " + e15.getMessage());
                    }
                } else {
                    C35134i.m105077m("Caught JSONException " + e14.getMessage());
                }
            }
        }
        return c35141l0;
    }
}

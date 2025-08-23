package io.branch.referral;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.branch.referral.AbstractC35143m0;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ServerRequest.java */
/* renamed from: io.branch.referral.d0 */
/* loaded from: classes11.dex */
public abstract class AbstractC35125d0 {

    /* renamed from: i */
    public static final EnumC35162y[] f133737i = {EnumC35162y.RegisterInstall, EnumC35162y.RegisterOpen, EnumC35162y.ContentEvent, EnumC35162y.TrackStandardEvent, EnumC35162y.TrackCustomEvent};

    /* renamed from: a */
    public JSONObject f133738a;

    /* renamed from: b */
    public final EnumC35162y f133739b;

    /* renamed from: c */
    public final C35121b0 f133740c;

    /* renamed from: d */
    public long f133741d;

    /* renamed from: e */
    public final Context f133742e;

    /* renamed from: f */
    public final Set<b> f133743f;

    /* renamed from: g */
    public boolean f133744g;

    /* renamed from: h */
    public int f133745h;

    /* compiled from: ServerRequest.java */
    /* renamed from: io.branch.referral.d0$a */
    public enum a {
        V1,
        V1_LATD,
        V2
    }

    /* compiled from: ServerRequest.java */
    /* renamed from: io.branch.referral.d0$b */
    public enum b {
        SDK_INIT_WAIT_LOCK,
        GAID_FETCH_WAIT_LOCK,
        INTENT_PENDING_WAIT_LOCK,
        USER_SET_WAIT_LOCK,
        INSTALL_REFERRER_FETCH_WAIT_LOCK,
        USER_AGENT_STRING_LOCK
    }

    public AbstractC35125d0(Context context, EnumC35162y enumC35162y) {
        this.f133741d = 0L;
        this.f133744g = false;
        this.f133745h = 0;
        this.f133742e = context;
        this.f133739b = enumC35162y;
        this.f133740c = C35121b0.m104788z(context);
        this.f133738a = new JSONObject();
        this.f133743f = new HashSet();
    }

    /* renamed from: g */
    public static AbstractC35125d0 m104979g(JSONObject jSONObject, Context context) throws JSONException {
        String string = "";
        try {
        } catch (JSONException e14) {
            C35134i.m105077m("Caught JSONException " + e14.getMessage());
        }
        JSONObject jSONObject2 = jSONObject.has("REQ_POST") ? jSONObject.getJSONObject("REQ_POST") : null;
        try {
            if (jSONObject.has("REQ_POST_PATH")) {
                string = jSONObject.getString("REQ_POST_PATH");
            }
        } catch (JSONException e15) {
            C35134i.m105077m("Caught JSONException " + e15.getMessage());
        }
        boolean z14 = true;
        try {
            if (jSONObject.has("INITIATED_BY_CLIENT")) {
                z14 = jSONObject.getBoolean("INITIATED_BY_CLIENT");
            }
        } catch (JSONException e16) {
            C35134i.m105077m("Caught JSONException " + e16.getMessage());
        }
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return m104980i(string, jSONObject2, context, z14);
    }

    /* renamed from: i */
    public static AbstractC35125d0 m104980i(String str, JSONObject jSONObject, Context context, boolean z14) {
        EnumC35162y enumC35162y = EnumC35162y.GetURL;
        if (str.equalsIgnoreCase(enumC35162y.m105257b())) {
            return new C35127e0(enumC35162y, jSONObject, context);
        }
        EnumC35162y enumC35162y2 = EnumC35162y.RegisterInstall;
        if (str.equalsIgnoreCase(enumC35162y2.m105257b())) {
            return new C35137j0(enumC35162y2, jSONObject, context, z14);
        }
        EnumC35162y enumC35162y3 = EnumC35162y.RegisterOpen;
        if (str.equalsIgnoreCase(enumC35162y3.m105257b())) {
            return new C35139k0(enumC35162y3, jSONObject, context, z14);
        }
        return null;
    }

    /* renamed from: A */
    public final boolean m104981A(JSONObject jSONObject) {
        return C35122c.m104891j0() && jSONObject.has(EnumC35159v.LinkIdentifier.m105251b());
    }

    /* renamed from: B */
    public final void m104982B(JSONObject jSONObject) {
        jSONObject.remove(EnumC35161x.partner.m105255b());
        jSONObject.remove(EnumC35161x.campaign.m105255b());
        jSONObject.remove(EnumC35159v.GooglePlayInstallReferrer.m105251b());
    }

    /* renamed from: C */
    public void m104983C(b bVar) {
        this.f133743f.remove(bVar);
    }

    /* renamed from: D */
    public final void m104984D() throws JSONException {
        try {
            AbstractC35143m0.g gVarM105262c = C35163z.m105258d().m105262c();
            this.f133738a.put(EnumC35159v.HardwareID.m105251b(), gVarM105262c.m105163a());
            this.f133738a.put(EnumC35159v.IsHardwareIDReal.m105251b(), gVarM105262c.m105164b());
            JSONObject jSONObject = this.f133738a;
            EnumC35159v enumC35159v = EnumC35159v.UserData;
            if (jSONObject.has(enumC35159v.m105251b())) {
                JSONObject jSONObject2 = this.f133738a.getJSONObject(enumC35159v.m105251b());
                EnumC35159v enumC35159v2 = EnumC35159v.AndroidID;
                if (jSONObject2.has(enumC35159v2.m105251b())) {
                    jSONObject2.put(enumC35159v2.m105251b(), gVarM105262c.m105163a());
                }
            }
        } catch (JSONException e14) {
            C35134i.m105077m("Caught JSONException " + e14.getMessage());
        }
    }

    /* renamed from: E */
    public void mo104985E(JSONObject jSONObject) throws JSONException {
        this.f133738a = jSONObject;
        if (mo105003h() == a.V1) {
            C35163z.m105258d().m105267j(this, this.f133738a);
        } else {
            JSONObject jSONObject2 = new JSONObject();
            this.f133738a.put(EnumC35159v.UserData.m105251b(), jSONObject2);
            C35163z.m105258d().m105268k(this, this.f133740c, jSONObject2);
        }
        this.f133738a.put(EnumC35159v.Debug.m105251b(), C35122c.m104888f0());
    }

    /* renamed from: F */
    public boolean mo104986F() {
        return false;
    }

    /* renamed from: G */
    public boolean mo104987G() {
        return false;
    }

    /* renamed from: H */
    public boolean mo104988H() {
        return false;
    }

    /* renamed from: I */
    public JSONObject mo104989I() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("REQ_POST", this.f133738a);
            jSONObject.put("REQ_POST_PATH", this.f133739b.m105257b());
            return jSONObject;
        } catch (JSONException e14) {
            C35134i.m105077m("Caught JSONException " + e14.getMessage());
            return null;
        }
    }

    /* renamed from: J */
    public final void m104990J(@NonNull String str) throws JSONException {
        try {
            this.f133738a.put(EnumC35159v.AdvertisingIDs.m105251b(), new JSONObject().put(AbstractC35143m0.m105129C() ? EnumC35159v.FireAdId.m105251b() : AbstractC35143m0.m105132F(C35122c.m104877S().m104913J()) ? EnumC35159v.OpenAdvertisingID.m105251b() : EnumC35159v.AAID.m105251b(), str));
        } catch (JSONException e14) {
            C35134i.m105077m("Caught JSONException " + e14.getMessage());
        }
    }

    /* renamed from: K */
    public final void m104991K() throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        if (mo105003h() != a.V2 || (jSONObjectOptJSONObject = this.f133738a.optJSONObject(EnumC35159v.UserData.m105251b())) == null) {
            return;
        }
        try {
            jSONObjectOptJSONObject.put(EnumC35159v.DeveloperIdentity.m105251b(), this.f133740c.m104863u());
            jSONObjectOptJSONObject.put(EnumC35159v.RandomizedDeviceToken.m105251b(), this.f133740c.m104807J());
        } catch (JSONException e14) {
            C35134i.m105077m("Caught JSONException " + e14.getMessage());
        }
    }

    /* renamed from: L */
    public final void m104992L() throws JSONException {
        boolean zM104833e;
        JSONObject jSONObjectOptJSONObject = mo105003h() == a.V1 ? this.f133738a : this.f133738a.optJSONObject(EnumC35159v.UserData.m105251b());
        if (jSONObjectOptJSONObject == null || !(zM104833e = this.f133740c.m104833e())) {
            return;
        }
        try {
            jSONObjectOptJSONObject.putOpt(EnumC35159v.DisableAdNetworkCallouts.m105251b(), Boolean.valueOf(zM104833e));
        } catch (JSONException e14) {
            C35134i.m105077m("Caught JSONException " + e14.getMessage());
        }
    }

    /* renamed from: M */
    public void m104993M(Context context, JSONObject jSONObject) throws JSONException {
        try {
            String strM105251b = (C35163z.m105258d().m105265h() ? EnumC35159v.NativeApp : EnumC35159v.InstantApp).m105251b();
            if (mo105003h() != a.V2) {
                jSONObject.put(EnumC35159v.Environment.m105251b(), strM105251b);
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(EnumC35159v.UserData.m105251b());
            if (jSONObjectOptJSONObject != null) {
                jSONObjectOptJSONObject.put(EnumC35159v.Environment.m105251b(), strM105251b);
            }
        } catch (Exception e14) {
            C35134i.m105067a(e14.getMessage());
        }
    }

    /* renamed from: N */
    public void m104994N() throws JSONException {
        a aVarMo105003h = mo105003h();
        int iM105162p = C35163z.m105258d().m105264f().m105162p();
        String strM105161e = C35163z.m105258d().m105264f().m105161e();
        if (!TextUtils.isEmpty(strM105161e)) {
            m104990J(strM105161e);
            m104984D();
        }
        try {
            if (aVarMo105003h == a.V1) {
                this.f133738a.put(EnumC35159v.LATVal.m105251b(), iM105162p);
                if (!TextUtils.isEmpty(strM105161e)) {
                    if (!AbstractC35143m0.m105132F(this.f133742e)) {
                        this.f133738a.put(EnumC35159v.GoogleAdvertisingID.m105251b(), strM105161e);
                    }
                    this.f133738a.remove(EnumC35159v.UnidentifiedDevice.m105251b());
                    return;
                } else {
                    if (m105016x(this.f133738a)) {
                        return;
                    }
                    JSONObject jSONObject = this.f133738a;
                    EnumC35159v enumC35159v = EnumC35159v.UnidentifiedDevice;
                    if (jSONObject.optBoolean(enumC35159v.m105251b())) {
                        return;
                    }
                    this.f133738a.put(enumC35159v.m105251b(), true);
                    return;
                }
            }
            JSONObject jSONObjectOptJSONObject = this.f133738a.optJSONObject(EnumC35159v.UserData.m105251b());
            if (jSONObjectOptJSONObject != null) {
                jSONObjectOptJSONObject.put(EnumC35159v.LimitedAdTracking.m105251b(), iM105162p);
                if (!TextUtils.isEmpty(strM105161e)) {
                    if (!AbstractC35143m0.m105132F(this.f133742e)) {
                        jSONObjectOptJSONObject.put(EnumC35159v.AAID.m105251b(), strM105161e);
                    }
                    jSONObjectOptJSONObject.remove(EnumC35159v.UnidentifiedDevice.m105251b());
                } else {
                    if (m105016x(jSONObjectOptJSONObject)) {
                        return;
                    }
                    EnumC35159v enumC35159v2 = EnumC35159v.UnidentifiedDevice;
                    if (jSONObjectOptJSONObject.optBoolean(enumC35159v2.m105251b())) {
                        return;
                    }
                    jSONObjectOptJSONObject.put(enumC35159v2.m105251b(), true);
                }
            }
        } catch (JSONException e14) {
            C35134i.m105077m("Caught JSONException " + e14.getMessage());
        }
    }

    /* renamed from: O */
    public final void m104995O() throws JSONException {
        boolean zM104825Y;
        JSONObject jSONObjectOptJSONObject = mo105003h() == a.V1 ? this.f133738a : this.f133738a.optJSONObject(EnumC35159v.UserData.m105251b());
        if (jSONObjectOptJSONObject == null || !(zM104825Y = this.f133740c.m104825Y())) {
            return;
        }
        try {
            jSONObjectOptJSONObject.putOpt(EnumC35159v.limitFacebookTracking.m105251b(), Boolean.valueOf(zM104825Y));
        } catch (JSONException e14) {
            C35134i.m105077m("Caught JSONException " + e14.getMessage());
        }
    }

    /* renamed from: P */
    public final void m104996P() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            Iterator<String> itKeys = this.f133740c.m104815O().keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, this.f133740c.m104815O().get(next));
            }
            JSONObject jSONObjectOptJSONObject = this.f133738a.optJSONObject(EnumC35159v.Metadata.m105251b());
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    jSONObject.put(next2, jSONObjectOptJSONObject.get(next2));
                }
            }
            if ((this instanceof C35137j0) && this.f133740c.m104869x().length() > 0) {
                Iterator<String> itKeys3 = this.f133740c.m104869x().keys();
                while (itKeys3.hasNext()) {
                    String next3 = itKeys3.next();
                    this.f133738a.putOpt(next3, this.f133740c.m104869x().get(next3));
                }
            }
            this.f133738a.put(EnumC35159v.Metadata.m105251b(), jSONObject);
        } catch (JSONException e14) {
            C35134i.m105077m("Caught JSONException. Could not merge metadata, ignoring user metadata. " + e14.getMessage());
        }
    }

    /* renamed from: a */
    public void m104997a() throws JSONException {
        if (this.f133740c.m104826Z()) {
            try {
                if (mo105003h() == a.V1) {
                    this.f133738a.put(EnumC35159v.DMA_EEA.m105251b(), this.f133740c.m104855q());
                    this.f133738a.put(EnumC35159v.DMA_Ad_Personalization.m105251b(), this.f133740c.m104835f());
                    this.f133738a.put(EnumC35159v.DMA_Ad_User_Data.m105251b(), this.f133740c.m104836g());
                } else {
                    JSONObject jSONObjectOptJSONObject = this.f133738a.optJSONObject(EnumC35159v.UserData.m105251b());
                    if (jSONObjectOptJSONObject != null) {
                        jSONObjectOptJSONObject.put(EnumC35159v.DMA_EEA.m105251b(), this.f133740c.m104855q());
                        jSONObjectOptJSONObject.put(EnumC35159v.DMA_Ad_Personalization.m105251b(), this.f133740c.m104835f());
                        jSONObjectOptJSONObject.put(EnumC35159v.DMA_Ad_User_Data.m105251b(), this.f133740c.m104836g());
                    }
                }
            } catch (JSONException e14) {
                C35134i.m105067a(e14.getMessage());
            }
        }
    }

    /* renamed from: b */
    public void m104998b(b bVar) {
        if (bVar != null) {
            this.f133743f.add(bVar);
        }
    }

    /* renamed from: c */
    public abstract void mo104999c();

    /* renamed from: d */
    public void m105000d() throws JSONException {
        if (this instanceof AbstractC35131g0) {
            ((AbstractC35131g0) this).m105047S();
            if (m104981A(this.f133738a)) {
                m104982B(this.f133738a);
            }
        }
        m104991K();
        m104992L();
        if (m105009p()) {
            m104994N();
        }
    }

    /* renamed from: e */
    public void m105001e() throws JSONException {
        m104996P();
        if (mo104988H()) {
            m104995O();
        }
        if (mo104986F()) {
            m104997a();
        }
    }

    /* renamed from: f */
    public boolean m105002f(Context context) {
        int iCheckCallingOrSelfPermission = context.checkCallingOrSelfPermission("android.permission.INTERNET");
        if (iCheckCallingOrSelfPermission != 0) {
            C35134i.m105076l("Trouble executing your request. Please add 'android.permission.INTERNET' in your applications manifest file");
        }
        return iCheckCallingOrSelfPermission == 0;
    }

    /* renamed from: h */
    public a mo105003h() {
        return a.V1;
    }

    /* renamed from: j */
    public JSONObject m105004j() {
        return this.f133738a;
    }

    /* renamed from: k */
    public JSONObject m105005k() {
        return this.f133738a;
    }

    /* renamed from: l */
    public JSONObject m105006l(ConcurrentHashMap<String, String> concurrentHashMap) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                if (this.f133738a != null) {
                    JSONObject jSONObject2 = new JSONObject(this.f133738a.toString());
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.put(next, jSONObject2.get(next));
                    }
                }
                if (concurrentHashMap.size() <= 0) {
                    return jSONObject;
                }
                JSONObject jSONObject3 = new JSONObject();
                try {
                    for (String str : concurrentHashMap.keySet()) {
                        jSONObject3.put(str, concurrentHashMap.get(str));
                        concurrentHashMap.remove(str);
                    }
                    jSONObject.put(EnumC35159v.Branch_Instrumentation.m105251b(), jSONObject3);
                    return jSONObject;
                } catch (JSONException e14) {
                    C35134i.m105077m("Caught JSONException " + e14.getMessage());
                    return jSONObject;
                }
            } catch (ConcurrentModificationException unused) {
                return this.f133738a;
            }
        } catch (JSONException e15) {
            C35134i.m105067a(e15.getMessage());
            return jSONObject;
        }
    }

    /* renamed from: m */
    public final String m105007m() {
        return this.f133739b.m105257b();
    }

    /* renamed from: n */
    public String m105008n() {
        return this.f133740c.m104832d() + this.f133739b.m105257b();
    }

    /* renamed from: o */
    public abstract void mo67667o(int i14, String str);

    /* renamed from: p */
    public boolean m105009p() {
        return true;
    }

    /* renamed from: q */
    public abstract boolean mo105010q();

    /* renamed from: r */
    public boolean m105011r() {
        for (EnumC35162y enumC35162y : f133737i) {
            if (enumC35162y.equals(this.f133739b)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: s */
    public boolean mo105012s() {
        return true;
    }

    /* renamed from: t */
    public boolean m105013t() {
        return this.f133743f.size() > 0;
    }

    /* renamed from: u */
    public void mo105014u() throws JSONException {
        C35134i.m105076l("onPreExecute " + this);
        if ((this instanceof C35139k0) || (this instanceof C35133h0)) {
            try {
                C35123c0 c35123c0 = new C35123c0(this.f133740c);
                c35123c0.m104976h(this.f133740c.m104859s());
                JSONObject jSONObjectM104974f = c35123c0.m104974f(this);
                Iterator<String> itKeys = jSONObjectM104974f.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.f133738a.put(next, jSONObjectM104974f.get(next));
                }
            } catch (Exception e14) {
                C35134i.m105068b("Caught exception in onPreExecute: " + e14.getMessage() + " stacktrace " + C35134i.m105075j(e14));
            }
        }
    }

    /* renamed from: v */
    public void m105015v() {
        this.f133741d = System.currentTimeMillis();
    }

    /* renamed from: w */
    public abstract void mo67668w(C35141l0 c35141l0, C35122c c35122c);

    /* renamed from: x */
    public final boolean m105016x(JSONObject jSONObject) {
        return jSONObject.has(EnumC35159v.AndroidID.m105251b()) || jSONObject.has(EnumC35159v.RandomizedDeviceToken.m105251b());
    }

    /* renamed from: y */
    public boolean mo105017y() {
        return false;
    }

    /* renamed from: z */
    public String m105018z() {
        return Arrays.toString(this.f133743f.toArray());
    }

    public AbstractC35125d0(EnumC35162y enumC35162y, JSONObject jSONObject, Context context) {
        this.f133741d = 0L;
        this.f133744g = false;
        this.f133745h = 0;
        this.f133742e = context;
        this.f133739b = enumC35162y;
        this.f133738a = jSONObject;
        this.f133740c = C35121b0.m104788z(context);
        this.f133743f = new HashSet();
    }
}

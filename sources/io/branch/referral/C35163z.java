package io.branch.referral;

import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.annotation.NonNull;
import as3.C5381b;
import io.branch.referral.AbstractC35125d0;
import io.branch.referral.AbstractC35143m0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DeviceInfo.java */
/* renamed from: io.branch.referral.z */
/* loaded from: classes11.dex */
public class C35163z {

    /* renamed from: a */
    public final AbstractC35143m0 f134162a = new c();

    /* renamed from: b */
    public final Context f134163b;

    /* compiled from: DeviceInfo.java */
    /* renamed from: io.branch.referral.z$a */
    public class a implements Continuation<String> {

        /* renamed from: d */
        public final /* synthetic */ JSONObject f134164d;

        public a(JSONObject jSONObject) {
            this.f134164d = jSONObject;
        }

        @Override // kotlin.coroutines.Continuation
        @NonNull
        public CoroutineContext getContext() {
            return EmptyCoroutineContext.f160155d;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(@NonNull Object obj) throws JSONException {
            if (obj != null) {
                C35122c.f133691w = (String) obj;
                C35134i.m105076l("onUserAgentStringFetchFinished getUserAgentSync resumeWith releasing lock");
                try {
                    this.f134164d.put(EnumC35159v.UserAgent.m105251b(), C35122c.f133691w);
                } catch (JSONException e14) {
                    C35134i.m105077m("Caught JSONException " + e14.getMessage());
                }
            }
            C35122c.m104877S().f133702h.m105084A(AbstractC35125d0.b.USER_AGENT_STRING_LOCK);
            C35122c.m104877S().f133702h.m105106w("onUserAgentStringFetchFinished");
        }
    }

    /* compiled from: DeviceInfo.java */
    /* renamed from: io.branch.referral.z$b */
    public class b implements Continuation<String> {

        /* renamed from: d */
        public final /* synthetic */ JSONObject f134166d;

        public b(JSONObject jSONObject) {
            this.f134166d = jSONObject;
        }

        @Override // kotlin.coroutines.Continuation
        @NonNull
        public CoroutineContext getContext() {
            return EmptyCoroutineContext.f160155d;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(@NonNull Object obj) throws JSONException {
            if (obj != null) {
                C35122c.f133691w = (String) obj;
                C35134i.m105076l("onUserAgentStringFetchFinished getUserAgentAsync resumeWith releasing lock");
                try {
                    this.f134166d.put(EnumC35159v.UserAgent.m105251b(), C35122c.f133691w);
                } catch (JSONException e14) {
                    C35134i.m105077m("Caught JSONException " + e14.getMessage());
                }
            }
            C35122c.m104877S().f133702h.m105084A(AbstractC35125d0.b.USER_AGENT_STRING_LOCK);
            C35122c.m104877S().f133702h.m105106w("getUserAgentAsync resumeWith");
        }
    }

    /* compiled from: DeviceInfo.java */
    /* renamed from: io.branch.referral.z$c */
    public class c extends AbstractC35143m0 {
        public c() {
        }
    }

    public C35163z(Context context) {
        this.f134163b = context;
    }

    /* renamed from: d */
    public static C35163z m105258d() {
        C35122c c35122cM104877S = C35122c.m104877S();
        if (c35122cM104877S == null) {
            return null;
        }
        return c35122cM104877S.m104916O();
    }

    /* renamed from: g */
    public static boolean m105259g(String str) {
        return TextUtils.isEmpty(str) || str.equals("bnc_no_value");
    }

    /* renamed from: a */
    public String m105260a() {
        return AbstractC35143m0.m105136h(this.f134163b);
    }

    /* renamed from: b */
    public long m105261b() {
        return AbstractC35143m0.m105141m(this.f134163b);
    }

    /* renamed from: c */
    public AbstractC35143m0.g m105262c() {
        m105264f();
        return AbstractC35143m0.m105127A(this.f134163b, C35122c.m104888f0());
    }

    /* renamed from: e */
    public long m105263e() {
        return AbstractC35143m0.m105144q(this.f134163b);
    }

    /* renamed from: f */
    public AbstractC35143m0 m105264f() {
        return this.f134162a;
    }

    /* renamed from: h */
    public boolean m105265h() {
        return AbstractC35143m0.m105133G(this.f134163b);
    }

    /* renamed from: i */
    public final void m105266i(JSONObject jSONObject) throws JSONException {
        C35134i.m105076l("setPostUserAgent " + Thread.currentThread().getName());
        try {
            if (!TextUtils.isEmpty(C35122c.f133691w)) {
                C35134i.m105076l("userAgent was cached: " + C35122c.f133691w);
                jSONObject.put(EnumC35159v.UserAgent.m105251b(), C35122c.f133691w);
                C35122c.m104877S().f133702h.m105084A(AbstractC35125d0.b.USER_AGENT_STRING_LOCK);
                C35122c.m104877S().f133702h.m105106w("setPostUserAgent");
                return;
            }
            if (!C35122c.f133690v) {
                C5381b.m25061b(this.f134163b, new b(jSONObject));
                return;
            }
            C35134i.m105076l("Start invoking getUserAgentSync from thread " + Thread.currentThread().getName());
            C5381b.m25062c(this.f134163b, new a(jSONObject));
        } catch (Exception e14) {
            C35134i.m105077m("Caught exception trying to set userAgent " + e14.getMessage());
        }
    }

    /* renamed from: j */
    public void m105267j(AbstractC35125d0 abstractC35125d0, JSONObject jSONObject) throws JSONException {
        try {
            AbstractC35143m0.g gVarM105262c = m105262c();
            if (!m105259g(gVarM105262c.m105163a())) {
                jSONObject.put(EnumC35159v.HardwareID.m105251b(), gVarM105262c.m105163a());
                jSONObject.put(EnumC35159v.IsHardwareIDReal.m105251b(), gVarM105262c.m105164b());
            }
            String strM105135g = AbstractC35143m0.m105135g(this.f134163b);
            if (!m105259g(strM105135g)) {
                jSONObject.put(EnumC35159v.AnonID.m105251b(), strM105135g);
            }
            String strM105150w = AbstractC35143m0.m105150w();
            if (!m105259g(strM105150w)) {
                jSONObject.put(EnumC35159v.Brand.m105251b(), strM105150w);
            }
            String strM105151x = AbstractC35143m0.m105151x();
            if (!m105259g(strM105151x)) {
                jSONObject.put(EnumC35159v.Model.m105251b(), strM105151x);
            }
            DisplayMetrics displayMetricsM105152y = AbstractC35143m0.m105152y(this.f134163b);
            jSONObject.put(EnumC35159v.ScreenDpi.m105251b(), displayMetricsM105152y.densityDpi);
            jSONObject.put(EnumC35159v.ScreenHeight.m105251b(), displayMetricsM105152y.heightPixels);
            jSONObject.put(EnumC35159v.ScreenWidth.m105251b(), displayMetricsM105152y.widthPixels);
            jSONObject.put(EnumC35159v.WiFi.m105251b(), AbstractC35143m0.m105128B(this.f134163b));
            jSONObject.put(EnumC35159v.UIMode.m105251b(), AbstractC35143m0.m105153z(this.f134163b));
            String strM105147t = AbstractC35143m0.m105147t(this.f134163b);
            if (!m105259g(strM105147t)) {
                jSONObject.put(EnumC35159v.OS.m105251b(), strM105147t);
            }
            jSONObject.put(EnumC35159v.APILevel.m105251b(), AbstractC35143m0.m105134f());
            if (C35122c.m104878V() != null) {
                jSONObject.put(EnumC35159v.PluginName.m105251b(), C35122c.m104878V());
                jSONObject.put(EnumC35159v.PluginVersion.m105251b(), C35122c.m104879W());
            }
            String strM105142n = AbstractC35143m0.m105142n();
            if (!TextUtils.isEmpty(strM105142n)) {
                jSONObject.put(EnumC35159v.Country.m105251b(), strM105142n);
            }
            String strM105143o = AbstractC35143m0.m105143o();
            if (!TextUtils.isEmpty(strM105143o)) {
                jSONObject.put(EnumC35159v.Language.m105251b(), strM105143o);
            }
            String strM105145r = AbstractC35143m0.m105145r();
            if (!TextUtils.isEmpty(strM105145r)) {
                jSONObject.put(EnumC35159v.LocalIP.m105251b(), strM105145r);
            }
            if (abstractC35125d0.m105011r()) {
                jSONObject.put(EnumC35159v.CPUType.m105251b(), AbstractC35143m0.m105137i());
                jSONObject.put(EnumC35159v.DeviceBuildId.m105251b(), AbstractC35143m0.m105140l());
                jSONObject.put(EnumC35159v.Locale.m105251b(), AbstractC35143m0.m105146s());
                jSONObject.put(EnumC35159v.ConnectionType.m105251b(), AbstractC35143m0.m105139k(this.f134163b));
                jSONObject.put(EnumC35159v.DeviceCarrier.m105251b(), AbstractC35143m0.m105138j(this.f134163b));
                jSONObject.put(EnumC35159v.OSVersionAndroid.m105251b(), AbstractC35143m0.m105148u());
            }
        } catch (JSONException e14) {
            C35134i.m105077m("Caught JSONException" + e14.getMessage());
        }
    }

    /* renamed from: k */
    public void m105268k(AbstractC35125d0 abstractC35125d0, C35121b0 c35121b0, JSONObject jSONObject) throws JSONException {
        try {
            AbstractC35143m0.g gVarM105262c = m105262c();
            if (!m105259g(gVarM105262c.m105163a())) {
                jSONObject.put(EnumC35159v.AndroidID.m105251b(), gVarM105262c.m105163a());
            }
            String strM105135g = AbstractC35143m0.m105135g(this.f134163b);
            if (!m105259g(strM105135g)) {
                jSONObject.put(EnumC35159v.AnonID.m105251b(), strM105135g);
            }
            String strM105150w = AbstractC35143m0.m105150w();
            if (!m105259g(strM105150w)) {
                jSONObject.put(EnumC35159v.Brand.m105251b(), strM105150w);
            }
            String strM105151x = AbstractC35143m0.m105151x();
            if (!m105259g(strM105151x)) {
                jSONObject.put(EnumC35159v.Model.m105251b(), strM105151x);
            }
            DisplayMetrics displayMetricsM105152y = AbstractC35143m0.m105152y(this.f134163b);
            jSONObject.put(EnumC35159v.ScreenDpi.m105251b(), displayMetricsM105152y.densityDpi);
            jSONObject.put(EnumC35159v.ScreenHeight.m105251b(), displayMetricsM105152y.heightPixels);
            jSONObject.put(EnumC35159v.ScreenWidth.m105251b(), displayMetricsM105152y.widthPixels);
            jSONObject.put(EnumC35159v.UIMode.m105251b(), AbstractC35143m0.m105153z(this.f134163b));
            String strM105147t = AbstractC35143m0.m105147t(this.f134163b);
            if (!m105259g(strM105147t)) {
                jSONObject.put(EnumC35159v.OS.m105251b(), strM105147t);
            }
            jSONObject.put(EnumC35159v.APILevel.m105251b(), AbstractC35143m0.m105134f());
            if (C35122c.m104878V() != null) {
                jSONObject.put(EnumC35159v.PluginName.m105251b(), C35122c.m104878V());
                jSONObject.put(EnumC35159v.PluginVersion.m105251b(), C35122c.m104879W());
            }
            String strM105142n = AbstractC35143m0.m105142n();
            if (!TextUtils.isEmpty(strM105142n)) {
                jSONObject.put(EnumC35159v.Country.m105251b(), strM105142n);
            }
            String strM105143o = AbstractC35143m0.m105143o();
            if (!TextUtils.isEmpty(strM105143o)) {
                jSONObject.put(EnumC35159v.Language.m105251b(), strM105143o);
            }
            String strM105145r = AbstractC35143m0.m105145r();
            if (!TextUtils.isEmpty(strM105145r)) {
                jSONObject.put(EnumC35159v.LocalIP.m105251b(), strM105145r);
            }
            if (c35121b0 != null) {
                if (!m105259g(c35121b0.m104807J())) {
                    jSONObject.put(EnumC35159v.RandomizedDeviceToken.m105251b(), c35121b0.m104807J());
                }
                String strM104863u = c35121b0.m104863u();
                if (!m105259g(strM104863u)) {
                    jSONObject.put(EnumC35159v.DeveloperIdentity.m105251b(), strM104863u);
                }
                Object objM104844k = c35121b0.m104844k();
                if (!"bnc_no_value".equals(objM104844k)) {
                    jSONObject.put(EnumC35159v.App_Store.m105251b(), objM104844k);
                }
            }
            jSONObject.put(EnumC35159v.AppVersion.m105251b(), m105260a());
            jSONObject.put(EnumC35159v.SDK.m105251b(), "android");
            jSONObject.put(EnumC35159v.SdkVersion.m105251b(), C35122c.m104880Y());
            m105266i(jSONObject);
            if (abstractC35125d0 instanceof C35129f0) {
                jSONObject.put(EnumC35159v.LATDAttributionWindow.m105251b(), ((C35129f0) abstractC35125d0).m105033Q());
            }
            if (abstractC35125d0.m105011r()) {
                jSONObject.put(EnumC35159v.CPUType.m105251b(), AbstractC35143m0.m105137i());
                jSONObject.put(EnumC35159v.DeviceBuildId.m105251b(), AbstractC35143m0.m105140l());
                jSONObject.put(EnumC35159v.Locale.m105251b(), AbstractC35143m0.m105146s());
                jSONObject.put(EnumC35159v.ConnectionType.m105251b(), AbstractC35143m0.m105139k(this.f134163b));
                jSONObject.put(EnumC35159v.DeviceCarrier.m105251b(), AbstractC35143m0.m105138j(this.f134163b));
                jSONObject.put(EnumC35159v.OSVersionAndroid.m105251b(), AbstractC35143m0.m105148u());
            }
        } catch (JSONException e14) {
            C35134i.m105077m("Caught JSONException" + e14.getMessage());
        }
    }
}

package io.branch.referral;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import as3.C5381b;
import com.salesforce.marketingcloud.sfmcsdk.components.http.NetworkManager;
import es3.C25606a;
import io.branch.referral.AbstractC35125d0;
import io.branch.referral.C35122c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ServerRequestInitSession.java */
/* renamed from: io.branch.referral.g0 */
/* loaded from: classes11.dex */
public abstract class AbstractC35131g0 extends AbstractC35125d0 {

    /* renamed from: j */
    public final Context f133775j;

    /* renamed from: k */
    public C35122c.f f133776k;

    /* renamed from: l */
    public boolean f133777l;

    /* compiled from: ServerRequestInitSession.java */
    /* renamed from: io.branch.referral.g0$a */
    public class a implements Continuation<String> {
        public a() {
        }

        @Override // kotlin.coroutines.Continuation
        @NonNull
        /* renamed from: getContext */
        public CoroutineContext getF93709d() {
            return EmptyCoroutineContext.f160155d;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(@NonNull Object obj) {
            if (obj != null) {
                C35134i.m105076l("onInitSessionCompleted resumeWith userAgent " + obj + " on thread " + Thread.currentThread().getName());
                C35122c.f133691w = (String) obj;
            }
            C35122c.m104877S().f133702h.m105084A(AbstractC35125d0.b.USER_AGENT_STRING_LOCK);
            C35122c.m104877S().f133702h.m105106w("getUserAgentAsync resumeWith");
        }
    }

    public AbstractC35131g0(Context context, EnumC35162y enumC35162y, boolean z14) {
        super(context, enumC35162y);
        this.f133775j = context;
        this.f133777l = !z14;
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: E */
    public void mo104985E(JSONObject jSONObject) throws JSONException {
        super.mo104985E(jSONObject);
        this.f133740c.m104831c0(jSONObject);
        String strM105260a = C35163z.m105258d().m105260a();
        if (!C35163z.m105259g(strM105260a)) {
            jSONObject.put(EnumC35159v.AppVersion.m105251b(), strM105260a);
        }
        if (!TextUtils.isEmpty(this.f133740c.m104865v()) && !this.f133740c.m104865v().equals("bnc_no_value")) {
            jSONObject.put(EnumC35159v.InitialReferrer.m105251b(), this.f133740c.m104865v());
        }
        m105046R(jSONObject);
        m104993M(this.f133775j, jSONObject);
        String str = C35122c.f133684G;
        if (TextUtils.isEmpty(str) || str.equals("bnc_no_value")) {
            return;
        }
        jSONObject.put(EnumC35159v.Identity.m105251b(), str);
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: F */
    public boolean mo104986F() {
        return true;
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: H */
    public boolean mo104988H() {
        return true;
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: I */
    public JSONObject mo104989I() throws JSONException {
        JSONObject jSONObjectMo104989I = super.mo104989I();
        try {
            jSONObjectMo104989I.put("INITIATED_BY_CLIENT", this.f133777l);
            return jSONObjectMo104989I;
        } catch (JSONException e14) {
            C35134i.m105077m("Caught JSONException " + e14.getMessage());
            return jSONObjectMo104989I;
        }
    }

    /* renamed from: Q */
    public void m105045Q(C35141l0 c35141l0, C35122c c35122c) {
        C25606a.m76153g(c35122c.f133707m);
        c35122c.m104908E0();
        if (C35122c.f133690v || !TextUtils.isEmpty(C35122c.f133691w)) {
            C35134i.m105076l("Deferring userAgent string call for sync retrieval");
        } else {
            C5381b.m25061b(c35122c.m104913J(), new a());
        }
        C35134i.m105076l("onInitSessionCompleted on thread " + Thread.currentThread().getName());
    }

    /* renamed from: R */
    public final void m105046R(JSONObject jSONObject) throws JSONException {
        String strM105260a = C35163z.m105258d().m105260a();
        long jM105261b = C35163z.m105258d().m105261b();
        long jM105263e = C35163z.m105258d().m105263e();
        int i14 = 2;
        if ("bnc_no_value".equals(this.f133740c.m104846l())) {
            if (jM105263e - jM105261b < NetworkManager.MAX_SERVER_RETRY) {
                i14 = 0;
            }
        } else if (this.f133740c.m104846l().equals(strM105260a)) {
            i14 = 1;
        }
        jSONObject.put(EnumC35159v.Update.m105251b(), i14);
        jSONObject.put(EnumC35159v.FirstInstallTime.m105251b(), jM105261b);
        jSONObject.put(EnumC35159v.LastUpdateTime.m105251b(), jM105263e);
        long jM104797E = this.f133740c.m104797E("bnc_original_install_time");
        if (jM104797E == 0) {
            this.f133740c.m104792B0("bnc_original_install_time", jM105261b);
        } else {
            jM105261b = jM104797E;
        }
        jSONObject.put(EnumC35159v.OriginalInstallTime.m105251b(), jM105261b);
        long jM104797E2 = this.f133740c.m104797E("bnc_last_known_update_time");
        if (jM104797E2 < jM105263e) {
            this.f133740c.m104792B0("bnc_previous_update_time", jM104797E2);
            this.f133740c.m104792B0("bnc_last_known_update_time", jM105263e);
        }
        jSONObject.put(EnumC35159v.PreviousUpdateTime.m105251b(), this.f133740c.m104797E("bnc_previous_update_time"));
    }

    /* renamed from: S */
    public void m105047S() {
        String strM104795D = this.f133740c.m104795D();
        if (!strM104795D.equals("bnc_no_value")) {
            try {
                m105005k().put(EnumC35159v.LinkIdentifier.m105251b(), strM104795D);
            } catch (JSONException e14) {
                C35134i.m105077m("Caught JSONException " + e14.getMessage());
            }
        }
        String strM104861t = this.f133740c.m104861t();
        if (!strM104861t.equals("bnc_no_value")) {
            try {
                m105005k().put(EnumC35159v.GoogleSearchInstallReferrer.m105251b(), strM104861t);
            } catch (JSONException e15) {
                C35134i.m105077m("Caught JSONException " + e15.getMessage());
            }
        }
        String strM104842j = this.f133740c.m104842j();
        if (!strM104842j.equals("bnc_no_value")) {
            try {
                m105005k().put(EnumC35159v.GooglePlayInstallReferrer.m105251b(), strM104842j);
            } catch (JSONException e16) {
                C35134i.m105077m("Caught JSONException " + e16.getMessage());
            }
        }
        String strM104844k = this.f133740c.m104844k();
        if (!"bnc_no_value".equals(strM104844k)) {
            try {
                if (strM104844k.equals(EnumC35159v.Meta_Install_Referrer.m105251b())) {
                    m105005k().put(EnumC35159v.App_Store.m105251b(), EnumC35159v.Google_Play_Store.m105251b());
                    m105005k().put(EnumC35159v.Is_Meta_Click_Through.m105251b(), this.f133740c.m104791B());
                } else {
                    m105005k().put(EnumC35159v.App_Store.m105251b(), strM104844k);
                }
            } catch (JSONException e17) {
                C35134i.m105077m("Caught JSONException " + e17.getMessage());
            }
        }
        if (this.f133740c.m104828a0()) {
            try {
                m105005k().put(EnumC35159v.AndroidAppLinkURL.m105251b(), this.f133740c.m104840i());
                m105005k().put(EnumC35159v.IsFullAppConv.m105251b(), true);
            } catch (JSONException e18) {
                C35134i.m105077m("Caught JSONException " + e18.getMessage());
            }
        }
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: u */
    public void mo105014u() throws JSONException {
        super.mo105014u();
        JSONObject jSONObjectM105005k = m105005k();
        try {
            if (!this.f133740c.m104840i().equals("bnc_no_value")) {
                jSONObjectM105005k.put(EnumC35159v.AndroidAppLinkURL.m105251b(), this.f133740c.m104840i());
            }
            if (!this.f133740c.m104803H().equals("bnc_no_value")) {
                jSONObjectM105005k.put(EnumC35159v.AndroidPushIdentifier.m105251b(), this.f133740c.m104803H());
            }
            if (!this.f133740c.m104859s().equals("bnc_no_value")) {
                jSONObjectM105005k.put(EnumC35159v.External_Intent_URI.m105251b(), this.f133740c.m104859s());
            }
            if (!this.f133740c.m104857r().equals("bnc_no_value")) {
                jSONObjectM105005k.put(EnumC35159v.External_Intent_Extra.m105251b(), this.f133740c.m104857r());
            }
        } catch (JSONException e14) {
            C35134i.m105077m("Caught JSONException " + e14.getMessage());
        }
        C35122c.m104874B(false);
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: w */
    public void mo67668w(C35141l0 c35141l0, C35122c c35122c) {
        C35122c.m104877S().m104906D0();
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: y */
    public boolean mo105017y() throws JSONException {
        JSONObject jSONObjectM105005k = m105005k();
        if (!jSONObjectM105005k.has(EnumC35159v.AndroidAppLinkURL.m105251b()) && !jSONObjectM105005k.has(EnumC35159v.AndroidPushIdentifier.m105251b()) && !jSONObjectM105005k.has(EnumC35159v.LinkIdentifier.m105251b())) {
            return super.mo105017y();
        }
        jSONObjectM105005k.remove(EnumC35159v.RandomizedDeviceToken.m105251b());
        jSONObjectM105005k.remove(EnumC35159v.RandomizedBundleToken.m105251b());
        jSONObjectM105005k.remove(EnumC35159v.External_Intent_Extra.m105251b());
        jSONObjectM105005k.remove(EnumC35159v.External_Intent_URI.m105251b());
        jSONObjectM105005k.remove(EnumC35159v.FirstInstallTime.m105251b());
        jSONObjectM105005k.remove(EnumC35159v.LastUpdateTime.m105251b());
        jSONObjectM105005k.remove(EnumC35159v.OriginalInstallTime.m105251b());
        jSONObjectM105005k.remove(EnumC35159v.PreviousUpdateTime.m105251b());
        jSONObjectM105005k.remove(EnumC35159v.InstallBeginTimeStamp.m105251b());
        jSONObjectM105005k.remove(EnumC35159v.ClickedReferrerTimeStamp.m105251b());
        jSONObjectM105005k.remove(EnumC35159v.HardwareID.m105251b());
        jSONObjectM105005k.remove(EnumC35159v.IsHardwareIDReal.m105251b());
        jSONObjectM105005k.remove(EnumC35159v.LocalIP.m105251b());
        jSONObjectM105005k.remove(EnumC35159v.ReferrerGclid.m105251b());
        jSONObjectM105005k.remove(EnumC35159v.Identity.m105251b());
        jSONObjectM105005k.remove(EnumC35159v.AnonID.m105251b());
        try {
            jSONObjectM105005k.put(EnumC35159v.TrackingDisabled.m105251b(), true);
        } catch (JSONException e14) {
            C35134i.m105077m("Caught JSONException " + e14.getMessage());
        }
        return true;
    }

    public AbstractC35131g0(EnumC35162y enumC35162y, JSONObject jSONObject, Context context, boolean z14) {
        super(enumC35162y, jSONObject, context);
        this.f133775j = context;
        this.f133777l = !z14;
    }
}

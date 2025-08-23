package io.branch.referral;

import android.content.Context;
import io.branch.referral.C35122c;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ServerRequestRegisterInstall.java */
/* renamed from: io.branch.referral.j0 */
/* loaded from: classes11.dex */
public class C35137j0 extends AbstractC35131g0 {
    public C35137j0(Context context, C35122c.f fVar, boolean z14) {
        super(context, EnumC35162y.RegisterInstall, z14);
        this.f133776k = fVar;
        try {
            mo104985E(new JSONObject());
        } catch (JSONException e14) {
            C35134i.m105077m("Caught JSONException " + e14.getMessage());
            this.f133744g = true;
        }
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: G */
    public boolean mo104987G() {
        return false;
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: c */
    public void mo104999c() {
        C35134i.m105076l(this + " clearCallbacks");
        this.f133776k = null;
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: o */
    public void mo67667o(int i14, String str) throws JSONException {
        if (this.f133776k != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("error_message", "Trouble reaching server. Please try again in a few minutes");
            } catch (JSONException e14) {
                C35134i.m105077m("Caught JSONException " + e14.getMessage());
            }
            this.f133776k.mo37350a(jSONObject, new C35128f("Trouble initializing Branch. " + str, i14));
        }
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: q */
    public boolean mo105010q() {
        return false;
    }

    @Override // io.branch.referral.AbstractC35131g0, io.branch.referral.AbstractC35125d0
    /* renamed from: u */
    public void mo105014u() throws JSONException {
        super.mo105014u();
        long jM104797E = this.f133740c.m104797E("bnc_referrer_click_ts");
        long jM104797E2 = this.f133740c.m104797E("bnc_install_begin_ts");
        if (jM104797E > 0) {
            try {
                m105005k().put(EnumC35159v.ClickedReferrerTimeStamp.m105251b(), jM104797E);
            } catch (JSONException e14) {
                C35134i.m105077m("Caught JSONException " + e14.getMessage());
                return;
            }
        }
        if (jM104797E2 > 0) {
            m105005k().put(EnumC35159v.InstallBeginTimeStamp.m105251b(), jM104797E2);
        }
        if (C35118a.m104773a().equals("bnc_no_value")) {
            return;
        }
        m105005k().put(EnumC35159v.LinkClickID.m105251b(), C35118a.m104773a());
    }

    @Override // io.branch.referral.AbstractC35131g0, io.branch.referral.AbstractC35125d0
    /* renamed from: w */
    public void mo67668w(C35141l0 c35141l0, C35122c c35122c) throws JSONException {
        super.mo67668w(c35141l0, c35122c);
        try {
            this.f133740c.m104812L0(c35141l0.m105124c().getString(EnumC35159v.Link.m105251b()));
            JSONObject jSONObjectM105124c = c35141l0.m105124c();
            EnumC35159v enumC35159v = EnumC35159v.Data;
            if (jSONObjectM105124c.has(enumC35159v.m105251b())) {
                JSONObject jSONObject = new JSONObject(c35141l0.m105124c().getString(enumC35159v.m105251b()));
                EnumC35159v enumC35159v2 = EnumC35159v.Clicked_Branch_Link;
                if (jSONObject.has(enumC35159v2.m105251b()) && jSONObject.getBoolean(enumC35159v2.m105251b()) && this.f133740c.m104871y().equals("bnc_no_value")) {
                    this.f133740c.m104866v0(c35141l0.m105124c().getString(enumC35159v.m105251b()));
                }
            }
            JSONObject jSONObjectM105124c2 = c35141l0.m105124c();
            EnumC35159v enumC35159v3 = EnumC35159v.LinkClickID;
            if (jSONObjectM105124c2.has(enumC35159v3.m105251b())) {
                this.f133740c.m104873z0(c35141l0.m105124c().getString(enumC35159v3.m105251b()));
            } else {
                this.f133740c.m104873z0("bnc_no_value");
            }
            if (c35141l0.m105124c().has(enumC35159v.m105251b())) {
                this.f133740c.m104808J0(c35141l0.m105124c().getString(enumC35159v.m105251b()));
            } else {
                this.f133740c.m104808J0("bnc_no_value");
            }
            C35122c.f fVar = this.f133776k;
            if (fVar != null) {
                fVar.mo37350a(c35122c.m104921U(), null);
            }
            this.f133740c.m104851n0(C35163z.m105258d().m105260a());
        } catch (Exception e14) {
            C35134i.m105077m("Caught Exception " + e14.getMessage());
        }
        m105045Q(c35141l0, c35122c);
    }

    public C35137j0(EnumC35162y enumC35162y, JSONObject jSONObject, Context context, boolean z14) {
        super(enumC35162y, jSONObject, context, z14);
    }
}

package io.branch.referral;

import android.content.Context;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import io.branch.referral.C35122c;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ServerRequestRegisterOpen.java */
/* renamed from: io.branch.referral.k0 */
/* loaded from: classes11.dex */
public class C35139k0 extends AbstractC35131g0 {
    public C35139k0(Context context, C35122c.f fVar, boolean z14) throws JSONException {
        super(context, EnumC35162y.RegisterOpen, z14);
        this.f133776k = fVar;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(EnumC35159v.RandomizedDeviceToken.m105251b(), this.f133740c.m104807J());
            jSONObject.put(EnumC35159v.RandomizedBundleToken.m105251b(), this.f133740c.m104805I());
            mo104985E(jSONObject);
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
        C35134i.m105076l(this + " clearCallbacks " + this.f133776k);
        this.f133776k = null;
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: o */
    public void mo67667o(int i14, String str) throws JSONException {
        if (this.f133776k == null || C35122c.m104877S().m104928g0()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_message", "Trouble reaching server. Please try again in a few minutes");
        } catch (JSONException e14) {
            C35134i.m105077m("Caught JSONException " + e14.getMessage());
        }
        this.f133776k.mo37350a(jSONObject, new C35128f("Trouble initializing Branch. " + str, i14));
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
        if (C35122c.m104877S().m104930h0()) {
            C35122c.f fVar = this.f133776k;
            if (fVar != null) {
                fVar.mo37350a(C35122c.m104877S().m104921U(), null);
            }
            C35122c.m104877S().f133702h.m105086b(EnumC35159v.InstantDeepLinkSession.m105251b(), InterfaceC20301b.a.f69438p);
            C35122c.m104877S().m104955y0(false);
        }
    }

    @Override // io.branch.referral.AbstractC35131g0, io.branch.referral.AbstractC35125d0
    /* renamed from: w */
    public void mo67668w(C35141l0 c35141l0, C35122c c35122c) throws JSONException {
        super.mo67668w(c35141l0, c35122c);
        C35134i.m105076l("onRequestSucceeded " + this + " " + c35141l0 + " on callback " + this.f133776k);
        try {
            JSONObject jSONObjectM105124c = c35141l0.m105124c();
            EnumC35159v enumC35159v = EnumC35159v.LinkClickID;
            if (jSONObjectM105124c.has(enumC35159v.m105251b())) {
                this.f133740c.m104873z0(c35141l0.m105124c().getString(enumC35159v.m105251b()));
            } else {
                this.f133740c.m104873z0("bnc_no_value");
            }
            JSONObject jSONObjectM105124c2 = c35141l0.m105124c();
            EnumC35159v enumC35159v2 = EnumC35159v.Data;
            if (jSONObjectM105124c2.has(enumC35159v2.m105251b())) {
                this.f133740c.m104808J0(c35141l0.m105124c().getString(enumC35159v2.m105251b()));
            } else {
                this.f133740c.m104808J0("bnc_no_value");
            }
            if (this.f133776k != null && !C35122c.m104877S().m104928g0()) {
                this.f133776k.mo37350a(c35122c.m104921U(), null);
            }
            this.f133740c.m104851n0(C35163z.m105258d().m105260a());
        } catch (Exception e14) {
            C35134i.m105077m("Caught Exception " + e14.getMessage());
        }
        m105045Q(c35141l0, c35122c);
    }

    public C35139k0(EnumC35162y enumC35162y, JSONObject jSONObject, Context context, boolean z14) {
        super(enumC35162y, jSONObject, context, z14);
    }
}

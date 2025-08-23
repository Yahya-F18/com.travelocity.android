package io.branch.referral;

import android.content.Context;
import io.branch.referral.AbstractC35125d0;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ServerRequestGetLATD.java */
/* renamed from: io.branch.referral.f0 */
/* loaded from: classes11.dex */
public class C35129f0 extends AbstractC35125d0 {

    /* renamed from: j */
    public a f133763j;

    /* renamed from: k */
    public int f133764k;

    /* compiled from: ServerRequestGetLATD.java */
    /* renamed from: io.branch.referral.f0$a */
    public interface a {
        /* renamed from: a */
        void mo37342a(JSONObject jSONObject, C35128f c35128f);
    }

    public C35129f0(Context context, EnumC35162y enumC35162y, a aVar, int i14) throws JSONException {
        super(context, enumC35162y);
        this.f133763j = aVar;
        this.f133764k = i14;
        JSONObject jSONObject = new JSONObject();
        try {
            mo104985E(jSONObject);
        } catch (JSONException e14) {
            C35134i.m105077m("Caught JSONException " + e14.getMessage());
        }
        m104993M(context, jSONObject);
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: H */
    public boolean mo104988H() {
        return true;
    }

    /* renamed from: Q */
    public int m105033Q() {
        return this.f133764k;
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: c */
    public void mo104999c() {
        this.f133763j = null;
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: h */
    public AbstractC35125d0.a mo105003h() {
        return AbstractC35125d0.a.V1_LATD;
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: o */
    public void mo67667o(int i14, String str) {
        a aVar = this.f133763j;
        if (aVar != null) {
            aVar.mo37342a(null, new C35128f("Failed to get last attributed touch data", i14));
        }
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: q */
    public boolean mo105010q() {
        return false;
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: w */
    public void mo67668w(C35141l0 c35141l0, C35122c c35122c) {
        a aVar = this.f133763j;
        if (aVar == null) {
            return;
        }
        if (c35141l0 != null) {
            aVar.mo37342a(c35141l0.m105124c(), null);
        } else {
            mo67667o(-116, "Failed to get last attributed touch data");
        }
    }
}

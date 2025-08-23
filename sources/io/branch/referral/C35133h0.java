package io.branch.referral;

import android.content.Context;
import io.branch.indexing.BranchUniversalObject;
import io.branch.referral.AbstractC35125d0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ServerRequestLogEvent.java */
/* renamed from: io.branch.referral.h0 */
/* loaded from: classes11.dex */
public class C35133h0 extends AbstractC35125d0 {
    public C35133h0(Context context, EnumC35162y enumC35162y, String str, HashMap<String, Object> map, JSONObject jSONObject, JSONObject jSONObject2, List<BranchUniversalObject> list) throws JSONException {
        super(context, enumC35162y);
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put(EnumC35159v.Name.m105251b(), str);
            if (jSONObject2.length() > 0) {
                jSONObject3.put(EnumC35159v.CustomData.m105251b(), jSONObject2);
            }
            if (jSONObject.length() > 0) {
                jSONObject3.put(EnumC35159v.EventData.m105251b(), jSONObject);
            }
            if (map.size() > 0) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject3.put(entry.getKey(), entry.getValue());
                }
            }
            if (list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                jSONObject3.put(EnumC35159v.ContentItems.m105251b(), jSONArray);
                Iterator<BranchUniversalObject> it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().m104756a());
                }
            }
            mo104985E(jSONObject3);
        } catch (JSONException e14) {
            C35134i.m105077m("Caught JSONException " + e14.getMessage());
        }
        m104993M(context, jSONObject3);
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: E */
    public void mo104985E(JSONObject jSONObject) throws JSONException {
        super.mo104985E(jSONObject);
        this.f133740c.m104831c0(jSONObject);
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: F */
    public boolean mo104986F() {
        return true;
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: G */
    public boolean mo104987G() {
        return false;
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: H */
    public boolean mo104988H() {
        return true;
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: h */
    public AbstractC35125d0.a mo105003h() {
        return AbstractC35125d0.a.V2;
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: q */
    public boolean mo105010q() {
        return false;
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: c */
    public void mo104999c() {
    }
}

package io.branch.referral;

import android.content.Context;
import io.branch.referral.AbstractC35150p;
import io.branch.referral.C35122c;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BranchUrlBuilder.java */
/* renamed from: io.branch.referral.p */
/* loaded from: classes11.dex */
public abstract class AbstractC35150p<T extends AbstractC35150p> {

    /* renamed from: a */
    public JSONObject f133855a;

    /* renamed from: b */
    public String f133856b;

    /* renamed from: c */
    public String f133857c;

    /* renamed from: d */
    public String f133858d;

    /* renamed from: e */
    public String f133859e;

    /* renamed from: f */
    public String f133860f;

    /* renamed from: i */
    public ArrayList<String> f133863i;

    /* renamed from: l */
    public final Context f133866l;

    /* renamed from: g */
    public int f133861g = 0;

    /* renamed from: h */
    public int f133862h = 0;

    /* renamed from: k */
    public boolean f133865k = true;

    /* renamed from: j */
    public C35122c f133864j = C35122c.m104877S();

    public AbstractC35150p(Context context) {
        this.f133866l = context.getApplicationContext();
    }

    /* renamed from: a */
    public T mo105181a(String str, Object obj) throws JSONException {
        try {
            if (this.f133855a == null) {
                this.f133855a = new JSONObject();
            }
            this.f133855a.put(str, obj);
            return this;
        } catch (JSONException e14) {
            C35134i.m105077m("Caught JSONException" + e14.getMessage());
            return this;
        }
    }

    /* renamed from: b */
    public T mo105182b(List<String> list) {
        if (this.f133863i == null) {
            this.f133863i = new ArrayList<>();
        }
        this.f133863i.addAll(list);
        return this;
    }

    /* renamed from: c */
    public void m105198c(C35122c.d dVar) {
        if (this.f133864j != null) {
            this.f133864j.m104911H(new C35127e0(this.f133866l, this.f133860f, this.f133861g, this.f133862h, this.f133863i, this.f133856b, this.f133857c, this.f133858d, this.f133859e, this.f133855a, dVar, true, this.f133865k));
        } else {
            if (dVar != null) {
                dVar.mo41029a(null, new C35128f("session has not been initialized", -101));
            }
            C35134i.m105077m("Warning: User session has not been initialized");
        }
    }

    /* renamed from: d */
    public String m105199d() {
        if (this.f133864j == null) {
            return null;
        }
        return this.f133864j.m104911H(new C35127e0(this.f133866l, this.f133860f, this.f133861g, this.f133862h, this.f133863i, this.f133856b, this.f133857c, this.f133858d, this.f133859e, this.f133855a, null, false, this.f133865k));
    }
}

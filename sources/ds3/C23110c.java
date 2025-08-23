package ds3;

import android.content.Context;
import android.text.TextUtils;
import io.branch.indexing.BranchUniversalObject;
import io.branch.referral.AbstractC35125d0;
import io.branch.referral.C35122c;
import io.branch.referral.C35133h0;
import io.branch.referral.C35134i;
import io.branch.referral.C35141l0;
import io.branch.referral.EnumC35159v;
import io.branch.referral.EnumC35162y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BranchEvent.java */
/* renamed from: ds3.c */
/* loaded from: classes11.dex */
public class C23110c {

    /* renamed from: a */
    public final String f80273a;

    /* renamed from: b */
    public final boolean f80274b;

    /* renamed from: c */
    public final HashMap<String, Object> f80275c = new HashMap<>();

    /* renamed from: d */
    public final JSONObject f80276d = new JSONObject();

    /* renamed from: e */
    public final JSONObject f80277e = new JSONObject();

    /* renamed from: f */
    public final List<BranchUniversalObject> f80278f;

    /* compiled from: BranchEvent.java */
    /* renamed from: ds3.c$b */
    public interface b {
        void onFailure(Exception exc);
    }

    public C23110c(String str) {
        this.f80273a = str;
        EnumC23108a[] enumC23108aArrValues = EnumC23108a.values();
        int length = enumC23108aArrValues.length;
        boolean z14 = false;
        int i14 = 0;
        while (true) {
            if (i14 >= length) {
                break;
            }
            if (str.equals(enumC23108aArrValues[i14].m67653b())) {
                z14 = true;
                break;
            }
            i14++;
        }
        this.f80274b = z14;
        this.f80278f = new ArrayList();
    }

    /* renamed from: a */
    public C23110c m67656a(BranchUniversalObject... branchUniversalObjectArr) {
        Collections.addAll(this.f80278f, branchUniversalObjectArr);
        return this;
    }

    /* renamed from: b */
    public C23110c m67657b(String str, String str2) throws JSONException {
        try {
            this.f80277e.put(str, str2);
            return this;
        } catch (JSONException e14) {
            e14.printStackTrace();
            return this;
        }
    }

    /* renamed from: c */
    public final C23110c m67658c(String str, Object obj) throws JSONException {
        if (obj == null) {
            this.f80276d.remove(str);
            return this;
        }
        try {
            this.f80276d.put(str, obj);
            return this;
        } catch (JSONException e14) {
            e14.printStackTrace();
            return this;
        }
    }

    /* renamed from: d */
    public final C23110c m67659d(String str, Object obj) {
        if (this.f80275c.containsKey(str)) {
            this.f80275c.remove(str);
            return this;
        }
        this.f80275c.put(str, obj);
        return this;
    }

    /* renamed from: e */
    public boolean m67660e(Context context) {
        return m67661f(context, null);
    }

    /* renamed from: f */
    public boolean m67661f(Context context, b bVar) {
        EnumC35162y enumC35162y = this.f80274b ? EnumC35162y.TrackStandardEvent : EnumC35162y.TrackCustomEvent;
        if (C35122c.m104877S() == null) {
            if (bVar != null) {
                bVar.onFailure(new Exception("Failed logEvent server request: The Branch instance was not available"));
            }
            return false;
        }
        a aVar = new a(context, enumC35162y, this.f80273a, this.f80275c, this.f80276d, this.f80277e, this.f80278f, bVar);
        C35134i.m105076l("Preparing V2 event, user agent is " + C35122c.f133691w);
        if (TextUtils.isEmpty(C35122c.f133691w)) {
            C35134i.m105076l("handleNewRequest adding process wait lock USER_AGENT_STRING_LOCK");
            aVar.m104998b(AbstractC35125d0.b.USER_AGENT_STRING_LOCK);
        }
        C35122c.m104877S().f133702h.m105094k(aVar);
        return true;
    }

    /* renamed from: g */
    public C23110c m67662g(EnumC23111d enumC23111d) {
        return m67658c(EnumC35159v.Currency.m105251b(), enumC23111d.toString());
    }

    /* renamed from: h */
    public C23110c m67663h(String str) {
        return m67659d(EnumC35159v.CustomerEventAlias.m105251b(), str);
    }

    /* renamed from: i */
    public C23110c m67664i(double d14) {
        return m67658c(EnumC35159v.Revenue.m105251b(), Double.valueOf(d14));
    }

    /* renamed from: j */
    public C23110c m67665j(String str) {
        return m67658c(EnumC35159v.SearchQuery.m105251b(), str);
    }

    /* renamed from: k */
    public C23110c m67666k(String str) {
        return m67658c(EnumC35159v.TransactionID.m105251b(), str);
    }

    /* compiled from: BranchEvent.java */
    /* renamed from: ds3.c$a */
    public class a extends C35133h0 {
        public a(Context context, EnumC35162y enumC35162y, String str, HashMap map, JSONObject jSONObject, JSONObject jSONObject2, List list, b bVar) {
            super(context, enumC35162y, str, map, jSONObject, jSONObject2, list);
        }

        @Override // io.branch.referral.AbstractC35125d0
        /* renamed from: o */
        public void mo67667o(int i14, String str) {
        }

        @Override // io.branch.referral.AbstractC35125d0
        /* renamed from: w */
        public void mo67668w(C35141l0 c35141l0, C35122c c35122c) {
        }
    }
}

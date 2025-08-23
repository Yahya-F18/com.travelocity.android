package ar3;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19636h;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19666x;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p330j.C35847d;
import yq3.C85957d;
import yq3.C85964j;
import zq3.C88411c;

/* renamed from: ar3.d */
/* loaded from: classes11.dex */
public class ViewOnKeyListenerC5136d extends Fragment implements C85964j.a, View.OnKeyListener, View.OnFocusChangeListener {

    /* renamed from: d */
    public TextView f27851d;

    /* renamed from: e */
    public TextView f27852e;

    /* renamed from: f */
    public RecyclerView f27853f;

    /* renamed from: g */
    public Context f27854g;

    /* renamed from: h */
    public OTPublishersHeadlessSDK f27855h;

    /* renamed from: i */
    public JSONObject f27856i;

    /* renamed from: j */
    public LinearLayout f27857j;

    /* renamed from: k */
    public a f27858k;

    /* renamed from: l */
    public C88411c f27859l;

    /* renamed from: m */
    public ImageView f27860m;

    /* renamed from: ar3.d$a */
    public interface a {
    }

    @Override // yq3.C85964j.a
    /* renamed from: a */
    public void mo24141a() {
    }

    /* renamed from: c */
    public final void m24143c() {
        JSONArray jSONArray;
        C19638j c19638j = new C19638j();
        C88411c c88411cM278137o = C88411c.m278137o();
        this.f27859l = c88411cM278137o;
        c19638j.m55611l(this.f27854g, this.f27851d, c88411cM278137o.f365973r);
        Context context = this.f27854g;
        TextView textView = this.f27852e;
        JSONObject jSONObject = this.f27856i;
        c19638j.m55611l(context, textView, jSONObject.optString(C19598b.m55455u(jSONObject.optString("GroupNameOTT")) ? "GroupName" : "GroupNameOTT"));
        this.f27860m.setVisibility(0);
        C88411c c88411c = this.f27859l;
        String strM278152r = c88411c.m278152r();
        C19666x c19666x = c88411c.f365966k;
        C19643c c19643c = c19666x.f65410k;
        C19643c c19643c2 = c19666x.f65418s;
        if (!C19598b.m55455u(c19643c.f65260a.f65321b)) {
            this.f27851d.setTextSize(Float.parseFloat(c19643c.f65260a.f65321b));
        }
        if (!C19598b.m55455u(c19643c2.f65260a.f65321b)) {
            this.f27852e.setTextSize(Float.parseFloat(c19643c2.f65260a.f65321b));
        }
        if (C19598b.m55455u(c19643c.f65262c)) {
            this.f27851d.setTextColor(Color.parseColor(strM278152r));
        } else {
            this.f27851d.setTextColor(Color.parseColor(c19643c.f65262c));
        }
        if (C19598b.m55455u(c19643c2.f65262c)) {
            this.f27852e.setTextColor(Color.parseColor(strM278152r));
        } else {
            this.f27852e.setTextColor(Color.parseColor(c19643c2.f65262c));
        }
        this.f27857j.setBackgroundColor(Color.parseColor(c88411c.m278148k()));
        C19636h.m55587j(false, c88411c.f365966k.f65424y, this.f27860m);
        this.f27860m.setNextFocusDownId(C19617R.id.tv_category_desc);
        if (this.f27856i.has("IabIllustrations")) {
            try {
                jSONArray = this.f27856i.getJSONArray("IabIllustrations");
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "TVIllustration", "Error on parsing iab illustrations. Error = " + e14.getMessage());
            }
        } else {
            jSONArray = null;
        }
        if (jSONArray == null || C19596a.m55427c(jSONArray)) {
            return;
        }
        String strM278152r2 = this.f27859l.m278152r();
        this.f27852e.setTextColor(Color.parseColor(strM278152r2));
        this.f27853f.setAdapter(new C85957d(this.f27854g, jSONArray, strM278152r2));
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f27854g = getContext();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.f27854g;
        int i14 = C19617R.layout.ot_pc_illustration_detail_tv;
        if (new C19598b().m55460E(context)) {
            layoutInflater = layoutInflater.cloneInContext(new C35847d(context, C19617R.style.Theme_AppCompat_Light_NoActionBar));
        }
        View viewInflate = layoutInflater.inflate(i14, viewGroup, false);
        this.f27851d = (TextView) viewInflate.findViewById(C19617R.id.tv_category_title);
        this.f27852e = (TextView) viewInflate.findViewById(C19617R.id.subgroup_list_title);
        this.f27853f = (RecyclerView) viewInflate.findViewById(C19617R.id.tv_subgroup_list);
        this.f27857j = (LinearLayout) viewInflate.findViewById(C19617R.id.tv_grp_detail_lyt);
        this.f27860m = (ImageView) viewInflate.findViewById(C19617R.id.tv_sub_grp_back);
        this.f27853f.setHasFixedSize(true);
        this.f27853f.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f27860m.setOnKeyListener(this);
        this.f27860m.setOnFocusChangeListener(this);
        m24143c();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z14) {
        if (view.getId() == C19617R.id.tv_sub_grp_back) {
            C19636h.m55587j(z14, this.f27859l.f365966k.f65424y, this.f27860m);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i14, KeyEvent keyEvent) {
        if (view.getId() == C19617R.id.card_list_of_partners && C19636h.m55580a(i14, keyEvent) == 21) {
            HashMap map = new HashMap();
            map.put(this.f27856i.optString("CustomGroupId"), this.f27856i.optString("Type"));
            ((ViewOnKeyListenerC5150p) this.f27858k).m24220m(map);
        }
        if (view.getId() == C19617R.id.card_list_of_policy_link && C19636h.m55580a(i14, keyEvent) == 21) {
            C19636h c19636h = new C19636h();
            FragmentActivity activity = getActivity();
            C88411c c88411c = this.f27859l;
            c19636h.m55591d(activity, c88411c.f365971p, c88411c.f365972q, c88411c.f365966k.f65424y);
        }
        if (view.getId() == C19617R.id.tv_sub_grp_back && C19636h.m55580a(i14, keyEvent) == 21) {
            ((ViewOnKeyListenerC5150p) this.f27858k).m24217f(0, this.f27855h.getPurposeConsentLocal(this.f27856i.optString("CustomGroupId")) == 1, this.f27855h.getPurposeLegitInterestLocal(this.f27856i.optString("CustomGroupId")) == 1);
        }
        if (view.getId() == C19617R.id.ot_iab_legal_desc_tv && keyEvent.getKeyCode() == 20) {
            ((ViewOnKeyListenerC5150p) this.f27858k).m24213a();
            return true;
        }
        if (view.getId() == C19617R.id.card_list_of_sdks_sg && C19636h.m55580a(i14, keyEvent) == 21) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f27856i.optString("CustomGroupId"));
            ((ViewOnKeyListenerC5150p) this.f27858k).m24219h(arrayList);
        }
        return false;
    }

    @Override // yq3.C85964j.a
    /* renamed from: a */
    public void mo24142a(JSONObject jSONObject, boolean z14, boolean z15) {
        ((ViewOnKeyListenerC5150p) this.f27858k).m24215a(jSONObject, z14, z15);
    }
}

package ar3;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import ar3.ViewOnKeyListenerC5131a0;
import ar3.ViewOnKeyListenerC5134c;
import ar3.ViewOnKeyListenerC5160z;
import com.expedia.bookings.utils.Constants;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Event.C19541a;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19636h;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19659q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import yq3.C85955c;
import yq3.C85958d0;
import zq3.C88411c;
import zq3.C88412d;

/* renamed from: ar3.e0 */
/* loaded from: classes11.dex */
public class ViewOnKeyListenerC5139e0 extends Fragment implements C85958d0.b, View.OnKeyListener, ViewOnKeyListenerC5160z.a, ViewOnKeyListenerC5131a0.a, OTVendorUtils.ItemListener, View.OnFocusChangeListener, C85955c.b, ViewOnKeyListenerC5134c.a {

    /* renamed from: A */
    public Button f27863A;

    /* renamed from: B */
    public Button f27864B;

    /* renamed from: C */
    public Button f27865C;

    /* renamed from: D */
    public Button f27866D;

    /* renamed from: E */
    public Button f27867E;

    /* renamed from: F */
    public Button f27868F;

    /* renamed from: G */
    public Button f27869G;

    /* renamed from: H */
    public ImageView f27870H;

    /* renamed from: I */
    public ArrayList<String> f27871I;

    /* renamed from: J */
    public String f27872J;

    /* renamed from: L */
    public boolean f27874L;

    /* renamed from: M */
    public OTConfiguration f27875M;

    /* renamed from: d */
    public Context f27876d;

    /* renamed from: e */
    public OTPublishersHeadlessSDK f27877e;

    /* renamed from: f */
    public a f27878f;

    /* renamed from: g */
    public C19541a f27879g;

    /* renamed from: h */
    public RecyclerView f27880h;

    /* renamed from: i */
    public C88411c f27881i;

    /* renamed from: j */
    public C88412d f27882j;

    /* renamed from: k */
    public RelativeLayout f27883k;

    /* renamed from: l */
    public LinearLayout f27884l;

    /* renamed from: m */
    public ImageView f27885m;

    /* renamed from: n */
    public ImageView f27886n;

    /* renamed from: o */
    public View f27887o;

    /* renamed from: q */
    public boolean f27889q;

    /* renamed from: r */
    public OTVendorUtils f27890r;

    /* renamed from: s */
    public C85958d0 f27891s;

    /* renamed from: t */
    public C85955c f27892t;

    /* renamed from: u */
    public View f27893u;

    /* renamed from: v */
    public TextView f27894v;

    /* renamed from: w */
    public ViewOnKeyListenerC5160z f27895w;

    /* renamed from: x */
    public ViewOnKeyListenerC5134c f27896x;

    /* renamed from: y */
    public Button f27897y;

    /* renamed from: z */
    public Button f27898z;

    /* renamed from: p */
    public Map<String, String> f27888p = new HashMap();

    /* renamed from: K */
    public String f27873K = OTVendorListMode.IAB;

    /* renamed from: ar3.e0$a */
    public interface a {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public /* synthetic */ void m24147h(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
        if (aVar.compareTo(AbstractC4126q.a.ON_RESUME) == 0) {
            this.f27895w.m24259u();
        }
    }

    /* renamed from: p */
    public static void m24148p(String str, String str2, @NonNull Button button) {
        if (str == null || str2 == null) {
            return;
        }
        button.getBackground().setTint(Color.parseColor(str));
        button.setTextColor(Color.parseColor(str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public /* synthetic */ void m24149v(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
        if (aVar.compareTo(AbstractC4126q.a.ON_RESUME) == 0) {
            this.f27896x.m24138a();
        }
    }

    /* renamed from: B */
    public final /* synthetic */ void m24150B(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
        if (aVar.compareTo(AbstractC4126q.a.ON_RESUME) == 0) {
            this.f27863A.clearFocus();
            this.f27898z.clearFocus();
            this.f27897y.clearFocus();
        }
    }

    /* renamed from: F */
    public final void m24151F() {
        JSONObject vendorsByPurpose = this.f27889q ? this.f27890r.getVendorsByPurpose(this.f27888p, this.f27877e.getVendorListUI(OTVendorListMode.IAB)) : this.f27877e.getVendorListUI(OTVendorListMode.IAB);
        if (vendorsByPurpose == null || vendorsByPurpose.length() <= 0) {
            return;
        }
        JSONArray jSONArrayNames = vendorsByPurpose.names();
        Objects.requireNonNull(jSONArrayNames);
        m24158m(jSONArrayNames.getString(0));
    }

    /* renamed from: N */
    public final void m24152N() {
        C85955c c85955c = new C85955c(this.f27890r, this, this.f27877e);
        this.f27892t = c85955c;
        c85955c.m269926h();
        this.f27880h.setAdapter(this.f27892t);
        this.f27870H.setVisibility(4);
        this.f27894v.setText(this.f27881i.f365968m);
        this.f27868F.setSelected(false);
        this.f27869G.setSelected(true);
        m24166w(false, this.f27869G, this.f27881i.f365966k.f65424y);
        JSONObject vendorListUI = this.f27877e.getVendorListUI(OTVendorListMode.GOOGLE);
        if (vendorListUI == null || vendorListUI.length() <= 0) {
            return;
        }
        JSONArray jSONArrayNames = vendorListUI.names();
        Objects.requireNonNull(jSONArrayNames);
        m24158m(jSONArrayNames.getString(0));
    }

    /* renamed from: U */
    public final void m24153U() {
        C85958d0 c85958d0 = new C85958d0(this.f27890r, this, this.f27877e, this.f27889q, this.f27888p);
        this.f27891s = c85958d0;
        c85958d0.m269934h();
        this.f27880h.setAdapter(this.f27891s);
        if (8 == this.f27882j.f365981g.mo55577d()) {
            this.f27870H.setVisibility(4);
        } else {
            this.f27870H.setVisibility(0);
        }
        this.f27894v.setText(this.f27881i.f365967l);
        this.f27868F.setSelected(true);
        this.f27869G.setSelected(false);
        m24166w(false, this.f27868F, this.f27881i.f365966k.f65424y);
        m24151F();
    }

    /* renamed from: a */
    public void m24155a(int i14) {
        C85955c c85955c;
        C85958d0 c85958d0;
        if (i14 != 24) {
            getChildFragmentManager().m18164j1();
            return;
        }
        if (OTVendorListMode.IAB.equalsIgnoreCase(this.f27873K) && (c85958d0 = this.f27891s) != null) {
            c85958d0.notifyDataSetChanged();
        }
        if (!OTVendorListMode.GOOGLE.equalsIgnoreCase(this.f27873K) || (c85955c = this.f27892t) == null) {
            return;
        }
        c85955c.notifyDataSetChanged();
    }

    /* renamed from: f */
    public final void m24156f(@NonNull Button button, boolean z14, String str, String str2) {
        if (C19598b.m55455u(this.f27881i.f365966k.f65424y.f65301d)) {
            m24148p(str, str2, button);
        } else {
            C19636h.m55585h(false, button, this.f27881i, "300", 0, z14);
        }
    }

    /* renamed from: g */
    public final void m24157g(@NonNull Fragment fragment) {
        getChildFragmentManager().m18184r().m18387r(C19617R.id.ot_vl_detail_container, fragment).m18385h(null).mo18250i();
        fragment.getLifecycle().mo18743a(new InterfaceC4139u() { // from class: ar3.b0
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                this.f27831d.m24150B(interfaceC4149x, aVar);
            }
        });
    }

    /* renamed from: m */
    public final void m24158m(@NonNull String str) {
        if (C19598b.m55455u(str)) {
            return;
        }
        if (OTVendorListMode.IAB.equalsIgnoreCase(this.f27873K)) {
            if (this.f27877e.getVendorDetails(OTVendorListMode.IAB, str) == null) {
                this.f27877e.reInitVendorArray();
            }
            C19541a c19541a = this.f27879g;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f27877e;
            ViewOnKeyListenerC5160z viewOnKeyListenerC5160z = new ViewOnKeyListenerC5160z();
            Bundle bundle = new Bundle();
            bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
            viewOnKeyListenerC5160z.setArguments(bundle);
            viewOnKeyListenerC5160z.f28124v = this;
            viewOnKeyListenerC5160z.f28122t = oTPublishersHeadlessSDK;
            viewOnKeyListenerC5160z.f28123u = oTPublishersHeadlessSDK.getVendorDetails(Integer.parseInt(str));
            viewOnKeyListenerC5160z.f28099B = c19541a;
            this.f27895w = viewOnKeyListenerC5160z;
            m24157g(viewOnKeyListenerC5160z);
            return;
        }
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.f27873K)) {
            if (this.f27877e.getVendorDetails(OTVendorListMode.GOOGLE, str) == null) {
                this.f27877e.reInitVendorArray();
            }
            C19541a c19541a2 = this.f27879g;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.f27877e;
            ViewOnKeyListenerC5134c viewOnKeyListenerC5134c = new ViewOnKeyListenerC5134c();
            Bundle bundle2 = new Bundle();
            bundle2.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
            viewOnKeyListenerC5134c.setArguments(bundle2);
            viewOnKeyListenerC5134c.f27842n = this;
            viewOnKeyListenerC5134c.f27840l = oTPublishersHeadlessSDK2;
            viewOnKeyListenerC5134c.f27841m = oTPublishersHeadlessSDK2.getVendorDetails(OTVendorListMode.GOOGLE, str);
            viewOnKeyListenerC5134c.f27845q = c19541a2;
            this.f27896x = viewOnKeyListenerC5134c;
            m24157g(viewOnKeyListenerC5134c);
        }
    }

    /* renamed from: n */
    public final void m24159n(@NonNull String str, @NonNull Button button) {
        String str2;
        button.setSelected(!button.isSelected());
        if (button.isSelected()) {
            this.f27872J = str;
            this.f27871I.add(str);
            C19659q c19659q = this.f27881i.f365966k.f65389B;
            m24156f(button, true, c19659q.f65337e, c19659q.f65338f);
        } else {
            this.f27871I.remove(str);
            C19648f c19648f = this.f27881i.f365966k.f65424y;
            m24156f(button, false, c19648f.f65299b, c19648f.mo55576c());
            if (this.f27871I.isEmpty()) {
                str2 = "A_F";
            } else if (!this.f27871I.contains(this.f27872J)) {
                ArrayList<String> arrayList = this.f27871I;
                str2 = arrayList.get(arrayList.size() - 1);
            }
            this.f27872J = str2;
        }
        if (OTVendorListMode.IAB.equalsIgnoreCase(this.f27873K)) {
            C85958d0 c85958d0 = this.f27891s;
            c85958d0.f354537m = this.f27871I;
            c85958d0.m269934h();
            C85958d0 c85958d02 = this.f27891s;
            c85958d02.f354534j = 0;
            c85958d02.notifyDataSetChanged();
            return;
        }
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.f27873K)) {
            C85955c c85955c = this.f27892t;
            c85955c.f354517k = this.f27871I;
            c85955c.m269926h();
            C85955c c85955c2 = this.f27892t;
            c85955c2.f354514h = 0;
            c85955c2.notifyDataSetChanged();
        }
    }

    /* renamed from: o */
    public final void m24160o(String str, String str2) {
        if (C19598b.m55455u(this.f27881i.f365966k.f65424y.f65301d)) {
            m24148p(str, str2, this.f27864B);
            m24148p(str, str2, this.f27865C);
            m24148p(str, str2, this.f27866D);
            m24148p(str, str2, this.f27867E);
            m24148p(str, str2, this.f27868F);
            m24148p(str, str2, this.f27869G);
            this.f27868F.setMinHeight(70);
            this.f27868F.setMinimumHeight(70);
            this.f27869G.setMinHeight(70);
            this.f27869G.setMinimumHeight(70);
            return;
        }
        C19636h.m55585h(false, this.f27864B, this.f27881i, "300", 0, false);
        C19636h.m55585h(false, this.f27865C, this.f27881i, "300", 0, false);
        C19636h.m55585h(false, this.f27866D, this.f27881i, "300", 0, false);
        C19636h.m55585h(false, this.f27867E, this.f27881i, "300", 0, false);
        C19636h.m55585h(false, this.f27868F, this.f27881i, Constants.PROMOTION_ID, 0, false);
        C19636h.m55585h(false, this.f27869G, this.f27881i, Constants.PROMOTION_ID, 0, false);
        this.f27868F.setMinHeight(0);
        this.f27868F.setMinimumHeight(0);
        this.f27869G.setMinHeight(0);
        this.f27869G.setMinimumHeight(0);
        this.f27868F.setPadding(0, 5, 0, 5);
        this.f27869G.setPadding(0, 5, 0, 5);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f27876d = getActivity();
        this.f27881i = C88411c.m278137o();
        this.f27882j = C88412d.m278157d();
        this.f27871I = new ArrayList<>();
        this.f27872J = "A_F";
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x02ab  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onCreateView(@androidx.annotation.NonNull android.view.LayoutInflater r20, android.view.ViewGroup r21, android.os.Bundle r22) {
        /*
            Method dump skipped, instructions count: 982
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ar3.ViewOnKeyListenerC5139e0.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z14) {
        if (view.getId() == C19617R.id.tv_btn_vl_confirm) {
            C19636h.m55589l(z14, this.f27897y, this.f27881i.f365966k.f65424y);
        }
        if (view.getId() == C19617R.id.tv_btn_vl_reject) {
            C19636h.m55589l(z14, this.f27863A, this.f27881i.f365966k.f65423x);
        }
        if (view.getId() == C19617R.id.tv_btn_vl_accept) {
            C19636h.m55589l(z14, this.f27898z, this.f27881i.f365966k.f65422w);
        }
        if (view.getId() == C19617R.id.ot_tv_alphabet_a_f) {
            m24161q(z14, this.f27864B, this.f27881i.f365966k.f65424y);
        }
        if (view.getId() == C19617R.id.ot_tv_alphabet_g_l) {
            m24161q(z14, this.f27865C, this.f27881i.f365966k.f65424y);
        }
        if (view.getId() == C19617R.id.ot_tv_alphabet_m_r) {
            m24161q(z14, this.f27866D, this.f27881i.f365966k.f65424y);
        }
        if (view.getId() == C19617R.id.ot_tv_alphabet_s_z) {
            m24161q(z14, this.f27867E, this.f27881i.f365966k.f65424y);
        }
        if (view.getId() == C19617R.id.tv_google_tab) {
            m24166w(z14, this.f27869G, this.f27881i.f365966k.f65424y);
        }
        if (view.getId() == C19617R.id.tv_iab_tab) {
            m24166w(z14, this.f27868F, this.f27881i.f365966k.f65424y);
        }
        if (view.getId() == C19617R.id.ot_vl_tv_filter) {
            m24162r(z14, this.f27870H);
        }
        if (view.getId() == C19617R.id.ot_vl_back) {
            C19636h.m55587j(z14, this.f27881i.f365966k.f65424y, this.f27886n);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i14, KeyEvent keyEvent) {
        C85955c c85955c;
        ViewOnKeyListenerC5134c viewOnKeyListenerC5134c;
        ViewOnKeyListenerC5160z viewOnKeyListenerC5160z;
        if (view.getId() == C19617R.id.ot_vl_back && C19636h.m55580a(i14, keyEvent) == 21) {
            ((C5144j) this.f27878f).m24188a(23);
        }
        if (view.getId() == C19617R.id.tv_btn_vl_confirm && C19636h.m55580a(i14, keyEvent) == 21) {
            ((C5144j) this.f27878f).m24188a(33);
        }
        if ((view.getId() == C19617R.id.tv_btn_vl_accept || view.getId() == C19617R.id.tv_btn_vl_reject || view.getId() == C19617R.id.tv_btn_vl_confirm) && C19636h.m55580a(i14, keyEvent) == 25) {
            if (!this.f27874L) {
                if (OTVendorListMode.IAB.equalsIgnoreCase(this.f27873K)) {
                    this.f27891s.notifyDataSetChanged();
                }
                if (!OTVendorListMode.GOOGLE.equalsIgnoreCase(this.f27873K) || (c85955c = this.f27892t) == null) {
                    return true;
                }
                c85955c.notifyDataSetChanged();
                return true;
            }
            if (OTVendorListMode.IAB.equalsIgnoreCase(this.f27873K) && (viewOnKeyListenerC5160z = this.f27895w) != null) {
                viewOnKeyListenerC5160z.m24259u();
            }
            if (!OTVendorListMode.GOOGLE.equalsIgnoreCase(this.f27873K) || (viewOnKeyListenerC5134c = this.f27896x) == null) {
                return true;
            }
            viewOnKeyListenerC5134c.m24138a();
            return true;
        }
        if (view.getId() == C19617R.id.tv_btn_vl_accept && C19636h.m55580a(i14, keyEvent) == 21) {
            ((C5144j) this.f27878f).m24188a(31);
        }
        if (view.getId() == C19617R.id.tv_btn_vl_reject && C19636h.m55580a(i14, keyEvent) == 21) {
            ((C5144j) this.f27878f).m24188a(32);
        }
        if (view.getId() == C19617R.id.ot_vl_tv_filter && C19636h.m55580a(i14, keyEvent) == 21) {
            Map<String, String> map = this.f27888p;
            ViewOnKeyListenerC5131a0 viewOnKeyListenerC5131a0 = new ViewOnKeyListenerC5131a0();
            Bundle bundle = new Bundle();
            bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
            viewOnKeyListenerC5131a0.setArguments(bundle);
            viewOnKeyListenerC5131a0.f27822f = this;
            viewOnKeyListenerC5131a0.f27826j = map;
            getChildFragmentManager().m18184r().m18387r(C19617R.id.ot_vl_detail_container, viewOnKeyListenerC5131a0).m18385h(null).mo18250i();
        }
        if (view.getId() == C19617R.id.ot_tv_alphabet_a_f && C19636h.m55580a(i14, keyEvent) == 21) {
            m24159n("A_F", this.f27864B);
        }
        if (view.getId() == C19617R.id.ot_tv_alphabet_g_l && C19636h.m55580a(i14, keyEvent) == 21) {
            m24159n("G_L", this.f27865C);
        }
        if (view.getId() == C19617R.id.ot_tv_alphabet_m_r && C19636h.m55580a(i14, keyEvent) == 21) {
            m24159n("M_R", this.f27866D);
        }
        if (view.getId() == C19617R.id.ot_tv_alphabet_s_z && C19636h.m55580a(i14, keyEvent) == 21) {
            m24159n("S_Z", this.f27867E);
        }
        if (view.getId() == C19617R.id.tv_iab_tab && C19636h.m55580a(i14, keyEvent) == 21) {
            try {
                this.f27873K = OTVendorListMode.IAB;
                m24154a();
                m24153U();
                m24166w(false, this.f27869G, this.f27881i.f365966k.f65424y);
                C19648f c19648f = this.f27881i.f365966k.f65424y;
                m24160o(c19648f.f65299b, c19648f.mo55576c());
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "TVVendorList", "onKey: error on setIABVendorData , " + e14);
            }
        }
        if (view.getId() == C19617R.id.tv_google_tab && C19636h.m55580a(i14, keyEvent) == 21) {
            try {
                this.f27873K = OTVendorListMode.GOOGLE;
                m24154a();
                m24152N();
                m24166w(false, this.f27868F, this.f27881i.f365966k.f65424y);
                C19648f c19648f2 = this.f27881i.f365966k.f65424y;
                m24160o(c19648f2.f65299b, c19648f2.mo55576c());
            } catch (JSONException e15) {
                OTLogger.m55341a(6, "TVVendorList", "onKey: error on setGoogleVendorData , " + e15);
            }
        }
        return false;
    }

    /* renamed from: q */
    public final void m24161q(boolean z14, Button button, C19648f c19648f) {
        if (!z14) {
            button.setElevation(0.0f);
            m24163s(m24164t(button, "A_F", "A") || m24164t(button, "G_L", "G") || m24164t(button, "M_R", "M") || m24164t(button, "S_Z", "S"), c19648f, button, "300");
            return;
        }
        button.setElevation(6.0f);
        if (!C19598b.m55455u(c19648f.f65301d)) {
            C19636h.m55585h(true, button, this.f27881i, "300", 0, false);
        } else {
            if (C19598b.m55455u(c19648f.f65306i) || C19598b.m55455u(c19648f.f65307j)) {
                return;
            }
            button.getBackground().setTint(Color.parseColor(c19648f.f65306i));
            button.setTextColor(Color.parseColor(c19648f.f65307j));
        }
    }

    /* renamed from: r */
    public final void m24162r(boolean z14, @NonNull ImageView imageView) {
        Drawable drawable;
        String str;
        if (z14) {
            drawable = imageView.getDrawable();
            str = this.f27882j.f365981g.f65306i;
        } else {
            Map<String, String> map = this.f27888p;
            if (map != null && !map.isEmpty()) {
                imageView.getDrawable().setTint(Color.parseColor(this.f27882j.f365981g.mo55576c()));
                return;
            } else {
                drawable = imageView.getDrawable();
                str = this.f27882j.f365981g.f65299b;
            }
        }
        drawable.setTint(Color.parseColor(str));
    }

    /* renamed from: s */
    public final void m24163s(boolean z14, C19648f c19648f, Button button, String str) {
        if (z14) {
            if (!C19598b.m55455u(c19648f.f65301d)) {
                C19636h.m55585h(false, button, this.f27881i, str, 0, true);
                return;
            } else {
                button.getBackground().setTint(Color.parseColor(this.f27881i.f365966k.f65389B.f65337e));
                button.setTextColor(Color.parseColor(this.f27881i.f365966k.f65389B.f65338f));
                return;
            }
        }
        if (!C19598b.m55455u(c19648f.f65301d)) {
            C19636h.m55585h(false, button, this.f27881i, str, 0, false);
        } else {
            button.getBackground().setTint(Color.parseColor(c19648f.f65299b));
            button.setTextColor(Color.parseColor(c19648f.mo55576c()));
        }
    }

    /* renamed from: t */
    public final boolean m24164t(@NonNull Button button, @NonNull String str, @NonNull String str2) {
        return this.f27871I.contains(str) && button.getText().toString().startsWith(str2);
    }

    /* renamed from: u */
    public void m24165u() {
        Button button;
        if (this.f27872J.equals("A_F")) {
            button = this.f27864B;
        } else if (this.f27872J.equals("G_L")) {
            button = this.f27865C;
        } else if (this.f27872J.equals("M_R")) {
            button = this.f27866D;
        } else if (!this.f27872J.equals("S_Z")) {
            return;
        } else {
            button = this.f27867E;
        }
        button.requestFocus();
    }

    /* renamed from: w */
    public final void m24166w(boolean z14, Button button, C19648f c19648f) {
        if (!z14) {
            button.setElevation(0.0f);
            m24163s(button.isSelected(), c19648f, button, Constants.PROMOTION_ID);
            return;
        }
        button.setElevation(6.0f);
        if (!C19598b.m55455u(c19648f.f65301d)) {
            C19636h.m55586i(true, c19648f, button);
        } else {
            if (C19598b.m55455u(c19648f.f65306i) || C19598b.m55455u(c19648f.f65307j)) {
                return;
            }
            button.getBackground().setTint(Color.parseColor(c19648f.f65306i));
            button.setTextColor(Color.parseColor(c19648f.f65307j));
        }
    }

    /* renamed from: y */
    public void m24167y() {
        AbstractC4126q lifecycle;
        InterfaceC4139u interfaceC4139u;
        this.f27874L = true;
        if (!OTVendorListMode.IAB.equalsIgnoreCase(this.f27873K)) {
            if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.f27873K)) {
                lifecycle = this.f27896x.getLifecycle();
                interfaceC4139u = new InterfaceC4139u() { // from class: ar3.d0
                    @Override // androidx.view.InterfaceC4139u
                    public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                        this.f27861d.m24149v(interfaceC4149x, aVar);
                    }
                };
            }
            this.f27863A.clearFocus();
            this.f27898z.clearFocus();
            this.f27897y.clearFocus();
        }
        lifecycle = this.f27895w.getLifecycle();
        interfaceC4139u = new InterfaceC4139u() { // from class: ar3.c0
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                this.f27850d.m24147h(interfaceC4149x, aVar);
            }
        };
        lifecycle.mo18743a(interfaceC4139u);
        this.f27863A.clearFocus();
        this.f27898z.clearFocus();
        this.f27897y.clearFocus();
    }

    /* renamed from: a */
    public final void m24154a() {
        this.f27871I.clear();
        this.f27867E.setSelected(false);
        this.f27865C.setSelected(false);
        this.f27866D.setSelected(false);
        this.f27864B.setSelected(false);
        C19648f c19648f = this.f27881i.f365966k.f65424y;
        m24148p(c19648f.f65299b, c19648f.mo55576c(), this.f27864B);
        m24148p(c19648f.f65299b, c19648f.mo55576c(), this.f27865C);
        m24148p(c19648f.f65299b, c19648f.mo55576c(), this.f27866D);
        m24148p(c19648f.f65299b, c19648f.mo55576c(), this.f27867E);
    }

    @Override // com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils.ItemListener
    public void onItemClick(@NonNull String str, boolean z14) {
    }
}

package ar3;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import ar3.ViewOnKeyListenerC5136d;
import ar3.ViewOnKeyListenerC5140f;
import ar3.ViewOnKeyListenerC5147m;
import com.expedia.bookings.utils.Constants;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Event.C19541a;
import com.onetrust.otpublishers.headless.Internal.Event.C19542b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Network.C19588k;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProxyType;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19636h;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p330j.C35847d;
import yq3.C85961g;
import zq3.C88411c;
import zq3.C88412d;

/* renamed from: ar3.p */
/* loaded from: classes11.dex */
public class ViewOnKeyListenerC5150p extends Fragment implements C85961g.a, View.OnKeyListener, View.OnFocusChangeListener, ViewOnKeyListenerC5140f.a, ViewOnKeyListenerC5147m.a, ViewOnKeyListenerC5136d.a {

    /* renamed from: d */
    public Context f28011d;

    /* renamed from: e */
    public OTPublishersHeadlessSDK f28012e;

    /* renamed from: f */
    public a f28013f;

    /* renamed from: g */
    public C19541a f28014g;

    /* renamed from: h */
    public Button f28015h;

    /* renamed from: i */
    public Button f28016i;

    /* renamed from: j */
    public Button f28017j;

    /* renamed from: k */
    public RecyclerView f28018k;

    /* renamed from: l */
    public C88411c f28019l;

    /* renamed from: m */
    public RelativeLayout f28020m;

    /* renamed from: n */
    public LinearLayout f28021n;

    /* renamed from: o */
    public ImageView f28022o;

    /* renamed from: p */
    public ViewOnKeyListenerC5140f f28023p;

    /* renamed from: q */
    public ViewOnKeyListenerC5147m f28024q;

    /* renamed from: r */
    public ViewOnKeyListenerC5136d f28025r;

    /* renamed from: s */
    public View f28026s;

    /* renamed from: t */
    public C85961g f28027t;

    /* renamed from: u */
    public boolean f28028u;

    /* renamed from: v */
    public OTConfiguration f28029v;

    /* renamed from: ar3.p$a */
    public interface a {
    }

    /* renamed from: a */
    public void m24213a() {
        Button button;
        if (this.f28016i.getVisibility() == 0) {
            button = this.f28016i;
        } else if (this.f28017j.getVisibility() == 0) {
            button = this.f28017j;
        } else if (this.f28015h.getVisibility() != 0) {
            return;
        } else {
            button = this.f28015h;
        }
        button.requestFocus();
    }

    /* renamed from: e */
    public final JSONArray m24216e(JSONArray jSONArray) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray2 = new JSONArray();
        if (jSONArray != null) {
            try {
                String str = this.f28019l.f365966k.f65410k.f65264e;
                if (str == null) {
                    str = "";
                }
                jSONObject.put("GroupName", str);
                String str2 = this.f28019l.f365966k.f65411l.f65264e;
                if (str2 == null) {
                    str2 = "";
                }
                jSONObject.put("GroupDescription", str2);
                jSONObject.put("isAlertNotice", true);
                jSONArray2.put(jSONObject);
                if (this.f28019l.f365960e) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("GroupName", C88412d.m278157d().m278162g());
                    jSONObject2.put("GroupDescription", "");
                    jSONObject2.put("IS_PARTNERS_LINK", true);
                    jSONArray2.put(jSONObject2);
                }
                for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                    jSONArray2.put(jSONArray.getJSONObject(i14));
                }
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OneTrust", "Exception while setting alert notice text, err : " + e14.toString());
                return jSONArray;
            }
        }
        return jSONArray2;
    }

    /* renamed from: f */
    public void m24217f(int i14, boolean z14, boolean z15) {
        getChildFragmentManager().m18164j1();
        ViewOnKeyListenerC5140f viewOnKeyListenerC5140f = this.f28023p;
        if (viewOnKeyListenerC5140f != null) {
            viewOnKeyListenerC5140f.f27917S.requestFocus();
            if (i14 == 1) {
                this.f28023p.m24173h(z14);
                return;
            }
            if (i14 == 2) {
                this.f28023p.m24179r(z15);
            } else {
                if (i14 != 3) {
                    return;
                }
                this.f28023p.m24173h(z14);
                this.f28023p.m24179r(z15);
            }
        }
    }

    /* renamed from: g */
    public final /* synthetic */ void m24218g(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
        if (aVar.compareTo(AbstractC4126q.a.ON_RESUME) == 0) {
            this.f28017j.clearFocus();
            this.f28016i.clearFocus();
            this.f28015h.clearFocus();
            this.f28024q.m24209r();
        }
    }

    /* renamed from: h */
    public void m24219h(List<String> list) {
        C5144j c5144j = (C5144j) this.f28013f;
        c5144j.f27966l = 6;
        c5144j.m24195r(1);
        c5144j.f27965k.m55617v(new C19542b(25), c5144j.f27963i);
        C19541a c19541a = c5144j.f27963i;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = c5144j.f27962h;
        OTConfiguration oTConfiguration = c5144j.f27968n;
        ViewOnKeyListenerC5154t viewOnKeyListenerC5154t = new ViewOnKeyListenerC5154t();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
        viewOnKeyListenerC5154t.setArguments(bundle);
        viewOnKeyListenerC5154t.f28070e = c5144j;
        viewOnKeyListenerC5154t.f28079n = list;
        viewOnKeyListenerC5154t.f28065C = oTPublishersHeadlessSDK;
        viewOnKeyListenerC5154t.f28066D = c19541a;
        viewOnKeyListenerC5154t.f28068F = oTConfiguration;
        c5144j.getChildFragmentManager().m18184r().m18387r(C19617R.id.tv_main_lyt, viewOnKeyListenerC5154t).m18385h(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG).mo18250i();
    }

    /* renamed from: m */
    public void m24220m(Map<String, String> map) {
        C5144j c5144j = (C5144j) this.f28013f;
        c5144j.f27966l = 4;
        c5144j.m24195r(1);
        c5144j.m24193o(map, true, false);
    }

    /* renamed from: n */
    public final void m24221n(JSONObject jSONObject, boolean z14) {
        if (jSONObject != null) {
            C19541a c19541a = this.f28014g;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f28012e;
            ViewOnKeyListenerC5140f viewOnKeyListenerC5140f = new ViewOnKeyListenerC5140f();
            Bundle bundle = new Bundle();
            bundle.putString("GroupDetails", "GroupDetails");
            viewOnKeyListenerC5140f.setArguments(bundle);
            boolean z15 = viewOnKeyListenerC5140f.f27948x != null;
            viewOnKeyListenerC5140f.f27948x = jSONObject;
            if (z15) {
                viewOnKeyListenerC5140f.m24177p();
            }
            viewOnKeyListenerC5140f.f27952z = c19541a;
            viewOnKeyListenerC5140f.f27899A = this;
            viewOnKeyListenerC5140f.f27900B = z14;
            viewOnKeyListenerC5140f.f27935n = oTPublishersHeadlessSDK;
            this.f28023p = viewOnKeyListenerC5140f;
            getChildFragmentManager().m18184r().m18387r(C19617R.id.ot_pc_detail_container, this.f28023p).m18385h(null).mo18250i();
        }
    }

    /* renamed from: o */
    public final void m24222o() {
        TextView textView;
        if (!this.f28028u) {
            this.f28027t.notifyDataSetChanged();
            return;
        }
        ViewOnKeyListenerC5147m viewOnKeyListenerC5147m = this.f28024q;
        if (viewOnKeyListenerC5147m != null) {
            viewOnKeyListenerC5147m.m24209r();
        }
        ViewOnKeyListenerC5136d viewOnKeyListenerC5136d = this.f28025r;
        if (viewOnKeyListenerC5136d != null && (textView = viewOnKeyListenerC5136d.f27852e) != null) {
            textView.requestFocus();
        }
        this.f28023p.m24180s();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f28011d = getActivity();
        this.f28019l = C88411c.m278137o();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        StringBuilder sb4;
        String str;
        Context context = this.f28011d;
        int i14 = C19617R.layout.ot_pc_tvfragment;
        if (new C19598b().m55460E(context)) {
            layoutInflater = layoutInflater.cloneInContext(new C35847d(context, C19617R.style.Theme_AppCompat_Light_NoActionBar));
        }
        View viewInflate = layoutInflater.inflate(i14, viewGroup, false);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(C19617R.id.tv_grp_list);
        this.f28018k = recyclerView;
        recyclerView.setHasFixedSize(true);
        this.f28018k.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f28015h = (Button) viewInflate.findViewById(C19617R.id.tv_btn_confirm);
        this.f28016i = (Button) viewInflate.findViewById(C19617R.id.tv_btn_accept_pc);
        this.f28017j = (Button) viewInflate.findViewById(C19617R.id.tv_btn_reject_pc);
        this.f28020m = (RelativeLayout) viewInflate.findViewById(C19617R.id.tv_pc_lyt);
        this.f28021n = (LinearLayout) viewInflate.findViewById(C19617R.id.tv_btn_layout);
        this.f28022o = (ImageView) viewInflate.findViewById(C19617R.id.ot_tv_pc_logo);
        this.f28026s = viewInflate.findViewById(C19617R.id.ot_pc_list_div_tv);
        this.f28015h.setOnKeyListener(this);
        this.f28016i.setOnKeyListener(this);
        this.f28017j.setOnKeyListener(this);
        this.f28015h.setOnFocusChangeListener(this);
        this.f28016i.setOnFocusChangeListener(this);
        this.f28017j.setOnFocusChangeListener(this);
        try {
            JSONObject jSONObjectM278149m = this.f28019l.m278149m(this.f28011d);
            this.f28020m.setBackgroundColor(Color.parseColor(this.f28019l.m278148k()));
            this.f28021n.setBackgroundColor(Color.parseColor(this.f28019l.m278148k()));
            this.f28026s.setBackgroundColor(Color.parseColor(this.f28019l.m278152r()));
            this.f28018k.setBackgroundColor(Color.parseColor(this.f28019l.f365966k.f65389B.f65333a));
            C19636h.m55583f(this.f28019l.f365966k.f65424y, this.f28015h);
            C19636h.m55583f(this.f28019l.f365966k.f65422w, this.f28016i);
            C19636h.m55583f(this.f28019l.f365966k.f65423x, this.f28017j);
            m24224q();
            if (jSONObjectM278149m != null) {
                JSONArray jSONArrayM24216e = m24216e(jSONObjectM278149m.getJSONArray("Groups"));
                int i15 = (getArguments() == null || !getArguments().containsKey("OT_FOCUSED_PC_LIST_ITEM")) ? 0 : getArguments().getInt("OT_FOCUSED_PC_LIST_ITEM");
                C85961g c85961g = new C85961g(this.f28011d, jSONArrayM24216e, this);
                this.f28027t = c85961g;
                c85961g.f354551g = i15;
                this.f28018k.setAdapter(c85961g);
                m24221n(jSONArrayM24216e.getJSONObject(0), false);
            }
            return viewInflate;
        } catch (IndexOutOfBoundsException e14) {
            e = e14;
            sb4 = new StringBuilder();
            str = "error while populating PC list";
            sb4.append(str);
            sb4.append(e.getMessage());
            OTLogger.m55341a(6, "TVPreferenceCenter", sb4.toString());
            return viewInflate;
        } catch (JSONException e15) {
            e = e15;
            sb4 = new StringBuilder();
            str = "JSON error while populating PC fields";
            sb4.append(str);
            sb4.append(e.getMessage());
            OTLogger.m55341a(6, "TVPreferenceCenter", sb4.toString());
            return viewInflate;
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z14) {
        if (view.getId() == C19617R.id.tv_btn_confirm) {
            C19636h.m55589l(z14, this.f28015h, this.f28019l.f365966k.f65424y);
        }
        if (view.getId() == C19617R.id.tv_btn_reject_pc) {
            C19636h.m55589l(z14, this.f28017j, this.f28019l.f365966k.f65423x);
        }
        if (view.getId() == C19617R.id.tv_btn_accept_pc) {
            C19636h.m55589l(z14, this.f28016i, this.f28019l.f365966k.f65422w);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i14, KeyEvent keyEvent) {
        if (view.getId() == C19617R.id.tv_btn_confirm && C19636h.m55580a(i14, keyEvent) == 21) {
            ((C5144j) this.f28013f).m24188a(14);
        }
        if (view.getId() == C19617R.id.tv_btn_confirm && C19636h.m55580a(i14, keyEvent) == 25) {
            m24222o();
            return true;
        }
        if (view.getId() == C19617R.id.tv_btn_accept_pc && C19636h.m55580a(i14, keyEvent) == 25) {
            m24222o();
            return true;
        }
        if (view.getId() == C19617R.id.tv_btn_reject_pc && C19636h.m55580a(i14, keyEvent) == 25) {
            m24222o();
            return true;
        }
        if (view.getId() == C19617R.id.tv_btn_accept_pc && C19636h.m55580a(i14, keyEvent) == 21) {
            ((C5144j) this.f28013f).m24188a(21);
        }
        if (view.getId() == C19617R.id.tv_btn_reject_pc && C19636h.m55580a(i14, keyEvent) == 21) {
            ((C5144j) this.f28013f).m24188a(22);
        }
        if (i14 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        ((C5144j) this.f28013f).m24188a(23);
        return false;
    }

    /* renamed from: p */
    public final void m24223p(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
        if (aVar.compareTo(AbstractC4126q.a.ON_RESUME) == 0) {
            this.f28017j.clearFocus();
            this.f28016i.clearFocus();
            this.f28015h.clearFocus();
            TextView textView = this.f28025r.f27852e;
            if (textView != null) {
                textView.requestFocus();
            }
        }
    }

    /* renamed from: q */
    public final void m24224q() {
        String proxyDomainURLString;
        if (this.f28019l.f365966k.f65388A.m55665b()) {
            if (new C19593d(this.f28011d, "OTT_DEFAULT_USER").m55392a().getBoolean("OTT_LOAD_OFFLINE_DATA", false)) {
                OTConfiguration oTConfiguration = this.f28029v;
                if (oTConfiguration == null || oTConfiguration.getPcLogo() == null) {
                    return;
                }
            } else {
                if (!new C19593d(this.f28011d, "OTT_DEFAULT_USER").m55392a().getBoolean("OTT_OFFLINE_DATA_SET_FLAG", false) || new C19588k().m55381a(this.f28011d)) {
                    String strM55664a = this.f28019l.f365966k.f65388A.m55664a();
                    try {
                        proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.PCLogo(new URL(strM55664a)));
                    } catch (MalformedURLException e14) {
                        OTLogger.m55341a(6, "TVPreferenceCenter", "Error while fetching PC Logo using proxy" + e14.getMessage());
                        proxyDomainURLString = null;
                    }
                    C19573z.m55332r(this.f28022o, proxyDomainURLString, strM55664a, C19617R.drawable.ic_ot, Constants.LX_LAST_PAGE_INDEX, "Preference Center");
                    return;
                }
                OTConfiguration oTConfiguration2 = this.f28029v;
                if (oTConfiguration2 == null || oTConfiguration2.getPcLogo() == null) {
                    return;
                }
            }
            this.f28022o.setImageDrawable(this.f28029v.getPcLogo());
        }
    }

    /* renamed from: a */
    public void m24214a(int i14) {
        if (i14 == 24) {
            this.f28027t.notifyDataSetChanged();
        }
        if (i14 == 26) {
            this.f28016i.requestFocus();
        }
        if (18 == i14) {
            ((C5144j) this.f28013f).m24188a(18);
        }
        if (17 == i14) {
            ((C5144j) this.f28013f).m24188a(17);
        }
    }

    /* renamed from: a */
    public void m24215a(JSONObject jSONObject, boolean z14, boolean z15) {
        boolean z16;
        if (!z15) {
            C19541a c19541a = this.f28014g;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f28012e;
            ViewOnKeyListenerC5147m viewOnKeyListenerC5147m = new ViewOnKeyListenerC5147m();
            Bundle bundle = new Bundle();
            bundle.putString("GroupDetails", OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
            viewOnKeyListenerC5147m.setArguments(bundle);
            z16 = viewOnKeyListenerC5147m.f27997o != null;
            viewOnKeyListenerC5147m.f27997o = jSONObject;
            if (z16) {
                viewOnKeyListenerC5147m.m24207o();
            }
            viewOnKeyListenerC5147m.f27999q = c19541a;
            viewOnKeyListenerC5147m.f28000r = this;
            viewOnKeyListenerC5147m.f28001s = z14;
            viewOnKeyListenerC5147m.f27996n = oTPublishersHeadlessSDK;
            this.f28024q = viewOnKeyListenerC5147m;
            getChildFragmentManager().m18184r().m18387r(C19617R.id.ot_pc_detail_container, this.f28024q).m18385h(null).mo18250i();
            this.f28024q.getLifecycle().mo18743a(new InterfaceC4139u() { // from class: ar3.n
                @Override // androidx.view.InterfaceC4139u
                public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                    this.f28009d.m24218g(interfaceC4149x, aVar);
                }
            });
            return;
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.f28012e;
        ViewOnKeyListenerC5136d viewOnKeyListenerC5136d = new ViewOnKeyListenerC5136d();
        Bundle bundle2 = new Bundle();
        bundle2.putString("TVIllustration", OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
        viewOnKeyListenerC5136d.setArguments(bundle2);
        z16 = viewOnKeyListenerC5136d.f27856i != null;
        viewOnKeyListenerC5136d.f27856i = jSONObject;
        if (z16) {
            viewOnKeyListenerC5136d.m24143c();
        }
        viewOnKeyListenerC5136d.f27858k = this;
        viewOnKeyListenerC5136d.f27855h = oTPublishersHeadlessSDK2;
        this.f28025r = viewOnKeyListenerC5136d;
        getChildFragmentManager().m18184r().m18387r(C19617R.id.ot_pc_detail_container, this.f28025r).m18385h(null).mo18250i();
        this.f28025r.getLifecycle().mo18743a(new InterfaceC4139u() { // from class: ar3.o
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                this.f28010d.m24223p(interfaceC4149x, aVar);
            }
        });
    }
}

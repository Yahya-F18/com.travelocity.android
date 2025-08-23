package ar3;

import android.content.Context;
import android.content.SharedPreferences;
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
import ar3.ViewOnKeyListenerC5151q;
import ar3.ViewOnKeyListenerC5152r;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Event.C19541a;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19636h;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19659q;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import yq3.C85971q;
import zq3.C88411c;
import zq3.C88412d;

/* renamed from: ar3.t */
/* loaded from: classes11.dex */
public class ViewOnKeyListenerC5154t extends Fragment implements C85971q.b, View.OnKeyListener, ViewOnKeyListenerC5151q.a, ViewOnKeyListenerC5152r.a, View.OnFocusChangeListener {

    /* renamed from: A */
    public ArrayList<String> f28063A;

    /* renamed from: B */
    public String f28064B;

    /* renamed from: C */
    public OTPublishersHeadlessSDK f28065C;

    /* renamed from: D */
    public C19541a f28066D;

    /* renamed from: E */
    public boolean f28067E;

    /* renamed from: F */
    public OTConfiguration f28068F;

    /* renamed from: d */
    public Context f28069d;

    /* renamed from: e */
    public a f28070e;

    /* renamed from: f */
    public RecyclerView f28071f;

    /* renamed from: g */
    public C88411c f28072g;

    /* renamed from: h */
    public C88412d f28073h;

    /* renamed from: i */
    public RelativeLayout f28074i;

    /* renamed from: j */
    public LinearLayout f28075j;

    /* renamed from: k */
    public ImageView f28076k;

    /* renamed from: l */
    public ImageView f28077l;

    /* renamed from: m */
    public View f28078m;

    /* renamed from: n */
    public List<String> f28079n = new ArrayList();

    /* renamed from: o */
    public C85971q f28080o;

    /* renamed from: p */
    public View f28081p;

    /* renamed from: q */
    public TextView f28082q;

    /* renamed from: r */
    public ViewOnKeyListenerC5151q f28083r;

    /* renamed from: s */
    public Button f28084s;

    /* renamed from: t */
    public Button f28085t;

    /* renamed from: u */
    public Button f28086u;

    /* renamed from: v */
    public Button f28087v;

    /* renamed from: w */
    public Button f28088w;

    /* renamed from: x */
    public Button f28089x;

    /* renamed from: y */
    public Button f28090y;

    /* renamed from: z */
    public ImageView f28091z;

    /* renamed from: ar3.t$a */
    public interface a {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void m24230f(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
        if (aVar.compareTo(AbstractC4126q.a.ON_RESUME) == 0) {
            this.f28086u.clearFocus();
            this.f28085t.clearFocus();
            this.f28084s.clearFocus();
        }
    }

    /* renamed from: h */
    public static void m24231h(String str, String str2, @NonNull Button button) {
        if (str == null || str2 == null) {
            return;
        }
        button.getBackground().setTint(Color.parseColor(str));
        button.setTextColor(Color.parseColor(str2));
    }

    /* renamed from: a */
    public void m24233a(int i14) {
        if (i14 != 24) {
            getChildFragmentManager().m18164j1();
            return;
        }
        C85971q c85971q = this.f28080o;
        if (c85971q != null) {
            c85971q.notifyDataSetChanged();
        }
    }

    /* renamed from: d */
    public final void m24234d(@NonNull Button button, boolean z14, String str, String str2) {
        if (C19598b.m55455u(this.f28072g.f365966k.f65424y.f65301d)) {
            m24231h(str, str2, button);
        } else {
            C19636h.m55585h(false, button, this.f28072g, "300", 0, z14);
        }
    }

    /* renamed from: e */
    public final void m24235e(@NonNull Fragment fragment) {
        getChildFragmentManager().m18184r().m18387r(C19617R.id.ot_sdk_detail_container, fragment).m18385h(null).mo18250i();
        fragment.getLifecycle().mo18743a(new InterfaceC4139u() { // from class: ar3.s
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                this.f28062d.m24230f(interfaceC4149x, aVar);
            }
        });
    }

    /* renamed from: g */
    public final void m24236g(@NonNull String str, @NonNull Button button) {
        String str2;
        button.setSelected(!button.isSelected());
        if (button.isSelected()) {
            this.f28064B = str;
            this.f28063A.add(str);
            C19659q c19659q = this.f28072g.f365966k.f65389B;
            m24234d(button, true, c19659q.f65337e, c19659q.f65338f);
        } else {
            this.f28063A.remove(str);
            C19659q c19659q2 = this.f28072g.f365966k.f65389B;
            m24234d(button, false, c19659q2.f65337e, c19659q2.f65338f);
            if (this.f28063A.size() == 0) {
                str2 = "A_F";
            } else if (!this.f28063A.contains(this.f28064B)) {
                ArrayList<String> arrayList = this.f28063A;
                str2 = arrayList.get(arrayList.size() - 1);
            }
            this.f28064B = str2;
        }
        C85971q c85971q = this.f28080o;
        c85971q.f354606j = this.f28063A;
        List<JSONObject> listM269956c = c85971q.m269956c();
        C85971q c85971q2 = this.f28080o;
        c85971q2.f354604h = 0;
        c85971q2.notifyDataSetChanged();
        m24237m(listM269956c);
    }

    /* renamed from: m */
    public final void m24237m(List<JSONObject> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m24238n(list.get(0));
    }

    /* renamed from: n */
    public final void m24238n(JSONObject jSONObject) {
        C19541a c19541a = this.f28066D;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f28065C;
        ViewOnKeyListenerC5151q viewOnKeyListenerC5151q = new ViewOnKeyListenerC5151q();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_DETAIL_FRAGMENT);
        viewOnKeyListenerC5151q.setArguments(bundle);
        viewOnKeyListenerC5151q.f28045s = this;
        viewOnKeyListenerC5151q.f28041o = jSONObject;
        viewOnKeyListenerC5151q.f28050x = c19541a;
        viewOnKeyListenerC5151q.f28051y = oTPublishersHeadlessSDK;
        this.f28083r = viewOnKeyListenerC5151q;
        m24235e(viewOnKeyListenerC5151q);
    }

    /* renamed from: o */
    public final void m24239o(boolean z14, Button button, C19648f c19648f) {
        if (z14) {
            button.setElevation(6.0f);
            if (!C19598b.m55455u(c19648f.f65301d)) {
                C19636h.m55585h(true, button, this.f28072g, "300", 0, false);
                return;
            } else {
                if (C19598b.m55455u(c19648f.f65306i) || C19598b.m55455u(c19648f.f65307j)) {
                    return;
                }
                button.getBackground().setTint(Color.parseColor(c19648f.f65306i));
                button.setTextColor(Color.parseColor(c19648f.f65307j));
                return;
            }
        }
        button.setElevation(0.0f);
        if (m24241q(button, "A_F", "A") || m24241q(button, "G_L", "G") || m24241q(button, "M_R", "M") || m24241q(button, "S_Z", "S")) {
            if (!C19598b.m55455u(c19648f.f65301d)) {
                C19636h.m55585h(false, button, this.f28072g, "300", 0, true);
                return;
            } else {
                button.getBackground().setTint(Color.parseColor(this.f28072g.f365966k.f65389B.f65337e));
                button.setTextColor(Color.parseColor(this.f28072g.f365966k.f65389B.f65338f));
                return;
            }
        }
        if (!C19598b.m55455u(c19648f.f65301d)) {
            C19636h.m55585h(false, button, this.f28072g, "300", 0, false);
        } else {
            button.getBackground().setTint(Color.parseColor(c19648f.f65299b));
            button.setTextColor(Color.parseColor(c19648f.mo55576c()));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f28069d = getActivity();
        this.f28072g = C88411c.m278137o();
        this.f28073h = C88412d.m278157d();
        this.f28063A = new ArrayList<>();
        this.f28064B = "A_F";
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x02d8  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onCreateView(@androidx.annotation.NonNull android.view.LayoutInflater r22, android.view.ViewGroup r23, android.os.Bundle r24) {
        /*
            Method dump skipped, instructions count: 911
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ar3.ViewOnKeyListenerC5154t.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z14) {
        if (view.getId() == C19617R.id.tv_btn_sdk_confirm) {
            C19636h.m55589l(z14, this.f28084s, this.f28072g.f365966k.f65424y);
        }
        if (view.getId() == C19617R.id.tv_btn_sdk_reject) {
            C19636h.m55589l(z14, this.f28086u, this.f28072g.f365966k.f65423x);
        }
        if (view.getId() == C19617R.id.tv_btn_sdk_accept) {
            C19636h.m55589l(z14, this.f28085t, this.f28072g.f365966k.f65422w);
        }
        if (view.getId() == C19617R.id.ot_tv_alphabet_a_f_sdk) {
            m24239o(z14, this.f28087v, this.f28072g.f365966k.f65424y);
        }
        if (view.getId() == C19617R.id.ot_tv_alphabet_g_l_sdk) {
            m24239o(z14, this.f28088w, this.f28072g.f365966k.f65424y);
        }
        if (view.getId() == C19617R.id.ot_tv_alphabet_m_r_sdk) {
            m24239o(z14, this.f28089x, this.f28072g.f365966k.f65424y);
        }
        if (view.getId() == C19617R.id.ot_tv_alphabet_s_z_sdk) {
            m24239o(z14, this.f28090y, this.f28072g.f365966k.f65424y);
        }
        if (view.getId() == C19617R.id.ot_sdk_tv_filter) {
            m24240p(z14, this.f28091z);
        }
        if (view.getId() == C19617R.id.ot_sdk_back_tv) {
            C19636h.m55587j(z14, this.f28072g.f365966k.f65424y, this.f28077l);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i14, KeyEvent keyEvent) throws JSONException {
        if (view.getId() == C19617R.id.ot_sdk_back_tv && C19636h.m55580a(i14, keyEvent) == 21) {
            m24232a();
            ((C5144j) this.f28070e).m24188a(23);
        }
        if (view.getId() == C19617R.id.tv_btn_sdk_confirm && C19636h.m55580a(i14, keyEvent) == 21) {
            m24232a();
            ((C5144j) this.f28070e).m24188a(43);
        }
        if ((view.getId() == C19617R.id.tv_btn_sdk_accept || view.getId() == C19617R.id.tv_btn_sdk_reject || view.getId() == C19617R.id.tv_btn_sdk_confirm) && C19636h.m55580a(i14, keyEvent) == 25) {
            if (this.f28067E) {
                this.f28083r.m24225a();
                return true;
            }
            this.f28080o.notifyDataSetChanged();
            return true;
        }
        if (view.getId() == C19617R.id.tv_btn_sdk_accept && C19636h.m55580a(i14, keyEvent) == 21) {
            ((C5144j) this.f28070e).m24188a(41);
        }
        if (view.getId() == C19617R.id.tv_btn_sdk_reject && C19636h.m55580a(i14, keyEvent) == 21) {
            ((C5144j) this.f28070e).m24188a(42);
        }
        if (view.getId() == C19617R.id.ot_sdk_tv_filter && C19636h.m55580a(i14, keyEvent) == 21) {
            List<String> list = this.f28079n;
            ViewOnKeyListenerC5152r viewOnKeyListenerC5152r = new ViewOnKeyListenerC5152r();
            Bundle bundle = new Bundle();
            bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
            viewOnKeyListenerC5152r.setArguments(bundle);
            viewOnKeyListenerC5152r.f28058j = list;
            viewOnKeyListenerC5152r.f28054f = this;
            getChildFragmentManager().m18184r().m18387r(C19617R.id.ot_sdk_detail_container, viewOnKeyListenerC5152r).m18385h(null).mo18250i();
        }
        if (view.getId() == C19617R.id.ot_tv_alphabet_a_f_sdk && C19636h.m55580a(i14, keyEvent) == 21) {
            m24236g("A_F", this.f28087v);
        }
        if (view.getId() == C19617R.id.ot_tv_alphabet_g_l_sdk && C19636h.m55580a(i14, keyEvent) == 21) {
            m24236g("G_L", this.f28088w);
        }
        if (view.getId() == C19617R.id.ot_tv_alphabet_m_r_sdk && C19636h.m55580a(i14, keyEvent) == 21) {
            m24236g("M_R", this.f28089x);
        }
        if (view.getId() != C19617R.id.ot_tv_alphabet_s_z_sdk || C19636h.m55580a(i14, keyEvent) != 21) {
            return false;
        }
        m24236g("S_Z", this.f28090y);
        return false;
    }

    /* renamed from: p */
    public final void m24240p(boolean z14, @NonNull ImageView imageView) {
        Drawable drawable;
        String str;
        if (z14) {
            drawable = imageView.getDrawable();
            str = this.f28073h.f365981g.f65306i;
        } else {
            List<String> list = this.f28079n;
            if (list != null && !list.isEmpty()) {
                imageView.getDrawable().setTint(Color.parseColor(this.f28073h.f365981g.mo55576c()));
                return;
            } else {
                drawable = imageView.getDrawable();
                str = this.f28073h.f365981g.f65299b;
            }
        }
        drawable.setTint(Color.parseColor(str));
    }

    /* renamed from: q */
    public final boolean m24241q(@NonNull Button button, @NonNull String str, @NonNull String str2) {
        return this.f28063A.contains(str) && button.getText().toString().startsWith(str2);
    }

    /* renamed from: a */
    public final void m24232a() throws JSONException {
        List<String> list;
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z14;
        List<String> list2 = this.f28079n;
        if (list2 == null || list2.isEmpty()) {
            JSONArray jSONArrayM278158a = C88412d.m278157d().m278158a();
            ArrayList arrayList = new ArrayList();
            for (int i14 = 0; i14 < jSONArrayM278158a.length(); i14++) {
                try {
                    arrayList.add(jSONArrayM278158a.getJSONObject(i14).optString("CustomGroupId", ""));
                } catch (JSONException e14) {
                    OTLogger.m55341a(6, "TVDataUtils", "addCategoriesToMapForClearFilter: " + e14);
                }
            }
            list = arrayList;
        } else {
            list = this.f28079n;
        }
        Context contextRequireContext = requireContext();
        new JSONObject();
        SharedPreferences sharedPreferences = contextRequireContext.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(contextRequireContext, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            sharedPreferencesC19595f = new SharedPreferencesC19595f(contextRequireContext, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z14 = true;
        } else {
            sharedPreferencesC19595f = null;
            z14 = false;
        }
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        new C19594e(contextRequireContext);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f28065C;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (String str : list) {
            String string = sharedPreferences.getString("OTT_INTERNAL_SDK_GROUP_MAP", "");
            JSONArray jSONArray = new JSONArray();
            if (!C19598b.m55455u(string)) {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    if (jSONObject.has(str)) {
                        jSONArray = new JSONArray(jSONObject.get(str).toString());
                    }
                } catch (JSONException e15) {
                    OTLogger.m55341a(6, "SdkListHelper", "Error while fetching Sdks by group : " + e15.getMessage());
                }
            }
            int purposeConsentLocal = oTPublishersHeadlessSDK.getPurposeConsentLocal(str);
            int length = jSONArray.length();
            if (length == 1) {
                int consentStatusForSDKId = oTPublishersHeadlessSDK.getConsentStatusForSDKId(jSONArray.optString(0));
                if (purposeConsentLocal != consentStatusForSDKId) {
                    oTPublishersHeadlessSDK.updatePurposeConsent(str, consentStatusForSDKId == 1, true);
                }
            } else {
                for (int i15 = 1; i15 < length; i15++) {
                    int consentStatusForSDKId2 = oTPublishersHeadlessSDK.getConsentStatusForSDKId(jSONArray.optString(i15 - 1));
                    int consentStatusForSDKId3 = oTPublishersHeadlessSDK.getConsentStatusForSDKId(jSONArray.optString(i15));
                    if (consentStatusForSDKId2 != consentStatusForSDKId3) {
                        break;
                    }
                    if (i15 == length - 1) {
                        oTPublishersHeadlessSDK.updatePurposeConsent(str, consentStatusForSDKId3 == 1, true);
                    }
                }
            }
        }
    }
}

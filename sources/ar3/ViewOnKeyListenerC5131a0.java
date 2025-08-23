package ar3;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19636h;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p330j.C35847d;
import yq3.C85958d0;
import yq3.C85975u;
import zq3.C88411c;
import zq3.C88412d;

/* renamed from: ar3.a0 */
/* loaded from: classes11.dex */
public class ViewOnKeyListenerC5131a0 extends Fragment implements C85975u.a, View.OnKeyListener, View.OnFocusChangeListener {

    /* renamed from: d */
    public TextView f27820d;

    /* renamed from: e */
    public Context f27821e;

    /* renamed from: f */
    public a f27822f;

    /* renamed from: g */
    public RecyclerView f27823g;

    /* renamed from: h */
    public C88411c f27824h;

    /* renamed from: i */
    public C88412d f27825i;

    /* renamed from: j */
    public Map<String, String> f27826j = new HashMap();

    /* renamed from: k */
    public Button f27827k;

    /* renamed from: l */
    public Button f27828l;

    /* renamed from: m */
    public C85975u f27829m;

    /* renamed from: ar3.a0$a */
    public interface a {
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f27821e = getActivity();
        this.f27824h = C88411c.m278137o();
        this.f27825i = C88412d.m278157d();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.f27821e;
        int i14 = C19617R.layout.ot_tv_purpose_filter;
        if (new C19598b().m55460E(context)) {
            layoutInflater = layoutInflater.cloneInContext(new C35847d(context, C19617R.style.Theme_AppCompat_Light_NoActionBar));
        }
        View viewInflate = layoutInflater.inflate(i14, viewGroup, false);
        this.f27820d = (TextView) viewInflate.findViewById(C19617R.id.ot_tv_filter_title);
        this.f27823g = (RecyclerView) viewInflate.findViewById(C19617R.id.ot_tv_filter_list);
        this.f27828l = (Button) viewInflate.findViewById(C19617R.id.ot_tv_filter_clear);
        this.f27827k = (Button) viewInflate.findViewById(C19617R.id.ot_tv_filter_apply);
        this.f27820d.requestFocus();
        this.f27827k.setOnKeyListener(this);
        this.f27828l.setOnKeyListener(this);
        this.f27827k.setOnFocusChangeListener(this);
        this.f27828l.setOnFocusChangeListener(this);
        String strM278152r = this.f27824h.m278152r();
        C19636h.m55589l(false, this.f27827k, this.f27824h.f365966k.f65424y);
        C19636h.m55589l(false, this.f27828l, this.f27824h.f365966k.f65424y);
        this.f27820d.setTextColor(Color.parseColor(strM278152r));
        try {
            this.f27828l.setText(this.f27825i.f365978d);
            this.f27827k.setText(this.f27825i.f365977c);
            JSONObject jSONObjectM278149m = this.f27824h.m278149m(this.f27821e);
            if (this.f27826j == null) {
                this.f27826j = new HashMap();
            }
            if (jSONObjectM278149m != null) {
                C19638j c19638j = new C19638j();
                JSONArray jSONArrayOptJSONArray = jSONObjectM278149m.optJSONArray("Groups");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                this.f27829m = new C85975u(c19638j.m55610j(jSONArrayOptJSONArray), this.f27824h.m278152r(), this.f27826j, this);
                this.f27823g.setLayoutManager(new LinearLayoutManager(this.f27821e));
                this.f27823g.setAdapter(this.f27829m);
            }
            return viewInflate;
        } catch (Exception e14) {
            OTLogger.m55341a(6, "TVVendorListFilter", "error while populating VL fields" + e14.getMessage());
            return viewInflate;
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z14) {
        if (view.getId() == C19617R.id.ot_tv_filter_clear) {
            C19636h.m55589l(z14, this.f27828l, this.f27824h.f365966k.f65424y);
        }
        if (view.getId() == C19617R.id.ot_tv_filter_apply) {
            C19636h.m55589l(z14, this.f27827k, this.f27824h.f365966k.f65424y);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i14, KeyEvent keyEvent) {
        if (view.getId() == C19617R.id.ot_tv_filter_clear && C19636h.m55580a(i14, keyEvent) == 21) {
            C85975u c85975u = this.f27829m;
            HashMap map = new HashMap();
            c85975u.getClass();
            c85975u.f354622g = new HashMap(map);
            this.f27829m.notifyDataSetChanged();
            this.f27826j = new HashMap();
        }
        if (view.getId() == C19617R.id.ot_tv_filter_apply && C19636h.m55580a(i14, keyEvent) == 21) {
            a aVar = this.f27822f;
            Map<String, String> map2 = this.f27826j;
            ViewOnKeyListenerC5139e0 viewOnKeyListenerC5139e0 = (ViewOnKeyListenerC5139e0) aVar;
            viewOnKeyListenerC5139e0.getClass();
            viewOnKeyListenerC5139e0.f27889q = !map2.isEmpty();
            viewOnKeyListenerC5139e0.f27888p = map2;
            C19648f c19648f = viewOnKeyListenerC5139e0.f27882j.f365981g;
            if (map2.isEmpty()) {
                viewOnKeyListenerC5139e0.f27870H.getDrawable().setTint(Color.parseColor(c19648f.f65299b));
            } else {
                viewOnKeyListenerC5139e0.f27870H.getDrawable().setTint(Color.parseColor(c19648f.mo55576c()));
            }
            viewOnKeyListenerC5139e0.f27891s.f354532h = !map2.isEmpty();
            C85958d0 c85958d0 = viewOnKeyListenerC5139e0.f27891s;
            c85958d0.f354533i = map2;
            c85958d0.m269934h();
            C85958d0 c85958d02 = viewOnKeyListenerC5139e0.f27891s;
            c85958d02.f354534j = 0;
            c85958d02.notifyDataSetChanged();
            try {
                viewOnKeyListenerC5139e0.m24151F();
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "TVVendorList", "error while setting first vendor detail,err " + e14.toString());
            }
        }
        if (i14 == 4 && keyEvent.getAction() == 1) {
            ((ViewOnKeyListenerC5139e0) this.f27822f).m24155a(23);
        }
        return false;
    }
}

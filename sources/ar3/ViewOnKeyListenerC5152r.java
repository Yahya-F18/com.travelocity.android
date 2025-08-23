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
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import p330j.C35847d;
import yq3.C85968n;
import yq3.C85971q;
import zq3.C88411c;
import zq3.C88412d;

/* renamed from: ar3.r */
/* loaded from: classes11.dex */
public class ViewOnKeyListenerC5152r extends Fragment implements C85968n.a, View.OnKeyListener, View.OnFocusChangeListener {

    /* renamed from: d */
    public TextView f28052d;

    /* renamed from: e */
    public Context f28053e;

    /* renamed from: f */
    public a f28054f;

    /* renamed from: g */
    public RecyclerView f28055g;

    /* renamed from: h */
    public C88411c f28056h;

    /* renamed from: i */
    public C88412d f28057i;

    /* renamed from: j */
    public List<String> f28058j = new ArrayList();

    /* renamed from: k */
    public Button f28059k;

    /* renamed from: l */
    public Button f28060l;

    /* renamed from: m */
    public C85968n f28061m;

    /* renamed from: ar3.r$a */
    public interface a {
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f28053e = getActivity();
        this.f28056h = C88411c.m278137o();
        this.f28057i = C88412d.m278157d();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.f28053e;
        int i14 = C19617R.layout.ot_tv_purpose_filter;
        if (new C19598b().m55460E(context)) {
            layoutInflater = layoutInflater.cloneInContext(new C35847d(context, C19617R.style.Theme_AppCompat_Light_NoActionBar));
        }
        View viewInflate = layoutInflater.inflate(i14, viewGroup, false);
        this.f28052d = (TextView) viewInflate.findViewById(C19617R.id.ot_tv_filter_title);
        this.f28055g = (RecyclerView) viewInflate.findViewById(C19617R.id.ot_tv_filter_list);
        this.f28060l = (Button) viewInflate.findViewById(C19617R.id.ot_tv_filter_clear);
        this.f28059k = (Button) viewInflate.findViewById(C19617R.id.ot_tv_filter_apply);
        this.f28052d.requestFocus();
        this.f28059k.setOnKeyListener(this);
        this.f28060l.setOnKeyListener(this);
        this.f28059k.setOnFocusChangeListener(this);
        this.f28060l.setOnFocusChangeListener(this);
        String strM278152r = this.f28056h.m278152r();
        C19636h.m55589l(false, this.f28059k, this.f28056h.f365966k.f65424y);
        C19636h.m55589l(false, this.f28060l, this.f28056h.f365966k.f65424y);
        this.f28052d.setText("Filter SDK List");
        this.f28052d.setTextColor(Color.parseColor(strM278152r));
        try {
            this.f28060l.setText(this.f28057i.f365978d);
            this.f28059k.setText(this.f28057i.f365977c);
            if (this.f28058j == null) {
                this.f28058j = new ArrayList();
            }
            this.f28061m = new C85968n(this.f28057i.m278158a(), this.f28056h.m278152r(), this.f28058j, this);
            this.f28055g.setLayoutManager(new LinearLayoutManager(this.f28053e));
            this.f28055g.setAdapter(this.f28061m);
            return viewInflate;
        } catch (Exception e14) {
            OTLogger.m55341a(6, "TVVendorListFilter", "error while populating SDK List fields" + e14.getMessage());
            return viewInflate;
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z14) {
        if (view.getId() == C19617R.id.ot_tv_filter_clear) {
            C19636h.m55589l(z14, this.f28060l, this.f28056h.f365966k.f65424y);
        }
        if (view.getId() == C19617R.id.ot_tv_filter_apply) {
            C19636h.m55589l(z14, this.f28059k, this.f28056h.f365966k.f65424y);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i14, KeyEvent keyEvent) {
        if (view.getId() == C19617R.id.ot_tv_filter_clear && C19636h.m55580a(i14, keyEvent) == 21) {
            this.f28061m.f354586g = new ArrayList();
            this.f28061m.notifyDataSetChanged();
            this.f28058j = new ArrayList();
        }
        if (view.getId() == C19617R.id.ot_tv_filter_apply && C19636h.m55580a(i14, keyEvent) == 21) {
            a aVar = this.f28054f;
            List<String> list = this.f28058j;
            ViewOnKeyListenerC5154t viewOnKeyListenerC5154t = (ViewOnKeyListenerC5154t) aVar;
            viewOnKeyListenerC5154t.f28079n = list;
            C19648f c19648f = viewOnKeyListenerC5154t.f28073h.f365981g;
            if (list.isEmpty()) {
                viewOnKeyListenerC5154t.f28091z.getDrawable().setTint(Color.parseColor(c19648f.f65299b));
            } else {
                viewOnKeyListenerC5154t.f28091z.getDrawable().setTint(Color.parseColor(c19648f.mo55576c()));
            }
            C85971q c85971q = viewOnKeyListenerC5154t.f28080o;
            c85971q.f354603g = list;
            List<JSONObject> listM269956c = c85971q.m269956c();
            C85971q c85971q2 = viewOnKeyListenerC5154t.f28080o;
            c85971q2.f354604h = 0;
            c85971q2.notifyDataSetChanged();
            viewOnKeyListenerC5154t.m24237m(listM269956c);
        }
        if (i14 == 4 && keyEvent.getAction() == 1) {
            ((ViewOnKeyListenerC5154t) this.f28054f).m24233a(23);
        }
        return false;
    }
}

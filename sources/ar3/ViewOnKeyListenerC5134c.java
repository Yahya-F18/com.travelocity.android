package ar3;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.widget.C3772c;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Event.C19541a;
import com.onetrust.otpublishers.headless.Internal.Event.C19542b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19636h;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import org.json.JSONObject;
import p330j.C35847d;
import zq3.C88411c;
import zq3.C88413e;

/* renamed from: ar3.c */
/* loaded from: classes11.dex */
public class ViewOnKeyListenerC5134c extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener {

    /* renamed from: d */
    public TextView f27832d;

    /* renamed from: e */
    public TextView f27833e;

    /* renamed from: f */
    public TextView f27834f;

    /* renamed from: g */
    public RelativeLayout f27835g;

    /* renamed from: h */
    public CardView f27836h;

    /* renamed from: i */
    public LinearLayout f27837i;

    /* renamed from: j */
    public LinearLayout f27838j;

    /* renamed from: k */
    public Context f27839k;

    /* renamed from: l */
    public OTPublishersHeadlessSDK f27840l;

    /* renamed from: m */
    public JSONObject f27841m;

    /* renamed from: n */
    public a f27842n;

    /* renamed from: o */
    public C88411c f27843o;

    /* renamed from: p */
    public CheckBox f27844p;

    /* renamed from: q */
    public C19541a f27845q;

    /* renamed from: r */
    public boolean f27846r = true;

    /* renamed from: s */
    public ScrollView f27847s;

    /* renamed from: t */
    public String f27848t;

    /* renamed from: u */
    public C88413e f27849u;

    /* renamed from: ar3.c$a */
    public interface a {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m24137e(CompoundButton compoundButton, boolean z14) {
        String strTrim = this.f27841m.optString("id").trim();
        this.f27840l.updateVendorConsent(OTVendorListMode.GOOGLE, strTrim, z14);
        if (this.f27846r) {
            C19542b c19542b = new C19542b(15);
            c19542b.f64777b = strTrim;
            c19542b.f64778c = z14 ? 1 : 0;
            C19541a c19541a = this.f27845q;
            if (c19541a != null) {
                c19541a.m55080a(c19542b);
            } else {
                OTLogger.m55341a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
        }
        ((ViewOnKeyListenerC5139e0) this.f27842n).getClass();
    }

    /* renamed from: a */
    public void m24138a() {
        TextView textView = this.f27833e;
        if (textView != null && !C19598b.m55455u(textView.getText().toString())) {
            this.f27833e.requestFocus();
            return;
        }
        CardView cardView = this.f27836h;
        if (cardView != null) {
            cardView.requestFocus();
        }
    }

    /* renamed from: d */
    public final void m24139d(@NonNull View view) {
        this.f27832d = (TextView) view.findViewById(C19617R.id.vendor_name_tv);
        this.f27833e = (TextView) view.findViewById(C19617R.id.vendors_privacy_notice_tv);
        this.f27835g = (RelativeLayout) view.findViewById(C19617R.id.vd_linearLyt_tv);
        this.f27836h = (CardView) view.findViewById(C19617R.id.tv_vd_card_consent);
        this.f27837i = (LinearLayout) view.findViewById(C19617R.id.vd_consent_lyt);
        this.f27838j = (LinearLayout) view.findViewById(C19617R.id.vd_li_lyt);
        this.f27834f = (TextView) view.findViewById(C19617R.id.vd_consent_label_tv);
        this.f27844p = (CheckBox) view.findViewById(C19617R.id.tv_vd_consent_cb);
        this.f27847s = (ScrollView) view.findViewById(C19617R.id.bg_main);
        this.f27844p.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ar3.b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
                this.f27830a.m24137e(compoundButton, z14);
            }
        });
        this.f27836h.setOnKeyListener(this);
        this.f27836h.setOnFocusChangeListener(this);
        this.f27833e.setOnKeyListener(this);
        this.f27833e.setOnFocusChangeListener(this);
    }

    /* renamed from: f */
    public final void m24140f(String str, String str2) {
        C3772c.m16594d(this.f27844p, new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{Color.parseColor(str), Color.parseColor(str)}));
        this.f27834f.setTextColor(Color.parseColor(str));
        this.f27837i.setBackgroundColor(Color.parseColor(str2));
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f27839k = getContext();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.f27839k;
        int i14 = C19617R.layout.ot_vendor_details_tv_fragment;
        if (new C19598b().m55460E(context)) {
            layoutInflater = layoutInflater.cloneInContext(new C35847d(context, C19617R.style.Theme_AppCompat_Light_NoActionBar));
        }
        View viewInflate = layoutInflater.inflate(i14, viewGroup, false);
        this.f27849u = C88413e.m278164b();
        m24139d(viewInflate);
        this.f27838j.setVisibility(8);
        this.f27849u.m278165c(this.f27841m, OTVendorListMode.GOOGLE);
        this.f27843o = C88411c.m278137o();
        this.f27847s.setSmoothScrollingEnabled(true);
        this.f27832d.setText(this.f27849u.f365989c);
        this.f27833e.setText(this.f27849u.f365992f);
        this.f27834f.setText(this.f27843o.m278142c(false));
        this.f27836h.setVisibility(0);
        this.f27846r = false;
        this.f27844p.setChecked(this.f27841m.optInt(OTVendorUtils.CONSENT_TYPE) == 1);
        this.f27848t = new C19636h().m55590c(this.f27843o.m278148k());
        String strM278152r = this.f27843o.m278152r();
        this.f27832d.setTextColor(Color.parseColor(strM278152r));
        this.f27833e.setTextColor(Color.parseColor(strM278152r));
        this.f27835g.setBackgroundColor(Color.parseColor(this.f27843o.m278148k()));
        this.f27836h.setCardElevation(1.0f);
        m24140f(strM278152r, this.f27848t);
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z14) {
        TextView textView;
        String strM278152r;
        CardView cardView;
        float f14;
        if (view.getId() == C19617R.id.tv_vd_card_consent) {
            if (z14) {
                C19648f c19648f = this.f27843o.f365966k.f65424y;
                m24140f(c19648f.f65307j, c19648f.f65306i);
                cardView = this.f27836h;
                f14 = 6.0f;
            } else {
                m24140f(this.f27843o.m278152r(), this.f27848t);
                cardView = this.f27836h;
                f14 = 1.0f;
            }
            cardView.setCardElevation(f14);
        }
        if (view.getId() == C19617R.id.vendors_privacy_notice_tv) {
            if (z14) {
                this.f27833e.setBackgroundColor(Color.parseColor(this.f27843o.f365966k.f65424y.f65306i));
                textView = this.f27833e;
                strM278152r = this.f27843o.f365966k.f65424y.f65307j;
            } else {
                this.f27833e.setBackgroundColor(Color.parseColor(this.f27848t));
                textView = this.f27833e;
                strM278152r = this.f27843o.m278152r();
            }
            textView.setTextColor(Color.parseColor(strM278152r));
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i14, KeyEvent keyEvent) {
        if (view.getId() == C19617R.id.tv_vd_card_consent && C19636h.m55580a(i14, keyEvent) == 21) {
            this.f27846r = true;
            this.f27844p.setChecked(!r0.isChecked());
        }
        if (view.getId() == C19617R.id.vendors_privacy_notice_tv && C19636h.m55580a(i14, keyEvent) == 21) {
            C19636h c19636h = new C19636h();
            FragmentActivity activity = getActivity();
            C88413e c88413e = this.f27849u;
            c19636h.m55591d(activity, c88413e.f365990d, c88413e.f365992f, this.f27843o.f365966k.f65424y);
        }
        if (i14 == 4 && keyEvent.getAction() == 1) {
            ((ViewOnKeyListenerC5139e0) this.f27842n).m24155a(23);
        }
        if (C19636h.m55580a(i14, keyEvent) != 24) {
            return false;
        }
        ((ViewOnKeyListenerC5139e0) this.f27842n).m24155a(24);
        return true;
    }
}

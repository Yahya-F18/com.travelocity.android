package ar3;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.widget.C3772c;
import androidx.fragment.app.Fragment;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Event.C19541a;
import com.onetrust.otpublishers.headless.Internal.Event.C19542b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19636h;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import org.json.JSONObject;
import zq3.C88411c;

/* renamed from: ar3.q */
/* loaded from: classes11.dex */
public class ViewOnKeyListenerC5151q extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener {

    /* renamed from: d */
    public TextView f28030d;

    /* renamed from: e */
    public TextView f28031e;

    /* renamed from: f */
    public TextView f28032f;

    /* renamed from: g */
    public TextView f28033g;

    /* renamed from: h */
    public TextView f28034h;

    /* renamed from: i */
    public RelativeLayout f28035i;

    /* renamed from: j */
    public CardView f28036j;

    /* renamed from: k */
    public CardView f28037k;

    /* renamed from: l */
    public LinearLayout f28038l;

    /* renamed from: m */
    public LinearLayout f28039m;

    /* renamed from: n */
    public Context f28040n;

    /* renamed from: o */
    public JSONObject f28041o;

    /* renamed from: p */
    public CheckBox f28042p;

    /* renamed from: q */
    public CheckBox f28043q;

    /* renamed from: r */
    public CheckBox f28044r;

    /* renamed from: s */
    public a f28045s;

    /* renamed from: t */
    public C88411c f28046t;

    /* renamed from: u */
    public ScrollView f28047u;

    /* renamed from: v */
    public String f28048v;

    /* renamed from: w */
    public String f28049w;

    /* renamed from: x */
    public C19541a f28050x;

    /* renamed from: y */
    public OTPublishersHeadlessSDK f28051y;

    /* renamed from: ar3.q$a */
    public interface a {
    }

    /* renamed from: a */
    public void m24225a() {
        View view;
        if (this.f28036j.getVisibility() == 0) {
            view = this.f28036j;
        } else {
            this.f28033g.setFocusableInTouchMode(true);
            if (C19598b.m55455u(this.f28033g.getText().toString())) {
                return;
            } else {
                view = this.f28033g;
            }
        }
        view.requestFocus();
    }

    /* renamed from: c */
    public final void m24226c(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        C3772c.m16594d(this.f28042p, new ColorStateList(iArr, iArr2));
        C3772c.m16594d(this.f28043q, new ColorStateList(iArr, iArr2));
        this.f28031e.setTextColor(Color.parseColor(str));
        this.f28034h.setTextColor(Color.parseColor(str));
        this.f28038l.setBackgroundColor(Color.parseColor(str2));
    }

    /* renamed from: d */
    public final void m24227d(boolean z14) {
        this.f28051y.updateSDKConsentStatus(this.f28049w, z14);
        String str = this.f28049w;
        C19542b c19542b = new C19542b(24);
        c19542b.f64777b = str;
        c19542b.f64778c = z14 ? 1 : 0;
        C19541a c19541a = this.f28050x;
        if (c19541a != null) {
            c19541a.m55080a(c19542b);
        } else {
            OTLogger.m55341a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    /* renamed from: e */
    public final void m24228e(String str, String str2) {
        C3772c.m16594d(this.f28044r, new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{Color.parseColor(str), Color.parseColor(str)}));
        this.f28032f.setTextColor(Color.parseColor(str));
        this.f28034h.setTextColor(Color.parseColor(str));
        this.f28039m.setBackgroundColor(Color.parseColor(str2));
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f28040n = getContext();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x01c7  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onCreateView(@androidx.annotation.NonNull android.view.LayoutInflater r13, android.view.ViewGroup r14, android.os.Bundle r15) {
        /*
            Method dump skipped, instructions count: 820
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ar3.ViewOnKeyListenerC5151q.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z14) {
        if (view.getId() == C19617R.id.tv_sdk_card_consent) {
            if (z14) {
                C19648f c19648f = this.f28046t.f365966k.f65424y;
                m24226c(c19648f.f65307j, c19648f.f65306i);
                this.f28036j.setCardElevation(6.0f);
            } else {
                m24226c(this.f28046t.m278152r(), this.f28048v);
                this.f28036j.setCardElevation(1.0f);
            }
        }
        if (view.getId() == C19617R.id.tv_sdk_card_off) {
            if (!z14) {
                m24228e(this.f28046t.m278152r(), this.f28048v);
                this.f28037k.setCardElevation(1.0f);
            } else {
                C19648f c19648f2 = this.f28046t.f365966k.f65424y;
                m24228e(c19648f2.f65307j, c19648f2.f65306i);
                this.f28037k.setCardElevation(6.0f);
            }
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i14, KeyEvent keyEvent) {
        if (i14 == 4 && keyEvent.getAction() == 1) {
            ((ViewOnKeyListenerC5154t) this.f28045s).m24233a(23);
        }
        if (C19636h.m55580a(i14, keyEvent) == 24) {
            ((ViewOnKeyListenerC5154t) this.f28045s).m24233a(24);
        }
        if (this.f28046t.m278154t()) {
            if (view.getId() == C19617R.id.tv_sdk_card_consent && C19636h.m55580a(i14, keyEvent) == 21) {
                boolean z14 = !this.f28042p.isChecked();
                this.f28042p.setChecked(z14);
                m24227d(z14);
            }
        } else if (view.getId() == C19617R.id.tv_sdk_card_consent && C19636h.m55580a(i14, keyEvent) == 21) {
            if (!this.f28043q.isChecked()) {
                m24227d(true);
                this.f28043q.setChecked(true);
                this.f28044r.setChecked(false);
            }
        } else if (view.getId() == C19617R.id.tv_sdk_card_off && C19636h.m55580a(i14, keyEvent) == 21 && !this.f28044r.isChecked()) {
            m24227d(false);
            this.f28043q.setChecked(false);
            this.f28044r.setChecked(true);
        }
        return false;
    }
}

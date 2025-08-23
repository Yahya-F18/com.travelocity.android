package ar3;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Event.C19542b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19636h;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import zq3.C88409a;

/* renamed from: ar3.a */
/* loaded from: classes11.dex */
public class ViewOnKeyListenerC5130a extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener {

    /* renamed from: A */
    public LinearLayout f27794A;

    /* renamed from: B */
    public TextView f27795B;

    /* renamed from: C */
    public OTConfiguration f27796C;

    /* renamed from: d */
    public TextView f27797d;

    /* renamed from: e */
    public TextView f27798e;

    /* renamed from: f */
    public Button f27799f;

    /* renamed from: g */
    public Button f27800g;

    /* renamed from: h */
    public Button f27801h;

    /* renamed from: i */
    public Context f27802i;

    /* renamed from: j */
    public C88409a f27803j;

    /* renamed from: k */
    public a f27804k;

    /* renamed from: l */
    public LinearLayout f27805l;

    /* renamed from: m */
    public LinearLayout f27806m;

    /* renamed from: n */
    public LinearLayout f27807n;

    /* renamed from: o */
    public TextView f27808o;

    /* renamed from: p */
    public TextView f27809p;

    /* renamed from: q */
    public View f27810q;

    /* renamed from: r */
    public ImageView f27811r;

    /* renamed from: s */
    public ImageView f27812s;

    /* renamed from: t */
    public TextView f27813t;

    /* renamed from: u */
    public TextView f27814u;

    /* renamed from: v */
    public TextView f27815v;

    /* renamed from: w */
    public Button f27816w;

    /* renamed from: x */
    public Button f27817x;

    /* renamed from: y */
    public int f27818y;

    /* renamed from: z */
    public ImageView f27819z;

    /* renamed from: ar3.a$a */
    public interface a {
    }

    /* renamed from: c */
    public final void m24132c(@NonNull TextView textView, @NonNull C19643c c19643c) {
        C19638j c19638j = new C19638j();
        textView.setVisibility(0);
        textView.setTextColor(Color.parseColor(c19643c.f65262c));
        String str = c19643c.f65264e;
        if (str != null) {
            c19638j.m55611l(this.f27802i, textView, str);
        }
    }

    /* renamed from: d */
    public final void m24133d(@NonNull C19643c c19643c, @NonNull TextView textView) {
        textView.setVisibility(c19643c.f65265f);
        textView.setTextColor(Color.parseColor(c19643c.f65262c));
        new C19638j().m55611l(this.f27802i, textView, c19643c.f65264e);
    }

    /* renamed from: e */
    public final void m24134e(String str, @NonNull Button button) {
        if (str != null && !C19598b.m55455u(str)) {
            button.setTextColor(Color.parseColor(str));
        }
        button.setPaintFlags(button.getPaintFlags() | 8);
        button.getBackground().setTint(Color.parseColor(this.f27803j.m278124a()));
        button.setElevation(0.0f);
    }

    /* renamed from: f */
    public final void m24135f(boolean z14, C19648f c19648f) {
        GradientDrawable gradientDrawableM55581b = C19636h.m55581b(z14, c19648f.f65308k, c19648f.f65306i, this.f27803j.m278124a(), this.f27803j.f365930f.f65359e.f65262c, this.f27811r);
        if (!z14) {
            this.f27811r.getBackground().setTint(Color.parseColor(this.f27803j.f365930f.f65359e.f65262c));
            this.f27811r.getDrawable().setTint(Color.parseColor(this.f27803j.m278124a()));
        } else if (!C19598b.m55455u(c19648f.f65306i) && !C19598b.m55455u(c19648f.f65307j)) {
            this.f27811r.getBackground().setTint(Color.parseColor(c19648f.f65306i));
            this.f27811r.getDrawable().setTint(Color.parseColor(c19648f.f65307j));
        }
        if (C19598b.m55455u(c19648f.f65301d)) {
            return;
        }
        this.f27811r.setBackground(gradientDrawableM55581b);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        this.f27802i = getActivity();
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x02fd  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onCreateView(@androidx.annotation.NonNull android.view.LayoutInflater r18, android.view.ViewGroup r19, android.os.Bundle r20) {
        /*
            Method dump skipped, instructions count: 1225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ar3.ViewOnKeyListenerC5130a.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z14) {
        if (view.getId() == C19617R.id.btn_accept_TV) {
            C19636h.m55589l(z14, this.f27799f, this.f27803j.f365930f.f65363i);
        }
        if (view.getId() == C19617R.id.btn_reject_TV) {
            C19636h.m55589l(z14, this.f27800g, this.f27803j.f365930f.f65364j);
        }
        if (view.getId() == C19617R.id.btn_mp_TV) {
            C19636h.m55589l(z14, this.f27801h, this.f27803j.f365930f.f65365k);
        }
        if (view.getId() == C19617R.id.btn_VL_link_TV) {
            C19636h.m55589l(z14, this.f27816w, this.f27803j.f365931g);
        }
        if (view.getId() == C19617R.id.tv_close_banner_text) {
            C19648f c19648f = this.f27803j.f365929e.f65227p;
            if (C19573z.m55339y(c19648f.f65305h, false)) {
                C19636h.m55589l(z14, this.f27817x, c19648f);
            } else {
                Button button = this.f27817x;
                String strMo55576c = this.f27803j.f365929e.mo55576c();
                if (z14) {
                    C19636h.m55589l(true, button, c19648f);
                    button.setPaintFlags(button.getPaintFlags() & (-9));
                } else {
                    m24134e(strMo55576c, button);
                }
            }
        }
        if (view.getId() == C19617R.id.tv_close_banner) {
            m24135f(z14, this.f27803j.f365930f.f65363i);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i14, KeyEvent keyEvent) {
        if (view.getId() == C19617R.id.btn_accept_TV && C19636h.m55580a(i14, keyEvent) == 21) {
            ((C5144j) this.f27804k).m24188a(11);
        }
        if (view.getId() == C19617R.id.btn_reject_TV && C19636h.m55580a(i14, keyEvent) == 21) {
            ((C5144j) this.f27804k).m24188a(12);
        }
        if (view.getId() == C19617R.id.btn_mp_TV && C19636h.m55580a(i14, keyEvent) == 21) {
            C5144j c5144j = (C5144j) this.f27804k;
            c5144j.getClass();
            OTUIDisplayReason oTUIDisplayReason = new OTUIDisplayReason(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReason.getResponseMessage(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED));
            C19542b c19542b = new C19542b(5);
            c19542b.f64781f = oTUIDisplayReason;
            c5144j.f27965k.m55617v(c19542b, c5144j.f27963i);
            c5144j.m24197t();
            c5144j.m24195r(1);
        }
        if (view.getId() == C19617R.id.tv_close_banner && C19636h.m55580a(i14, keyEvent) == 21) {
            ((C5144j) this.f27804k).m24188a(13);
        }
        if (view.getId() == C19617R.id.tv_close_banner_text && C19636h.m55580a(i14, keyEvent) == 21) {
            ((C5144j) this.f27804k).m24188a(16);
        }
        if (view.getId() != C19617R.id.btn_VL_link_TV || C19636h.m55580a(i14, keyEvent) != 21) {
            return false;
        }
        ((C5144j) this.f27804k).m24188a(15);
        return false;
    }
}

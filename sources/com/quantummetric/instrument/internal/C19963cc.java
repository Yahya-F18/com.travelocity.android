package com.quantummetric.instrument.internal;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* renamed from: com.quantummetric.instrument.internal.cc */
/* loaded from: classes11.dex */
public class C19963cc extends AbstractC19924at {

    /* renamed from: B */
    protected final C19997di f67119B;

    /* renamed from: C */
    protected final C20005dq f67120C;

    /* renamed from: D */
    protected final C19955bw f67121D;

    /* renamed from: E */
    public WeakReference<View> f67122E;

    /* renamed from: H */
    public C20015e f67125H;

    /* renamed from: G */
    public int f67124G = -1;

    /* renamed from: F */
    public WeakReference<Drawable> f67123F = new WeakReference<>(null);

    public C19963cc(View view) {
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        this.f67119B = c19985cyM56806a.m56831q();
        this.f67120C = c19985cyM56806a.m56834t();
        this.f67121D = c19985cyM56806a.m56839y();
        mo56349a(view);
        if (C19994df.f67404l) {
            this.f67125H = C20015e.m57171a(view);
        }
    }

    /* renamed from: d */
    public static C19963cc m56597d(View view) {
        return view instanceof ImageView ? new C19953bu(view) : view instanceof TextView ? new C19962cb(view) : C20029j.m57328a(view) ? new C19957by(view) : C19941bi.m56493a(view) ? new C19958bz(view) : C20029j.m57338c(view) ? new C19961ca(view) : view instanceof WebView ? new C19964cd(view) : C19934bb.m56473a(view) ? new C19952bt(view) : view instanceof ProgressBar ? new C19954bv(view) : C20029j.m57350g(view) ? new C19956bx(view) : new C19963cc(view);
    }

    @Override // com.quantummetric.instrument.internal.AbstractC19924at
    /* renamed from: a */
    public void mo56349a(Object obj) {
        if (obj instanceof View) {
            View view = (View) obj;
            this.f67122E = new WeakReference<>(view);
            this.f66798a = view.getVisibility() != 0;
            this.f66805h = view.getAlpha();
            this.f66806i = view.getTranslationX();
            float translationY = view.getTranslationY();
            this.f66807j = translationY;
            if (!C19915ak.f66583a || this.f66805h != 0.0f) {
                if (!C19915ak.f66584b) {
                    return;
                }
                if (this.f66806i == 0.0f && translationY == 0.0f) {
                    return;
                }
            }
            C19915ak.m56228a(this);
        }
    }

    @Override // com.quantummetric.instrument.internal.AbstractC19924at
    /* renamed from: a_ */
    public final String mo56350a_() {
        return C20020ed.m57195a(this.f67122E.get());
    }

    /* renamed from: c_ */
    public boolean mo56551c_() {
        return this.f67123F.get() != null;
    }

    /* renamed from: e */
    public final boolean m56598e(View view) {
        int[] iArr = {0, 0};
        view.getLocationOnScreen(iArr);
        return (((float) iArr[0]) == this.f66808k && ((float) iArr[1]) == this.f66809l) ? false : true;
    }

    /* renamed from: a_ */
    public boolean mo56549a_(View view) {
        return (this.f66798a == (view.getVisibility() != 0) && this.f66805h == view.getAlpha() && this.f66806i == view.getTranslationX() && this.f66807j == view.getTranslationY()) ? false : true;
    }
}

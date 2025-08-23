package androidx.media3.p022ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import androidx.media3.common.util.C4197k0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p261g5.C28880a;

/* loaded from: classes12.dex */
public final class SubtitleView extends FrameLayout {

    /* renamed from: d */
    public List<C28880a> f25342d;

    /* renamed from: e */
    public C4555a f25343e;

    /* renamed from: f */
    public int f25344f;

    /* renamed from: g */
    public float f25345g;

    /* renamed from: h */
    public float f25346h;

    /* renamed from: i */
    public boolean f25347i;

    /* renamed from: j */
    public boolean f25348j;

    /* renamed from: k */
    public int f25349k;

    /* renamed from: l */
    public InterfaceC4549a f25350l;

    /* renamed from: m */
    public View f25351m;

    /* renamed from: androidx.media3.ui.SubtitleView$a */
    public interface InterfaceC4549a {
        /* renamed from: a */
        void mo21672a(List<C28880a> list, C4555a c4555a, float f14, int i14, float f15);
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25342d = Collections.EMPTY_LIST;
        this.f25343e = C4555a.f25377g;
        this.f25344f = 0;
        this.f25345g = 0.0533f;
        this.f25346h = 0.08f;
        this.f25347i = true;
        this.f25348j = true;
        CanvasSubtitleOutput canvasSubtitleOutput = new CanvasSubtitleOutput(context);
        this.f25350l = canvasSubtitleOutput;
        this.f25351m = canvasSubtitleOutput;
        addView(canvasSubtitleOutput);
        this.f25349k = 1;
    }

    private List<C28880a> getCuesWithStylingPreferencesApplied() {
        if (this.f25347i && this.f25348j) {
            return this.f25342d;
        }
        ArrayList arrayList = new ArrayList(this.f25342d.size());
        for (int i14 = 0; i14 < this.f25342d.size(); i14++) {
            arrayList.add(m21859a(this.f25342d.get(i14)));
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (C4197k0.f23020a < 19 || isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private C4555a getUserCaptionStyle() {
        if (C4197k0.f23020a < 19 || isInEditMode()) {
            return C4555a.f25377g;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        return (captioningManager == null || !captioningManager.isEnabled()) ? C4555a.f25377g : C4555a.m21884a(captioningManager.getUserStyle());
    }

    private <T extends View & InterfaceC4549a> void setView(T t14) {
        removeView(this.f25351m);
        View view = this.f25351m;
        if (view instanceof WebViewSubtitleOutput) {
            ((WebViewSubtitleOutput) view).m21882g();
        }
        this.f25351m = t14;
        this.f25350l = t14;
        addView(t14);
    }

    /* renamed from: a */
    public final C28880a m21859a(C28880a c28880a) {
        C28880a.b bVarM86014a = c28880a.m86014a();
        if (!this.f25347i) {
            C4574j0.m21976c(bVarM86014a);
        } else if (!this.f25348j) {
            C4574j0.m21977d(bVarM86014a);
        }
        return bVarM86014a.m86017a();
    }

    /* renamed from: b */
    public void m21860b(float f14, boolean z14) {
        m21861c(z14 ? 1 : 0, f14);
    }

    /* renamed from: c */
    public final void m21861c(int i14, float f14) {
        this.f25344f = i14;
        this.f25345g = f14;
        m21864f();
    }

    /* renamed from: d */
    public void m21862d() {
        setStyle(getUserCaptionStyle());
    }

    /* renamed from: e */
    public void m21863e() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    /* renamed from: f */
    public final void m21864f() {
        this.f25350l.mo21672a(getCuesWithStylingPreferencesApplied(), this.f25343e, this.f25345g, this.f25344f, this.f25346h);
    }

    public void setApplyEmbeddedFontSizes(boolean z14) {
        this.f25348j = z14;
        m21864f();
    }

    public void setApplyEmbeddedStyles(boolean z14) {
        this.f25347i = z14;
        m21864f();
    }

    public void setBottomPaddingFraction(float f14) {
        this.f25346h = f14;
        m21864f();
    }

    public void setCues(List<C28880a> list) {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        this.f25342d = list;
        m21864f();
    }

    public void setFractionalTextSize(float f14) {
        m21860b(f14, false);
    }

    public void setStyle(C4555a c4555a) {
        this.f25343e = c4555a;
        m21864f();
    }

    public void setViewType(int i14) {
        if (this.f25349k == i14) {
            return;
        }
        if (i14 == 1) {
            setView(new CanvasSubtitleOutput(getContext()));
        } else {
            if (i14 != 2) {
                throw new IllegalArgumentException();
            }
            setView(new WebViewSubtitleOutput(getContext()));
        }
        this.f25349k = i14;
    }
}

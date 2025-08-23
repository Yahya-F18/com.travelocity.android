package com.google.android.material.chip;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import com.expedia.bookings.data.SuggestionResultType;
import com.google.android.material.C18818R;
import com.google.android.material.internal.C18973k;
import com.google.android.material.internal.C18975m;
import com.google.android.material.internal.C18977o;
import com.google.android.material.shape.MaterialShapeDrawable;
import hl3.C32376h;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import jl3.C37113a;
import nl3.C55414a;
import p052c3.C7441b;
import p167d3.C21209a;
import p273h.C31123a;
import p369k3.C38632a;
import pl3.C60556a;
import vl3.C78028c;
import vl3.C78029d;
import wl3.C80033a;

/* loaded from: classes10.dex */
public class ChipDrawable extends MaterialShapeDrawable implements Drawable.Callback, C18973k.b {

    /* renamed from: f1 */
    public static final int[] f61851f1 = {R.attr.state_enabled};

    /* renamed from: g1 */
    public static final ShapeDrawable f61852g1 = new ShapeDrawable(new OvalShape());

    /* renamed from: A0 */
    public float f61853A0;

    /* renamed from: B */
    public ColorStateList f61854B;

    /* renamed from: B0 */
    public float f61855B0;

    /* renamed from: C */
    public ColorStateList f61856C;

    /* renamed from: C0 */
    @NonNull
    public final Context f61857C0;

    /* renamed from: D */
    public float f61858D;

    /* renamed from: D0 */
    public final Paint f61859D0;

    /* renamed from: E */
    public float f61860E;

    /* renamed from: E0 */
    public final Paint f61861E0;

    /* renamed from: F */
    public ColorStateList f61862F;

    /* renamed from: F0 */
    public final Paint.FontMetrics f61863F0;

    /* renamed from: G */
    public float f61864G;

    /* renamed from: G0 */
    public final RectF f61865G0;

    /* renamed from: H */
    public ColorStateList f61866H;

    /* renamed from: H0 */
    public final PointF f61867H0;

    /* renamed from: I */
    public CharSequence f61868I;

    /* renamed from: I0 */
    public final Path f61869I0;

    /* renamed from: J */
    public boolean f61870J;

    /* renamed from: J0 */
    @NonNull
    public final C18973k f61871J0;

    /* renamed from: K */
    public Drawable f61872K;

    /* renamed from: K0 */
    public int f61873K0;

    /* renamed from: L */
    public ColorStateList f61874L;

    /* renamed from: L0 */
    public int f61875L0;

    /* renamed from: M */
    public float f61876M;

    /* renamed from: M0 */
    public int f61877M0;

    /* renamed from: N */
    public boolean f61878N;

    /* renamed from: N0 */
    public int f61879N0;

    /* renamed from: O */
    public boolean f61880O;

    /* renamed from: O0 */
    public int f61881O0;

    /* renamed from: P */
    public Drawable f61882P;

    /* renamed from: P0 */
    public int f61883P0;

    /* renamed from: Q */
    public Drawable f61884Q;

    /* renamed from: Q0 */
    public boolean f61885Q0;

    /* renamed from: R */
    public ColorStateList f61886R;

    /* renamed from: R0 */
    public int f61887R0;

    /* renamed from: S */
    public float f61888S;

    /* renamed from: S0 */
    public int f61889S0;

    /* renamed from: T */
    public CharSequence f61890T;

    /* renamed from: T0 */
    public ColorFilter f61891T0;

    /* renamed from: U */
    public boolean f61892U;

    /* renamed from: U0 */
    public PorterDuffColorFilter f61893U0;

    /* renamed from: V */
    public boolean f61894V;

    /* renamed from: V0 */
    public ColorStateList f61895V0;

    /* renamed from: W */
    public Drawable f61896W;

    /* renamed from: W0 */
    public PorterDuff.Mode f61897W0;

    /* renamed from: X */
    public ColorStateList f61898X;

    /* renamed from: X0 */
    public int[] f61899X0;

    /* renamed from: Y */
    public C32376h f61900Y;

    /* renamed from: Y0 */
    public boolean f61901Y0;

    /* renamed from: Z */
    public C32376h f61902Z;

    /* renamed from: Z0 */
    public ColorStateList f61903Z0;

    /* renamed from: a1 */
    @NonNull
    public WeakReference<InterfaceC18900a> f61904a1;

    /* renamed from: b1 */
    public TextUtils.TruncateAt f61905b1;

    /* renamed from: c1 */
    public boolean f61906c1;

    /* renamed from: d1 */
    public int f61907d1;

    /* renamed from: e1 */
    public boolean f61908e1;

    /* renamed from: u0 */
    public float f61909u0;

    /* renamed from: v0 */
    public float f61910v0;

    /* renamed from: w0 */
    public float f61911w0;

    /* renamed from: x0 */
    public float f61912x0;

    /* renamed from: y0 */
    public float f61913y0;

    /* renamed from: z0 */
    public float f61914z0;

    /* renamed from: com.google.android.material.chip.ChipDrawable$a */
    public interface InterfaceC18900a {
        /* renamed from: a */
        void mo50439a();
    }

    public ChipDrawable(@NonNull Context context, AttributeSet attributeSet, int i14, int i15) {
        super(context, attributeSet, i14, i15);
        this.f61860E = -1.0f;
        this.f61859D0 = new Paint(1);
        this.f61863F0 = new Paint.FontMetrics();
        this.f61865G0 = new RectF();
        this.f61867H0 = new PointF();
        this.f61869I0 = new Path();
        this.f61889S0 = SuggestionResultType.REGION;
        this.f61897W0 = PorterDuff.Mode.SRC_IN;
        this.f61904a1 = new WeakReference<>(null);
        m51275Q(context);
        this.f61857C0 = context;
        C18973k c18973k = new C18973k(this);
        this.f61871J0 = c18973k;
        this.f61868I = "";
        c18973k.m51094e().density = context.getResources().getDisplayMetrics().density;
        this.f61861E0 = null;
        int[] iArr = f61851f1;
        setState(iArr);
        m50572p2(iArr);
        this.f61906c1 = true;
        if (C80033a.f330257a) {
            f61852g1.setTint(-1);
        }
    }

    /* renamed from: r1 */
    public static boolean m50459r1(int[] iArr, int i14) {
        if (iArr == null) {
            return false;
        }
        for (int i15 : iArr) {
            if (i15 == i14) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: v1 */
    public static boolean m50460v1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    /* renamed from: w1 */
    public static boolean m50461w1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    /* renamed from: x1 */
    public static boolean m50462x1(C78029d c78029d) {
        return (c78029d == null || c78029d.m245208i() == null || !c78029d.m245208i().isStateful()) ? false : true;
    }

    @NonNull
    /* renamed from: z0 */
    public static ChipDrawable m50463z0(@NonNull Context context, AttributeSet attributeSet, int i14, int i15) {
        ChipDrawable chipDrawable = new ChipDrawable(context, attributeSet, i14, i15);
        chipDrawable.m50594y1(attributeSet, i14, i15);
        return chipDrawable;
    }

    /* renamed from: A0 */
    public final void m50464A0(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (m50517R2()) {
            m50570p0(rect, this.f61865G0);
            RectF rectF = this.f61865G0;
            float f14 = rectF.left;
            float f15 = rectF.top;
            canvas.translate(f14, f15);
            this.f61896W.setBounds(0, 0, (int) this.f61865G0.width(), (int) this.f61865G0.height());
            this.f61896W.draw(canvas);
            canvas.translate(-f14, -f15);
        }
    }

    /* renamed from: A1 */
    public final boolean m50465A1(@NonNull int[] iArr, @NonNull int[] iArr2) {
        boolean z14;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.f61854B;
        int iM51301l = m51301l(colorStateList != null ? colorStateList.getColorForState(iArr, this.f61873K0) : 0);
        boolean state = true;
        if (this.f61873K0 != iM51301l) {
            this.f61873K0 = iM51301l;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.f61856C;
        int iM51301l2 = m51301l(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f61875L0) : 0);
        if (this.f61875L0 != iM51301l2) {
            this.f61875L0 = iM51301l2;
            zOnStateChange = true;
        }
        int iM172605h = C55414a.m172605h(iM51301l, iM51301l2);
        if ((this.f61877M0 != iM172605h) | (m51315x() == null)) {
            this.f61877M0 = iM172605h;
            m51285b0(ColorStateList.valueOf(iM172605h));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f61862F;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f61879N0) : 0;
        if (this.f61879N0 != colorForState) {
            this.f61879N0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.f61903Z0 == null || !C80033a.m252422e(iArr)) ? 0 : this.f61903Z0.getColorForState(iArr, this.f61881O0);
        if (this.f61881O0 != colorForState2) {
            this.f61881O0 = colorForState2;
            if (this.f61901Y0) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.f61871J0.m51093d() == null || this.f61871J0.m51093d().m245208i() == null) ? 0 : this.f61871J0.m51093d().m245208i().getColorForState(iArr, this.f61883P0);
        if (this.f61883P0 != colorForState3) {
            this.f61883P0 = colorForState3;
            zOnStateChange = true;
        }
        boolean z15 = m50459r1(getState(), R.attr.state_checked) && this.f61892U;
        if (this.f61885Q0 == z15 || this.f61896W == null) {
            z14 = false;
        } else {
            float fM50573q0 = m50573q0();
            this.f61885Q0 = z15;
            if (fM50573q0 != m50573q0()) {
                zOnStateChange = true;
                z14 = true;
            } else {
                z14 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList4 = this.f61895V0;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f61887R0) : 0;
        if (this.f61887R0 != colorForState4) {
            this.f61887R0 = colorForState4;
            this.f61893U0 = C60556a.m189145h(this, this.f61895V0, this.f61897W0);
        } else {
            state = zOnStateChange;
        }
        if (m50461w1(this.f61872K)) {
            state |= this.f61872K.setState(iArr);
        }
        if (m50461w1(this.f61896W)) {
            state |= this.f61896W.setState(iArr);
        }
        if (m50461w1(this.f61882P)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.f61882P.setState(iArr3);
        }
        if (C80033a.f330257a && m50461w1(this.f61884Q)) {
            state |= this.f61884Q.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z14) {
            m50596z1();
        }
        return state;
    }

    /* renamed from: A2 */
    public void m50466A2(int i14) {
        m50597z2(this.f61857C0.getResources().getDimension(i14));
    }

    /* renamed from: B0 */
    public final void m50467B0(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (this.f61908e1) {
            return;
        }
        this.f61859D0.setColor(this.f61875L0);
        this.f61859D0.setStyle(Paint.Style.FILL);
        this.f61859D0.setColorFilter(m50571p1());
        this.f61865G0.set(rect);
        canvas.drawRoundRect(this.f61865G0, m50500M0(), m50500M0(), this.f61859D0);
    }

    /* renamed from: B1 */
    public void m50468B1(boolean z14) {
        if (this.f61892U != z14) {
            this.f61892U = z14;
            float fM50573q0 = m50573q0();
            if (!z14 && this.f61885Q0) {
                this.f61885Q0 = false;
            }
            float fM50573q02 = m50573q0();
            invalidateSelf();
            if (fM50573q0 != fM50573q02) {
                m50596z1();
            }
        }
    }

    /* renamed from: B2 */
    public void m50469B2(int i14) {
        this.f61907d1 = i14;
    }

    /* renamed from: C0 */
    public final void m50470C0(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (m50520S2()) {
            m50570p0(rect, this.f61865G0);
            RectF rectF = this.f61865G0;
            float f14 = rectF.left;
            float f15 = rectF.top;
            canvas.translate(f14, f15);
            this.f61872K.setBounds(0, 0, (int) this.f61865G0.width(), (int) this.f61865G0.height());
            this.f61872K.draw(canvas);
            canvas.translate(-f14, -f15);
        }
    }

    /* renamed from: C1 */
    public void m50471C1(int i14) {
        m50468B1(this.f61857C0.getResources().getBoolean(i14));
    }

    /* renamed from: C2 */
    public void m50472C2(ColorStateList colorStateList) {
        if (this.f61866H != colorStateList) {
            this.f61866H = colorStateList;
            m50529V2();
            onStateChange(getState());
        }
    }

    /* renamed from: D0 */
    public final void m50473D0(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (this.f61864G <= 0.0f || this.f61908e1) {
            return;
        }
        this.f61859D0.setColor(this.f61879N0);
        this.f61859D0.setStyle(Paint.Style.STROKE);
        if (!this.f61908e1) {
            this.f61859D0.setColorFilter(m50571p1());
        }
        RectF rectF = this.f61865G0;
        float f14 = rect.left;
        float f15 = this.f61864G;
        rectF.set(f14 + (f15 / 2.0f), rect.top + (f15 / 2.0f), rect.right - (f15 / 2.0f), rect.bottom - (f15 / 2.0f));
        float f16 = this.f61860E - (this.f61864G / 2.0f);
        canvas.drawRoundRect(this.f61865G0, f16, f16, this.f61859D0);
    }

    /* renamed from: D1 */
    public void m50474D1(Drawable drawable) {
        if (this.f61896W != drawable) {
            float fM50573q0 = m50573q0();
            this.f61896W = drawable;
            float fM50573q02 = m50573q0();
            m50526U2(this.f61896W);
            m50567o0(this.f61896W);
            invalidateSelf();
            if (fM50573q0 != fM50573q02) {
                m50596z1();
            }
        }
    }

    /* renamed from: D2 */
    public void m50475D2(int i14) {
        m50472C2(C31123a.m92801a(this.f61857C0, i14));
    }

    /* renamed from: E0 */
    public final void m50476E0(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (this.f61908e1) {
            return;
        }
        this.f61859D0.setColor(this.f61873K0);
        this.f61859D0.setStyle(Paint.Style.FILL);
        this.f61865G0.set(rect);
        canvas.drawRoundRect(this.f61865G0, m50500M0(), m50500M0(), this.f61859D0);
    }

    /* renamed from: E1 */
    public void m50477E1(int i14) {
        m50474D1(C31123a.m92802b(this.f61857C0, i14));
    }

    /* renamed from: E2 */
    public void m50478E2(boolean z14) {
        this.f61906c1 = z14;
    }

    /* renamed from: F0 */
    public final void m50479F0(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (m50523T2()) {
            m50578s0(rect, this.f61865G0);
            RectF rectF = this.f61865G0;
            float f14 = rectF.left;
            float f15 = rectF.top;
            canvas.translate(f14, f15);
            this.f61882P.setBounds(0, 0, (int) this.f61865G0.width(), (int) this.f61865G0.height());
            if (C80033a.f330257a) {
                this.f61884Q.setBounds(this.f61882P.getBounds());
                this.f61884Q.jumpToCurrentState();
                this.f61884Q.draw(canvas);
            } else {
                this.f61882P.draw(canvas);
            }
            canvas.translate(-f14, -f15);
        }
    }

    /* renamed from: F1 */
    public void m50480F1(ColorStateList colorStateList) {
        if (this.f61898X != colorStateList) {
            this.f61898X = colorStateList;
            if (m50593y0()) {
                C21209a.m62332o(this.f61896W, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: F2 */
    public void m50481F2(C32376h c32376h) {
        this.f61900Y = c32376h;
    }

    /* renamed from: G0 */
    public final void m50482G0(@NonNull Canvas canvas, @NonNull Rect rect) {
        this.f61859D0.setColor(this.f61881O0);
        this.f61859D0.setStyle(Paint.Style.FILL);
        this.f61865G0.set(rect);
        if (!this.f61908e1) {
            canvas.drawRoundRect(this.f61865G0, m50500M0(), m50500M0(), this.f61859D0);
        } else {
            m51293h(new RectF(rect), this.f61869I0);
            super.m51307p(canvas, this.f61859D0, this.f61869I0, m51312u());
        }
    }

    /* renamed from: G1 */
    public void m50483G1(int i14) {
        m50480F1(C31123a.m92801a(this.f61857C0, i14));
    }

    /* renamed from: G2 */
    public void m50484G2(int i14) {
        m50481F2(C32376h.m95842c(this.f61857C0, i14));
    }

    /* renamed from: H0 */
    public final void m50485H0(@NonNull Canvas canvas, @NonNull Rect rect) {
        Canvas canvas2;
        Paint paint = this.f61861E0;
        if (paint != null) {
            paint.setColor(C7441b.m31279q(DefaultPolylineConfiguration.color, 127));
            canvas.drawRect(rect, this.f61861E0);
            if (m50520S2() || m50517R2()) {
                m50570p0(rect, this.f61865G0);
                canvas.drawRect(this.f61865G0, this.f61861E0);
            }
            if (this.f61868I != null) {
                canvas2 = canvas;
                canvas2.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f61861E0);
            } else {
                canvas2 = canvas;
            }
            if (m50523T2()) {
                m50578s0(rect, this.f61865G0);
                canvas2.drawRect(this.f61865G0, this.f61861E0);
            }
            this.f61861E0.setColor(C7441b.m31279q(-65536, 127));
            m50576r0(rect, this.f61865G0);
            canvas2.drawRect(this.f61865G0, this.f61861E0);
            this.f61861E0.setColor(C7441b.m31279q(-16711936, 127));
            m50581t0(rect, this.f61865G0);
            canvas2.drawRect(this.f61865G0, this.f61861E0);
        }
    }

    /* renamed from: H1 */
    public void m50486H1(int i14) {
        m50489I1(this.f61857C0.getResources().getBoolean(i14));
    }

    /* renamed from: H2 */
    public void m50487H2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.f61868I, charSequence)) {
            return;
        }
        this.f61868I = charSequence;
        this.f61871J0.m51098i(true);
        invalidateSelf();
        m50596z1();
    }

    /* renamed from: I0 */
    public final void m50488I0(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (this.f61868I != null) {
            Paint.Align alignM50591x0 = m50591x0(rect, this.f61867H0);
            m50587v0(rect, this.f61865G0);
            if (this.f61871J0.m51093d() != null) {
                this.f61871J0.m51094e().drawableState = getState();
                this.f61871J0.m51099j(this.f61857C0);
            }
            this.f61871J0.m51094e().setTextAlign(alignM50591x0);
            int iSave = 0;
            boolean z14 = Math.round(this.f61871J0.m51095f(m50561l1().toString())) > Math.round(this.f61865G0.width());
            if (z14) {
                iSave = canvas.save();
                canvas.clipRect(this.f61865G0);
            }
            CharSequence charSequenceEllipsize = this.f61868I;
            if (z14 && this.f61905b1 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f61871J0.m51094e(), this.f61865G0.width(), this.f61905b1);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.f61867H0;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.f61871J0.m51094e());
            if (z14) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    /* renamed from: I1 */
    public void m50489I1(boolean z14) {
        if (this.f61894V != z14) {
            boolean zM50517R2 = m50517R2();
            this.f61894V = z14;
            boolean zM50517R22 = m50517R2();
            if (zM50517R2 != zM50517R22) {
                if (zM50517R22) {
                    m50567o0(this.f61896W);
                } else {
                    m50526U2(this.f61896W);
                }
                invalidateSelf();
                m50596z1();
            }
        }
    }

    /* renamed from: I2 */
    public void m50490I2(C78029d c78029d) {
        this.f61871J0.m51097h(c78029d, this.f61857C0);
    }

    /* renamed from: J0 */
    public Drawable m50491J0() {
        return this.f61896W;
    }

    /* renamed from: J1 */
    public void m50492J1(ColorStateList colorStateList) {
        if (this.f61856C != colorStateList) {
            this.f61856C = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: J2 */
    public void m50493J2(int i14) {
        m50490I2(new C78029d(this.f61857C0, i14));
    }

    /* renamed from: K0 */
    public ColorStateList m50494K0() {
        return this.f61898X;
    }

    /* renamed from: K1 */
    public void m50495K1(int i14) {
        m50492J1(C31123a.m92801a(this.f61857C0, i14));
    }

    /* renamed from: K2 */
    public void m50496K2(float f14) {
        if (this.f61913y0 != f14) {
            this.f61913y0 = f14;
            invalidateSelf();
            m50596z1();
        }
    }

    /* renamed from: L0 */
    public ColorStateList m50497L0() {
        return this.f61856C;
    }

    @Deprecated
    /* renamed from: L1 */
    public void m50498L1(float f14) {
        if (this.f61860E != f14) {
            this.f61860E = f14;
            setShapeAppearanceModel(m51263E().m51343w(f14));
        }
    }

    /* renamed from: L2 */
    public void m50499L2(int i14) {
        m50496K2(this.f61857C0.getResources().getDimension(i14));
    }

    /* renamed from: M0 */
    public float m50500M0() {
        return this.f61908e1 ? m51268J() : this.f61860E;
    }

    @Deprecated
    /* renamed from: M1 */
    public void m50501M1(int i14) {
        m50498L1(this.f61857C0.getResources().getDimension(i14));
    }

    /* renamed from: M2 */
    public void m50502M2(float f14) {
        C78029d c78029dM50563m1 = m50563m1();
        if (c78029dM50563m1 != null) {
            c78029dM50563m1.m245211l(f14);
            this.f61871J0.m51094e().setTextSize(f14);
            mo49894a();
        }
    }

    /* renamed from: N0 */
    public float m50503N0() {
        return this.f61855B0;
    }

    /* renamed from: N1 */
    public void m50504N1(float f14) {
        if (this.f61855B0 != f14) {
            this.f61855B0 = f14;
            invalidateSelf();
            m50596z1();
        }
    }

    /* renamed from: N2 */
    public void m50505N2(float f14) {
        if (this.f61912x0 != f14) {
            this.f61912x0 = f14;
            invalidateSelf();
            m50596z1();
        }
    }

    /* renamed from: O0 */
    public Drawable m50506O0() {
        Drawable drawable = this.f61872K;
        if (drawable != null) {
            return C21209a.m62334q(drawable);
        }
        return null;
    }

    /* renamed from: O1 */
    public void m50507O1(int i14) {
        m50504N1(this.f61857C0.getResources().getDimension(i14));
    }

    /* renamed from: O2 */
    public void m50508O2(int i14) {
        m50505N2(this.f61857C0.getResources().getDimension(i14));
    }

    /* renamed from: P0 */
    public float m50509P0() {
        return this.f61876M;
    }

    /* renamed from: P1 */
    public void m50510P1(Drawable drawable) {
        Drawable drawableM50506O0 = m50506O0();
        if (drawableM50506O0 != drawable) {
            float fM50573q0 = m50573q0();
            this.f61872K = drawable != null ? C21209a.m62335r(drawable).mutate() : null;
            float fM50573q02 = m50573q0();
            m50526U2(drawableM50506O0);
            if (m50520S2()) {
                m50567o0(this.f61872K);
            }
            invalidateSelf();
            if (fM50573q0 != fM50573q02) {
                m50596z1();
            }
        }
    }

    /* renamed from: P2 */
    public void m50511P2(boolean z14) {
        if (this.f61901Y0 != z14) {
            this.f61901Y0 = z14;
            m50529V2();
            onStateChange(getState());
        }
    }

    /* renamed from: Q0 */
    public ColorStateList m50512Q0() {
        return this.f61874L;
    }

    /* renamed from: Q1 */
    public void m50513Q1(int i14) {
        m50510P1(C31123a.m92802b(this.f61857C0, i14));
    }

    /* renamed from: Q2 */
    public boolean m50514Q2() {
        return this.f61906c1;
    }

    /* renamed from: R0 */
    public float m50515R0() {
        return this.f61858D;
    }

    /* renamed from: R1 */
    public void m50516R1(float f14) {
        if (this.f61876M != f14) {
            float fM50573q0 = m50573q0();
            this.f61876M = f14;
            float fM50573q02 = m50573q0();
            invalidateSelf();
            if (fM50573q0 != fM50573q02) {
                m50596z1();
            }
        }
    }

    /* renamed from: R2 */
    public final boolean m50517R2() {
        return this.f61894V && this.f61896W != null && this.f61885Q0;
    }

    /* renamed from: S0 */
    public float m50518S0() {
        return this.f61909u0;
    }

    /* renamed from: S1 */
    public void m50519S1(int i14) {
        m50516R1(this.f61857C0.getResources().getDimension(i14));
    }

    /* renamed from: S2 */
    public final boolean m50520S2() {
        return this.f61870J && this.f61872K != null;
    }

    /* renamed from: T0 */
    public ColorStateList m50521T0() {
        return this.f61862F;
    }

    /* renamed from: T1 */
    public void m50522T1(ColorStateList colorStateList) {
        this.f61878N = true;
        if (this.f61874L != colorStateList) {
            this.f61874L = colorStateList;
            if (m50520S2()) {
                C21209a.m62332o(this.f61872K, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: T2 */
    public final boolean m50523T2() {
        return this.f61880O && this.f61882P != null;
    }

    /* renamed from: U0 */
    public float m50524U0() {
        return this.f61864G;
    }

    /* renamed from: U1 */
    public void m50525U1(int i14) {
        m50522T1(C31123a.m92801a(this.f61857C0, i14));
    }

    /* renamed from: U2 */
    public final void m50526U2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    /* renamed from: V0 */
    public Drawable m50527V0() {
        Drawable drawable = this.f61882P;
        if (drawable != null) {
            return C21209a.m62334q(drawable);
        }
        return null;
    }

    /* renamed from: V1 */
    public void m50528V1(int i14) {
        m50531W1(this.f61857C0.getResources().getBoolean(i14));
    }

    /* renamed from: V2 */
    public final void m50529V2() {
        this.f61903Z0 = this.f61901Y0 ? C80033a.m252421d(this.f61866H) : null;
    }

    /* renamed from: W0 */
    public CharSequence m50530W0() {
        return this.f61890T;
    }

    /* renamed from: W1 */
    public void m50531W1(boolean z14) {
        if (this.f61870J != z14) {
            boolean zM50520S2 = m50520S2();
            this.f61870J = z14;
            boolean zM50520S22 = m50520S2();
            if (zM50520S2 != zM50520S22) {
                if (zM50520S22) {
                    m50567o0(this.f61872K);
                } else {
                    m50526U2(this.f61872K);
                }
                invalidateSelf();
                m50596z1();
            }
        }
    }

    @TargetApi(21)
    /* renamed from: W2 */
    public final void m50532W2() {
        this.f61884Q = new RippleDrawable(C80033a.m252421d(m50557j1()), this.f61882P, f61852g1);
    }

    /* renamed from: X0 */
    public float m50533X0() {
        return this.f61853A0;
    }

    /* renamed from: X1 */
    public void m50534X1(float f14) {
        if (this.f61858D != f14) {
            this.f61858D = f14;
            invalidateSelf();
            m50596z1();
        }
    }

    /* renamed from: Y0 */
    public float m50535Y0() {
        return this.f61888S;
    }

    /* renamed from: Y1 */
    public void m50536Y1(int i14) {
        m50534X1(this.f61857C0.getResources().getDimension(i14));
    }

    /* renamed from: Z0 */
    public float m50537Z0() {
        return this.f61914z0;
    }

    /* renamed from: Z1 */
    public void m50538Z1(float f14) {
        if (this.f61909u0 != f14) {
            this.f61909u0 = f14;
            invalidateSelf();
            m50596z1();
        }
    }

    @Override // com.google.android.material.internal.C18973k.b
    /* renamed from: a */
    public void mo49894a() {
        m50596z1();
        invalidateSelf();
    }

    @NonNull
    /* renamed from: a1 */
    public int[] m50539a1() {
        return this.f61899X0;
    }

    /* renamed from: a2 */
    public void m50540a2(int i14) {
        m50538Z1(this.f61857C0.getResources().getDimension(i14));
    }

    /* renamed from: b1 */
    public ColorStateList m50541b1() {
        return this.f61886R;
    }

    /* renamed from: b2 */
    public void m50542b2(ColorStateList colorStateList) {
        if (this.f61862F != colorStateList) {
            this.f61862F = colorStateList;
            if (this.f61908e1) {
                m51298j0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: c1 */
    public void m50543c1(@NonNull RectF rectF) {
        m50581t0(getBounds(), rectF);
    }

    /* renamed from: c2 */
    public void m50544c2(int i14) {
        m50542b2(C31123a.m92801a(this.f61857C0, i14));
    }

    /* renamed from: d1 */
    public final float m50545d1() {
        Drawable drawable = this.f61885Q0 ? this.f61896W : this.f61872K;
        float f14 = this.f61876M;
        if (f14 > 0.0f || drawable == null) {
            return f14;
        }
        float fCeil = (float) Math.ceil(C18977o.m51119c(this.f61857C0, 24));
        return ((float) drawable.getIntrinsicHeight()) <= fCeil ? drawable.getIntrinsicHeight() : fCeil;
    }

    /* renamed from: d2 */
    public void m50546d2(float f14) {
        if (this.f61864G != f14) {
            this.f61864G = f14;
            this.f61859D0.setStrokeWidth(f14);
            if (this.f61908e1) {
                super.m51300k0(f14);
            }
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Canvas canvas2;
        int iM111033a;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i14 = this.f61889S0;
        if (i14 < 255) {
            canvas2 = canvas;
            iM111033a = C37113a.m111033a(canvas2, bounds.left, bounds.top, bounds.right, bounds.bottom, i14);
        } else {
            canvas2 = canvas;
            iM111033a = 0;
        }
        m50476E0(canvas2, bounds);
        m50467B0(canvas2, bounds);
        if (this.f61908e1) {
            super.draw(canvas2);
        }
        m50473D0(canvas2, bounds);
        m50482G0(canvas2, bounds);
        m50470C0(canvas2, bounds);
        m50464A0(canvas2, bounds);
        if (this.f61906c1) {
            m50488I0(canvas2, bounds);
        }
        m50479F0(canvas2, bounds);
        m50485H0(canvas2, bounds);
        if (this.f61889S0 < 255) {
            canvas2.restoreToCount(iM111033a);
        }
    }

    /* renamed from: e1 */
    public final float m50547e1() {
        Drawable drawable = this.f61885Q0 ? this.f61896W : this.f61872K;
        float f14 = this.f61876M;
        return (f14 > 0.0f || drawable == null) ? f14 : drawable.getIntrinsicWidth();
    }

    /* renamed from: e2 */
    public void m50548e2(int i14) {
        m50546d2(this.f61857C0.getResources().getDimension(i14));
    }

    /* renamed from: f1 */
    public TextUtils.TruncateAt m50549f1() {
        return this.f61905b1;
    }

    /* renamed from: f2 */
    public final void m50550f2(ColorStateList colorStateList) {
        if (this.f61854B != colorStateList) {
            this.f61854B = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: g1 */
    public C32376h m50551g1() {
        return this.f61902Z;
    }

    /* renamed from: g2 */
    public void m50552g2(Drawable drawable) {
        Drawable drawableM50527V0 = m50527V0();
        if (drawableM50527V0 != drawable) {
            float fM50584u0 = m50584u0();
            this.f61882P = drawable != null ? C21209a.m62335r(drawable).mutate() : null;
            if (C80033a.f330257a) {
                m50532W2();
            }
            float fM50584u02 = m50584u0();
            m50526U2(drawableM50527V0);
            if (m50523T2()) {
                m50567o0(this.f61882P);
            }
            invalidateSelf();
            if (fM50584u0 != fM50584u02) {
                m50596z1();
            }
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f61889S0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f61891T0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f61858D;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f61909u0 + m50573q0() + this.f61912x0 + this.f61871J0.m51095f(m50561l1().toString()) + this.f61913y0 + m50584u0() + this.f61855B0), this.f61907d1);
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(@NonNull Outline outline) {
        Outline outline2;
        if (this.f61908e1) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.f61860E);
        } else {
            outline.setRoundRect(bounds, this.f61860E);
            outline2 = outline;
        }
        outline2.setAlpha(getAlpha() / 255.0f);
    }

    /* renamed from: h1 */
    public float m50553h1() {
        return this.f61911w0;
    }

    /* renamed from: h2 */
    public void m50554h2(CharSequence charSequence) {
        if (this.f61890T != charSequence) {
            this.f61890T = C38632a.m115516c().m115521h(charSequence);
            invalidateSelf();
        }
    }

    /* renamed from: i1 */
    public float m50555i1() {
        return this.f61910v0;
    }

    /* renamed from: i2 */
    public void m50556i2(float f14) {
        if (this.f61853A0 != f14) {
            this.f61853A0 = f14;
            invalidateSelf();
            if (m50523T2()) {
                m50596z1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (m50460v1(this.f61854B) || m50460v1(this.f61856C) || m50460v1(this.f61862F)) {
            return true;
        }
        return (this.f61901Y0 && m50460v1(this.f61903Z0)) || m50462x1(this.f61871J0.m51093d()) || m50593y0() || m50461w1(this.f61872K) || m50461w1(this.f61896W) || m50460v1(this.f61895V0);
    }

    /* renamed from: j1 */
    public ColorStateList m50557j1() {
        return this.f61866H;
    }

    /* renamed from: j2 */
    public void m50558j2(int i14) {
        m50556i2(this.f61857C0.getResources().getDimension(i14));
    }

    /* renamed from: k1 */
    public C32376h m50559k1() {
        return this.f61900Y;
    }

    /* renamed from: k2 */
    public void m50560k2(int i14) {
        m50552g2(C31123a.m92802b(this.f61857C0, i14));
    }

    /* renamed from: l1 */
    public CharSequence m50561l1() {
        return this.f61868I;
    }

    /* renamed from: l2 */
    public void m50562l2(float f14) {
        if (this.f61888S != f14) {
            this.f61888S = f14;
            invalidateSelf();
            if (m50523T2()) {
                m50596z1();
            }
        }
    }

    /* renamed from: m1 */
    public C78029d m50563m1() {
        return this.f61871J0.m51093d();
    }

    /* renamed from: m2 */
    public void m50564m2(int i14) {
        m50562l2(this.f61857C0.getResources().getDimension(i14));
    }

    /* renamed from: n1 */
    public float m50565n1() {
        return this.f61913y0;
    }

    /* renamed from: n2 */
    public void m50566n2(float f14) {
        if (this.f61914z0 != f14) {
            this.f61914z0 = f14;
            invalidateSelf();
            if (m50523T2()) {
                m50596z1();
            }
        }
    }

    /* renamed from: o0 */
    public final void m50567o0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        C21209a.m62330m(drawable, C21209a.m62323f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f61882P) {
            if (drawable.isStateful()) {
                drawable.setState(m50539a1());
            }
            C21209a.m62332o(drawable, this.f61886R);
            return;
        }
        Drawable drawable2 = this.f61872K;
        if (drawable == drawable2 && this.f61878N) {
            C21209a.m62332o(drawable2, this.f61874L);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    /* renamed from: o1 */
    public float m50568o1() {
        return this.f61912x0;
    }

    /* renamed from: o2 */
    public void m50569o2(int i14) {
        m50566n2(this.f61857C0.getResources().getDimension(i14));
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i14) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i14);
        if (m50520S2()) {
            zOnLayoutDirectionChanged |= C21209a.m62330m(this.f61872K, i14);
        }
        if (m50517R2()) {
            zOnLayoutDirectionChanged |= C21209a.m62330m(this.f61896W, i14);
        }
        if (m50523T2()) {
            zOnLayoutDirectionChanged |= C21209a.m62330m(this.f61882P, i14);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i14) {
        boolean zOnLevelChange = super.onLevelChange(i14);
        if (m50520S2()) {
            zOnLevelChange |= this.f61872K.setLevel(i14);
        }
        if (m50517R2()) {
            zOnLevelChange |= this.f61896W.setLevel(i14);
        }
        if (m50523T2()) {
            zOnLevelChange |= this.f61882P.setLevel(i14);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable, com.google.android.material.internal.C18973k.b
    public boolean onStateChange(@NonNull int[] iArr) {
        if (this.f61908e1) {
            super.onStateChange(iArr);
        }
        return m50465A1(iArr, m50539a1());
    }

    /* renamed from: p0 */
    public final void m50570p0(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (m50520S2() || m50517R2()) {
            float f14 = this.f61909u0 + this.f61910v0;
            float fM50547e1 = m50547e1();
            if (C21209a.m62323f(this) == 0) {
                float f15 = rect.left + f14;
                rectF.left = f15;
                rectF.right = f15 + fM50547e1;
            } else {
                float f16 = rect.right - f14;
                rectF.right = f16;
                rectF.left = f16 - fM50547e1;
            }
            float fM50545d1 = m50545d1();
            float fExactCenterY = rect.exactCenterY() - (fM50545d1 / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fM50545d1;
        }
    }

    /* renamed from: p1 */
    public final ColorFilter m50571p1() {
        ColorFilter colorFilter = this.f61891T0;
        return colorFilter != null ? colorFilter : this.f61893U0;
    }

    /* renamed from: p2 */
    public boolean m50572p2(@NonNull int[] iArr) {
        if (Arrays.equals(this.f61899X0, iArr)) {
            return false;
        }
        this.f61899X0 = iArr;
        if (m50523T2()) {
            return m50465A1(getState(), iArr);
        }
        return false;
    }

    /* renamed from: q0 */
    public float m50573q0() {
        if (m50520S2() || m50517R2()) {
            return this.f61910v0 + m50547e1() + this.f61911w0;
        }
        return 0.0f;
    }

    /* renamed from: q1 */
    public boolean m50574q1() {
        return this.f61901Y0;
    }

    /* renamed from: q2 */
    public void m50575q2(ColorStateList colorStateList) {
        if (this.f61886R != colorStateList) {
            this.f61886R = colorStateList;
            if (m50523T2()) {
                C21209a.m62332o(this.f61882P, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: r0 */
    public final void m50576r0(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.set(rect);
        if (m50523T2()) {
            float f14 = this.f61855B0 + this.f61853A0 + this.f61888S + this.f61914z0 + this.f61913y0;
            if (C21209a.m62323f(this) == 0) {
                rectF.right = rect.right - f14;
            } else {
                rectF.left = rect.left + f14;
            }
        }
    }

    /* renamed from: r2 */
    public void m50577r2(int i14) {
        m50575q2(C31123a.m92801a(this.f61857C0, i14));
    }

    /* renamed from: s0 */
    public final void m50578s0(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (m50523T2()) {
            float f14 = this.f61855B0 + this.f61853A0;
            if (C21209a.m62323f(this) == 0) {
                float f15 = rect.right - f14;
                rectF.right = f15;
                rectF.left = f15 - this.f61888S;
            } else {
                float f16 = rect.left + f14;
                rectF.left = f16;
                rectF.right = f16 + this.f61888S;
            }
            float fExactCenterY = rect.exactCenterY();
            float f17 = this.f61888S;
            float f18 = fExactCenterY - (f17 / 2.0f);
            rectF.top = f18;
            rectF.bottom = f18 + f17;
        }
    }

    /* renamed from: s1 */
    public boolean m50579s1() {
        return this.f61892U;
    }

    /* renamed from: s2 */
    public void m50580s2(boolean z14) {
        if (this.f61880O != z14) {
            boolean zM50523T2 = m50523T2();
            this.f61880O = z14;
            boolean zM50523T22 = m50523T2();
            if (zM50523T2 != zM50523T22) {
                if (zM50523T22) {
                    m50567o0(this.f61882P);
                } else {
                    m50526U2(this.f61882P);
                }
                invalidateSelf();
                m50596z1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j14) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j14);
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i14) {
        if (this.f61889S0 != i14) {
            this.f61889S0 = i14;
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f61891T0 != colorFilter) {
            this.f61891T0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f61895V0 != colorStateList) {
            this.f61895V0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.f61897W0 != mode) {
            this.f61897W0 = mode;
            this.f61893U0 = C60556a.m189145h(this, this.f61895V0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z14, boolean z15) {
        boolean visible = super.setVisible(z14, z15);
        if (m50520S2()) {
            visible |= this.f61872K.setVisible(z14, z15);
        }
        if (m50517R2()) {
            visible |= this.f61896W.setVisible(z14, z15);
        }
        if (m50523T2()) {
            visible |= this.f61882P.setVisible(z14, z15);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    /* renamed from: t0 */
    public final void m50581t0(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (m50523T2()) {
            float f14 = this.f61855B0 + this.f61853A0 + this.f61888S + this.f61914z0 + this.f61913y0;
            if (C21209a.m62323f(this) == 0) {
                float f15 = rect.right;
                rectF.right = f15;
                rectF.left = f15 - f14;
            } else {
                int i14 = rect.left;
                rectF.left = i14;
                rectF.right = i14 + f14;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* renamed from: t1 */
    public boolean m50582t1() {
        return m50461w1(this.f61882P);
    }

    /* renamed from: t2 */
    public void m50583t2(InterfaceC18900a interfaceC18900a) {
        this.f61904a1 = new WeakReference<>(interfaceC18900a);
    }

    /* renamed from: u0 */
    public float m50584u0() {
        if (m50523T2()) {
            return this.f61914z0 + this.f61888S + this.f61853A0;
        }
        return 0.0f;
    }

    /* renamed from: u1 */
    public boolean m50585u1() {
        return this.f61880O;
    }

    /* renamed from: u2 */
    public void m50586u2(TextUtils.TruncateAt truncateAt) {
        this.f61905b1 = truncateAt;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    /* renamed from: v0 */
    public final void m50587v0(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (this.f61868I != null) {
            float fM50573q0 = this.f61909u0 + m50573q0() + this.f61912x0;
            float fM50584u0 = this.f61855B0 + m50584u0() + this.f61913y0;
            if (C21209a.m62323f(this) == 0) {
                rectF.left = rect.left + fM50573q0;
                rectF.right = rect.right - fM50584u0;
            } else {
                rectF.left = rect.left + fM50584u0;
                rectF.right = rect.right - fM50573q0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* renamed from: v2 */
    public void m50588v2(C32376h c32376h) {
        this.f61902Z = c32376h;
    }

    /* renamed from: w0 */
    public final float m50589w0() {
        this.f61871J0.m51094e().getFontMetrics(this.f61863F0);
        Paint.FontMetrics fontMetrics = this.f61863F0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    /* renamed from: w2 */
    public void m50590w2(int i14) {
        m50588v2(C32376h.m95842c(this.f61857C0, i14));
    }

    @NonNull
    /* renamed from: x0 */
    public Paint.Align m50591x0(@NonNull Rect rect, @NonNull PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.f61868I != null) {
            float fM50573q0 = this.f61909u0 + m50573q0() + this.f61912x0;
            if (C21209a.m62323f(this) == 0) {
                pointF.x = rect.left + fM50573q0;
            } else {
                pointF.x = rect.right - fM50573q0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - m50589w0();
        }
        return align;
    }

    /* renamed from: x2 */
    public void m50592x2(float f14) {
        if (this.f61911w0 != f14) {
            float fM50573q0 = m50573q0();
            this.f61911w0 = f14;
            float fM50573q02 = m50573q0();
            invalidateSelf();
            if (fM50573q0 != fM50573q02) {
                m50596z1();
            }
        }
    }

    /* renamed from: y0 */
    public final boolean m50593y0() {
        return this.f61894V && this.f61896W != null && this.f61892U;
    }

    /* renamed from: y1 */
    public final void m50594y1(AttributeSet attributeSet, int i14, int i15) {
        TypedArray typedArrayM51108i = C18975m.m51108i(this.f61857C0, attributeSet, C18818R.styleable.Chip, i14, i15, new int[0]);
        this.f61908e1 = typedArrayM51108i.hasValue(C18818R.styleable.Chip_shapeAppearance);
        m50550f2(C78028c.m245190a(this.f61857C0, typedArrayM51108i, C18818R.styleable.Chip_chipSurfaceColor));
        m50492J1(C78028c.m245190a(this.f61857C0, typedArrayM51108i, C18818R.styleable.Chip_chipBackgroundColor));
        m50534X1(typedArrayM51108i.getDimension(C18818R.styleable.Chip_chipMinHeight, 0.0f));
        if (typedArrayM51108i.hasValue(C18818R.styleable.Chip_chipCornerRadius)) {
            m50498L1(typedArrayM51108i.getDimension(C18818R.styleable.Chip_chipCornerRadius, 0.0f));
        }
        m50542b2(C78028c.m245190a(this.f61857C0, typedArrayM51108i, C18818R.styleable.Chip_chipStrokeColor));
        m50546d2(typedArrayM51108i.getDimension(C18818R.styleable.Chip_chipStrokeWidth, 0.0f));
        m50472C2(C78028c.m245190a(this.f61857C0, typedArrayM51108i, C18818R.styleable.Chip_rippleColor));
        m50487H2(typedArrayM51108i.getText(C18818R.styleable.Chip_android_text));
        C78029d c78029dM245196g = C78028c.m245196g(this.f61857C0, typedArrayM51108i, C18818R.styleable.Chip_android_textAppearance);
        c78029dM245196g.m245211l(typedArrayM51108i.getDimension(C18818R.styleable.Chip_android_textSize, c78029dM245196g.m245209j()));
        m50490I2(c78029dM245196g);
        int i16 = typedArrayM51108i.getInt(C18818R.styleable.Chip_android_ellipsize, 0);
        if (i16 == 1) {
            m50586u2(TextUtils.TruncateAt.START);
        } else if (i16 == 2) {
            m50586u2(TextUtils.TruncateAt.MIDDLE);
        } else if (i16 == 3) {
            m50586u2(TextUtils.TruncateAt.END);
        }
        m50531W1(typedArrayM51108i.getBoolean(C18818R.styleable.Chip_chipIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            m50531W1(typedArrayM51108i.getBoolean(C18818R.styleable.Chip_chipIconEnabled, false));
        }
        m50510P1(C78028c.m245194e(this.f61857C0, typedArrayM51108i, C18818R.styleable.Chip_chipIcon));
        if (typedArrayM51108i.hasValue(C18818R.styleable.Chip_chipIconTint)) {
            m50522T1(C78028c.m245190a(this.f61857C0, typedArrayM51108i, C18818R.styleable.Chip_chipIconTint));
        }
        m50516R1(typedArrayM51108i.getDimension(C18818R.styleable.Chip_chipIconSize, -1.0f));
        m50580s2(typedArrayM51108i.getBoolean(C18818R.styleable.Chip_closeIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            m50580s2(typedArrayM51108i.getBoolean(C18818R.styleable.Chip_closeIconEnabled, false));
        }
        m50552g2(C78028c.m245194e(this.f61857C0, typedArrayM51108i, C18818R.styleable.Chip_closeIcon));
        m50575q2(C78028c.m245190a(this.f61857C0, typedArrayM51108i, C18818R.styleable.Chip_closeIconTint));
        m50562l2(typedArrayM51108i.getDimension(C18818R.styleable.Chip_closeIconSize, 0.0f));
        m50468B1(typedArrayM51108i.getBoolean(C18818R.styleable.Chip_android_checkable, false));
        m50489I1(typedArrayM51108i.getBoolean(C18818R.styleable.Chip_checkedIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            m50489I1(typedArrayM51108i.getBoolean(C18818R.styleable.Chip_checkedIconEnabled, false));
        }
        m50474D1(C78028c.m245194e(this.f61857C0, typedArrayM51108i, C18818R.styleable.Chip_checkedIcon));
        if (typedArrayM51108i.hasValue(C18818R.styleable.Chip_checkedIconTint)) {
            m50480F1(C78028c.m245190a(this.f61857C0, typedArrayM51108i, C18818R.styleable.Chip_checkedIconTint));
        }
        m50481F2(C32376h.m95841b(this.f61857C0, typedArrayM51108i, C18818R.styleable.Chip_showMotionSpec));
        m50588v2(C32376h.m95841b(this.f61857C0, typedArrayM51108i, C18818R.styleable.Chip_hideMotionSpec));
        m50538Z1(typedArrayM51108i.getDimension(C18818R.styleable.Chip_chipStartPadding, 0.0f));
        m50597z2(typedArrayM51108i.getDimension(C18818R.styleable.Chip_iconStartPadding, 0.0f));
        m50592x2(typedArrayM51108i.getDimension(C18818R.styleable.Chip_iconEndPadding, 0.0f));
        m50505N2(typedArrayM51108i.getDimension(C18818R.styleable.Chip_textStartPadding, 0.0f));
        m50496K2(typedArrayM51108i.getDimension(C18818R.styleable.Chip_textEndPadding, 0.0f));
        m50566n2(typedArrayM51108i.getDimension(C18818R.styleable.Chip_closeIconStartPadding, 0.0f));
        m50556i2(typedArrayM51108i.getDimension(C18818R.styleable.Chip_closeIconEndPadding, 0.0f));
        m50504N1(typedArrayM51108i.getDimension(C18818R.styleable.Chip_chipEndPadding, 0.0f));
        m50469B2(typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.Chip_android_maxWidth, Integer.MAX_VALUE));
        typedArrayM51108i.recycle();
    }

    /* renamed from: y2 */
    public void m50595y2(int i14) {
        m50592x2(this.f61857C0.getResources().getDimension(i14));
    }

    /* renamed from: z1 */
    public void m50596z1() {
        InterfaceC18900a interfaceC18900a = this.f61904a1.get();
        if (interfaceC18900a != null) {
            interfaceC18900a.mo50439a();
        }
    }

    /* renamed from: z2 */
    public void m50597z2(float f14) {
        if (this.f61910v0 != f14) {
            float fM50573q0 = m50573q0();
            this.f61910v0 = f14;
            float fM50573q02 = m50573q0();
            invalidateSelf();
            if (fM50573q0 != fM50573q02) {
                m50596z1();
            }
        }
    }
}

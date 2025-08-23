package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.material.C18818R;
import com.google.android.material.internal.C18977o;
import hl3.C32369a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p423m3.C46023c1;
import sl3.C69304a;
import tl3.C73236a;

/* loaded from: classes10.dex */
class ClockHandView extends View {

    /* renamed from: d */
    public final int f63144d;

    /* renamed from: e */
    public final TimeInterpolator f63145e;

    /* renamed from: f */
    public final ValueAnimator f63146f;

    /* renamed from: g */
    public boolean f63147g;

    /* renamed from: h */
    public float f63148h;

    /* renamed from: i */
    public float f63149i;

    /* renamed from: j */
    public boolean f63150j;

    /* renamed from: k */
    public final int f63151k;

    /* renamed from: l */
    public boolean f63152l;

    /* renamed from: m */
    public final List<InterfaceC19095b> f63153m;

    /* renamed from: n */
    public final int f63154n;

    /* renamed from: o */
    public final float f63155o;

    /* renamed from: p */
    public final Paint f63156p;

    /* renamed from: q */
    public final RectF f63157q;

    /* renamed from: r */
    public final int f63158r;

    /* renamed from: s */
    public float f63159s;

    /* renamed from: t */
    public boolean f63160t;

    /* renamed from: u */
    public double f63161u;

    /* renamed from: v */
    public int f63162v;

    /* renamed from: w */
    public int f63163w;

    /* renamed from: com.google.android.material.timepicker.ClockHandView$a */
    public class C19094a extends AnimatorListenerAdapter {
        public C19094a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    /* renamed from: com.google.android.material.timepicker.ClockHandView$b */
    public interface InterfaceC19095b {
        /* renamed from: a */
        void mo52048a(float f14, boolean z14);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C18818R.attr.materialClockStyle);
    }

    /* renamed from: a */
    public static /* synthetic */ void m52056a(ClockHandView clockHandView, ValueAnimator valueAnimator) {
        clockHandView.getClass();
        clockHandView.m52070o(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    /* renamed from: b */
    public void m52057b(InterfaceC19095b interfaceC19095b) {
        this.f63153m.add(interfaceC19095b);
    }

    /* renamed from: c */
    public final void m52058c(float f14, float f15) {
        this.f63163w = C69304a.m216513a((float) (getWidth() / 2), (float) (getHeight() / 2), f14, f15) > ((float) m52063h(2)) + C18977o.m51119c(getContext(), 12) ? 1 : 2;
    }

    /* renamed from: d */
    public final void m52059d(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f14 = width;
        float fM52063h = m52063h(this.f63163w);
        float fCos = (((float) Math.cos(this.f63161u)) * fM52063h) + f14;
        float f15 = height;
        float fSin = (fM52063h * ((float) Math.sin(this.f63161u))) + f15;
        this.f63156p.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f63154n, this.f63156p);
        double dSin = Math.sin(this.f63161u);
        double dCos = Math.cos(this.f63161u);
        this.f63156p.setStrokeWidth(this.f63158r);
        canvas.drawLine(f14, f15, width + ((int) (dCos * d)), height + ((int) (d * dSin)), this.f63156p);
        canvas.drawCircle(f14, f15, this.f63155o, this.f63156p);
    }

    /* renamed from: e */
    public RectF m52060e() {
        return this.f63157q;
    }

    /* renamed from: f */
    public final int m52061f(float f14, float f15) {
        int degrees = (int) Math.toDegrees(Math.atan2(f15 - (getHeight() / 2), f14 - (getWidth() / 2)));
        int i14 = degrees + 90;
        return i14 < 0 ? degrees + 450 : i14;
    }

    /* renamed from: g */
    public float m52062g() {
        return this.f63159s;
    }

    /* renamed from: h */
    public final int m52063h(int i14) {
        int i15 = this.f63162v;
        return i14 == 2 ? Math.round(i15 * 0.66f) : i15;
    }

    /* renamed from: i */
    public int m52064i() {
        return this.f63154n;
    }

    /* renamed from: j */
    public final Pair<Float, Float> m52065j(float f14) {
        float fM52062g = m52062g();
        if (Math.abs(fM52062g - f14) > 180.0f) {
            if (fM52062g > 180.0f && f14 < 180.0f) {
                f14 += 360.0f;
            }
            if (fM52062g < 180.0f && f14 > 180.0f) {
                fM52062g += 360.0f;
            }
        }
        return new Pair<>(Float.valueOf(fM52062g), Float.valueOf(f14));
    }

    /* renamed from: k */
    public final boolean m52066k(float f14, float f15, boolean z14, boolean z15, boolean z16) {
        float fM52061f = m52061f(f14, f15);
        boolean z17 = false;
        boolean z18 = m52062g() != fM52061f;
        if (z15 && z18) {
            return true;
        }
        if (!z18 && !z14) {
            return false;
        }
        if (z16 && this.f63147g) {
            z17 = true;
        }
        m52069n(fM52061f, z17);
        return true;
    }

    /* renamed from: l */
    public void m52067l(int i14) {
        this.f63162v = i14;
        invalidate();
    }

    /* renamed from: m */
    public void m52068m(float f14) {
        m52069n(f14, false);
    }

    /* renamed from: n */
    public void m52069n(float f14, boolean z14) {
        ValueAnimator valueAnimator = this.f63146f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z14) {
            m52070o(f14, false);
            return;
        }
        Pair<Float, Float> pairM52065j = m52065j(f14);
        this.f63146f.setFloatValues(((Float) pairM52065j.first).floatValue(), ((Float) pairM52065j.second).floatValue());
        this.f63146f.setDuration(this.f63144d);
        this.f63146f.setInterpolator(this.f63145e);
        this.f63146f.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ClockHandView.m52056a(this.f63185d, valueAnimator2);
            }
        });
        this.f63146f.addListener(new C19094a());
        this.f63146f.start();
    }

    /* renamed from: o */
    public final void m52070o(float f14, boolean z14) {
        float f15 = f14 % 360.0f;
        this.f63159s = f15;
        this.f63161u = Math.toRadians(f15 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fM52063h = m52063h(this.f63163w);
        float fCos = width + (((float) Math.cos(this.f63161u)) * fM52063h);
        float fSin = height + (fM52063h * ((float) Math.sin(this.f63161u)));
        RectF rectF = this.f63157q;
        int i14 = this.f63154n;
        rectF.set(fCos - i14, fSin - i14, fCos + i14, fSin + i14);
        Iterator<InterfaceC19095b> it = this.f63153m.iterator();
        while (it.hasNext()) {
            it.next().mo52048a(f15, z14);
        }
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m52059d(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        super.onLayout(z14, i14, i15, i16, i17);
        if (this.f63146f.isRunning()) {
            return;
        }
        m52068m(m52062g());
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z14;
        boolean z15;
        boolean z16;
        int actionMasked = motionEvent.getActionMasked();
        float x14 = motionEvent.getX();
        float y14 = motionEvent.getY();
        if (actionMasked == 0) {
            this.f63148h = x14;
            this.f63149i = y14;
            this.f63150j = true;
            this.f63160t = false;
            z14 = true;
            z15 = false;
            z16 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            int i14 = (int) (x14 - this.f63148h);
            int i15 = (int) (y14 - this.f63149i);
            this.f63150j = (i14 * i14) + (i15 * i15) > this.f63151k;
            z15 = this.f63160t;
            boolean z17 = actionMasked == 1;
            if (this.f63152l) {
                m52058c(x14, y14);
            }
            z16 = z17;
            z14 = false;
        } else {
            z15 = false;
            z14 = false;
            z16 = false;
        }
        this.f63160t = m52066k(x14, y14, z15, z14, z16) | this.f63160t;
        return true;
    }

    /* renamed from: p */
    public void m52071p(boolean z14) {
        if (this.f63152l && !z14) {
            this.f63163w = 1;
        }
        this.f63152l = z14;
        invalidate();
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        this.f63146f = new ValueAnimator();
        this.f63153m = new ArrayList();
        Paint paint = new Paint();
        this.f63156p = paint;
        this.f63157q = new RectF();
        this.f63163w = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18818R.styleable.ClockHandView, i14, C18818R.style.Widget_MaterialComponents_TimePicker_Clock);
        this.f63144d = C73236a.m230851f(context, C18818R.attr.motionDurationLong2, 200);
        this.f63145e = C73236a.m230852g(context, C18818R.attr.motionEasingEmphasizedInterpolator, C32369a.f121741b);
        this.f63162v = typedArrayObtainStyledAttributes.getDimensionPixelSize(C18818R.styleable.ClockHandView_materialCircleRadius, 0);
        this.f63154n = typedArrayObtainStyledAttributes.getDimensionPixelSize(C18818R.styleable.ClockHandView_selectorSize, 0);
        this.f63158r = getResources().getDimensionPixelSize(C18818R.dimen.material_clock_hand_stroke_width);
        this.f63155o = r7.getDimensionPixelSize(C18818R.dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(C18818R.styleable.ClockHandView_clockHandColor, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        m52068m(0.0f);
        this.f63151k = ViewConfiguration.get(context).getScaledTouchSlop();
        C46023c1.m145043y0(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }
}

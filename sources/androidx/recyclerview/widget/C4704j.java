package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.maps.api.configuration.DefaultConfiguration;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.google.android.gms.common.ConnectionResult;
import p423m3.C46023c1;

/* compiled from: FastScroller.java */
/* renamed from: androidx.recyclerview.widget.j */
/* loaded from: classes12.dex */
public class C4704j extends RecyclerView.AbstractC4677o implements RecyclerView.InterfaceC4682t {

    /* renamed from: D */
    public static final int[] f25957D = {R.attr.state_pressed};

    /* renamed from: E */
    public static final int[] f25958E = new int[0];

    /* renamed from: A */
    public int f25959A;

    /* renamed from: B */
    public final Runnable f25960B;

    /* renamed from: C */
    public final RecyclerView.AbstractC4683u f25961C;

    /* renamed from: a */
    public final int f25962a;

    /* renamed from: b */
    public final int f25963b;

    /* renamed from: c */
    public final StateListDrawable f25964c;

    /* renamed from: d */
    public final Drawable f25965d;

    /* renamed from: e */
    public final int f25966e;

    /* renamed from: f */
    public final int f25967f;

    /* renamed from: g */
    public final StateListDrawable f25968g;

    /* renamed from: h */
    public final Drawable f25969h;

    /* renamed from: i */
    public final int f25970i;

    /* renamed from: j */
    public final int f25971j;

    /* renamed from: k */
    public int f25972k;

    /* renamed from: l */
    public int f25973l;

    /* renamed from: m */
    public float f25974m;

    /* renamed from: n */
    public int f25975n;

    /* renamed from: o */
    public int f25976o;

    /* renamed from: p */
    public float f25977p;

    /* renamed from: s */
    public RecyclerView f25980s;

    /* renamed from: z */
    public final ValueAnimator f25987z;

    /* renamed from: q */
    public int f25978q = 0;

    /* renamed from: r */
    public int f25979r = 0;

    /* renamed from: t */
    public boolean f25981t = false;

    /* renamed from: u */
    public boolean f25982u = false;

    /* renamed from: v */
    public int f25983v = 0;

    /* renamed from: w */
    public int f25984w = 0;

    /* renamed from: x */
    public final int[] f25985x = new int[2];

    /* renamed from: y */
    public final int[] f25986y = new int[2];

    /* compiled from: FastScroller.java */
    /* renamed from: androidx.recyclerview.widget.j$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C4704j.this.m22533h(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        }
    }

    /* compiled from: FastScroller.java */
    /* renamed from: androidx.recyclerview.widget.j$b */
    public class b extends RecyclerView.AbstractC4683u {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4683u
        public void onScrolled(RecyclerView recyclerView, int i14, int i15) {
            C4704j.this.m22544s(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    /* compiled from: FastScroller.java */
    /* renamed from: androidx.recyclerview.widget.j$c */
    public class c extends AnimatorListenerAdapter {

        /* renamed from: d */
        public boolean f25990d = false;

        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f25990d = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f25990d) {
                this.f25990d = false;
                return;
            }
            if (((Float) C4704j.this.f25987z.getAnimatedValue()).floatValue() == 0.0f) {
                C4704j c4704j = C4704j.this;
                c4704j.f25959A = 0;
                c4704j.m22541p(0);
            } else {
                C4704j c4704j2 = C4704j.this;
                c4704j2.f25959A = 2;
                c4704j2.m22538m();
            }
        }
    }

    /* compiled from: FastScroller.java */
    /* renamed from: androidx.recyclerview.widget.j$d */
    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            C4704j.this.f25964c.setAlpha(iFloatValue);
            C4704j.this.f25965d.setAlpha(iFloatValue);
            C4704j.this.m22538m();
        }
    }

    public C4704j(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i14, int i15, int i16) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f25987z = valueAnimatorOfFloat;
        this.f25959A = 0;
        this.f25960B = new a();
        this.f25961C = new b();
        this.f25964c = stateListDrawable;
        this.f25965d = drawable;
        this.f25968g = stateListDrawable2;
        this.f25969h = drawable2;
        this.f25966e = Math.max(i14, stateListDrawable.getIntrinsicWidth());
        this.f25967f = Math.max(i14, drawable.getIntrinsicWidth());
        this.f25970i = Math.max(i14, stateListDrawable2.getIntrinsicWidth());
        this.f25971j = Math.max(i14, drawable2.getIntrinsicWidth());
        this.f25962a = i15;
        this.f25963b = i16;
        stateListDrawable.setAlpha(SuggestionResultType.REGION);
        drawable.setAlpha(SuggestionResultType.REGION);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new d());
        m22526a(recyclerView);
    }

    /* renamed from: a */
    public void m22526a(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f25980s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m22528c();
        }
        this.f25980s = recyclerView;
        if (recyclerView != null) {
            m22542q();
        }
    }

    /* renamed from: b */
    public final void m22527b() {
        this.f25980s.removeCallbacks(this.f25960B);
    }

    /* renamed from: c */
    public final void m22528c() {
        this.f25980s.removeItemDecoration(this);
        this.f25980s.removeOnItemTouchListener(this);
        this.f25980s.removeOnScrollListener(this.f25961C);
        m22527b();
    }

    /* renamed from: d */
    public final void m22529d(Canvas canvas) {
        int i14 = this.f25979r;
        int i15 = this.f25970i;
        int i16 = this.f25976o;
        int i17 = this.f25975n;
        this.f25968g.setBounds(0, 0, i17, i15);
        this.f25969h.setBounds(0, 0, this.f25978q, this.f25971j);
        canvas.translate(0.0f, i14 - i15);
        this.f25969h.draw(canvas);
        canvas.translate(i16 - (i17 / 2), 0.0f);
        this.f25968g.draw(canvas);
        canvas.translate(-r2, -r0);
    }

    /* renamed from: e */
    public final void m22530e(Canvas canvas) {
        int i14 = this.f25978q;
        int i15 = this.f25966e;
        int i16 = i14 - i15;
        int i17 = this.f25973l;
        int i18 = this.f25972k;
        int i19 = i17 - (i18 / 2);
        this.f25964c.setBounds(0, 0, i15, i18);
        this.f25965d.setBounds(0, 0, this.f25967f, this.f25979r);
        if (!m22535j()) {
            canvas.translate(i16, 0.0f);
            this.f25965d.draw(canvas);
            canvas.translate(0.0f, i19);
            this.f25964c.draw(canvas);
            canvas.translate(-i16, -i19);
            return;
        }
        this.f25965d.draw(canvas);
        canvas.translate(this.f25966e, i19);
        canvas.scale(-1.0f, 1.0f);
        this.f25964c.draw(canvas);
        canvas.scale(-1.0f, 1.0f);
        canvas.translate(-this.f25966e, -i19);
    }

    /* renamed from: f */
    public final int[] m22531f() {
        int[] iArr = this.f25986y;
        int i14 = this.f25963b;
        iArr[0] = i14;
        iArr[1] = this.f25978q - i14;
        return iArr;
    }

    /* renamed from: g */
    public final int[] m22532g() {
        int[] iArr = this.f25985x;
        int i14 = this.f25963b;
        iArr[0] = i14;
        iArr[1] = this.f25979r - i14;
        return iArr;
    }

    /* renamed from: h */
    public void m22533h(int i14) {
        int i15 = this.f25959A;
        if (i15 == 1) {
            this.f25987z.cancel();
        } else if (i15 != 2) {
            return;
        }
        this.f25959A = 3;
        ValueAnimator valueAnimator = this.f25987z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f25987z.setDuration(i14);
        this.f25987z.start();
    }

    /* renamed from: i */
    public final void m22534i(float f14) {
        int[] iArrM22531f = m22531f();
        float fMax = Math.max(iArrM22531f[0], Math.min(iArrM22531f[1], f14));
        if (Math.abs(this.f25976o - fMax) < 2.0f) {
            return;
        }
        int iM22540o = m22540o(this.f25977p, fMax, iArrM22531f, this.f25980s.computeHorizontalScrollRange(), this.f25980s.computeHorizontalScrollOffset(), this.f25978q);
        if (iM22540o != 0) {
            this.f25980s.scrollBy(iM22540o, 0);
        }
        this.f25977p = fMax;
    }

    /* renamed from: j */
    public final boolean m22535j() {
        return C46023c1.m145044z(this.f25980s) == 1;
    }

    /* renamed from: k */
    public boolean m22536k(float f14, float f15) {
        if (f15 < this.f25979r - this.f25970i) {
            return false;
        }
        int i14 = this.f25976o;
        int i15 = this.f25975n;
        return f14 >= ((float) (i14 - (i15 / 2))) && f14 <= ((float) (i14 + (i15 / 2)));
    }

    /* renamed from: l */
    public boolean m22537l(float f14, float f15) {
        if (m22535j()) {
            if (f14 > this.f25966e) {
                return false;
            }
        } else if (f14 < this.f25978q - this.f25966e) {
            return false;
        }
        int i14 = this.f25973l;
        int i15 = this.f25972k;
        return f15 >= ((float) (i14 - (i15 / 2))) && f15 <= ((float) (i14 + (i15 / 2)));
    }

    /* renamed from: m */
    public void m22538m() {
        this.f25980s.invalidate();
    }

    /* renamed from: n */
    public final void m22539n(int i14) {
        m22527b();
        this.f25980s.postDelayed(this.f25960B, i14);
    }

    /* renamed from: o */
    public final int m22540o(float f14, float f15, int[] iArr, int i14, int i15, int i16) {
        int i17 = iArr[1] - iArr[0];
        if (i17 == 0) {
            return 0;
        }
        int i18 = i14 - i16;
        int i19 = (int) (((f15 - f14) / i17) * i18);
        int i24 = i15 + i19;
        if (i24 >= i18 || i24 < 0) {
            return 0;
        }
        return i19;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4677o
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.C4659a0 c4659a0) {
        if (this.f25978q != this.f25980s.getWidth() || this.f25979r != this.f25980s.getHeight()) {
            this.f25978q = this.f25980s.getWidth();
            this.f25979r = this.f25980s.getHeight();
            m22541p(0);
        } else if (this.f25959A != 0) {
            if (this.f25981t) {
                m22530e(canvas);
            }
            if (this.f25982u) {
                m22529d(canvas);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC4682t
    public boolean onInterceptTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        int i14 = this.f25983v;
        if (i14 != 1) {
            return i14 == 2;
        }
        boolean zM22537l = m22537l(motionEvent.getX(), motionEvent.getY());
        boolean zM22536k = m22536k(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0 || (!zM22537l && !zM22536k)) {
            return false;
        }
        if (zM22536k) {
            this.f25984w = 1;
            this.f25977p = (int) motionEvent.getX();
        } else if (zM22537l) {
            this.f25984w = 2;
            this.f25974m = (int) motionEvent.getY();
        }
        m22541p(2);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC4682t
    public void onTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        if (this.f25983v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zM22537l = m22537l(motionEvent.getX(), motionEvent.getY());
            boolean zM22536k = m22536k(motionEvent.getX(), motionEvent.getY());
            if (zM22537l || zM22536k) {
                if (zM22536k) {
                    this.f25984w = 1;
                    this.f25977p = (int) motionEvent.getX();
                } else if (zM22537l) {
                    this.f25984w = 2;
                    this.f25974m = (int) motionEvent.getY();
                }
                m22541p(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f25983v == 2) {
            this.f25974m = 0.0f;
            this.f25977p = 0.0f;
            m22541p(1);
            this.f25984w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f25983v == 2) {
            m22543r();
            if (this.f25984w == 1) {
                m22534i(motionEvent.getX());
            }
            if (this.f25984w == 2) {
                m22545t(motionEvent.getY());
            }
        }
    }

    /* renamed from: p */
    public void m22541p(int i14) {
        if (i14 == 2 && this.f25983v != 2) {
            this.f25964c.setState(f25957D);
            m22527b();
        }
        if (i14 == 0) {
            m22538m();
        } else {
            m22543r();
        }
        if (this.f25983v == 2 && i14 != 2) {
            this.f25964c.setState(f25958E);
            m22539n(DefaultConfiguration.navigationWalkingLimit);
        } else if (i14 == 1) {
            m22539n(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
        }
        this.f25983v = i14;
    }

    /* renamed from: q */
    public final void m22542q() {
        this.f25980s.addItemDecoration(this);
        this.f25980s.addOnItemTouchListener(this);
        this.f25980s.addOnScrollListener(this.f25961C);
    }

    /* renamed from: r */
    public void m22543r() {
        int i14 = this.f25959A;
        if (i14 != 0) {
            if (i14 != 3) {
                return;
            } else {
                this.f25987z.cancel();
            }
        }
        this.f25959A = 1;
        ValueAnimator valueAnimator = this.f25987z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f25987z.setDuration(500L);
        this.f25987z.setStartDelay(0L);
        this.f25987z.start();
    }

    /* renamed from: s */
    public void m22544s(int i14, int i15) {
        int iComputeVerticalScrollRange = this.f25980s.computeVerticalScrollRange();
        int i16 = this.f25979r;
        this.f25981t = iComputeVerticalScrollRange - i16 > 0 && i16 >= this.f25962a;
        int iComputeHorizontalScrollRange = this.f25980s.computeHorizontalScrollRange();
        int i17 = this.f25978q;
        boolean z14 = iComputeHorizontalScrollRange - i17 > 0 && i17 >= this.f25962a;
        this.f25982u = z14;
        boolean z15 = this.f25981t;
        if (!z15 && !z14) {
            if (this.f25983v != 0) {
                m22541p(0);
                return;
            }
            return;
        }
        if (z15) {
            float f14 = i16;
            this.f25973l = (int) ((f14 * (i15 + (f14 / 2.0f))) / iComputeVerticalScrollRange);
            this.f25972k = Math.min(i16, (i16 * i16) / iComputeVerticalScrollRange);
        }
        if (this.f25982u) {
            float f15 = i17;
            this.f25976o = (int) ((f15 * (i14 + (f15 / 2.0f))) / iComputeHorizontalScrollRange);
            this.f25975n = Math.min(i17, (i17 * i17) / iComputeHorizontalScrollRange);
        }
        int i18 = this.f25983v;
        if (i18 == 0 || i18 == 1) {
            m22541p(1);
        }
    }

    /* renamed from: t */
    public final void m22545t(float f14) {
        int[] iArrM22532g = m22532g();
        float fMax = Math.max(iArrM22532g[0], Math.min(iArrM22532g[1], f14));
        if (Math.abs(this.f25973l - fMax) < 2.0f) {
            return;
        }
        int iM22540o = m22540o(this.f25974m, fMax, iArrM22532g, this.f25980s.computeVerticalScrollRange(), this.f25980s.computeVerticalScrollOffset(), this.f25979r);
        if (iM22540o != 0) {
            this.f25980s.scrollBy(0, iM22540o);
        }
        this.f25974m = fMax;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC4682t
    public void onRequestDisallowInterceptTouchEvent(boolean z14) {
    }
}

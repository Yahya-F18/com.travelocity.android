package androidx.customview.widget;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import java.util.Arrays;
import p423m3.C46023c1;

/* compiled from: ViewDragHelper.java */
/* renamed from: androidx.customview.widget.c */
/* loaded from: classes.dex */
public class C3858c {

    /* renamed from: x */
    public static final Interpolator f21431x = new a();

    /* renamed from: a */
    public int f21432a;

    /* renamed from: b */
    public int f21433b;

    /* renamed from: d */
    public float[] f21435d;

    /* renamed from: e */
    public float[] f21436e;

    /* renamed from: f */
    public float[] f21437f;

    /* renamed from: g */
    public float[] f21438g;

    /* renamed from: h */
    public int[] f21439h;

    /* renamed from: i */
    public int[] f21440i;

    /* renamed from: j */
    public int[] f21441j;

    /* renamed from: k */
    public int f21442k;

    /* renamed from: l */
    public VelocityTracker f21443l;

    /* renamed from: m */
    public float f21444m;

    /* renamed from: n */
    public float f21445n;

    /* renamed from: o */
    public int f21446o;

    /* renamed from: p */
    public final int f21447p;

    /* renamed from: q */
    public int f21448q;

    /* renamed from: r */
    public OverScroller f21449r;

    /* renamed from: s */
    public final c f21450s;

    /* renamed from: t */
    public View f21451t;

    /* renamed from: u */
    public boolean f21452u;

    /* renamed from: v */
    public final ViewGroup f21453v;

    /* renamed from: c */
    public int f21434c = -1;

    /* renamed from: w */
    public final Runnable f21454w = new b();

    /* compiled from: ViewDragHelper.java */
    /* renamed from: androidx.customview.widget.c$a */
    public class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f14) {
            float f15 = f14 - 1.0f;
            return (f15 * f15 * f15 * f15 * f15) + 1.0f;
        }
    }

    /* compiled from: ViewDragHelper.java */
    /* renamed from: androidx.customview.widget.c$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3858c.this.m16906J(0);
        }
    }

    public C3858c(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull c cVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (cVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f21453v = viewGroup;
        this.f21450s = cVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i14 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f21447p = i14;
        this.f21446o = i14;
        this.f21433b = viewConfiguration.getScaledTouchSlop();
        this.f21444m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f21445n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f21449r = new OverScroller(context, f21431x);
    }

    /* renamed from: n */
    public static C3858c m16895n(@NonNull ViewGroup viewGroup, float f14, @NonNull c cVar) {
        C3858c c3858cM16896o = m16896o(viewGroup, cVar);
        c3858cM16896o.f21433b = (int) (c3858cM16896o.f21433b * (1.0f / f14));
        return c3858cM16896o;
    }

    /* renamed from: o */
    public static C3858c m16896o(@NonNull ViewGroup viewGroup, @NonNull c cVar) {
        return new C3858c(viewGroup.getContext(), viewGroup, cVar);
    }

    /* renamed from: A */
    public boolean m16897A(int i14, int i15) {
        return m16900D(this.f21451t, i14, i15);
    }

    /* renamed from: B */
    public boolean m16898B(int i14) {
        return (this.f21442k & (1 << i14)) != 0;
    }

    /* renamed from: C */
    public final boolean m16899C(int i14) {
        if (m16898B(i14)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i14 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    /* renamed from: D */
    public boolean m16900D(View view, int i14, int i15) {
        return view != null && i14 >= view.getLeft() && i14 < view.getRight() && i15 >= view.getTop() && i15 < view.getBottom();
    }

    /* renamed from: E */
    public void m16901E(@NonNull MotionEvent motionEvent) {
        int i14;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m16912a();
        }
        if (this.f21443l == null) {
            this.f21443l = VelocityTracker.obtain();
        }
        this.f21443l.addMovement(motionEvent);
        int i15 = 0;
        if (actionMasked == 0) {
            float x14 = motionEvent.getX();
            float y14 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewM16929t = m16929t((int) x14, (int) y14);
            m16904H(x14, y14, pointerId);
            m16911O(viewM16929t, pointerId);
            int i16 = this.f21439h[pointerId];
            int i17 = this.f21448q;
            if ((i16 & i17) != 0) {
                this.f21450s.onEdgeTouched(i16 & i17, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f21432a == 1) {
                m16902F();
            }
            m16912a();
            return;
        }
        if (actionMasked == 2) {
            if (this.f21432a == 1) {
                if (m16899C(this.f21434c)) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f21434c);
                    float x15 = motionEvent.getX(iFindPointerIndex);
                    float y15 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.f21437f;
                    int i18 = this.f21434c;
                    int i19 = (int) (x15 - fArr[i18]);
                    int i24 = (int) (y15 - this.f21438g[i18]);
                    m16927r(this.f21451t.getLeft() + i19, this.f21451t.getTop() + i24, i19, i24);
                    m16905I(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = motionEvent.getPointerCount();
            while (i15 < pointerCount) {
                int pointerId2 = motionEvent.getPointerId(i15);
                if (m16899C(pointerId2)) {
                    float x16 = motionEvent.getX(i15);
                    float y16 = motionEvent.getY(i15);
                    float f14 = x16 - this.f21435d[pointerId2];
                    float f15 = y16 - this.f21436e[pointerId2];
                    m16903G(f14, f15, pointerId2);
                    if (this.f21432a != 1) {
                        View viewM16929t2 = m16929t((int) x16, (int) y16);
                        if (m16917f(viewM16929t2, f14, f15) && m16911O(viewM16929t2, pointerId2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i15++;
            }
            m16905I(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f21432a == 1) {
                m16925p(0.0f, 0.0f);
            }
            m16912a();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x17 = motionEvent.getX(actionIndex);
            float y17 = motionEvent.getY(actionIndex);
            m16904H(x17, y17, pointerId3);
            if (this.f21432a != 0) {
                if (m16897A((int) x17, (int) y17)) {
                    m16911O(this.f21451t, pointerId3);
                    return;
                }
                return;
            } else {
                m16911O(m16929t((int) x17, (int) y17), pointerId3);
                int i25 = this.f21439h[pointerId3];
                int i26 = this.f21448q;
                if ((i25 & i26) != 0) {
                    this.f21450s.onEdgeTouched(i25 & i26, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f21432a == 1 && pointerId4 == this.f21434c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i15 >= pointerCount2) {
                    i14 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i15);
                if (pointerId5 != this.f21434c) {
                    View viewM16929t3 = m16929t((int) motionEvent.getX(i15), (int) motionEvent.getY(i15));
                    View view = this.f21451t;
                    if (viewM16929t3 == view && m16911O(view, pointerId5)) {
                        i14 = this.f21434c;
                        break;
                    }
                }
                i15++;
            }
            if (i14 == -1) {
                m16902F();
            }
        }
        m16921j(pointerId4);
    }

    /* renamed from: F */
    public final void m16902F() {
        this.f21443l.computeCurrentVelocity(1000, this.f21444m);
        m16925p(m16918g(this.f21443l.getXVelocity(this.f21434c), this.f21445n, this.f21444m), m16918g(this.f21443l.getYVelocity(this.f21434c), this.f21445n, this.f21444m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.customview.widget.c$c] */
    /* renamed from: G */
    public final void m16903G(float f14, float f15, int i14) {
        boolean zM16914c = m16914c(f14, f15, i14, 1);
        boolean z14 = zM16914c;
        if (m16914c(f15, f14, i14, 4)) {
            z14 = (zM16914c ? 1 : 0) | 4;
        }
        boolean z15 = z14;
        if (m16914c(f14, f15, i14, 2)) {
            z15 = (z14 ? 1 : 0) | 2;
        }
        ?? r04 = z15;
        if (m16914c(f15, f14, i14, 8)) {
            r04 = (z15 ? 1 : 0) | 8;
        }
        if (r04 != 0) {
            int[] iArr = this.f21440i;
            iArr[i14] = iArr[i14] | r04;
            this.f21450s.onEdgeDragStarted(r04, i14);
        }
    }

    /* renamed from: H */
    public final void m16904H(float f14, float f15, int i14) {
        m16928s(i14);
        float[] fArr = this.f21435d;
        this.f21437f[i14] = f14;
        fArr[i14] = f14;
        float[] fArr2 = this.f21436e;
        this.f21438g[i14] = f15;
        fArr2[i14] = f15;
        this.f21439h[i14] = m16933x((int) f14, (int) f15);
        this.f21442k |= 1 << i14;
    }

    /* renamed from: I */
    public final void m16905I(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i14 = 0; i14 < pointerCount; i14++) {
            int pointerId = motionEvent.getPointerId(i14);
            if (m16899C(pointerId)) {
                float x14 = motionEvent.getX(i14);
                float y14 = motionEvent.getY(i14);
                this.f21437f[pointerId] = x14;
                this.f21438g[pointerId] = y14;
            }
        }
    }

    /* renamed from: J */
    public void m16906J(int i14) {
        this.f21453v.removeCallbacks(this.f21454w);
        if (this.f21432a != i14) {
            this.f21432a = i14;
            this.f21450s.onViewDragStateChanged(i14);
            if (this.f21432a == 0) {
                this.f21451t = null;
            }
        }
    }

    /* renamed from: K */
    public void m16907K(int i14) {
        this.f21446o = i14;
    }

    /* renamed from: L */
    public boolean m16908L(int i14, int i15) {
        if (this.f21452u) {
            return m16930u(i14, i15, (int) this.f21443l.getXVelocity(this.f21434c), (int) this.f21443l.getYVelocity(this.f21434c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0101  */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m16909M(@androidx.annotation.NonNull android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.C3858c.m16909M(android.view.MotionEvent):boolean");
    }

    /* renamed from: N */
    public boolean m16910N(@NonNull View view, int i14, int i15) {
        this.f21451t = view;
        this.f21434c = -1;
        boolean zM16930u = m16930u(i14, i15, 0, 0);
        if (!zM16930u && this.f21432a == 0 && this.f21451t != null) {
            this.f21451t = null;
        }
        return zM16930u;
    }

    /* renamed from: O */
    public boolean m16911O(View view, int i14) {
        if (view == this.f21451t && this.f21434c == i14) {
            return true;
        }
        if (view == null || !this.f21450s.tryCaptureView(view, i14)) {
            return false;
        }
        this.f21434c = i14;
        m16913b(view, i14);
        return true;
    }

    /* renamed from: a */
    public void m16912a() {
        this.f21434c = -1;
        m16920i();
        VelocityTracker velocityTracker = this.f21443l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f21443l = null;
        }
    }

    /* renamed from: b */
    public void m16913b(@NonNull View view, int i14) {
        if (view.getParent() == this.f21453v) {
            this.f21451t = view;
            this.f21434c = i14;
            this.f21450s.onViewCaptured(view, i14);
            m16906J(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f21453v + ")");
    }

    /* renamed from: c */
    public final boolean m16914c(float f14, float f15, int i14, int i15) {
        float fAbs = Math.abs(f14);
        float fAbs2 = Math.abs(f15);
        if ((this.f21439h[i14] & i15) == i15 && (this.f21448q & i15) != 0 && (this.f21441j[i14] & i15) != i15 && (this.f21440i[i14] & i15) != i15) {
            int i16 = this.f21433b;
            if (fAbs > i16 || fAbs2 > i16) {
                if (fAbs < fAbs2 * 0.5f && this.f21450s.onEdgeLock(i15)) {
                    int[] iArr = this.f21441j;
                    iArr[i14] = iArr[i14] | i15;
                    return false;
                }
                if ((this.f21440i[i14] & i15) == 0 && fAbs > this.f21433b) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: d */
    public boolean m16915d(int i14) {
        int length = this.f21435d.length;
        for (int i15 = 0; i15 < length; i15++) {
            if (m16916e(i14, i15)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public boolean m16916e(int i14, int i15) {
        if (!m16898B(i15)) {
            return false;
        }
        boolean z14 = (i14 & 1) == 1;
        boolean z15 = (i14 & 2) == 2;
        float f14 = this.f21437f[i15] - this.f21435d[i15];
        float f15 = this.f21438g[i15] - this.f21436e[i15];
        if (!z14 || !z15) {
            return z14 ? Math.abs(f14) > ((float) this.f21433b) : z15 && Math.abs(f15) > ((float) this.f21433b);
        }
        float f16 = (f14 * f14) + (f15 * f15);
        int i16 = this.f21433b;
        return f16 > ((float) (i16 * i16));
    }

    /* renamed from: f */
    public final boolean m16917f(View view, float f14, float f15) {
        if (view == null) {
            return false;
        }
        boolean z14 = this.f21450s.getViewHorizontalDragRange(view) > 0;
        boolean z15 = this.f21450s.getViewVerticalDragRange(view) > 0;
        if (!z14 || !z15) {
            return z14 ? Math.abs(f14) > ((float) this.f21433b) : z15 && Math.abs(f15) > ((float) this.f21433b);
        }
        float f16 = (f14 * f14) + (f15 * f15);
        int i14 = this.f21433b;
        return f16 > ((float) (i14 * i14));
    }

    /* renamed from: g */
    public final float m16918g(float f14, float f15, float f16) {
        float fAbs = Math.abs(f14);
        if (fAbs < f15) {
            return 0.0f;
        }
        return fAbs > f16 ? f14 > 0.0f ? f16 : -f16 : f14;
    }

    /* renamed from: h */
    public final int m16919h(int i14, int i15, int i16) {
        int iAbs = Math.abs(i14);
        if (iAbs < i15) {
            return 0;
        }
        return iAbs > i16 ? i14 > 0 ? i16 : -i16 : i14;
    }

    /* renamed from: i */
    public final void m16920i() {
        float[] fArr = this.f21435d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f21436e, 0.0f);
        Arrays.fill(this.f21437f, 0.0f);
        Arrays.fill(this.f21438g, 0.0f);
        Arrays.fill(this.f21439h, 0);
        Arrays.fill(this.f21440i, 0);
        Arrays.fill(this.f21441j, 0);
        this.f21442k = 0;
    }

    /* renamed from: j */
    public final void m16921j(int i14) {
        if (this.f21435d == null || !m16898B(i14)) {
            return;
        }
        this.f21435d[i14] = 0.0f;
        this.f21436e[i14] = 0.0f;
        this.f21437f[i14] = 0.0f;
        this.f21438g[i14] = 0.0f;
        this.f21439h[i14] = 0;
        this.f21440i[i14] = 0;
        this.f21441j[i14] = 0;
        this.f21442k = (~(1 << i14)) & this.f21442k;
    }

    /* renamed from: k */
    public final int m16922k(int i14, int i15, int i16) {
        if (i14 == 0) {
            return 0;
        }
        int width = this.f21453v.getWidth();
        float f14 = width / 2;
        float fM16926q = f14 + (m16926q(Math.min(1.0f, Math.abs(i14) / width)) * f14);
        int iAbs = Math.abs(i15);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fM16926q / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i14) / i16) + 1.0f) * 256.0f), 600);
    }

    /* renamed from: l */
    public final int m16923l(View view, int i14, int i15, int i16, int i17) {
        float f14;
        float f15;
        float f16;
        float f17;
        int iM16919h = m16919h(i16, (int) this.f21445n, (int) this.f21444m);
        int iM16919h2 = m16919h(i17, (int) this.f21445n, (int) this.f21444m);
        int iAbs = Math.abs(i14);
        int iAbs2 = Math.abs(i15);
        int iAbs3 = Math.abs(iM16919h);
        int iAbs4 = Math.abs(iM16919h2);
        int i18 = iAbs3 + iAbs4;
        int i19 = iAbs + iAbs2;
        if (iM16919h != 0) {
            f14 = iAbs3;
            f15 = i18;
        } else {
            f14 = iAbs;
            f15 = i19;
        }
        float f18 = f14 / f15;
        if (iM16919h2 != 0) {
            f16 = iAbs4;
            f17 = i18;
        } else {
            f16 = iAbs2;
            f17 = i19;
        }
        return (int) ((m16922k(i14, iM16919h, this.f21450s.getViewHorizontalDragRange(view)) * f18) + (m16922k(i15, iM16919h2, this.f21450s.getViewVerticalDragRange(view)) * (f16 / f17)));
    }

    /* renamed from: m */
    public boolean m16924m(boolean z14) {
        if (this.f21432a == 2) {
            boolean zComputeScrollOffset = this.f21449r.computeScrollOffset();
            int currX = this.f21449r.getCurrX();
            int currY = this.f21449r.getCurrY();
            int left = currX - this.f21451t.getLeft();
            int top = currY - this.f21451t.getTop();
            if (left != 0) {
                C46023c1.m144991X(this.f21451t, left);
            }
            if (top != 0) {
                C46023c1.m144992Y(this.f21451t, top);
            }
            if (left != 0 || top != 0) {
                this.f21450s.onViewPositionChanged(this.f21451t, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f21449r.getFinalX() && currY == this.f21449r.getFinalY()) {
                this.f21449r.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z14) {
                    this.f21453v.post(this.f21454w);
                } else {
                    m16906J(0);
                }
            }
        }
        return this.f21432a == 2;
    }

    /* renamed from: p */
    public final void m16925p(float f14, float f15) {
        this.f21452u = true;
        this.f21450s.onViewReleased(this.f21451t, f14, f15);
        this.f21452u = false;
        if (this.f21432a == 1) {
            m16906J(0);
        }
    }

    /* renamed from: q */
    public final float m16926q(float f14) {
        return (float) Math.sin((f14 - 0.5f) * 0.47123894f);
    }

    /* renamed from: r */
    public final void m16927r(int i14, int i15, int i16, int i17) {
        int left = this.f21451t.getLeft();
        int top = this.f21451t.getTop();
        if (i16 != 0) {
            i14 = this.f21450s.clampViewPositionHorizontal(this.f21451t, i14, i16);
            C46023c1.m144991X(this.f21451t, i14 - left);
        }
        int i18 = i14;
        if (i17 != 0) {
            i15 = this.f21450s.clampViewPositionVertical(this.f21451t, i15, i17);
            C46023c1.m144992Y(this.f21451t, i15 - top);
        }
        int i19 = i15;
        if (i16 == 0 && i17 == 0) {
            return;
        }
        this.f21450s.onViewPositionChanged(this.f21451t, i18, i19, i18 - left, i19 - top);
    }

    /* renamed from: s */
    public final void m16928s(int i14) {
        float[] fArr = this.f21435d;
        if (fArr == null || fArr.length <= i14) {
            int i15 = i14 + 1;
            float[] fArr2 = new float[i15];
            float[] fArr3 = new float[i15];
            float[] fArr4 = new float[i15];
            float[] fArr5 = new float[i15];
            int[] iArr = new int[i15];
            int[] iArr2 = new int[i15];
            int[] iArr3 = new int[i15];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f21436e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f21437f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f21438g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f21439h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f21440i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f21441j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f21435d = fArr2;
            this.f21436e = fArr3;
            this.f21437f = fArr4;
            this.f21438g = fArr5;
            this.f21439h = iArr;
            this.f21440i = iArr2;
            this.f21441j = iArr3;
        }
    }

    /* renamed from: t */
    public View m16929t(int i14, int i15) {
        for (int childCount = this.f21453v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f21453v.getChildAt(this.f21450s.getOrderedChildIndex(childCount));
            if (i14 >= childAt.getLeft() && i14 < childAt.getRight() && i15 >= childAt.getTop() && i15 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: u */
    public final boolean m16930u(int i14, int i15, int i16, int i17) {
        int left = this.f21451t.getLeft();
        int top = this.f21451t.getTop();
        int i18 = i14 - left;
        int i19 = i15 - top;
        if (i18 == 0 && i19 == 0) {
            this.f21449r.abortAnimation();
            m16906J(0);
            return false;
        }
        this.f21449r.startScroll(left, top, i18, i19, m16923l(this.f21451t, i18, i19, i16, i17));
        m16906J(2);
        return true;
    }

    /* renamed from: v */
    public int m16931v() {
        return this.f21447p;
    }

    /* renamed from: w */
    public int m16932w() {
        return this.f21446o;
    }

    /* renamed from: x */
    public final int m16933x(int i14, int i15) {
        int i16 = i14 < this.f21453v.getLeft() + this.f21446o ? 1 : 0;
        if (i15 < this.f21453v.getTop() + this.f21446o) {
            i16 |= 4;
        }
        if (i14 > this.f21453v.getRight() - this.f21446o) {
            i16 |= 2;
        }
        return i15 > this.f21453v.getBottom() - this.f21446o ? i16 | 8 : i16;
    }

    /* renamed from: y */
    public int m16934y() {
        return this.f21433b;
    }

    /* renamed from: z */
    public int m16935z() {
        return this.f21432a;
    }

    /* compiled from: ViewDragHelper.java */
    /* renamed from: androidx.customview.widget.c$c */
    public static abstract class c {
        public int clampViewPositionHorizontal(@NonNull View view, int i14, int i15) {
            return 0;
        }

        public int clampViewPositionVertical(@NonNull View view, int i14, int i15) {
            return 0;
        }

        public int getViewHorizontalDragRange(@NonNull View view) {
            return 0;
        }

        public int getViewVerticalDragRange(@NonNull View view) {
            return 0;
        }

        public boolean onEdgeLock(int i14) {
            return false;
        }

        public abstract boolean tryCaptureView(@NonNull View view, int i14);

        public int getOrderedChildIndex(int i14) {
            return i14;
        }

        public void onViewDragStateChanged(int i14) {
        }

        public void onEdgeDragStarted(int i14, int i15) {
        }

        public void onEdgeTouched(int i14, int i15) {
        }

        public void onViewCaptured(@NonNull View view, int i14) {
        }

        public void onViewReleased(@NonNull View view, float f14, float f15) {
        }

        public void onViewPositionChanged(@NonNull View view, int i14, int i15, int i16, int i17) {
        }
    }
}

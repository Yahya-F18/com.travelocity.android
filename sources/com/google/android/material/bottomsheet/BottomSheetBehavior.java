package com.google.android.material.bottomsheet;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.C3858c;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.google.android.material.C18818R;
import com.google.android.material.internal.C18977o;
import com.google.android.material.shape.C19006a;
import com.google.android.material.shape.MaterialShapeDrawable;
import il3.C34900a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p259g3.C28834a;
import p423m3.C46023c1;
import p438n3.C53645j;
import p438n3.InterfaceC53648m;
import vl3.C78028c;

/* loaded from: classes10.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.AbstractC3722c<V> {

    /* renamed from: h0 */
    public static final int f61560h0 = C18818R.style.Widget_Design_BottomSheet_Modal;

    /* renamed from: A */
    public boolean f61561A;

    /* renamed from: B */
    public final BottomSheetBehavior<V>.C18872g f61562B;

    /* renamed from: C */
    public ValueAnimator f61563C;

    /* renamed from: D */
    public int f61564D;

    /* renamed from: E */
    public int f61565E;

    /* renamed from: F */
    public int f61566F;

    /* renamed from: G */
    public float f61567G;

    /* renamed from: H */
    public int f61568H;

    /* renamed from: I */
    public float f61569I;

    /* renamed from: J */
    public boolean f61570J;

    /* renamed from: K */
    public boolean f61571K;

    /* renamed from: L */
    public boolean f61572L;

    /* renamed from: M */
    public int f61573M;

    /* renamed from: N */
    public int f61574N;

    /* renamed from: O */
    public C3858c f61575O;

    /* renamed from: P */
    public boolean f61576P;

    /* renamed from: Q */
    public int f61577Q;

    /* renamed from: R */
    public boolean f61578R;

    /* renamed from: S */
    public float f61579S;

    /* renamed from: T */
    public int f61580T;

    /* renamed from: U */
    public int f61581U;

    /* renamed from: V */
    public int f61582V;

    /* renamed from: W */
    public WeakReference<V> f61583W;

    /* renamed from: X */
    public WeakReference<View> f61584X;

    /* renamed from: Y */
    public WeakReference<View> f61585Y;

    /* renamed from: Z */
    @NonNull
    public final ArrayList<AbstractC18871f> f61586Z;

    /* renamed from: a */
    public int f61587a;

    /* renamed from: a0 */
    public VelocityTracker f61588a0;

    /* renamed from: b */
    public boolean f61589b;

    /* renamed from: b0 */
    public int f61590b0;

    /* renamed from: c */
    public boolean f61591c;

    /* renamed from: c0 */
    public int f61592c0;

    /* renamed from: d */
    public float f61593d;

    /* renamed from: d0 */
    public boolean f61594d0;

    /* renamed from: e */
    public int f61595e;

    /* renamed from: e0 */
    public Map<View, Integer> f61596e0;

    /* renamed from: f */
    public int f61597f;

    /* renamed from: f0 */
    public final SparseIntArray f61598f0;

    /* renamed from: g */
    public boolean f61599g;

    /* renamed from: g0 */
    public final C3858c.c f61600g0;

    /* renamed from: h */
    public int f61601h;

    /* renamed from: i */
    public int f61602i;

    /* renamed from: j */
    public MaterialShapeDrawable f61603j;

    /* renamed from: k */
    public ColorStateList f61604k;

    /* renamed from: l */
    public int f61605l;

    /* renamed from: m */
    public int f61606m;

    /* renamed from: n */
    public int f61607n;

    /* renamed from: o */
    public boolean f61608o;

    /* renamed from: p */
    public boolean f61609p;

    /* renamed from: q */
    public boolean f61610q;

    /* renamed from: r */
    public boolean f61611r;

    /* renamed from: s */
    public boolean f61612s;

    /* renamed from: t */
    public boolean f61613t;

    /* renamed from: u */
    public boolean f61614u;

    /* renamed from: v */
    public boolean f61615v;

    /* renamed from: w */
    public int f61616w;

    /* renamed from: x */
    public int f61617x;

    /* renamed from: y */
    public boolean f61618y;

    /* renamed from: z */
    public C19006a f61619z;

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$a */
    public class RunnableC18866a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ View f61625d;

        /* renamed from: e */
        public final /* synthetic */ int f61626e;

        public RunnableC18866a(View view, int i14) {
            this.f61625d = view;
            this.f61626e = i14;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.m50154t0(this.f61625d, this.f61626e, false);
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$b */
    public class C18867b implements ValueAnimator.AnimatorUpdateListener {
        public C18867b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f61603j != null) {
                BottomSheetBehavior.this.f61603j.m51286c0(fFloatValue);
            }
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$c */
    public class C18868c implements C18977o.d {

        /* renamed from: a */
        public final /* synthetic */ boolean f61629a;

        public C18868c(boolean z14) {
            this.f61629a = z14;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0080  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00a3  */
        @Override // com.google.android.material.internal.C18977o.d
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public p423m3.C46032e2 mo50169a(android.view.View r11, p423m3.C46032e2 r12, com.google.android.material.internal.C18977o.e r13) {
            /*
                r10 = this;
                int r0 = p423m3.C46032e2.l.m145242i()
                c3.c r0 = r12.m145178f(r0)
                int r1 = p423m3.C46032e2.l.m145239f()
                c3.c r1 = r12.m145178f(r1)
                com.google.android.material.bottomsheet.BottomSheetBehavior r2 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r3 = r0.f38453b
                com.google.android.material.bottomsheet.BottomSheetBehavior.m50101l(r2, r3)
                boolean r2 = com.google.android.material.internal.C18977o.m51125i(r11)
                int r3 = r11.getPaddingBottom()
                int r4 = r11.getPaddingLeft()
                int r5 = r11.getPaddingRight()
                com.google.android.material.bottomsheet.BottomSheetBehavior r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.m50102m(r6)
                if (r6 == 0) goto L41
                com.google.android.material.bottomsheet.BottomSheetBehavior r3 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r6 = r12.m145182j()
                com.google.android.material.bottomsheet.BottomSheetBehavior.m50104o(r3, r6)
                int r3 = r13.f62412d
                com.google.android.material.bottomsheet.BottomSheetBehavior r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.m50103n(r6)
                int r3 = r3 + r6
            L41:
                com.google.android.material.bottomsheet.BottomSheetBehavior r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.m50105p(r6)
                if (r6 == 0) goto L53
                if (r2 == 0) goto L4e
                int r4 = r13.f62411c
                goto L50
            L4e:
                int r4 = r13.f62409a
            L50:
                int r6 = r0.f38452a
                int r4 = r4 + r6
            L53:
                com.google.android.material.bottomsheet.BottomSheetBehavior r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.m50106q(r6)
                if (r6 == 0) goto L66
                if (r2 == 0) goto L60
                int r13 = r13.f62409a
                goto L62
            L60:
                int r13 = r13.f62411c
            L62:
                int r2 = r0.f38454c
                int r5 = r13 + r2
            L66:
                android.view.ViewGroup$LayoutParams r13 = r11.getLayoutParams()
                android.view.ViewGroup$MarginLayoutParams r13 = (android.view.ViewGroup.MarginLayoutParams) r13
                com.google.android.material.bottomsheet.BottomSheetBehavior r2 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r2 = com.google.android.material.bottomsheet.BottomSheetBehavior.m50107r(r2)
                r6 = 0
                r7 = 1
                if (r2 == 0) goto L80
                int r2 = r13.leftMargin
                int r8 = r0.f38452a
                if (r2 == r8) goto L80
                r13.leftMargin = r8
                r2 = r7
                goto L81
            L80:
                r2 = r6
            L81:
                com.google.android.material.bottomsheet.BottomSheetBehavior r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.m50108s(r8)
                if (r8 == 0) goto L92
                int r8 = r13.rightMargin
                int r9 = r0.f38454c
                if (r8 == r9) goto L92
                r13.rightMargin = r9
                r2 = r7
            L92:
                com.google.android.material.bottomsheet.BottomSheetBehavior r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.m50091b(r8)
                if (r8 == 0) goto La3
                int r8 = r13.topMargin
                int r0 = r0.f38453b
                if (r8 == r0) goto La3
                r13.topMargin = r0
                goto La4
            La3:
                r7 = r2
            La4:
                if (r7 == 0) goto La9
                r11.setLayoutParams(r13)
            La9:
                int r13 = r11.getPaddingTop()
                r11.setPadding(r4, r13, r5, r3)
                boolean r11 = r10.f61629a
                if (r11 == 0) goto Lbb
                com.google.android.material.bottomsheet.BottomSheetBehavior r11 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r13 = r1.f38455d
                com.google.android.material.bottomsheet.BottomSheetBehavior.m50092c(r11, r13)
            Lbb:
                com.google.android.material.bottomsheet.BottomSheetBehavior r11 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r11 = com.google.android.material.bottomsheet.BottomSheetBehavior.m50102m(r11)
                if (r11 != 0) goto Lc9
                boolean r11 = r10.f61629a
                if (r11 == 0) goto Lc8
                goto Lc9
            Lc8:
                return r12
            Lc9:
                com.google.android.material.bottomsheet.BottomSheetBehavior r10 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                com.google.android.material.bottomsheet.BottomSheetBehavior.m50093d(r10, r6)
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.C18868c.mo50169a(android.view.View, m3.e2, com.google.android.material.internal.o$e):m3.e2");
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$d */
    public class C18869d extends C3858c.c {

        /* renamed from: c */
        public long f61631c;

        public C18869d() {
        }

        /* renamed from: a */
        public final boolean m50170a(@NonNull View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.f61582V + bottomSheetBehavior.m50116I()) / 2;
        }

        @Override // androidx.customview.widget.C3858c.c
        public int clampViewPositionHorizontal(@NonNull View view, int i14, int i15) {
            return view.getLeft();
        }

        @Override // androidx.customview.widget.C3858c.c
        public int clampViewPositionVertical(@NonNull View view, int i14, int i15) {
            return C28834a.m85883b(i14, BottomSheetBehavior.this.m50116I(), getViewVerticalDragRange(view));
        }

        @Override // androidx.customview.widget.C3858c.c
        public int getViewVerticalDragRange(@NonNull View view) {
            return BottomSheetBehavior.this.m50165z() ? BottomSheetBehavior.this.f61582V : BottomSheetBehavior.this.f61568H;
        }

        @Override // androidx.customview.widget.C3858c.c
        public void onViewDragStateChanged(int i14) {
            if (i14 == 1 && BottomSheetBehavior.this.f61572L) {
                BottomSheetBehavior.this.m50146m0(1);
            }
        }

        @Override // androidx.customview.widget.C3858c.c
        public void onViewPositionChanged(@NonNull View view, int i14, int i15, int i16, int i17) {
            BottomSheetBehavior.this.m50113E(i15);
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x00ad  */
        /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
        @Override // androidx.customview.widget.C3858c.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onViewReleased(@androidx.annotation.NonNull android.view.View r8, float r9, float r10) {
            /*
                Method dump skipped, instructions count: 308
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.C18869d.onViewReleased(android.view.View, float, float):void");
        }

        @Override // androidx.customview.widget.C3858c.c
        public boolean tryCaptureView(@NonNull View view, int i14) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i15 = bottomSheetBehavior.f61573M;
            if (i15 == 1 || bottomSheetBehavior.f61594d0) {
                return false;
            }
            if (i15 == 3 && bottomSheetBehavior.f61590b0 == i14) {
                WeakReference<View> weakReference = bottomSheetBehavior.f61585Y;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.f61631c = System.currentTimeMillis();
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.f61583W;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$e */
    public class C18870e implements InterfaceC53648m {

        /* renamed from: a */
        public final /* synthetic */ int f61633a;

        public C18870e(int i14) {
            this.f61633a = i14;
        }

        @Override // p438n3.InterfaceC53648m
        /* renamed from: a */
        public boolean mo23227a(@NonNull View view, InterfaceC53648m.a aVar) {
            BottomSheetBehavior.this.m50145l0(this.f61633a);
            return true;
        }
    }

    public BottomSheetBehavior() {
        this.f61587a = 0;
        this.f61589b = true;
        this.f61591c = false;
        this.f61605l = -1;
        this.f61606m = -1;
        this.f61562B = new C18872g(this, null);
        this.f61567G = 0.5f;
        this.f61569I = -1.0f;
        this.f61572L = true;
        this.f61573M = 4;
        this.f61574N = 4;
        this.f61579S = 0.1f;
        this.f61586Z = new ArrayList<>();
        this.f61598f0 = new SparseIntArray();
        this.f61600g0 = new C18869d();
    }

    @NonNull
    /* renamed from: G */
    public static <V extends View> BottomSheetBehavior<V> m50089G(@NonNull V v14) {
        ViewGroup.LayoutParams layoutParams = v14.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.C3725f)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.AbstractC3722c abstractC3722cM16185f = ((CoordinatorLayout.C3725f) layoutParams).m16185f();
        if (abstractC3722cM16185f instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) abstractC3722cM16185f;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    /* renamed from: A */
    public final void m50109A(View view, int i14) {
        if (view == null) {
            return;
        }
        C46023c1.m145009h0(view, 524288);
        C46023c1.m145009h0(view, 262144);
        C46023c1.m145009h0(view, Constants.DEFAULT_MAX_CACHE_SIZE);
        int i15 = this.f61598f0.get(i14, -1);
        if (i15 != -1) {
            C46023c1.m145009h0(view, i15);
            this.f61598f0.delete(i14);
        }
    }

    /* renamed from: B */
    public final InterfaceC53648m m50110B(int i14) {
        return new C18870e(i14);
    }

    /* renamed from: C */
    public final void m50111C(@NonNull Context context) {
        if (this.f61619z == null) {
            return;
        }
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.f61619z);
        this.f61603j = materialShapeDrawable;
        materialShapeDrawable.m51275Q(context);
        ColorStateList colorStateList = this.f61604k;
        if (colorStateList != null) {
            this.f61603j.m51285b0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f61603j.setTint(typedValue.data);
    }

    /* renamed from: D */
    public final void m50112D() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f61563C = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f61563C.addUpdateListener(new C18867b());
    }

    /* renamed from: E */
    public void m50113E(int i14) {
        V v14 = this.f61583W.get();
        if (v14 == null || this.f61586Z.isEmpty()) {
            return;
        }
        float fM50163y = m50163y(i14);
        for (int i15 = 0; i15 < this.f61586Z.size(); i15++) {
            this.f61586Z.get(i15).mo50172b(v14, fM50163y);
        }
    }

    /* renamed from: F */
    public View m50114F(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (C46023c1.m144987T(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                View viewM50114F = m50114F(viewGroup.getChildAt(i14));
                if (viewM50114F != null) {
                    return viewM50114F;
                }
            }
        }
        return null;
    }

    /* renamed from: H */
    public final int m50115H(int i14, int i15, int i16, int i17) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i14, i15, i17);
        if (i16 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i16), 1073741824);
        }
        if (size != 0) {
            i16 = Math.min(size, i16);
        }
        return View.MeasureSpec.makeMeasureSpec(i16, Integer.MIN_VALUE);
    }

    /* renamed from: I */
    public int m50116I() {
        if (this.f61589b) {
            return this.f61565E;
        }
        return Math.max(this.f61564D, this.f61612s ? 0 : this.f61617x);
    }

    /* renamed from: J */
    public MaterialShapeDrawable m50117J() {
        return this.f61603j;
    }

    /* renamed from: K */
    public int m50118K() {
        return this.f61573M;
    }

    /* renamed from: L */
    public final int m50119L(int i14) {
        if (i14 == 3) {
            return m50116I();
        }
        if (i14 == 4) {
            return this.f61568H;
        }
        if (i14 == 5) {
            return this.f61582V;
        }
        if (i14 == 6) {
            return this.f61566F;
        }
        throw new IllegalArgumentException("Invalid state to get top offset: " + i14);
    }

    /* renamed from: M */
    public final float m50120M() {
        VelocityTracker velocityTracker = this.f61588a0;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f61593d);
        return this.f61588a0.getYVelocity(this.f61590b0);
    }

    /* renamed from: N */
    public final boolean m50121N() {
        if (this.f61573M == 3) {
            return this.f61618y || m50116I() == 0;
        }
        return false;
    }

    /* renamed from: O */
    public boolean m50122O() {
        return this.f61608o;
    }

    /* renamed from: P */
    public boolean m50123P() {
        return this.f61570J;
    }

    /* renamed from: Q */
    public boolean m50124Q() {
        return true;
    }

    /* renamed from: R */
    public final boolean m50125R(V v14) {
        ViewParent parent = v14.getParent();
        return parent != null && parent.isLayoutRequested() && C46023c1.m144985R(v14);
    }

    /* renamed from: S */
    public boolean m50126S() {
        return true;
    }

    /* renamed from: T */
    public void m50127T(@NonNull AbstractC18871f abstractC18871f) {
        this.f61586Z.remove(abstractC18871f);
    }

    /* renamed from: U */
    public final void m50128U(View view, C53645j.a aVar, int i14) {
        C46023c1.m145013j0(view, aVar, null, m50110B(i14));
    }

    /* renamed from: V */
    public final void m50129V() {
        this.f61590b0 = -1;
        VelocityTracker velocityTracker = this.f61588a0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f61588a0 = null;
        }
    }

    /* renamed from: W */
    public final void m50130W(@NonNull SavedState savedState) {
        int i14 = this.f61587a;
        if (i14 == 0) {
            return;
        }
        if (i14 == -1 || (i14 & 1) == 1) {
            this.f61597f = savedState.f61621g;
        }
        if (i14 == -1 || (i14 & 2) == 2) {
            this.f61589b = savedState.f61622h;
        }
        if (i14 == -1 || (i14 & 4) == 4) {
            this.f61570J = savedState.f61623i;
        }
        if (i14 == -1 || (i14 & 8) == 8) {
            this.f61571K = savedState.f61624j;
        }
    }

    /* renamed from: X */
    public final void m50131X(V v14, Runnable runnable) {
        if (m50125R(v14)) {
            v14.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* renamed from: Y */
    public void m50132Y(boolean z14) {
        this.f61572L = z14;
    }

    /* renamed from: Z */
    public void m50133Z(int i14) {
        if (i14 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.f61564D = i14;
        m50160w0(this.f61573M, true);
    }

    /* renamed from: a0 */
    public void m50134a0(boolean z14) {
        if (this.f61589b == z14) {
            return;
        }
        this.f61589b = z14;
        if (this.f61583W != null) {
            m50157v();
        }
        m50146m0((this.f61589b && this.f61573M == 6) ? 3 : this.f61573M);
        m50160w0(this.f61573M, true);
        m50156u0();
    }

    /* renamed from: b0 */
    public void m50135b0(boolean z14) {
        this.f61608o = z14;
    }

    /* renamed from: c0 */
    public void m50136c0(float f14) {
        if (f14 <= 0.0f || f14 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f61567G = f14;
        if (this.f61583W != null) {
            m50159w();
        }
    }

    /* renamed from: d0 */
    public void m50137d0(boolean z14) {
        if (this.f61570J != z14) {
            this.f61570J = z14;
            if (!z14 && this.f61573M == 5) {
                m50145l0(4);
            }
            m50156u0();
        }
    }

    /* renamed from: e0 */
    public void m50138e0(int i14) {
        this.f61606m = i14;
    }

    /* renamed from: f0 */
    public void m50139f0(int i14) {
        this.f61605l = i14;
    }

    /* renamed from: g0 */
    public void m50140g0(int i14) {
        m50141h0(i14, false);
    }

    /* renamed from: h0 */
    public final void m50141h0(int i14, boolean z14) {
        if (i14 == -1) {
            if (this.f61599g) {
                return;
            } else {
                this.f61599g = true;
            }
        } else {
            if (!this.f61599g && this.f61597f == i14) {
                return;
            }
            this.f61599g = false;
            this.f61597f = Math.max(0, i14);
        }
        m50164y0(z14);
    }

    /* renamed from: i0 */
    public void m50142i0(int i14) {
        this.f61587a = i14;
    }

    /* renamed from: j0 */
    public void m50143j0(int i14) {
        this.f61595e = i14;
    }

    /* renamed from: k0 */
    public void m50144k0(boolean z14) {
        this.f61571K = z14;
    }

    /* renamed from: l0 */
    public void m50145l0(int i14) {
        if (i14 == 1 || i14 == 2) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("STATE_");
            sb4.append(i14 == 1 ? "DRAGGING" : "SETTLING");
            sb4.append(" should not be set externally.");
            throw new IllegalArgumentException(sb4.toString());
        }
        if (!this.f61570J && i14 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i14);
            return;
        }
        int i15 = (i14 == 6 && this.f61589b && m50119L(i14) <= this.f61565E) ? 3 : i14;
        WeakReference<V> weakReference = this.f61583W;
        if (weakReference == null || weakReference.get() == null) {
            m50146m0(i14);
        } else {
            V v14 = this.f61583W.get();
            m50131X(v14, new RunnableC18866a(v14, i15));
        }
    }

    /* renamed from: m0 */
    public void m50146m0(int i14) {
        V v14;
        if (this.f61573M == i14) {
            return;
        }
        this.f61573M = i14;
        if (i14 == 4 || i14 == 3 || i14 == 6 || (this.f61570J && i14 == 5)) {
            this.f61574N = i14;
        }
        WeakReference<V> weakReference = this.f61583W;
        if (weakReference == null || (v14 = weakReference.get()) == null) {
            return;
        }
        if (i14 == 3) {
            m50162x0(true);
        } else if (i14 == 6 || i14 == 5 || i14 == 4) {
            m50162x0(false);
        }
        m50160w0(i14, true);
        for (int i15 = 0; i15 < this.f61586Z.size(); i15++) {
            this.f61586Z.get(i15).mo50173c(v14, i14);
        }
        m50156u0();
    }

    /* renamed from: n0 */
    public final void m50147n0(@NonNull View view) {
        boolean z14 = (m50122O() || this.f61599g) ? false : true;
        if (this.f61609p || this.f61610q || this.f61611r || this.f61613t || this.f61614u || this.f61615v || z14) {
            C18977o.m51118b(view, new C18868c(z14));
        }
    }

    /* renamed from: o0 */
    public boolean m50148o0(long j14, float f14) {
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public void onAttachedToLayoutParams(@NonNull CoordinatorLayout.C3725f c3725f) {
        super.onAttachedToLayoutParams(c3725f);
        this.f61583W = null;
        this.f61575O = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.f61583W = null;
        this.f61575O = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public boolean onInterceptTouchEvent(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull MotionEvent motionEvent) {
        C3858c c3858c;
        if (!v14.isShown() || !this.f61572L) {
            this.f61576P = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m50129V();
        }
        if (this.f61588a0 == null) {
            this.f61588a0 = VelocityTracker.obtain();
        }
        this.f61588a0.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x14 = (int) motionEvent.getX();
            this.f61592c0 = (int) motionEvent.getY();
            if (this.f61573M != 2) {
                WeakReference<View> weakReference = this.f61585Y;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.m16172v(view, x14, this.f61592c0)) {
                    this.f61590b0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f61594d0 = true;
                }
            }
            this.f61576P = this.f61590b0 == -1 && !coordinatorLayout.m16172v(v14, x14, this.f61592c0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f61594d0 = false;
            this.f61590b0 = -1;
            if (this.f61576P) {
                this.f61576P = false;
                return false;
            }
        }
        if (!this.f61576P && (c3858c = this.f61575O) != null && c3858c.m16909M(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.f61585Y;
        View view2 = weakReference2 != null ? weakReference2.get() : null;
        return (actionMasked != 2 || view2 == null || this.f61576P || this.f61573M == 1 || coordinatorLayout.m16172v(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f61575O == null || Math.abs(((float) this.f61592c0) - motionEvent.getY()) <= ((float) this.f61575O.m16934y())) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public boolean onLayoutChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, int i14) {
        if (C46023c1.m145038w(coordinatorLayout) && !C46023c1.m145038w(v14)) {
            v14.setFitsSystemWindows(true);
        }
        if (this.f61583W == null) {
            this.f61601h = coordinatorLayout.getResources().getDimensionPixelSize(C18818R.dimen.design_bottom_sheet_peek_height_min);
            m50147n0(v14);
            C46023c1.m144974J0(v14, new C34900a(v14));
            this.f61583W = new WeakReference<>(v14);
            MaterialShapeDrawable materialShapeDrawable = this.f61603j;
            if (materialShapeDrawable != null) {
                C46023c1.m145029r0(v14, materialShapeDrawable);
                MaterialShapeDrawable materialShapeDrawable2 = this.f61603j;
                float fM145034u = this.f61569I;
                if (fM145034u == -1.0f) {
                    fM145034u = C46023c1.m145034u(v14);
                }
                materialShapeDrawable2.m51284a0(fM145034u);
            } else {
                ColorStateList colorStateList = this.f61604k;
                if (colorStateList != null) {
                    C46023c1.m145031s0(v14, colorStateList);
                }
            }
            m50156u0();
            if (C46023c1.m145040x(v14) == 0) {
                C46023c1.m145043y0(v14, 1);
            }
        }
        if (this.f61575O == null) {
            this.f61575O = C3858c.m16896o(coordinatorLayout, this.f61600g0);
        }
        int top = v14.getTop();
        coordinatorLayout.m16142C(v14, i14);
        this.f61581U = coordinatorLayout.getWidth();
        this.f61582V = coordinatorLayout.getHeight();
        int height = v14.getHeight();
        this.f61580T = height;
        int i15 = this.f61582V;
        int i16 = i15 - height;
        int i17 = this.f61617x;
        if (i16 < i17) {
            if (this.f61612s) {
                this.f61580T = i15;
            } else {
                this.f61580T = i15 - i17;
            }
        }
        this.f61565E = Math.max(0, i15 - this.f61580T);
        m50159w();
        m50157v();
        int i18 = this.f61573M;
        if (i18 == 3) {
            C46023c1.m144992Y(v14, m50116I());
        } else if (i18 == 6) {
            C46023c1.m144992Y(v14, this.f61566F);
        } else if (this.f61570J && i18 == 5) {
            C46023c1.m144992Y(v14, this.f61582V);
        } else if (i18 == 4) {
            C46023c1.m144992Y(v14, this.f61568H);
        } else if (i18 == 1 || i18 == 2) {
            C46023c1.m144992Y(v14, top - v14.getTop());
        }
        m50160w0(this.f61573M, false);
        this.f61585Y = new WeakReference<>(m50114F(v14));
        for (int i19 = 0; i19 < this.f61586Z.size(); i19++) {
            this.f61586Z.get(i19).mo50171a(v14);
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public boolean onMeasureChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, int i14, int i15, int i16, int i17) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v14.getLayoutParams();
        v14.measure(m50115H(i14, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i15, this.f61605l, marginLayoutParams.width), m50115H(i16, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i17, this.f61606m, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public boolean onNestedPreFling(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull View view, float f14, float f15) {
        WeakReference<View> weakReference;
        return m50126S() && (weakReference = this.f61585Y) != null && view == weakReference.get() && (this.f61573M != 3 || super.onNestedPreFling(coordinatorLayout, v14, view, f14, f15));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public void onNestedPreScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull View view, int i14, int i15, @NonNull int[] iArr, int i16) {
        if (i16 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.f61585Y;
        View view2 = weakReference != null ? weakReference.get() : null;
        if (!m50126S() || view == view2) {
            int top = v14.getTop();
            int i17 = top - i15;
            if (i15 > 0) {
                if (i17 < m50116I()) {
                    int iM50116I = top - m50116I();
                    iArr[1] = iM50116I;
                    C46023c1.m144992Y(v14, -iM50116I);
                    m50146m0(3);
                } else {
                    if (!this.f61572L) {
                        return;
                    }
                    iArr[1] = i15;
                    C46023c1.m144992Y(v14, -i15);
                    m50146m0(1);
                }
            } else if (i15 < 0 && !view.canScrollVertically(-1)) {
                if (i17 > this.f61568H && !m50165z()) {
                    int i18 = top - this.f61568H;
                    iArr[1] = i18;
                    C46023c1.m144992Y(v14, -i18);
                    m50146m0(4);
                } else {
                    if (!this.f61572L) {
                        return;
                    }
                    iArr[1] = i15;
                    C46023c1.m144992Y(v14, -i15);
                    m50146m0(1);
                }
            }
            m50113E(v14.getTop());
            this.f61577Q = i15;
            this.f61578R = true;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public void onRestoreInstanceState(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, v14, savedState.m16870a());
        m50130W(savedState);
        int i14 = savedState.f61620f;
        if (i14 == 1 || i14 == 2) {
            this.f61573M = 4;
            this.f61574N = 4;
        } else {
            this.f61573M = i14;
            this.f61574N = i14;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    @NonNull
    public Parcelable onSaveInstanceState(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v14), (BottomSheetBehavior<?>) this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public boolean onStartNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull View view, @NonNull View view2, int i14, int i15) {
        this.f61577Q = 0;
        this.f61578R = false;
        return (i14 & 2) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a9  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onStopNestedScroll(@androidx.annotation.NonNull androidx.coordinatorlayout.widget.CoordinatorLayout r3, @androidx.annotation.NonNull V r4, @androidx.annotation.NonNull android.view.View r5, int r6) {
        /*
            r2 = this;
            int r3 = r4.getTop()
            int r6 = r2.m50116I()
            r0 = 3
            if (r3 != r6) goto Lf
            r2.m50146m0(r0)
            return
        Lf:
            boolean r3 = r2.m50126S()
            if (r3 == 0) goto L24
            java.lang.ref.WeakReference<android.view.View> r3 = r2.f61585Y
            if (r3 == 0) goto L23
            java.lang.Object r3 = r3.get()
            if (r5 != r3) goto L23
            boolean r3 = r2.f61578R
            if (r3 != 0) goto L24
        L23:
            return
        L24:
            int r3 = r2.f61577Q
            r5 = 6
            if (r3 <= 0) goto L39
            boolean r3 = r2.f61589b
            if (r3 == 0) goto L2f
            goto Laa
        L2f:
            int r3 = r4.getTop()
            int r6 = r2.f61566F
            if (r3 <= r6) goto Laa
            goto La9
        L39:
            boolean r3 = r2.f61570J
            if (r3 == 0) goto L49
            float r3 = r2.m50120M()
            boolean r3 = r2.m50150q0(r4, r3)
            if (r3 == 0) goto L49
            r0 = 5
            goto Laa
        L49:
            int r3 = r2.f61577Q
            r6 = 4
            if (r3 != 0) goto L8e
            int r3 = r4.getTop()
            boolean r1 = r2.f61589b
            if (r1 == 0) goto L68
            int r5 = r2.f61565E
            int r5 = r3 - r5
            int r5 = java.lang.Math.abs(r5)
            int r1 = r2.f61568H
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r5 >= r3) goto L92
            goto Laa
        L68:
            int r1 = r2.f61566F
            if (r3 >= r1) goto L7e
            int r1 = r2.f61568H
            int r1 = r3 - r1
            int r1 = java.lang.Math.abs(r1)
            if (r3 >= r1) goto L77
            goto Laa
        L77:
            boolean r3 = r2.m50151r0()
            if (r3 == 0) goto La9
            goto L92
        L7e:
            int r0 = r3 - r1
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.f61568H
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L92
            goto La9
        L8e:
            boolean r3 = r2.f61589b
            if (r3 == 0) goto L94
        L92:
            r0 = r6
            goto Laa
        L94:
            int r3 = r4.getTop()
            int r0 = r2.f61566F
            int r0 = r3 - r0
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.f61568H
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L92
        La9:
            r0 = r5
        Laa:
            r3 = 0
            r2.m50154t0(r4, r0, r3)
            r2.f61578R = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public boolean onTouchEvent(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull MotionEvent motionEvent) {
        if (!v14.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f61573M == 1 && actionMasked == 0) {
            return true;
        }
        if (m50149p0()) {
            this.f61575O.m16901E(motionEvent);
        }
        if (actionMasked == 0) {
            m50129V();
        }
        if (this.f61588a0 == null) {
            this.f61588a0 = VelocityTracker.obtain();
        }
        this.f61588a0.addMovement(motionEvent);
        if (m50149p0() && actionMasked == 2 && !this.f61576P && Math.abs(this.f61592c0 - motionEvent.getY()) > this.f61575O.m16934y()) {
            this.f61575O.m16913b(v14, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f61576P;
    }

    /* renamed from: p0 */
    public final boolean m50149p0() {
        if (this.f61575O != null) {
            return this.f61572L || this.f61573M == 1;
        }
        return false;
    }

    /* renamed from: q0 */
    public boolean m50150q0(@NonNull View view, float f14) {
        if (this.f61571K) {
            return true;
        }
        if (m50124Q() && view.getTop() >= this.f61568H) {
            return Math.abs((((float) view.getTop()) + (f14 * this.f61579S)) - ((float) this.f61568H)) / ((float) m50161x()) > 0.5f;
        }
        return false;
    }

    /* renamed from: r0 */
    public boolean m50151r0() {
        return false;
    }

    /* renamed from: s0 */
    public boolean m50152s0() {
        return true;
    }

    /* renamed from: t */
    public final int m50153t(View view, int i14, int i15) {
        return C46023c1.m144998c(view, view.getResources().getString(i14), m50110B(i15));
    }

    /* renamed from: t0 */
    public final void m50154t0(View view, int i14, boolean z14) {
        int iM50119L = m50119L(i14);
        C3858c c3858c = this.f61575O;
        if (c3858c == null || (!z14 ? c3858c.m16910N(view, view.getLeft(), iM50119L) : c3858c.m16908L(view.getLeft(), iM50119L))) {
            m50146m0(i14);
            return;
        }
        m50146m0(2);
        m50160w0(i14, true);
        this.f61562B.m50176c(i14);
    }

    /* renamed from: u */
    public void m50155u(@NonNull AbstractC18871f abstractC18871f) {
        if (this.f61586Z.contains(abstractC18871f)) {
            return;
        }
        this.f61586Z.add(abstractC18871f);
    }

    /* renamed from: u0 */
    public final void m50156u0() {
        WeakReference<V> weakReference = this.f61583W;
        if (weakReference != null) {
            m50158v0(weakReference.get(), 0);
        }
        WeakReference<View> weakReference2 = this.f61584X;
        if (weakReference2 != null) {
            m50158v0(weakReference2.get(), 1);
        }
    }

    /* renamed from: v */
    public final void m50157v() {
        int iM50161x = m50161x();
        if (this.f61589b) {
            this.f61568H = Math.max(this.f61582V - iM50161x, this.f61565E);
        } else {
            this.f61568H = this.f61582V - iM50161x;
        }
    }

    /* renamed from: v0 */
    public final void m50158v0(View view, int i14) {
        if (view == null) {
            return;
        }
        m50109A(view, i14);
        if (!this.f61589b && this.f61573M != 6) {
            this.f61598f0.put(i14, m50153t(view, C18818R.string.bottomsheet_action_expand_halfway, 6));
        }
        if (this.f61570J && m50124Q() && this.f61573M != 5) {
            m50128U(view, C53645j.a.f214901y, 5);
        }
        int i15 = this.f61573M;
        if (i15 == 3) {
            m50128U(view, C53645j.a.f214900x, this.f61589b ? 4 : 6);
            return;
        }
        if (i15 == 4) {
            m50128U(view, C53645j.a.f214899w, this.f61589b ? 3 : 6);
        } else {
            if (i15 != 6) {
                return;
            }
            m50128U(view, C53645j.a.f214900x, 4);
            m50128U(view, C53645j.a.f214899w, 3);
        }
    }

    /* renamed from: w */
    public final void m50159w() {
        this.f61566F = (int) (this.f61582V * (1.0f - this.f61567G));
    }

    /* renamed from: w0 */
    public final void m50160w0(int i14, boolean z14) {
        boolean zM50121N;
        ValueAnimator valueAnimator;
        if (i14 == 2 || this.f61561A == (zM50121N = m50121N()) || this.f61603j == null) {
            return;
        }
        this.f61561A = zM50121N;
        if (!z14 || (valueAnimator = this.f61563C) == null) {
            ValueAnimator valueAnimator2 = this.f61563C;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f61563C.cancel();
            }
            this.f61603j.m51286c0(this.f61561A ? 0.0f : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            this.f61563C.reverse();
            return;
        }
        float f14 = zM50121N ? 0.0f : 1.0f;
        this.f61563C.setFloatValues(1.0f - f14, f14);
        this.f61563C.start();
    }

    /* renamed from: x */
    public final int m50161x() {
        int iMin;
        int i14;
        int i15;
        if (this.f61599g) {
            iMin = Math.min(Math.max(this.f61601h, this.f61582V - ((this.f61581U * 9) / 16)), this.f61580T);
            i14 = this.f61616w;
        } else {
            if (!this.f61608o && !this.f61609p && (i15 = this.f61607n) > 0) {
                return Math.max(this.f61597f, i15 + this.f61602i);
            }
            iMin = this.f61597f;
            i14 = this.f61616w;
        }
        return iMin + i14;
    }

    /* renamed from: x0 */
    public final void m50162x0(boolean z14) {
        Map<View, Integer> map;
        WeakReference<V> weakReference = this.f61583W;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z14) {
                if (this.f61596e0 != null) {
                    return;
                } else {
                    this.f61596e0 = new HashMap(childCount);
                }
            }
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = coordinatorLayout.getChildAt(i14);
                if (childAt != this.f61583W.get()) {
                    if (z14) {
                        this.f61596e0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.f61591c) {
                            C46023c1.m145043y0(childAt, 4);
                        }
                    } else if (this.f61591c && (map = this.f61596e0) != null && map.containsKey(childAt)) {
                        C46023c1.m145043y0(childAt, this.f61596e0.get(childAt).intValue());
                    }
                }
            }
            if (!z14) {
                this.f61596e0 = null;
            } else if (this.f61591c) {
                this.f61583W.get().sendAccessibilityEvent(8);
            }
        }
    }

    /* renamed from: y */
    public final float m50163y(int i14) {
        float f14;
        float fM50116I;
        int i15 = this.f61568H;
        if (i14 > i15 || i15 == m50116I()) {
            int i16 = this.f61568H;
            f14 = i16 - i14;
            fM50116I = this.f61582V - i16;
        } else {
            int i17 = this.f61568H;
            f14 = i17 - i14;
            fM50116I = i17 - m50116I();
        }
        return f14 / fM50116I;
    }

    /* renamed from: y0 */
    public final void m50164y0(boolean z14) {
        V v14;
        if (this.f61583W != null) {
            m50157v();
            if (this.f61573M != 4 || (v14 = this.f61583W.get()) == null) {
                return;
            }
            if (z14) {
                m50145l0(4);
            } else {
                v14.requestLayout();
            }
        }
    }

    /* renamed from: z */
    public final boolean m50165z() {
        return m50123P() && m50124Q();
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$g */
    public class C18872g {

        /* renamed from: a */
        public int f61635a;

        /* renamed from: b */
        public boolean f61636b;

        /* renamed from: c */
        public final Runnable f61637c;

        /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$g$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C18872g.this.f61636b = false;
                C3858c c3858c = BottomSheetBehavior.this.f61575O;
                if (c3858c != null && c3858c.m16924m(true)) {
                    C18872g c18872g = C18872g.this;
                    c18872g.m50176c(c18872g.f61635a);
                    return;
                }
                C18872g c18872g2 = C18872g.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f61573M == 2) {
                    bottomSheetBehavior.m50146m0(c18872g2.f61635a);
                }
            }
        }

        public C18872g() {
            this.f61637c = new a();
        }

        /* renamed from: c */
        public void m50176c(int i14) {
            WeakReference<V> weakReference = BottomSheetBehavior.this.f61583W;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f61635a = i14;
            if (this.f61636b) {
                return;
            }
            C46023c1.m145005f0(BottomSheetBehavior.this.f61583W.get(), this.f61637c);
            this.f61636b = true;
        }

        public /* synthetic */ C18872g(BottomSheetBehavior bottomSheetBehavior, RunnableC18866a runnableC18866a) {
            this();
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C18865a();

        /* renamed from: f */
        public final int f61620f;

        /* renamed from: g */
        public int f61621g;

        /* renamed from: h */
        public boolean f61622h;

        /* renamed from: i */
        public boolean f61623i;

        /* renamed from: j */
        public boolean f61624j;

        /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$SavedState$a */
        public class C18865a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(@NonNull Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i14) {
                return new SavedState[i14];
            }
        }

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f61620f = parcel.readInt();
            this.f61621g = parcel.readInt();
            this.f61622h = parcel.readInt() == 1;
            this.f61623i = parcel.readInt() == 1;
            this.f61624j = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            parcel.writeInt(this.f61620f);
            parcel.writeInt(this.f61621g);
            parcel.writeInt(this.f61622h ? 1 : 0);
            parcel.writeInt(this.f61623i ? 1 : 0);
            parcel.writeInt(this.f61624j ? 1 : 0);
        }

        public SavedState(Parcelable parcelable, @NonNull BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f61620f = bottomSheetBehavior.f61573M;
            this.f61621g = bottomSheetBehavior.f61597f;
            this.f61622h = bottomSheetBehavior.f61589b;
            this.f61623i = bottomSheetBehavior.f61570J;
            this.f61624j = bottomSheetBehavior.f61571K;
        }
    }

    public BottomSheetBehavior(@NonNull Context context, AttributeSet attributeSet) {
        int i14;
        super(context, attributeSet);
        this.f61587a = 0;
        this.f61589b = true;
        this.f61591c = false;
        this.f61605l = -1;
        this.f61606m = -1;
        this.f61562B = new C18872g(this, null);
        this.f61567G = 0.5f;
        this.f61569I = -1.0f;
        this.f61572L = true;
        this.f61573M = 4;
        this.f61574N = 4;
        this.f61579S = 0.1f;
        this.f61586Z = new ArrayList<>();
        this.f61598f0 = new SparseIntArray();
        this.f61600g0 = new C18869d();
        this.f61602i = context.getResources().getDimensionPixelSize(C18818R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18818R.styleable.BottomSheetBehavior_Layout);
        if (typedArrayObtainStyledAttributes.hasValue(C18818R.styleable.BottomSheetBehavior_Layout_backgroundTint)) {
            this.f61604k = C78028c.m245190a(context, typedArrayObtainStyledAttributes, C18818R.styleable.BottomSheetBehavior_Layout_backgroundTint);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C18818R.styleable.BottomSheetBehavior_Layout_shapeAppearance)) {
            this.f61619z = C19006a.m51325e(context, attributeSet, C18818R.attr.bottomSheetStyle, f61560h0).m51365m();
        }
        m50111C(context);
        m50112D();
        this.f61569I = typedArrayObtainStyledAttributes.getDimension(C18818R.styleable.BottomSheetBehavior_Layout_android_elevation, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(C18818R.styleable.BottomSheetBehavior_Layout_android_maxWidth)) {
            m50139f0(typedArrayObtainStyledAttributes.getDimensionPixelSize(C18818R.styleable.BottomSheetBehavior_Layout_android_maxWidth, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C18818R.styleable.BottomSheetBehavior_Layout_android_maxHeight)) {
            m50138e0(typedArrayObtainStyledAttributes.getDimensionPixelSize(C18818R.styleable.BottomSheetBehavior_Layout_android_maxHeight, -1));
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(C18818R.styleable.BottomSheetBehavior_Layout_behavior_peekHeight);
        if (typedValuePeekValue != null && (i14 = typedValuePeekValue.data) == -1) {
            m50140g0(i14);
        } else {
            m50140g0(typedArrayObtainStyledAttributes.getDimensionPixelSize(C18818R.styleable.BottomSheetBehavior_Layout_behavior_peekHeight, -1));
        }
        m50137d0(typedArrayObtainStyledAttributes.getBoolean(C18818R.styleable.BottomSheetBehavior_Layout_behavior_hideable, false));
        m50135b0(typedArrayObtainStyledAttributes.getBoolean(C18818R.styleable.BottomSheetBehavior_Layout_gestureInsetBottomIgnored, false));
        m50134a0(typedArrayObtainStyledAttributes.getBoolean(C18818R.styleable.BottomSheetBehavior_Layout_behavior_fitToContents, true));
        m50144k0(typedArrayObtainStyledAttributes.getBoolean(C18818R.styleable.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
        m50132Y(typedArrayObtainStyledAttributes.getBoolean(C18818R.styleable.BottomSheetBehavior_Layout_behavior_draggable, true));
        m50142i0(typedArrayObtainStyledAttributes.getInt(C18818R.styleable.BottomSheetBehavior_Layout_behavior_saveFlags, 0));
        m50136c0(typedArrayObtainStyledAttributes.getFloat(C18818R.styleable.BottomSheetBehavior_Layout_behavior_halfExpandedRatio, 0.5f));
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(C18818R.styleable.BottomSheetBehavior_Layout_behavior_expandedOffset);
        if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
            m50133Z(typedValuePeekValue2.data);
        } else {
            m50133Z(typedArrayObtainStyledAttributes.getDimensionPixelOffset(C18818R.styleable.BottomSheetBehavior_Layout_behavior_expandedOffset, 0));
        }
        m50143j0(typedArrayObtainStyledAttributes.getInt(C18818R.styleable.BottomSheetBehavior_Layout_behavior_significantVelocityThreshold, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY));
        this.f61609p = typedArrayObtainStyledAttributes.getBoolean(C18818R.styleable.BottomSheetBehavior_Layout_paddingBottomSystemWindowInsets, false);
        this.f61610q = typedArrayObtainStyledAttributes.getBoolean(C18818R.styleable.BottomSheetBehavior_Layout_paddingLeftSystemWindowInsets, false);
        this.f61611r = typedArrayObtainStyledAttributes.getBoolean(C18818R.styleable.BottomSheetBehavior_Layout_paddingRightSystemWindowInsets, false);
        this.f61612s = typedArrayObtainStyledAttributes.getBoolean(C18818R.styleable.BottomSheetBehavior_Layout_paddingTopSystemWindowInsets, true);
        this.f61613t = typedArrayObtainStyledAttributes.getBoolean(C18818R.styleable.BottomSheetBehavior_Layout_marginLeftSystemWindowInsets, false);
        this.f61614u = typedArrayObtainStyledAttributes.getBoolean(C18818R.styleable.BottomSheetBehavior_Layout_marginRightSystemWindowInsets, false);
        this.f61615v = typedArrayObtainStyledAttributes.getBoolean(C18818R.styleable.BottomSheetBehavior_Layout_marginTopSystemWindowInsets, false);
        this.f61618y = typedArrayObtainStyledAttributes.getBoolean(C18818R.styleable.BottomSheetBehavior_Layout_shouldRemoveExpandedCorners, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f61593d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$f */
    public static abstract class AbstractC18871f {
        /* renamed from: b */
        public abstract void mo50172b(@NonNull View view, float f14);

        /* renamed from: c */
        public abstract void mo50173c(@NonNull View view, int i14);

        /* renamed from: a */
        public void mo50171a(@NonNull View view) {
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public void onNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull View view, int i14, int i15, int i16, int i17, int i18, @NonNull int[] iArr) {
    }
}

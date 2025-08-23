package com.google.android.material.sidesheet;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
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
import com.google.android.material.shape.C19006a;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p259g3.C28834a;
import p423m3.C46023c1;
import p438n3.C53645j;
import p438n3.InterfaceC53648m;
import vl3.C78028c;
import zl3.AbstractC87989c;
import zl3.AbstractC87994h;
import zl3.C87987a;

/* loaded from: classes10.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.AbstractC3722c<V> {

    /* renamed from: x */
    public static final int f62675x = C18818R.string.side_sheet_accessibility_pane_title;

    /* renamed from: y */
    public static final int f62676y = C18818R.style.Widget_Material3_SideSheet;

    /* renamed from: a */
    public AbstractC87989c f62677a;

    /* renamed from: b */
    public float f62678b;

    /* renamed from: c */
    public MaterialShapeDrawable f62679c;

    /* renamed from: d */
    public ColorStateList f62680d;

    /* renamed from: e */
    public C19006a f62681e;

    /* renamed from: f */
    public final SideSheetBehavior<V>.C19011b f62682f;

    /* renamed from: g */
    public float f62683g;

    /* renamed from: h */
    public boolean f62684h;

    /* renamed from: i */
    public int f62685i;

    /* renamed from: j */
    public int f62686j;

    /* renamed from: k */
    public C3858c f62687k;

    /* renamed from: l */
    public boolean f62688l;

    /* renamed from: m */
    public float f62689m;

    /* renamed from: n */
    public int f62690n;

    /* renamed from: o */
    public int f62691o;

    /* renamed from: p */
    public int f62692p;

    /* renamed from: q */
    public WeakReference<V> f62693q;

    /* renamed from: r */
    public WeakReference<View> f62694r;

    /* renamed from: s */
    public int f62695s;

    /* renamed from: t */
    public VelocityTracker f62696t;

    /* renamed from: u */
    public int f62697u;

    /* renamed from: v */
    @NonNull
    public final Set<AbstractC87994h> f62698v;

    /* renamed from: w */
    public final C3858c.c f62699w;

    /* renamed from: com.google.android.material.sidesheet.SideSheetBehavior$a */
    public class C19010a extends C3858c.c {
        public C19010a() {
        }

        @Override // androidx.customview.widget.C3858c.c
        public int clampViewPositionHorizontal(@NonNull View view, int i14, int i15) {
            return C28834a.m85883b(i14, SideSheetBehavior.this.m51482v(), SideSheetBehavior.this.f62691o);
        }

        @Override // androidx.customview.widget.C3858c.c
        public int clampViewPositionVertical(@NonNull View view, int i14, int i15) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.C3858c.c
        public int getViewHorizontalDragRange(@NonNull View view) {
            return SideSheetBehavior.this.f62691o;
        }

        @Override // androidx.customview.widget.C3858c.c
        public void onViewDragStateChanged(int i14) {
            if (i14 == 1 && SideSheetBehavior.this.f62684h) {
                SideSheetBehavior.this.m51470N(1);
            }
        }

        @Override // androidx.customview.widget.C3858c.c
        public void onViewPositionChanged(@NonNull View view, int i14, int i15, int i16, int i17) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View viewM51480t = SideSheetBehavior.this.m51480t();
            if (viewM51480t != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewM51480t.getLayoutParams()) != null) {
                SideSheetBehavior.this.f62677a.mo276749i(marginLayoutParams, view.getLeft(), view.getRight());
                viewM51480t.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.m51477p(view, i14);
        }

        @Override // androidx.customview.widget.C3858c.c
        public void onViewReleased(@NonNull View view, float f14, float f15) {
            int iMo276743c = SideSheetBehavior.this.f62677a.mo276743c(view, f14, f15);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.m51444R(view, iMo276743c, sideSheetBehavior.m51472Q());
        }

        @Override // androidx.customview.widget.C3858c.c
        public boolean tryCaptureView(@NonNull View view, int i14) {
            return (SideSheetBehavior.this.f62685i == 1 || SideSheetBehavior.this.f62693q == null || SideSheetBehavior.this.f62693q.get() != view) ? false : true;
        }
    }

    /* renamed from: com.google.android.material.sidesheet.SideSheetBehavior$b */
    public class C19011b {

        /* renamed from: a */
        public int f62702a;

        /* renamed from: b */
        public boolean f62703b;

        /* renamed from: c */
        public final Runnable f62704c = new Runnable() { // from class: zl3.g
            @Override // java.lang.Runnable
            public final void run() {
                SideSheetBehavior.C19011b.m51490a(this.f364132d);
            }
        };

        public C19011b() {
        }

        /* renamed from: a */
        public static /* synthetic */ void m51490a(C19011b c19011b) {
            c19011b.f62703b = false;
            if (SideSheetBehavior.this.f62687k != null && SideSheetBehavior.this.f62687k.m16924m(true)) {
                c19011b.m51491b(c19011b.f62702a);
            } else if (SideSheetBehavior.this.f62685i == 2) {
                SideSheetBehavior.this.m51470N(c19011b.f62702a);
            }
        }

        /* renamed from: b */
        public void m51491b(int i14) {
            if (SideSheetBehavior.this.f62693q == null || SideSheetBehavior.this.f62693q.get() == null) {
                return;
            }
            this.f62702a = i14;
            if (this.f62703b) {
                return;
            }
            C46023c1.m145005f0((View) SideSheetBehavior.this.f62693q.get(), this.f62704c);
            this.f62703b = true;
        }
    }

    public SideSheetBehavior() {
        this.f62682f = new C19011b();
        this.f62684h = true;
        this.f62685i = 5;
        this.f62686j = 5;
        this.f62689m = 0.1f;
        this.f62695s = -1;
        this.f62698v = new LinkedHashSet();
        this.f62699w = new C19010a();
    }

    /* renamed from: G */
    private void m51441G(V v14, C53645j.a aVar, int i14) {
        C46023c1.m145013j0(v14, aVar, null, m51456n(i14));
    }

    /* renamed from: I */
    private void m51442I(@NonNull V v14, Runnable runnable) {
        if (m51463E(v14)) {
            v14.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* renamed from: O */
    private boolean m51443O() {
        if (this.f62687k != null) {
            return this.f62684h || this.f62685i == 1;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R */
    public void m51444R(View view, int i14, boolean z14) {
        if (!this.f62677a.mo276748h(view, i14, z14)) {
            m51470N(i14);
        } else {
            m51470N(2);
            this.f62682f.m51491b(i14);
        }
    }

    /* renamed from: S */
    private void m51445S() {
        V v14;
        WeakReference<V> weakReference = this.f62693q;
        if (weakReference == null || (v14 = weakReference.get()) == null) {
            return;
        }
        C46023c1.m145009h0(v14, 262144);
        C46023c1.m145009h0(v14, Constants.DEFAULT_MAX_CACHE_SIZE);
        if (this.f62685i != 5) {
            m51441G(v14, C53645j.a.f214901y, 5);
        }
        if (this.f62685i != 3) {
            m51441G(v14, C53645j.a.f214899w, 3);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m51446a(SideSheetBehavior sideSheetBehavior, int i14, View view, InterfaceC53648m.a aVar) {
        sideSheetBehavior.m51469M(i14);
        return true;
    }

    /* renamed from: b */
    public static /* synthetic */ void m51447b(SideSheetBehavior sideSheetBehavior, int i14) {
        V v14 = sideSheetBehavior.f62693q.get();
        if (v14 != null) {
            sideSheetBehavior.m51444R(v14, i14, false);
        }
    }

    /* renamed from: n */
    private InterfaceC53648m m51456n(final int i14) {
        return new InterfaceC53648m() { // from class: zl3.e
            @Override // p438n3.InterfaceC53648m
            /* renamed from: a */
            public final boolean mo23227a(View view, InterfaceC53648m.a aVar) {
                return SideSheetBehavior.m51446a(this.f364128a, i14, view, aVar);
            }
        };
    }

    /* renamed from: o */
    private void m51457o(@NonNull Context context) {
        if (this.f62681e == null) {
            return;
        }
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.f62681e);
        this.f62679c = materialShapeDrawable;
        materialShapeDrawable.m51275Q(context);
        ColorStateList colorStateList = this.f62680d;
        if (colorStateList != null) {
            this.f62679c.m51285b0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f62679c.setTint(typedValue.data);
    }

    /* renamed from: r */
    private int m51458r(int i14, int i15, int i16, int i17) {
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

    /* renamed from: A */
    public int m51459A() {
        return this.f62691o;
    }

    /* renamed from: B */
    public int m51460B() {
        return TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY;
    }

    /* renamed from: C */
    public C3858c m51461C() {
        return this.f62687k;
    }

    /* renamed from: D */
    public final boolean m51462D(@NonNull MotionEvent motionEvent) {
        return m51443O() && m51475l((float) this.f62697u, motionEvent.getX()) > ((float) this.f62687k.m16934y());
    }

    /* renamed from: E */
    public final boolean m51463E(@NonNull V v14) {
        ViewParent parent = v14.getParent();
        return parent != null && parent.isLayoutRequested() && C46023c1.m144985R(v14);
    }

    /* renamed from: F */
    public final void m51464F(@NonNull CoordinatorLayout coordinatorLayout) {
        int i14;
        View viewFindViewById;
        if (this.f62694r != null || (i14 = this.f62695s) == -1 || (viewFindViewById = coordinatorLayout.findViewById(i14)) == null) {
            return;
        }
        this.f62694r = new WeakReference<>(viewFindViewById);
    }

    /* renamed from: H */
    public final void m51465H() {
        VelocityTracker velocityTracker = this.f62696t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f62696t = null;
        }
    }

    /* renamed from: J */
    public void m51466J(int i14) {
        this.f62695s = i14;
        m51476m();
        WeakReference<V> weakReference = this.f62693q;
        if (weakReference != null) {
            V v14 = weakReference.get();
            if (i14 == -1 || !C46023c1.m144986S(v14)) {
                return;
            }
            v14.requestLayout();
        }
    }

    /* renamed from: K */
    public void m51467K(boolean z14) {
        this.f62684h = z14;
    }

    /* renamed from: L */
    public final void m51468L(int i14) {
        AbstractC87989c abstractC87989c = this.f62677a;
        if (abstractC87989c == null || abstractC87989c.mo276747g() != i14) {
            if (i14 == 0) {
                this.f62677a = new C87987a(this);
                return;
            }
            throw new IllegalArgumentException("Invalid sheet edge position value: " + i14 + ". Must be 0");
        }
    }

    /* renamed from: M */
    public void m51469M(final int i14) {
        if (i14 == 1 || i14 == 2) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("STATE_");
            sb4.append(i14 == 1 ? "DRAGGING" : "SETTLING");
            sb4.append(" should not be set externally.");
            throw new IllegalArgumentException(sb4.toString());
        }
        WeakReference<V> weakReference = this.f62693q;
        if (weakReference == null || weakReference.get() == null) {
            m51470N(i14);
        } else {
            m51442I(this.f62693q.get(), new Runnable() { // from class: zl3.f
                @Override // java.lang.Runnable
                public final void run() {
                    SideSheetBehavior.m51447b(this.f364130d, i14);
                }
            });
        }
    }

    /* renamed from: N */
    public void m51470N(int i14) {
        V v14;
        if (this.f62685i == i14) {
            return;
        }
        this.f62685i = i14;
        if (i14 == 3 || i14 == 5) {
            this.f62686j = i14;
        }
        WeakReference<V> weakReference = this.f62693q;
        if (weakReference == null || (v14 = weakReference.get()) == null) {
            return;
        }
        m51473T(v14);
        Iterator<AbstractC87994h> it = this.f62698v.iterator();
        while (it.hasNext()) {
            it.next().m276753a(v14, i14);
        }
        m51445S();
    }

    /* renamed from: P */
    public final boolean m51471P(@NonNull V v14) {
        return (v14.isShown() || C46023c1.m145020n(v14) != null) && this.f62684h;
    }

    /* renamed from: Q */
    public boolean m51472Q() {
        return true;
    }

    /* renamed from: T */
    public final void m51473T(@NonNull View view) {
        int i14 = this.f62685i == 5 ? 4 : 0;
        if (view.getVisibility() != i14) {
            view.setVisibility(i14);
        }
    }

    /* renamed from: k */
    public final int m51474k(int i14, V v14) {
        int i15 = this.f62685i;
        if (i15 == 1 || i15 == 2) {
            return i14 - this.f62677a.mo276746f(v14);
        }
        if (i15 == 3) {
            return 0;
        }
        if (i15 == 5) {
            return this.f62677a.mo276745e();
        }
        throw new IllegalStateException("Unexpected value: " + this.f62685i);
    }

    /* renamed from: l */
    public final float m51475l(float f14, float f15) {
        return Math.abs(f14 - f15);
    }

    /* renamed from: m */
    public final void m51476m() {
        WeakReference<View> weakReference = this.f62694r;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f62694r = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public void onAttachedToLayoutParams(@NonNull CoordinatorLayout.C3725f c3725f) {
        super.onAttachedToLayoutParams(c3725f);
        this.f62693q = null;
        this.f62687k = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.f62693q = null;
        this.f62687k = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public boolean onInterceptTouchEvent(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull MotionEvent motionEvent) {
        C3858c c3858c;
        if (!m51471P(v14)) {
            this.f62688l = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m51465H();
        }
        if (this.f62696t == null) {
            this.f62696t = VelocityTracker.obtain();
        }
        this.f62696t.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f62697u = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f62688l) {
            this.f62688l = false;
            return false;
        }
        return (this.f62688l || (c3858c = this.f62687k) == null || !c3858c.m16909M(motionEvent)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public boolean onLayoutChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, int i14) {
        if (C46023c1.m145038w(coordinatorLayout) && !C46023c1.m145038w(v14)) {
            v14.setFitsSystemWindows(true);
        }
        if (this.f62693q == null) {
            this.f62693q = new WeakReference<>(v14);
            MaterialShapeDrawable materialShapeDrawable = this.f62679c;
            if (materialShapeDrawable != null) {
                C46023c1.m145029r0(v14, materialShapeDrawable);
                MaterialShapeDrawable materialShapeDrawable2 = this.f62679c;
                float fM145034u = this.f62683g;
                if (fM145034u == -1.0f) {
                    fM145034u = C46023c1.m145034u(v14);
                }
                materialShapeDrawable2.m51284a0(fM145034u);
            } else {
                ColorStateList colorStateList = this.f62680d;
                if (colorStateList != null) {
                    C46023c1.m145031s0(v14, colorStateList);
                }
            }
            m51473T(v14);
            m51445S();
            if (C46023c1.m145040x(v14) == 0) {
                C46023c1.m145043y0(v14, 1);
            }
            m51478q(v14);
        }
        if (this.f62687k == null) {
            this.f62687k = C3858c.m16896o(coordinatorLayout, this.f62699w);
        }
        int iMo276746f = this.f62677a.mo276746f(v14);
        coordinatorLayout.m16142C(v14, i14);
        this.f62691o = coordinatorLayout.getWidth();
        this.f62690n = v14.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v14.getLayoutParams();
        this.f62692p = marginLayoutParams != null ? this.f62677a.mo276741a(marginLayoutParams) : 0;
        C46023c1.m144991X(v14, m51474k(iMo276746f, v14));
        m51464F(coordinatorLayout);
        for (AbstractC87994h abstractC87994h : this.f62698v) {
            if (abstractC87994h instanceof AbstractC87994h) {
                abstractC87994h.m276756c(v14);
            }
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public boolean onMeasureChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, int i14, int i15, int i16, int i17) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v14.getLayoutParams();
        v14.measure(m51458r(i14, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i15, -1, marginLayoutParams.width), m51458r(i16, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i17, -1, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public void onRestoreInstanceState(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        if (savedState.m16870a() != null) {
            super.onRestoreInstanceState(coordinatorLayout, v14, savedState.m16870a());
        }
        int i14 = savedState.f62700f;
        if (i14 == 1 || i14 == 2) {
            i14 = 5;
        }
        this.f62685i = i14;
        this.f62686j = i14;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    @NonNull
    public Parcelable onSaveInstanceState(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v14), (SideSheetBehavior<?>) this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public boolean onTouchEvent(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull MotionEvent motionEvent) {
        if (!v14.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f62685i == 1 && actionMasked == 0) {
            return true;
        }
        if (m51443O()) {
            this.f62687k.m16901E(motionEvent);
        }
        if (actionMasked == 0) {
            m51465H();
        }
        if (this.f62696t == null) {
            this.f62696t = VelocityTracker.obtain();
        }
        this.f62696t.addMovement(motionEvent);
        if (m51443O() && actionMasked == 2 && !this.f62688l && m51462D(motionEvent)) {
            this.f62687k.m16913b(v14, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f62688l;
    }

    /* renamed from: p */
    public final void m51477p(@NonNull View view, int i14) {
        if (this.f62698v.isEmpty()) {
            return;
        }
        float fMo276742b = this.f62677a.mo276742b(i14);
        Iterator<AbstractC87994h> it = this.f62698v.iterator();
        while (it.hasNext()) {
            it.next().m276754b(view, fMo276742b);
        }
    }

    /* renamed from: q */
    public final void m51478q(View view) {
        if (C46023c1.m145020n(view) == null) {
            C46023c1.m145027q0(view, view.getResources().getString(f62675x));
        }
    }

    /* renamed from: s */
    public int m51479s() {
        return this.f62690n;
    }

    /* renamed from: t */
    public View m51480t() {
        WeakReference<View> weakReference = this.f62694r;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* renamed from: u */
    public final int m51481u() {
        return 0;
    }

    /* renamed from: v */
    public int m51482v() {
        return this.f62677a.mo276744d();
    }

    /* renamed from: w */
    public float m51483w() {
        return this.f62689m;
    }

    /* renamed from: x */
    public float m51484x() {
        return 0.5f;
    }

    /* renamed from: y */
    public int m51485y() {
        return this.f62692p;
    }

    /* renamed from: z */
    public int m51486z(int i14) {
        if (i14 == 3) {
            return m51482v();
        }
        if (i14 == 5) {
            return this.f62677a.mo276745e();
        }
        throw new IllegalArgumentException("Invalid state to get outer edge offset: " + i14);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C19009a();

        /* renamed from: f */
        public final int f62700f;

        /* renamed from: com.google.android.material.sidesheet.SideSheetBehavior$SavedState$a */
        public class C19009a implements Parcelable.ClassLoaderCreator<SavedState> {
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
            this.f62700f = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            parcel.writeInt(this.f62700f);
        }

        public SavedState(Parcelable parcelable, @NonNull SideSheetBehavior<?> sideSheetBehavior) {
            super(parcelable);
            this.f62700f = sideSheetBehavior.f62685i;
        }
    }

    public SideSheetBehavior(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f62682f = new C19011b();
        this.f62684h = true;
        this.f62685i = 5;
        this.f62686j = 5;
        this.f62689m = 0.1f;
        this.f62695s = -1;
        this.f62698v = new LinkedHashSet();
        this.f62699w = new C19010a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18818R.styleable.SideSheetBehavior_Layout);
        if (typedArrayObtainStyledAttributes.hasValue(C18818R.styleable.SideSheetBehavior_Layout_backgroundTint)) {
            this.f62680d = C78028c.m245190a(context, typedArrayObtainStyledAttributes, C18818R.styleable.SideSheetBehavior_Layout_backgroundTint);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C18818R.styleable.SideSheetBehavior_Layout_shapeAppearance)) {
            this.f62681e = C19006a.m51325e(context, attributeSet, 0, f62676y).m51365m();
        }
        if (typedArrayObtainStyledAttributes.hasValue(C18818R.styleable.SideSheetBehavior_Layout_coplanarSiblingViewId)) {
            m51466J(typedArrayObtainStyledAttributes.getResourceId(C18818R.styleable.SideSheetBehavior_Layout_coplanarSiblingViewId, -1));
        }
        m51457o(context);
        this.f62683g = typedArrayObtainStyledAttributes.getDimension(C18818R.styleable.SideSheetBehavior_Layout_android_elevation, -1.0f);
        m51467K(typedArrayObtainStyledAttributes.getBoolean(C18818R.styleable.SideSheetBehavior_Layout_behavior_draggable, true));
        typedArrayObtainStyledAttributes.recycle();
        m51468L(m51481u());
        this.f62678b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}

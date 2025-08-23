package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.core.widget.C3776g;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.p125lx.common.MapConstants;
import p005a3.C0149a;
import p423m3.C46023c1;
import p423m3.C46034f0;
import p423m3.C46046i0;
import p423m3.InterfaceC46030e0;
import p423m3.InterfaceC46038g0;
import p423m3.InterfaceC46042h0;

/* loaded from: classes12.dex */
public class SwipeRefreshLayout extends ViewGroup implements InterfaceC46042h0, InterfaceC46038g0, InterfaceC46030e0 {

    /* renamed from: S */
    public static final String f26338S = "SwipeRefreshLayout";

    /* renamed from: T */
    public static final int[] f26339T = {R.attr.enabled};

    /* renamed from: A */
    public int f26340A;

    /* renamed from: B */
    public float f26341B;

    /* renamed from: C */
    public int f26342C;

    /* renamed from: D */
    public int f26343D;

    /* renamed from: E */
    public int f26344E;

    /* renamed from: F */
    public CircularProgressDrawable f26345F;

    /* renamed from: G */
    public Animation f26346G;

    /* renamed from: H */
    public Animation f26347H;

    /* renamed from: I */
    public Animation f26348I;

    /* renamed from: J */
    public Animation f26349J;

    /* renamed from: K */
    public Animation f26350K;

    /* renamed from: L */
    public boolean f26351L;

    /* renamed from: M */
    public int f26352M;

    /* renamed from: N */
    public boolean f26353N;

    /* renamed from: O */
    public boolean f26354O;

    /* renamed from: P */
    public Animation.AnimationListener f26355P;

    /* renamed from: Q */
    public final Animation f26356Q;

    /* renamed from: R */
    public final Animation f26357R;

    /* renamed from: d */
    public View f26358d;

    /* renamed from: e */
    public InterfaceC4786j f26359e;

    /* renamed from: f */
    public boolean f26360f;

    /* renamed from: g */
    public int f26361g;

    /* renamed from: h */
    public float f26362h;

    /* renamed from: i */
    public float f26363i;

    /* renamed from: j */
    public final C46046i0 f26364j;

    /* renamed from: k */
    public final C46034f0 f26365k;

    /* renamed from: l */
    public final int[] f26366l;

    /* renamed from: m */
    public final int[] f26367m;

    /* renamed from: n */
    public final int[] f26368n;

    /* renamed from: o */
    public boolean f26369o;

    /* renamed from: p */
    public int f26370p;

    /* renamed from: q */
    public int f26371q;

    /* renamed from: r */
    public float f26372r;

    /* renamed from: s */
    public float f26373s;

    /* renamed from: t */
    public boolean f26374t;

    /* renamed from: u */
    public int f26375u;

    /* renamed from: v */
    public boolean f26376v;

    /* renamed from: w */
    public boolean f26377w;

    /* renamed from: x */
    public final DecelerateInterpolator f26378x;

    /* renamed from: y */
    public CircleImageView f26379y;

    /* renamed from: z */
    public int f26380z;

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$b */
    public class C4778b extends Animation {
        public C4778b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f14, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(f14);
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$c */
    public class C4779c extends Animation {
        public C4779c() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f14, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(1.0f - f14);
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$d */
    public class C4780d extends Animation {

        /* renamed from: d */
        public final /* synthetic */ int f26385d;

        /* renamed from: e */
        public final /* synthetic */ int f26386e;

        public C4780d(int i14, int i15) {
            this.f26385d = i14;
            this.f26386e = i15;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f14, Transformation transformation) {
            SwipeRefreshLayout.this.f26345F.setAlpha((int) (this.f26385d + ((this.f26386e - r0) * f14)));
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$f */
    public class C4782f extends Animation {
        public C4782f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f14, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            int iAbs = !swipeRefreshLayout.f26353N ? swipeRefreshLayout.f26343D - Math.abs(swipeRefreshLayout.f26342C) : swipeRefreshLayout.f26343D;
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((swipeRefreshLayout2.f26340A + ((int) ((iAbs - r1) * f14))) - swipeRefreshLayout2.f26379y.getTop());
            SwipeRefreshLayout.this.f26345F.m22854e(1.0f - f14);
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$g */
    public class C4783g extends Animation {
        public C4783g() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f14, Transformation transformation) {
            SwipeRefreshLayout.this.m22900j(f14);
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$h */
    public class C4784h extends Animation {
        public C4784h() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f14, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            float f15 = swipeRefreshLayout.f26341B;
            swipeRefreshLayout.setAnimationProgress(f15 + ((-f15) * f14));
            SwipeRefreshLayout.this.m22900j(f14);
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$i */
    public interface InterfaceC4785i {
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j */
    public interface InterfaceC4786j {
        void onRefresh();
    }

    public SwipeRefreshLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26360f = false;
        this.f26362h = -1.0f;
        this.f26366l = new int[2];
        this.f26367m = new int[2];
        this.f26368n = new int[2];
        this.f26375u = -1;
        this.f26380z = -1;
        this.f26355P = new AnimationAnimationListenerC4777a();
        this.f26356Q = new C4782f();
        this.f26357R = new C4783g();
        this.f26361g = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f26370p = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f26378x = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f26352M = (int) (displayMetrics.density * 40.0f);
        m22894d();
        setChildrenDrawingOrderEnabled(true);
        int i14 = (int) (displayMetrics.density * 64.0f);
        this.f26343D = i14;
        this.f26362h = i14;
        this.f26364j = new C46046i0(this);
        this.f26365k = new C46034f0(this);
        setNestedScrollingEnabled(true);
        int i15 = -this.f26352M;
        this.f26371q = i15;
        this.f26342C = i15;
        m22900j(1.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f26339T);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    private void setColorViewAlpha(int i14) {
        this.f26379y.getBackground().setAlpha(i14);
        this.f26345F.setAlpha(i14);
    }

    /* renamed from: a */
    public final void m22891a(int i14, Animation.AnimationListener animationListener) {
        this.f26340A = i14;
        this.f26356Q.reset();
        this.f26356Q.setDuration(200L);
        this.f26356Q.setInterpolator(this.f26378x);
        if (animationListener != null) {
            this.f26379y.m22848b(animationListener);
        }
        this.f26379y.clearAnimation();
        this.f26379y.startAnimation(this.f26356Q);
    }

    /* renamed from: b */
    public final void m22892b(int i14, Animation.AnimationListener animationListener) {
        if (this.f26376v) {
            m22909s(i14, animationListener);
            return;
        }
        this.f26340A = i14;
        this.f26357R.reset();
        this.f26357R.setDuration(200L);
        this.f26357R.setInterpolator(this.f26378x);
        if (animationListener != null) {
            this.f26379y.m22848b(animationListener);
        }
        this.f26379y.clearAnimation();
        this.f26379y.startAnimation(this.f26357R);
    }

    /* renamed from: c */
    public boolean m22893c() {
        View view = this.f26358d;
        return view instanceof ListView ? C3776g.m16617a((ListView) view, -1) : view.canScrollVertically(-1);
    }

    /* renamed from: d */
    public final void m22894d() {
        this.f26379y = new CircleImageView(getContext());
        CircularProgressDrawable circularProgressDrawable = new CircularProgressDrawable(getContext());
        this.f26345F = circularProgressDrawable;
        circularProgressDrawable.m22861l(1);
        this.f26379y.setImageDrawable(this.f26345F);
        this.f26379y.setVisibility(8);
        addView(this.f26379y);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f14, float f15, boolean z14) {
        return this.f26365k.m145247a(f14, f15, z14);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f14, float f15) {
        return this.f26365k.m145248b(f14, f15);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i14, int i15, int[] iArr, int[] iArr2) {
        return this.f26365k.m145249c(i14, i15, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i14, int i15, int i16, int i17, int[] iArr) {
        return this.f26365k.m145252f(i14, i15, i16, i17, iArr);
    }

    /* renamed from: e */
    public void m22895e(int i14, int i15, int i16, int i17, int[] iArr, int i18, @NonNull int[] iArr2) {
        if (i18 == 0) {
            this.f26365k.m145251e(i14, i15, i16, i17, iArr, i18, iArr2);
        }
    }

    /* renamed from: f */
    public final void m22896f() {
        if (this.f26358d == null) {
            for (int i14 = 0; i14 < getChildCount(); i14++) {
                View childAt = getChildAt(i14);
                if (!childAt.equals(this.f26379y)) {
                    this.f26358d = childAt;
                    return;
                }
            }
        }
    }

    /* renamed from: g */
    public final void m22897g(float f14) {
        if (f14 > this.f26362h) {
            m22903m(true, true);
            return;
        }
        this.f26360f = false;
        this.f26345F.m22859j(0.0f, 0.0f);
        m22892b(this.f26371q, !this.f26376v ? new AnimationAnimationListenerC4781e() : null);
        this.f26345F.m22853d(false);
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i14, int i15) {
        int i16 = this.f26380z;
        return i16 < 0 ? i15 : i15 == i14 + (-1) ? i16 : i15 >= i16 ? i15 + 1 : i15;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f26364j.m145293a();
    }

    public int getProgressCircleDiameter() {
        return this.f26352M;
    }

    public int getProgressViewEndOffset() {
        return this.f26343D;
    }

    public int getProgressViewStartOffset() {
        return this.f26342C;
    }

    /* renamed from: h */
    public final boolean m22898h(Animation animation) {
        return (animation == null || !animation.hasStarted() || animation.hasEnded()) ? false : true;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f26365k.m145257k();
    }

    /* renamed from: i */
    public final void m22899i(float f14) {
        this.f26345F.m22853d(true);
        float fMin = Math.min(1.0f, Math.abs(f14 / this.f26362h));
        float fMax = (((float) Math.max(fMin - 0.4d, MapConstants.DEFAULT_COORDINATE)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f14) - this.f26362h;
        int i14 = this.f26344E;
        if (i14 <= 0) {
            i14 = this.f26353N ? this.f26343D - this.f26342C : this.f26343D;
        }
        float f15 = i14;
        double dMax = Math.max(0.0f, Math.min(fAbs, f15 * 2.0f) / f15) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i15 = this.f26342C + ((int) ((f15 * fMin) + (f15 * fPow * 2.0f)));
        if (this.f26379y.getVisibility() != 0) {
            this.f26379y.setVisibility(0);
        }
        if (!this.f26376v) {
            this.f26379y.setScaleX(1.0f);
            this.f26379y.setScaleY(1.0f);
        }
        if (this.f26376v) {
            setAnimationProgress(Math.min(1.0f, f14 / this.f26362h));
        }
        if (f14 < this.f26362h) {
            if (this.f26345F.getAlpha() > 76 && !m22898h(this.f26348I)) {
                m22907q();
            }
        } else if (this.f26345F.getAlpha() < 255 && !m22898h(this.f26349J)) {
            m22906p();
        }
        this.f26345F.m22859j(0.0f, Math.min(0.8f, fMax * 0.8f));
        this.f26345F.m22854e(Math.min(1.0f, fMax));
        this.f26345F.m22856g((((fMax * 0.4f) - 0.25f) + (fPow * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i15 - this.f26371q);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f26365k.m145259m();
    }

    /* renamed from: j */
    public void m22900j(float f14) {
        setTargetOffsetTopAndBottom((this.f26340A + ((int) ((this.f26342C - r0) * f14))) - this.f26379y.getTop());
    }

    /* renamed from: k */
    public final void m22901k(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f26375u) {
            this.f26375u = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    /* renamed from: l */
    public void m22902l() {
        this.f26379y.clearAnimation();
        this.f26345F.stop();
        this.f26379y.setVisibility(8);
        setColorViewAlpha(SuggestionResultType.REGION);
        if (this.f26376v) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.f26342C - this.f26371q);
        }
        this.f26371q = this.f26379y.getTop();
    }

    /* renamed from: m */
    public final void m22903m(boolean z14, boolean z15) {
        if (this.f26360f != z14) {
            this.f26351L = z15;
            m22896f();
            this.f26360f = z14;
            if (z14) {
                m22891a(this.f26371q, this.f26355P);
            } else {
                m22908r(this.f26355P);
            }
        }
    }

    /* renamed from: n */
    public final Animation m22904n(int i14, int i15) {
        C4780d c4780d = new C4780d(i14, i15);
        c4780d.setDuration(300L);
        this.f26379y.m22848b(null);
        this.f26379y.clearAnimation();
        this.f26379y.startAnimation(c4780d);
        return c4780d;
    }

    /* renamed from: o */
    public final void m22905o(float f14) {
        float f15 = this.f26373s;
        float f16 = f14 - f15;
        int i14 = this.f26361g;
        if (f16 <= i14 || this.f26374t) {
            return;
        }
        this.f26372r = f15 + i14;
        this.f26374t = true;
        this.f26345F.setAlpha(76);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m22902l();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0058  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            r4.m22896f()
            int r0 = r5.getActionMasked()
            boolean r1 = r4.f26377w
            r2 = 0
            if (r1 == 0) goto L10
            if (r0 != 0) goto L10
            r4.f26377w = r2
        L10:
            boolean r1 = r4.isEnabled()
            if (r1 == 0) goto L81
            boolean r1 = r4.f26377w
            if (r1 != 0) goto L81
            boolean r1 = r4.m22893c()
            if (r1 != 0) goto L81
            boolean r1 = r4.f26360f
            if (r1 != 0) goto L81
            boolean r1 = r4.f26369o
            if (r1 == 0) goto L29
            goto L81
        L29:
            if (r0 == 0) goto L5d
            r1 = 1
            r3 = -1
            if (r0 == r1) goto L58
            r1 = 2
            if (r0 == r1) goto L3d
            r1 = 3
            if (r0 == r1) goto L58
            r1 = 6
            if (r0 == r1) goto L39
            goto L7e
        L39:
            r4.m22901k(r5)
            goto L7e
        L3d:
            int r0 = r4.f26375u
            if (r0 != r3) goto L49
            java.lang.String r4 = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f26338S
            java.lang.String r5 = "Got ACTION_MOVE event but don't have an active pointer id."
            android.util.Log.e(r4, r5)
            return r2
        L49:
            int r0 = r5.findPointerIndex(r0)
            if (r0 >= 0) goto L50
            return r2
        L50:
            float r5 = r5.getY(r0)
            r4.m22905o(r5)
            goto L7e
        L58:
            r4.f26374t = r2
            r4.f26375u = r3
            goto L7e
        L5d:
            int r0 = r4.f26342C
            androidx.swiperefreshlayout.widget.CircleImageView r1 = r4.f26379y
            int r1 = r1.getTop()
            int r0 = r0 - r1
            r4.setTargetOffsetTopAndBottom(r0)
            int r0 = r5.getPointerId(r2)
            r4.f26375u = r0
            r4.f26374t = r2
            int r0 = r5.findPointerIndex(r0)
            if (r0 >= 0) goto L78
            return r2
        L78:
            float r5 = r5.getY(r0)
            r4.f26373s = r5
        L7e:
            boolean r4 = r4.f26374t
            return r4
        L81:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f26358d == null) {
            m22896f();
        }
        View view = this.f26358d;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.f26379y.getMeasuredWidth();
        int measuredHeight2 = this.f26379y.getMeasuredHeight();
        int i18 = measuredWidth / 2;
        int i19 = measuredWidth2 / 2;
        int i24 = this.f26371q;
        this.f26379y.layout(i18 - i19, i24, i18 + i19, measuredHeight2 + i24);
    }

    @Override // android.view.View
    public void onMeasure(int i14, int i15) {
        super.onMeasure(i14, i15);
        if (this.f26358d == null) {
            m22896f();
        }
        View view = this.f26358d;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.f26379y.measure(View.MeasureSpec.makeMeasureSpec(this.f26352M, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f26352M, 1073741824));
        this.f26380z = -1;
        for (int i16 = 0; i16 < getChildCount(); i16++) {
            if (getChildAt(i16) == this.f26379y) {
                this.f26380z = i16;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f14, float f15, boolean z14) {
        return dispatchNestedFling(f14, f15, z14);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f14, float f15) {
        return dispatchNestedPreFling(f14, f15);
    }

    @Override // p423m3.InterfaceC46038g0
    public void onNestedPreScroll(View view, int i14, int i15, int[] iArr, int i16) {
        if (i16 == 0) {
            onNestedPreScroll(view, i14, i15, iArr);
        }
    }

    @Override // p423m3.InterfaceC46042h0
    public void onNestedScroll(@NonNull View view, int i14, int i15, int i16, int i17, int i18, @NonNull int[] iArr) {
        if (i18 != 0) {
            return;
        }
        int i19 = iArr[1];
        m22895e(i14, i15, i16, i17, this.f26367m, i18, iArr);
        int i24 = i17 - (iArr[1] - i19);
        if ((i24 == 0 ? i17 + this.f26367m[1] : i24) >= 0 || m22893c()) {
            return;
        }
        float fAbs = this.f26363i + Math.abs(r14);
        this.f26363i = fAbs;
        m22899i(fAbs);
        iArr[1] = iArr[1] + i24;
    }

    @Override // p423m3.InterfaceC46038g0
    public void onNestedScrollAccepted(View view, View view2, int i14, int i15) {
        if (i15 == 0) {
            onNestedScrollAccepted(view, view2, i14);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setRefreshing(savedState.f26381d);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), this.f26360f);
    }

    @Override // p423m3.InterfaceC46038g0
    public boolean onStartNestedScroll(View view, View view2, int i14, int i15) {
        if (i15 == 0) {
            return onStartNestedScroll(view, view2, i14);
        }
        return false;
    }

    @Override // p423m3.InterfaceC46038g0
    public void onStopNestedScroll(View view, int i14) {
        if (i14 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.f26377w && actionMasked == 0) {
            this.f26377w = false;
        }
        if (!isEnabled() || this.f26377w || m22893c() || this.f26360f || this.f26369o) {
            return false;
        }
        if (actionMasked == 0) {
            this.f26375u = motionEvent.getPointerId(0);
            this.f26374t = false;
        } else {
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f26375u);
                if (iFindPointerIndex < 0) {
                    Log.e(f26338S, "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.f26374t) {
                    float y14 = (motionEvent.getY(iFindPointerIndex) - this.f26372r) * 0.5f;
                    this.f26374t = false;
                    m22897g(y14);
                }
                this.f26375u = -1;
                return false;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f26375u);
                if (iFindPointerIndex2 < 0) {
                    Log.e(f26338S, "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y15 = motionEvent.getY(iFindPointerIndex2);
                m22905o(y15);
                if (this.f26374t) {
                    float f14 = (y15 - this.f26372r) * 0.5f;
                    if (f14 <= 0.0f) {
                        return false;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    m22899i(f14);
                }
            } else {
                if (actionMasked == 3) {
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex < 0) {
                        Log.e(f26338S, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                        return false;
                    }
                    this.f26375u = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    m22901k(motionEvent);
                }
            }
        }
        return true;
    }

    /* renamed from: p */
    public final void m22906p() {
        this.f26349J = m22904n(this.f26345F.getAlpha(), SuggestionResultType.REGION);
    }

    /* renamed from: q */
    public final void m22907q() {
        this.f26348I = m22904n(this.f26345F.getAlpha(), 76);
    }

    /* renamed from: r */
    public void m22908r(Animation.AnimationListener animationListener) {
        C4779c c4779c = new C4779c();
        this.f26347H = c4779c;
        c4779c.setDuration(150L);
        this.f26379y.m22848b(animationListener);
        this.f26379y.clearAnimation();
        this.f26379y.startAnimation(this.f26347H);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z14) {
        ViewParent parent;
        View view = this.f26358d;
        if (view == null || C46023c1.m144987T(view)) {
            super.requestDisallowInterceptTouchEvent(z14);
        } else {
            if (this.f26354O || (parent = getParent()) == null) {
                return;
            }
            parent.requestDisallowInterceptTouchEvent(z14);
        }
    }

    /* renamed from: s */
    public final void m22909s(int i14, Animation.AnimationListener animationListener) {
        this.f26340A = i14;
        this.f26341B = this.f26379y.getScaleX();
        C4784h c4784h = new C4784h();
        this.f26350K = c4784h;
        c4784h.setDuration(150L);
        if (animationListener != null) {
            this.f26379y.m22848b(animationListener);
        }
        this.f26379y.clearAnimation();
        this.f26379y.startAnimation(this.f26350K);
    }

    public void setAnimationProgress(float f14) {
        this.f26379y.setScaleX(f14);
        this.f26379y.setScaleY(f14);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        m22896f();
        this.f26345F.m22855f(iArr);
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i14 = 0; i14 < iArr.length; i14++) {
            iArr2[i14] = C0149a.getColor(context, iArr[i14]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i14) {
        this.f26362h = i14;
    }

    @Override // android.view.View
    public void setEnabled(boolean z14) {
        super.setEnabled(z14);
        if (z14) {
            return;
        }
        m22902l();
    }

    @Deprecated
    public void setLegacyRequestDisallowInterceptTouchEventEnabled(boolean z14) {
        this.f26354O = z14;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z14) {
        this.f26365k.m145260n(z14);
    }

    public void setOnRefreshListener(InterfaceC4786j interfaceC4786j) {
        this.f26359e = interfaceC4786j;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i14) {
        setProgressBackgroundColorSchemeResource(i14);
    }

    public void setProgressBackgroundColorSchemeColor(int i14) {
        this.f26379y.setBackgroundColor(i14);
    }

    public void setProgressBackgroundColorSchemeResource(int i14) {
        setProgressBackgroundColorSchemeColor(C0149a.getColor(getContext(), i14));
    }

    public void setRefreshing(boolean z14) {
        if (!z14 || this.f26360f == z14) {
            m22903m(z14, false);
            return;
        }
        this.f26360f = z14;
        setTargetOffsetTopAndBottom((!this.f26353N ? this.f26343D + this.f26342C : this.f26343D) - this.f26371q);
        this.f26351L = false;
        m22910t(this.f26355P);
    }

    public void setSize(int i14) {
        if (i14 == 0 || i14 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i14 == 0) {
                this.f26352M = (int) (displayMetrics.density * 56.0f);
            } else {
                this.f26352M = (int) (displayMetrics.density * 40.0f);
            }
            this.f26379y.setImageDrawable(null);
            this.f26345F.m22861l(i14);
            this.f26379y.setImageDrawable(this.f26345F);
        }
    }

    public void setSlingshotDistance(int i14) {
        this.f26344E = i14;
    }

    public void setTargetOffsetTopAndBottom(int i14) {
        this.f26379y.bringToFront();
        C46023c1.m144992Y(this.f26379y, i14);
        this.f26371q = this.f26379y.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i14) {
        return this.f26365k.m145262p(i14);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.f26365k.m145264r();
    }

    /* renamed from: t */
    public final void m22910t(Animation.AnimationListener animationListener) {
        this.f26379y.setVisibility(0);
        this.f26345F.setAlpha(SuggestionResultType.REGION);
        C4778b c4778b = new C4778b();
        this.f26346G = c4778b;
        c4778b.setDuration(this.f26370p);
        if (animationListener != null) {
            this.f26379y.m22848b(animationListener);
        }
        this.f26379y.clearAnimation();
        this.f26379y.startAnimation(this.f26346G);
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C4776a();

        /* renamed from: d */
        public final boolean f26381d;

        /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$SavedState$a */
        public class C4776a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i14) {
                return new SavedState[i14];
            }
        }

        public SavedState(Parcelable parcelable, boolean z14) {
            super(parcelable);
            this.f26381d = z14;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            parcel.writeByte(this.f26381d ? (byte) 1 : (byte) 0);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f26381d = parcel.readByte() != 0;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i14, int i15, int[] iArr) {
        if (i15 > 0) {
            float f14 = this.f26363i;
            if (f14 > 0.0f) {
                float f15 = i15;
                if (f15 > f14) {
                    iArr[1] = (int) f14;
                    this.f26363i = 0.0f;
                } else {
                    this.f26363i = f14 - f15;
                    iArr[1] = i15;
                }
                m22899i(this.f26363i);
            }
        }
        if (this.f26353N && i15 > 0 && this.f26363i == 0.0f && Math.abs(i15 - iArr[1]) > 0) {
            this.f26379y.setVisibility(8);
        }
        int[] iArr2 = this.f26366l;
        if (dispatchNestedPreScroll(i14 - iArr[0], i15 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i14) {
        this.f26364j.m145294b(view, view2, i14);
        startNestedScroll(i14 & 2);
        this.f26363i = 0.0f;
        this.f26369o = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i14) {
        return (!isEnabled() || this.f26377w || this.f26360f || (i14 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.f26364j.m145296d(view);
        this.f26369o = false;
        float f14 = this.f26363i;
        if (f14 > 0.0f) {
            m22897g(f14);
            this.f26363i = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // p423m3.InterfaceC46038g0
    public void onNestedScroll(View view, int i14, int i15, int i16, int i17, int i18) {
        onNestedScroll(view, i14, i15, i16, i17, i18, this.f26368n);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i14, int i15, int i16, int i17) {
        onNestedScroll(view, i14, i15, i16, i17, 0, this.f26368n);
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$a */
    public class AnimationAnimationListenerC4777a implements Animation.AnimationListener {
        public AnimationAnimationListenerC4777a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            InterfaceC4786j interfaceC4786j;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.f26360f) {
                swipeRefreshLayout.m22902l();
                return;
            }
            swipeRefreshLayout.f26345F.setAlpha(SuggestionResultType.REGION);
            SwipeRefreshLayout.this.f26345F.start();
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            if (swipeRefreshLayout2.f26351L && (interfaceC4786j = swipeRefreshLayout2.f26359e) != null) {
                interfaceC4786j.onRefresh();
            }
            SwipeRefreshLayout swipeRefreshLayout3 = SwipeRefreshLayout.this;
            swipeRefreshLayout3.f26371q = swipeRefreshLayout3.f26379y.getTop();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$e */
    public class AnimationAnimationListenerC4781e implements Animation.AnimationListener {
        public AnimationAnimationListenerC4781e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (swipeRefreshLayout.f26376v) {
                return;
            }
            swipeRefreshLayout.m22908r(null);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public void setOnChildScrollUpCallback(InterfaceC4785i interfaceC4785i) {
    }
}

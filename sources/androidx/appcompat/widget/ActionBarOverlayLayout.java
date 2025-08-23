package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.appcompat.view.menu.InterfaceC1598i;
import p052c3.C7442c;
import p423m3.C46023c1;
import p423m3.C46032e2;
import p423m3.C46046i0;
import p423m3.InterfaceC46038g0;
import p423m3.InterfaceC46042h0;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC1707p, InterfaceC46038g0, InterfaceC46042h0 {

    /* renamed from: J */
    public static final int[] f7900J = {C1533R.attr.actionBarSize, R.attr.windowContentOverlay};

    /* renamed from: K */
    public static final C46032e2 f7901K = new C46032e2.b().m145199d(C7442c.m31281b(0, 1, 0, 1)).m145196a();

    /* renamed from: L */
    public static final Rect f7902L = new Rect();

    /* renamed from: A */
    @NonNull
    public C46032e2 f7903A;

    /* renamed from: B */
    public InterfaceC1609d f7904B;

    /* renamed from: C */
    public OverScroller f7905C;

    /* renamed from: D */
    public ViewPropertyAnimator f7906D;

    /* renamed from: E */
    public final AnimatorListenerAdapter f7907E;

    /* renamed from: F */
    public final Runnable f7908F;

    /* renamed from: G */
    public final Runnable f7909G;

    /* renamed from: H */
    public final C46046i0 f7910H;

    /* renamed from: I */
    public final NoSystemUiLayoutFlagView f7911I;

    /* renamed from: d */
    public int f7912d;

    /* renamed from: e */
    public int f7913e;

    /* renamed from: f */
    public ContentFrameLayout f7914f;

    /* renamed from: g */
    public ActionBarContainer f7915g;

    /* renamed from: h */
    public InterfaceC1708q f7916h;

    /* renamed from: i */
    public Drawable f7917i;

    /* renamed from: j */
    public boolean f7918j;

    /* renamed from: k */
    public boolean f7919k;

    /* renamed from: l */
    public boolean f7920l;

    /* renamed from: m */
    public boolean f7921m;

    /* renamed from: n */
    public int f7922n;

    /* renamed from: o */
    public int f7923o;

    /* renamed from: p */
    public final Rect f7924p;

    /* renamed from: q */
    public final Rect f7925q;

    /* renamed from: r */
    public final Rect f7926r;

    /* renamed from: s */
    public final Rect f7927s;

    /* renamed from: t */
    public final Rect f7928t;

    /* renamed from: u */
    public final Rect f7929u;

    /* renamed from: v */
    public final Rect f7930v;

    /* renamed from: w */
    public final Rect f7931w;

    /* renamed from: x */
    @NonNull
    public C46032e2 f7932x;

    /* renamed from: y */
    @NonNull
    public C46032e2 f7933y;

    /* renamed from: z */
    @NonNull
    public C46032e2 f7934z;

    public static final class NoSystemUiLayoutFlagView extends View {
        public NoSystemUiLayoutFlagView(Context context) {
            super(context);
            setWillNotDraw(true);
        }

        @Override // android.view.View
        public int getWindowSystemUiVisibility() {
            return 0;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$a */
    public class C1606a extends AnimatorListenerAdapter {
        public C1606a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f7906D = null;
            actionBarOverlayLayout.f7921m = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f7906D = null;
            actionBarOverlayLayout.f7921m = false;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$b */
    public class RunnableC1607b implements Runnable {
        public RunnableC1607b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.m5360p();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f7906D = actionBarOverlayLayout.f7915g.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.f7907E);
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$c */
    public class RunnableC1608c implements Runnable {
        public RunnableC1608c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.m5360p();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f7906D = actionBarOverlayLayout.f7915g.animate().translationY(-ActionBarOverlayLayout.this.f7915g.getHeight()).setListener(ActionBarOverlayLayout.this.f7907E);
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$d */
    public interface InterfaceC1609d {
        /* renamed from: a */
        void mo5124a();

        /* renamed from: b */
        void mo5125b();

        /* renamed from: c */
        void mo5126c();

        /* renamed from: d */
        void mo5127d();

        /* renamed from: e */
        void mo5128e(boolean z14);

        void onWindowVisibilityChanged(int i14);
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$e */
    public static class C1610e extends ViewGroup.MarginLayoutParams {
        public C1610e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C1610e(int i14, int i15) {
            super(i14, i15);
        }

        public C1610e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7913e = 0;
        this.f7924p = new Rect();
        this.f7925q = new Rect();
        this.f7926r = new Rect();
        this.f7927s = new Rect();
        this.f7928t = new Rect();
        this.f7929u = new Rect();
        this.f7930v = new Rect();
        this.f7931w = new Rect();
        C46032e2 c46032e2 = C46032e2.f184976b;
        this.f7932x = c46032e2;
        this.f7933y = c46032e2;
        this.f7934z = c46032e2;
        this.f7903A = c46032e2;
        this.f7907E = new C1606a();
        this.f7908F = new RunnableC1607b();
        this.f7909G = new RunnableC1608c();
        m5361q(context);
        this.f7910H = new C46046i0(this);
        NoSystemUiLayoutFlagView noSystemUiLayoutFlagView = new NoSystemUiLayoutFlagView(context);
        this.f7911I = noSystemUiLayoutFlagView;
        addView(noSystemUiLayoutFlagView);
    }

    @Override // androidx.appcompat.widget.InterfaceC1707p
    /* renamed from: a */
    public boolean mo5345a() {
        m5365u();
        return this.f7916h.mo5711a();
    }

    /* renamed from: b */
    public final void m5346b() {
        m5360p();
        this.f7909G.run();
    }

    @Override // androidx.appcompat.widget.InterfaceC1707p
    /* renamed from: c */
    public boolean mo5347c() {
        m5365u();
        return this.f7916h.mo5713c();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1610e;
    }

    @Override // androidx.appcompat.widget.InterfaceC1707p
    /* renamed from: d */
    public boolean mo5348d() {
        m5365u();
        return this.f7916h.mo5714d();
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (this.f7917i != null) {
            int bottom = this.f7915g.getVisibility() == 0 ? (int) (this.f7915g.getBottom() + this.f7915g.getTranslationY() + 0.5f) : 0;
            this.f7917i.setBounds(0, bottom, getWidth(), this.f7917i.getIntrinsicHeight() + bottom);
            this.f7917i.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC1707p
    /* renamed from: e */
    public boolean mo5349e() {
        m5365u();
        return this.f7916h.mo5715e();
    }

    @Override // androidx.appcompat.widget.InterfaceC1707p
    /* renamed from: f */
    public void mo5350f(Menu menu, InterfaceC1598i.a aVar) {
        m5365u();
        this.f7916h.mo5716f(menu, aVar);
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.InterfaceC1707p
    /* renamed from: g */
    public void mo5351g() {
        m5365u();
        this.f7916h.mo5717g();
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f7915g;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f7910H.m145293a();
    }

    public CharSequence getTitle() {
        m5365u();
        return this.f7916h.getTitle();
    }

    @Override // androidx.appcompat.widget.InterfaceC1707p
    /* renamed from: h */
    public boolean mo5352h() {
        m5365u();
        return this.f7916h.mo5718h();
    }

    @Override // androidx.appcompat.widget.InterfaceC1707p
    /* renamed from: i */
    public void mo5353i(int i14) {
        m5365u();
        if (i14 == 2) {
            this.f7916h.mo5722l();
        } else if (i14 == 5) {
            this.f7916h.mo5727q();
        } else {
            if (i14 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC1707p
    /* renamed from: j */
    public void mo5354j() {
        m5365u();
        this.f7916h.mo5724n();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m5355k(@androidx.annotation.NonNull android.view.View r2, @androidx.annotation.NonNull android.graphics.Rect r3, boolean r4, boolean r5, boolean r6, boolean r7) {
        /*
            r1 = this;
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
            androidx.appcompat.widget.ActionBarOverlayLayout$e r1 = (androidx.appcompat.widget.ActionBarOverlayLayout.C1610e) r1
            r2 = 1
            if (r4 == 0) goto L13
            int r4 = r1.leftMargin
            int r0 = r3.left
            if (r4 == r0) goto L13
            r1.leftMargin = r0
            r4 = r2
            goto L14
        L13:
            r4 = 0
        L14:
            if (r5 == 0) goto L1f
            int r5 = r1.topMargin
            int r0 = r3.top
            if (r5 == r0) goto L1f
            r1.topMargin = r0
            r4 = r2
        L1f:
            if (r7 == 0) goto L2a
            int r5 = r1.rightMargin
            int r7 = r3.right
            if (r5 == r7) goto L2a
            r1.rightMargin = r7
            r4 = r2
        L2a:
            if (r6 == 0) goto L35
            int r5 = r1.bottomMargin
            int r3 = r3.bottom
            if (r5 == r3) goto L35
            r1.bottomMargin = r3
            return r2
        L35:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.m5355k(android.view.View, android.graphics.Rect, boolean, boolean, boolean, boolean):boolean");
    }

    /* renamed from: l */
    public final boolean m5356l() {
        C46023c1.m145004f(this.f7911I, f7901K, this.f7927s);
        return !this.f7927s.equals(f7902L);
    }

    @Override // android.view.ViewGroup
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public C1610e generateDefaultLayoutParams() {
        return new C1610e(-1, -1);
    }

    @Override // android.view.ViewGroup
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public C1610e generateLayoutParams(AttributeSet attributeSet) {
        return new C1610e(getContext(), attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: o */
    public final InterfaceC1708q m5359o(View view) {
        if (view instanceof InterfaceC1708q) {
            return (InterfaceC1708q) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(@NonNull WindowInsets windowInsets) {
        m5365u();
        C46032e2 c46032e2M145172y = C46032e2.m145172y(windowInsets, this);
        boolean zM5355k = m5355k(this.f7915g, new Rect(c46032e2M145172y.m145183k(), c46032e2M145172y.m145185m(), c46032e2M145172y.m145184l(), c46032e2M145172y.m145182j()), true, true, false, true);
        C46023c1.m145004f(this, c46032e2M145172y, this.f7924p);
        Rect rect = this.f7924p;
        C46032e2 c46032e2M145187o = c46032e2M145172y.m145187o(rect.left, rect.top, rect.right, rect.bottom);
        this.f7932x = c46032e2M145187o;
        boolean z14 = true;
        if (!this.f7933y.equals(c46032e2M145187o)) {
            this.f7933y = this.f7932x;
            zM5355k = true;
        }
        if (this.f7925q.equals(this.f7924p)) {
            z14 = zM5355k;
        } else {
            this.f7925q.set(this.f7924p);
        }
        if (z14) {
            requestLayout();
        }
        return c46032e2M145172y.m145173a().m145175c().m145174b().m145194w();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m5361q(getContext());
        C46023c1.m145015k0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m5360p();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                C1610e c1610e = (C1610e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i19 = ((ViewGroup.MarginLayoutParams) c1610e).leftMargin + paddingLeft;
                int i24 = ((ViewGroup.MarginLayoutParams) c1610e).topMargin + paddingTop;
                childAt.layout(i19, i24, measuredWidth + i19, measuredHeight + i24);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i14, int i15) {
        int measuredHeight;
        m5365u();
        measureChildWithMargins(this.f7915g, i14, 0, i15, 0);
        C1610e c1610e = (C1610e) this.f7915g.getLayoutParams();
        int iMax = Math.max(0, this.f7915g.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c1610e).leftMargin + ((ViewGroup.MarginLayoutParams) c1610e).rightMargin);
        int iMax2 = Math.max(0, this.f7915g.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c1610e).topMargin + ((ViewGroup.MarginLayoutParams) c1610e).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f7915g.getMeasuredState());
        boolean z14 = (C46023c1.m144975K(this) & 256) != 0;
        if (z14) {
            measuredHeight = this.f7912d;
            if (this.f7919k && this.f7915g.getTabContainer() != null) {
                measuredHeight += this.f7912d;
            }
        } else {
            measuredHeight = this.f7915g.getVisibility() != 8 ? this.f7915g.getMeasuredHeight() : 0;
        }
        this.f7926r.set(this.f7924p);
        this.f7934z = this.f7932x;
        if (this.f7918j || z14 || !m5356l()) {
            this.f7934z = new C46032e2.b(this.f7934z).m145199d(C7442c.m31281b(this.f7934z.m145183k(), this.f7934z.m145185m() + measuredHeight, this.f7934z.m145184l(), this.f7934z.m145182j())).m145196a();
        } else {
            Rect rect = this.f7926r;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            this.f7934z = this.f7934z.m145187o(0, measuredHeight, 0, 0);
        }
        m5355k(this.f7914f, this.f7926r, true, true, true, true);
        if (!this.f7903A.equals(this.f7934z)) {
            C46032e2 c46032e2 = this.f7934z;
            this.f7903A = c46032e2;
            C46023c1.m145006g(this.f7914f, c46032e2);
        }
        measureChildWithMargins(this.f7914f, i14, 0, i15, 0);
        C1610e c1610e2 = (C1610e) this.f7914f.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f7914f.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c1610e2).leftMargin + ((ViewGroup.MarginLayoutParams) c1610e2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f7914f.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c1610e2).topMargin + ((ViewGroup.MarginLayoutParams) c1610e2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f7914f.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i14, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i15, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f14, float f15, boolean z14) {
        if (!this.f7920l || !z14) {
            return false;
        }
        if (m5367w(f15)) {
            m5346b();
        } else {
            m5366v();
        }
        this.f7921m = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f14, float f15) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i14, int i15, int[] iArr) {
    }

    @Override // p423m3.InterfaceC46042h0
    public void onNestedScroll(View view, int i14, int i15, int i16, int i17, int i18, int[] iArr) {
        onNestedScroll(view, i14, i15, i16, i17, i18);
    }

    @Override // p423m3.InterfaceC46038g0
    public void onNestedScrollAccepted(View view, View view2, int i14, int i15) {
        if (i15 == 0) {
            onNestedScrollAccepted(view, view2, i14);
        }
    }

    @Override // p423m3.InterfaceC46038g0
    public boolean onStartNestedScroll(View view, View view2, int i14, int i15) {
        return i15 == 0 && onStartNestedScroll(view, view2, i14);
    }

    @Override // p423m3.InterfaceC46038g0
    public void onStopNestedScroll(View view, int i14) {
        if (i14 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i14) {
        super.onWindowSystemUiVisibilityChanged(i14);
        m5365u();
        int i15 = this.f7923o ^ i14;
        this.f7923o = i14;
        boolean z14 = (i14 & 4) == 0;
        boolean z15 = (i14 & 256) != 0;
        InterfaceC1609d interfaceC1609d = this.f7904B;
        if (interfaceC1609d != null) {
            interfaceC1609d.mo5128e(!z15);
            if (z14 || !z15) {
                this.f7904B.mo5124a();
            } else {
                this.f7904B.mo5126c();
            }
        }
        if ((i15 & 256) == 0 || this.f7904B == null) {
            return;
        }
        C46023c1.m145015k0(this);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i14) {
        super.onWindowVisibilityChanged(i14);
        this.f7913e = i14;
        InterfaceC1609d interfaceC1609d = this.f7904B;
        if (interfaceC1609d != null) {
            interfaceC1609d.onWindowVisibilityChanged(i14);
        }
    }

    /* renamed from: p */
    public void m5360p() {
        removeCallbacks(this.f7908F);
        removeCallbacks(this.f7909G);
        ViewPropertyAnimator viewPropertyAnimator = this.f7906D;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* renamed from: q */
    public final void m5361q(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f7900J);
        this.f7912d = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f7917i = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f7905C = new OverScroller(context);
    }

    /* renamed from: r */
    public boolean m5362r() {
        return this.f7918j;
    }

    /* renamed from: s */
    public final void m5363s() {
        m5360p();
        postDelayed(this.f7909G, 600L);
    }

    public void setActionBarHideOffset(int i14) {
        m5360p();
        this.f7915g.setTranslationY(-Math.max(0, Math.min(i14, this.f7915g.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC1609d interfaceC1609d) {
        this.f7904B = interfaceC1609d;
        if (getWindowToken() != null) {
            this.f7904B.onWindowVisibilityChanged(this.f7913e);
            int i14 = this.f7923o;
            if (i14 != 0) {
                onWindowSystemUiVisibilityChanged(i14);
                C46023c1.m145015k0(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z14) {
        this.f7919k = z14;
    }

    public void setHideOnContentScrollEnabled(boolean z14) {
        if (z14 != this.f7920l) {
            this.f7920l = z14;
            if (z14) {
                return;
            }
            m5360p();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i14) {
        m5365u();
        this.f7916h.setIcon(i14);
    }

    public void setLogo(int i14) {
        m5365u();
        this.f7916h.mo5733w(i14);
    }

    public void setOverlayMode(boolean z14) {
        this.f7918j = z14;
    }

    @Override // androidx.appcompat.widget.InterfaceC1707p
    public void setWindowCallback(Window.Callback callback) {
        m5365u();
        this.f7916h.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.InterfaceC1707p
    public void setWindowTitle(CharSequence charSequence) {
        m5365u();
        this.f7916h.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* renamed from: t */
    public final void m5364t() {
        m5360p();
        postDelayed(this.f7908F, 600L);
    }

    /* renamed from: u */
    public void m5365u() {
        if (this.f7914f == null) {
            this.f7914f = (ContentFrameLayout) findViewById(C1533R.id.action_bar_activity_content);
            this.f7915g = (ActionBarContainer) findViewById(C1533R.id.action_bar_container);
            this.f7916h = m5359o(findViewById(C1533R.id.action_bar));
        }
    }

    /* renamed from: v */
    public final void m5366v() {
        m5360p();
        this.f7908F.run();
    }

    /* renamed from: w */
    public final boolean m5367w(float f14) {
        this.f7905C.fling(0, 0, 0, (int) f14, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.f7905C.getFinalY() > this.f7915g.getHeight();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C1610e(layoutParams);
    }

    @Override // p423m3.InterfaceC46038g0
    public void onNestedPreScroll(View view, int i14, int i15, int[] iArr, int i16) {
        if (i16 == 0) {
            onNestedPreScroll(view, i14, i15, iArr);
        }
    }

    @Override // p423m3.InterfaceC46038g0
    public void onNestedScroll(View view, int i14, int i15, int i16, int i17, int i18) {
        if (i18 == 0) {
            onNestedScroll(view, i14, i15, i16, i17);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i14) {
        this.f7910H.m145294b(view, view2, i14);
        this.f7922n = getActionBarHideOffset();
        m5360p();
        InterfaceC1609d interfaceC1609d = this.f7904B;
        if (interfaceC1609d != null) {
            interfaceC1609d.mo5127d();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i14) {
        if ((i14 & 2) == 0 || this.f7915g.getVisibility() != 0) {
            return false;
        }
        return this.f7920l;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f7920l && !this.f7921m) {
            if (this.f7922n <= this.f7915g.getHeight()) {
                m5364t();
            } else {
                m5363s();
            }
        }
        InterfaceC1609d interfaceC1609d = this.f7904B;
        if (interfaceC1609d != null) {
            interfaceC1609d.mo5125b();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i14, int i15, int i16, int i17) {
        int i18 = this.f7922n + i15;
        this.f7922n = i18;
        setActionBarHideOffset(i18);
    }

    public void setIcon(Drawable drawable) {
        m5365u();
        this.f7916h.setIcon(drawable);
    }

    public void setShowingForActionMode(boolean z14) {
    }

    public void setUiOptions(int i14) {
    }
}

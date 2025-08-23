package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.appcompat.widget.Toolbar;
import cm3.C8393a;
import com.google.android.material.C18818R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.internal.C18963a;
import com.google.android.material.internal.C18965c;
import com.google.android.material.internal.C18975m;
import com.google.android.material.internal.InterfaceC18972j;
import hl3.C32369a;
import p005a3.C0149a;
import p167d3.C21209a;
import p259g3.C28834a;
import p397l3.C42821d;
import p423m3.C46023c1;
import p423m3.C46032e2;
import p423m3.InterfaceC46050j0;
import ql3.C62640a;
import tl3.C73236a;
import vl3.C78028c;

/* loaded from: classes10.dex */
public class CollapsingToolbarLayout extends FrameLayout {

    /* renamed from: I */
    public static final int f61355I = C18818R.style.Widget_Design_CollapsingToolbar;

    /* renamed from: A */
    public AppBarLayout.InterfaceC18831g f61356A;

    /* renamed from: B */
    public int f61357B;

    /* renamed from: C */
    public int f61358C;

    /* renamed from: D */
    public C46032e2 f61359D;

    /* renamed from: E */
    public int f61360E;

    /* renamed from: F */
    public boolean f61361F;

    /* renamed from: G */
    public int f61362G;

    /* renamed from: H */
    public boolean f61363H;

    /* renamed from: d */
    public boolean f61364d;

    /* renamed from: e */
    public int f61365e;

    /* renamed from: f */
    public ViewGroup f61366f;

    /* renamed from: g */
    public View f61367g;

    /* renamed from: h */
    public View f61368h;

    /* renamed from: i */
    public int f61369i;

    /* renamed from: j */
    public int f61370j;

    /* renamed from: k */
    public int f61371k;

    /* renamed from: l */
    public int f61372l;

    /* renamed from: m */
    public final Rect f61373m;

    /* renamed from: n */
    @NonNull
    public final C18963a f61374n;

    /* renamed from: o */
    @NonNull
    public final C62640a f61375o;

    /* renamed from: p */
    public boolean f61376p;

    /* renamed from: q */
    public boolean f61377q;

    /* renamed from: r */
    public Drawable f61378r;

    /* renamed from: s */
    public Drawable f61379s;

    /* renamed from: t */
    public int f61380t;

    /* renamed from: u */
    public boolean f61381u;

    /* renamed from: v */
    public ValueAnimator f61382v;

    /* renamed from: w */
    public long f61383w;

    /* renamed from: x */
    public final TimeInterpolator f61384x;

    /* renamed from: y */
    public final TimeInterpolator f61385y;

    /* renamed from: z */
    public int f61386z;

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$a */
    public class C18832a implements InterfaceC46050j0 {
        public C18832a() {
        }

        @Override // p423m3.InterfaceC46050j0
        public C46032e2 onApplyWindowInsets(View view, @NonNull C46032e2 c46032e2) {
            return CollapsingToolbarLayout.this.m49853o(c46032e2);
        }
    }

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$b */
    public class C18833b implements ValueAnimator.AnimatorUpdateListener {
        public C18833b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            CollapsingToolbarLayout.this.setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$d */
    public class C18835d implements AppBarLayout.InterfaceC18831g {
        public C18835d() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.InterfaceC18826b
        public void onOffsetChanged(AppBarLayout appBarLayout, int i14) {
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.f61357B = i14;
            C46032e2 c46032e2 = collapsingToolbarLayout.f61359D;
            int iM145185m = c46032e2 != null ? c46032e2.m145185m() : 0;
            int childCount = CollapsingToolbarLayout.this.getChildCount();
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt = CollapsingToolbarLayout.this.getChildAt(i15);
                C18834c c18834c = (C18834c) childAt.getLayoutParams();
                C18843g c18843gM49841k = CollapsingToolbarLayout.m49841k(childAt);
                int i16 = c18834c.f61389a;
                if (i16 == 1) {
                    c18843gM49841k.m49885j(C28834a.m85883b(-i14, 0, CollapsingToolbarLayout.this.m49850i(childAt)));
                } else if (i16 == 2) {
                    c18843gM49841k.m49885j(Math.round((-i14) * c18834c.f61390b));
                }
            }
            CollapsingToolbarLayout.this.m49860v();
            CollapsingToolbarLayout collapsingToolbarLayout2 = CollapsingToolbarLayout.this;
            if (collapsingToolbarLayout2.f61379s != null && iM145185m > 0) {
                C46023c1.m145003e0(collapsingToolbarLayout2);
            }
            int height = (CollapsingToolbarLayout.this.getHeight() - C46023c1.m144955A(CollapsingToolbarLayout.this)) - iM145185m;
            float f14 = height;
            CollapsingToolbarLayout.this.f61374n.m50975A0(Math.min(1.0f, (r0 - CollapsingToolbarLayout.this.getScrimVisibleHeightTrigger()) / f14));
            CollapsingToolbarLayout collapsingToolbarLayout3 = CollapsingToolbarLayout.this;
            collapsingToolbarLayout3.f61374n.m51038n0(collapsingToolbarLayout3.f61357B + height);
            CollapsingToolbarLayout.this.f61374n.m51060y0(Math.abs(i14) / f14);
        }
    }

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$e */
    public interface InterfaceC18836e extends InterfaceC18972j {
    }

    public CollapsingToolbarLayout(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C18818R.attr.collapsingToolbarLayoutStyle);
    }

    /* renamed from: h */
    public static int m49839h(@NonNull View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return view.getMeasuredHeight();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* renamed from: j */
    public static CharSequence m49840j(View view) {
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getTitle();
        }
        if (view instanceof android.widget.Toolbar) {
            return ((android.widget.Toolbar) view).getTitle();
        }
        return null;
    }

    @NonNull
    /* renamed from: k */
    public static C18843g m49841k(@NonNull View view) {
        C18843g c18843g = (C18843g) view.getTag(C18818R.id.view_offset_helper);
        if (c18843g != null) {
            return c18843g;
        }
        C18843g c18843g2 = new C18843g(view);
        view.setTag(C18818R.id.view_offset_helper, c18843g2);
        return c18843g2;
    }

    /* renamed from: m */
    public static boolean m49842m(View view) {
        return (view instanceof Toolbar) || (view instanceof android.widget.Toolbar);
    }

    /* renamed from: a */
    public final void m49843a(int i14) {
        m49846d();
        ValueAnimator valueAnimator = this.f61382v;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.f61382v = valueAnimator2;
            valueAnimator2.setInterpolator(i14 > this.f61380t ? this.f61384x : this.f61385y);
            this.f61382v.addUpdateListener(new C18833b());
        } else if (valueAnimator.isRunning()) {
            this.f61382v.cancel();
        }
        this.f61382v.setDuration(this.f61383w);
        this.f61382v.setIntValues(this.f61380t, i14);
        this.f61382v.start();
    }

    /* renamed from: b */
    public final TextUtils.TruncateAt m49844b(int i14) {
        return i14 != 0 ? i14 != 1 ? i14 != 3 ? TextUtils.TruncateAt.END : TextUtils.TruncateAt.MARQUEE : TextUtils.TruncateAt.MIDDLE : TextUtils.TruncateAt.START;
    }

    /* renamed from: c */
    public final void m49845c(AppBarLayout appBarLayout) {
        if (m49851l()) {
            appBarLayout.setLiftOnScroll(false);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C18834c;
    }

    /* renamed from: d */
    public final void m49846d() {
        if (this.f61364d) {
            ViewGroup viewGroup = null;
            this.f61366f = null;
            this.f61367g = null;
            int i14 = this.f61365e;
            if (i14 != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i14);
                this.f61366f = viewGroup2;
                if (viewGroup2 != null) {
                    this.f61367g = m49847e(viewGroup2);
                }
            }
            if (this.f61366f == null) {
                int childCount = getChildCount();
                int i15 = 0;
                while (true) {
                    if (i15 >= childCount) {
                        break;
                    }
                    View childAt = getChildAt(i15);
                    if (m49842m(childAt)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                    i15++;
                }
                this.f61366f = viewGroup;
            }
            m49859u();
            this.f61364d = false;
        }
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        m49846d();
        if (this.f61366f == null && (drawable = this.f61378r) != null && this.f61380t > 0) {
            drawable.mutate().setAlpha(this.f61380t);
            this.f61378r.draw(canvas);
        }
        if (this.f61376p && this.f61377q) {
            if (this.f61366f == null || this.f61378r == null || this.f61380t <= 0 || !m49851l() || this.f61374n.m50984F() >= this.f61374n.m50986G()) {
                this.f61374n.m51033l(canvas);
            } else {
                int iSave = canvas.save();
                canvas.clipRect(this.f61378r.getBounds(), Region.Op.DIFFERENCE);
                this.f61374n.m51033l(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        if (this.f61379s == null || this.f61380t <= 0) {
            return;
        }
        C46032e2 c46032e2 = this.f61359D;
        int iM145185m = c46032e2 != null ? c46032e2.m145185m() : 0;
        if (iM145185m > 0) {
            this.f61379s.setBounds(0, -this.f61357B, getWidth(), iM145185m - this.f61357B);
            this.f61379s.mutate().setAlpha(this.f61380t);
            this.f61379s.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j14) {
        boolean z14;
        if (this.f61378r == null || this.f61380t <= 0 || !m49852n(view)) {
            z14 = false;
        } else {
            m49858t(this.f61378r, view, getWidth(), getHeight());
            this.f61378r.mutate().setAlpha(this.f61380t);
            this.f61378r.draw(canvas);
            z14 = true;
        }
        return super.drawChild(canvas, view, j14) || z14;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f61379s;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f61378r;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        C18963a c18963a = this.f61374n;
        if (c18963a != null) {
            state |= c18963a.m50991I0(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @NonNull
    /* renamed from: e */
    public final View m49847e(@NonNull View view) {
        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                view = parent;
            }
        }
        return view;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public C18834c generateDefaultLayoutParams() {
        return new C18834c(-1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C18834c(layoutParams);
    }

    public int getCollapsedTitleGravity() {
        return this.f61374n.m51043q();
    }

    public float getCollapsedTitleTextSize() {
        return this.f61374n.m51051u();
    }

    @NonNull
    public Typeface getCollapsedTitleTypeface() {
        return this.f61374n.m51053v();
    }

    public Drawable getContentScrim() {
        return this.f61378r;
    }

    public int getExpandedTitleGravity() {
        return this.f61374n.m50976B();
    }

    public int getExpandedTitleMarginBottom() {
        return this.f61372l;
    }

    public int getExpandedTitleMarginEnd() {
        return this.f61371k;
    }

    public int getExpandedTitleMarginStart() {
        return this.f61369i;
    }

    public int getExpandedTitleMarginTop() {
        return this.f61370j;
    }

    public float getExpandedTitleTextSize() {
        return this.f61374n.m50980D();
    }

    @NonNull
    public Typeface getExpandedTitleTypeface() {
        return this.f61374n.m50982E();
    }

    public int getHyphenationFrequency() {
        return this.f61374n.m50988H();
    }

    public int getLineCount() {
        return this.f61374n.m50990I();
    }

    public float getLineSpacingAdd() {
        return this.f61374n.m50992J();
    }

    public float getLineSpacingMultiplier() {
        return this.f61374n.m50994K();
    }

    public int getMaxLines() {
        return this.f61374n.m50996L();
    }

    public int getScrimAlpha() {
        return this.f61380t;
    }

    public long getScrimAnimationDuration() {
        return this.f61383w;
    }

    public int getScrimVisibleHeightTrigger() {
        int i14 = this.f61386z;
        if (i14 >= 0) {
            return i14 + this.f61360E + this.f61362G;
        }
        C46032e2 c46032e2 = this.f61359D;
        int iM145185m = c46032e2 != null ? c46032e2.m145185m() : 0;
        int iM144955A = C46023c1.m144955A(this);
        return iM144955A > 0 ? Math.min((iM144955A * 2) + iM145185m, getHeight()) : getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.f61379s;
    }

    public CharSequence getTitle() {
        if (this.f61376p) {
            return this.f61374n.m51002O();
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.f61358C;
    }

    public TimeInterpolator getTitlePositionInterpolator() {
        return this.f61374n.m51000N();
    }

    @NonNull
    public TextUtils.TruncateAt getTitleTextEllipsize() {
        return this.f61374n.m51006R();
    }

    /* renamed from: i */
    public final int m49850i(@NonNull View view) {
        return ((getHeight() - m49841k(view).m49877b()) - view.getHeight()) - ((FrameLayout.LayoutParams) ((C18834c) view.getLayoutParams())).bottomMargin;
    }

    /* renamed from: l */
    public final boolean m49851l() {
        return this.f61358C == 1;
    }

    /* renamed from: n */
    public final boolean m49852n(View view) {
        View view2 = this.f61367g;
        return (view2 == null || view2 == this) ? view == this.f61366f : view == view2;
    }

    /* renamed from: o */
    public C46032e2 m49853o(@NonNull C46032e2 c46032e2) {
        C46032e2 c46032e22 = C46023c1.m145038w(this) ? c46032e2 : null;
        if (!C42821d.m135045a(this.f61359D, c46032e22)) {
            this.f61359D = c46032e22;
            requestLayout();
        }
        return c46032e2.m145175c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            m49845c(appBarLayout);
            C46023c1.m145039w0(this, C46023c1.m145038w(appBarLayout));
            if (this.f61356A == null) {
                this.f61356A = new C18835d();
            }
            appBarLayout.m49795d(this.f61356A);
            C46023c1.m145015k0(this);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f61374n.m51011Y(configuration);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ViewParent parent = getParent();
        AppBarLayout.InterfaceC18831g interfaceC18831g = this.f61356A;
        if (interfaceC18831g != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).m49811t(interfaceC18831g);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        super.onLayout(z14, i14, i15, i16, i17);
        C46032e2 c46032e2 = this.f61359D;
        if (c46032e2 != null) {
            int iM145185m = c46032e2.m145185m();
            int childCount = getChildCount();
            for (int i18 = 0; i18 < childCount; i18++) {
                View childAt = getChildAt(i18);
                if (!C46023c1.m145038w(childAt) && childAt.getTop() < iM145185m) {
                    C46023c1.m144992Y(childAt, iM145185m);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i19 = 0; i19 < childCount2; i19++) {
            m49841k(getChildAt(i19)).m49882g();
        }
        m49861w(i14, i15, i16, i17, false);
        m49862x();
        m49860v();
        int childCount3 = getChildCount();
        for (int i24 = 0; i24 < childCount3; i24++) {
            m49841k(getChildAt(i24)).m49876a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i14, int i15) {
        CollapsingToolbarLayout collapsingToolbarLayout;
        m49846d();
        super.onMeasure(i14, i15);
        int mode = View.MeasureSpec.getMode(i15);
        C46032e2 c46032e2 = this.f61359D;
        int iM145185m = c46032e2 != null ? c46032e2.m145185m() : 0;
        if ((mode == 0 || this.f61361F) && iM145185m > 0) {
            this.f61360E = iM145185m;
            super.onMeasure(i14, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + iM145185m, 1073741824));
        }
        if (!this.f61363H || this.f61374n.m50996L() <= 1) {
            collapsingToolbarLayout = this;
        } else {
            m49862x();
            collapsingToolbarLayout = this;
            collapsingToolbarLayout.m49861w(0, 0, getMeasuredWidth(), getMeasuredHeight(), true);
            int iM51061z = collapsingToolbarLayout.f61374n.m51061z();
            if (iM51061z > 1) {
                collapsingToolbarLayout.f61362G = Math.round(collapsingToolbarLayout.f61374n.m50974A()) * (iM51061z - 1);
                super.onMeasure(i14, View.MeasureSpec.makeMeasureSpec(collapsingToolbarLayout.getMeasuredHeight() + collapsingToolbarLayout.f61362G, 1073741824));
            }
        }
        ViewGroup viewGroup = collapsingToolbarLayout.f61366f;
        if (viewGroup != null) {
            View view = collapsingToolbarLayout.f61367g;
            if (view == null || view == collapsingToolbarLayout) {
                collapsingToolbarLayout.setMinimumHeight(m49839h(viewGroup));
            } else {
                collapsingToolbarLayout.setMinimumHeight(m49839h(view));
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i14, int i15, int i16, int i17) {
        super.onSizeChanged(i14, i15, i16, i17);
        Drawable drawable = this.f61378r;
        if (drawable != null) {
            m49857s(drawable, i14, i15);
        }
    }

    /* renamed from: p */
    public void m49854p(boolean z14, boolean z15) {
        if (this.f61381u != z14) {
            if (z15) {
                m49843a(z14 ? 255 : 0);
            } else {
                setScrimAlpha(z14 ? 255 : 0);
            }
            this.f61381u = z14;
        }
    }

    /* renamed from: q */
    public final void m49855q(boolean z14) {
        int titleMarginStart;
        int titleMarginBottom;
        int titleMarginEnd;
        int titleMarginTop;
        View view = this.f61367g;
        if (view == null) {
            view = this.f61366f;
        }
        int iM49850i = m49850i(view);
        C18965c.m51065a(this, this.f61368h, this.f61373m);
        ViewGroup viewGroup = this.f61366f;
        if (viewGroup instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) viewGroup;
            titleMarginStart = toolbar.getTitleMarginStart();
            titleMarginEnd = toolbar.getTitleMarginEnd();
            titleMarginTop = toolbar.getTitleMarginTop();
            titleMarginBottom = toolbar.getTitleMarginBottom();
        } else if (viewGroup instanceof android.widget.Toolbar) {
            android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
            titleMarginStart = toolbar2.getTitleMarginStart();
            titleMarginEnd = toolbar2.getTitleMarginEnd();
            titleMarginTop = toolbar2.getTitleMarginTop();
            titleMarginBottom = toolbar2.getTitleMarginBottom();
        } else {
            titleMarginStart = 0;
            titleMarginBottom = 0;
            titleMarginEnd = 0;
            titleMarginTop = 0;
        }
        C18963a c18963a = this.f61374n;
        Rect rect = this.f61373m;
        int i14 = rect.left + (z14 ? titleMarginEnd : titleMarginStart);
        int i15 = rect.top + iM49850i + titleMarginTop;
        int i16 = rect.right;
        if (!z14) {
            titleMarginStart = titleMarginEnd;
        }
        c18963a.m51020e0(i14, i15, i16 - titleMarginStart, (rect.bottom + iM49850i) - titleMarginBottom);
    }

    /* renamed from: r */
    public final void m49856r() {
        setContentDescription(getTitle());
    }

    /* renamed from: s */
    public final void m49857s(@NonNull Drawable drawable, int i14, int i15) {
        m49858t(drawable, this.f61366f, i14, i15);
    }

    public void setCollapsedTitleGravity(int i14) {
        this.f61374n.m51030j0(i14);
    }

    public void setCollapsedTitleTextAppearance(int i14) {
        this.f61374n.m51024g0(i14);
    }

    public void setCollapsedTitleTextColor(int i14) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i14));
    }

    public void setCollapsedTitleTextSize(float f14) {
        this.f61374n.m51032k0(f14);
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        this.f61374n.m51034l0(typeface);
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.f61378r;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f61378r = drawableMutate;
            if (drawableMutate != null) {
                m49857s(drawableMutate, getWidth(), getHeight());
                this.f61378r.setCallback(this);
                this.f61378r.setAlpha(this.f61380t);
            }
            C46023c1.m145003e0(this);
        }
    }

    public void setContentScrimColor(int i14) {
        setContentScrim(new ColorDrawable(i14));
    }

    public void setContentScrimResource(int i14) {
        setContentScrim(C0149a.getDrawable(getContext(), i14));
    }

    public void setExpandedTitleColor(int i14) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i14));
    }

    public void setExpandedTitleGravity(int i14) {
        this.f61374n.m51052u0(i14);
    }

    public void setExpandedTitleMarginBottom(int i14) {
        this.f61372l = i14;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i14) {
        this.f61371k = i14;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i14) {
        this.f61369i = i14;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i14) {
        this.f61370j = i14;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i14) {
        this.f61374n.m51046r0(i14);
    }

    public void setExpandedTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f61374n.m51050t0(colorStateList);
    }

    public void setExpandedTitleTextSize(float f14) {
        this.f61374n.m51054v0(f14);
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        this.f61374n.m51056w0(typeface);
    }

    public void setExtraMultilineHeightEnabled(boolean z14) {
        this.f61363H = z14;
    }

    public void setForceApplySystemWindowInsetTop(boolean z14) {
        this.f61361F = z14;
    }

    public void setHyphenationFrequency(int i14) {
        this.f61374n.m50977B0(i14);
    }

    public void setLineSpacingAdd(float f14) {
        this.f61374n.m50981D0(f14);
    }

    public void setLineSpacingMultiplier(float f14) {
        this.f61374n.m50983E0(f14);
    }

    public void setMaxLines(int i14) {
        this.f61374n.m50985F0(i14);
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean z14) {
        this.f61374n.m50989H0(z14);
    }

    public void setScrimAlpha(int i14) {
        ViewGroup viewGroup;
        if (i14 != this.f61380t) {
            if (this.f61378r != null && (viewGroup = this.f61366f) != null) {
                C46023c1.m145003e0(viewGroup);
            }
            this.f61380t = i14;
            C46023c1.m145003e0(this);
        }
    }

    public void setScrimAnimationDuration(long j14) {
        this.f61383w = j14;
    }

    public void setScrimVisibleHeightTrigger(int i14) {
        if (this.f61386z != i14) {
            this.f61386z = i14;
            m49860v();
        }
    }

    public void setScrimsShown(boolean z14) {
        m49854p(z14, C46023c1.m144986S(this) && !isInEditMode());
    }

    public void setStaticLayoutBuilderConfigurer(InterfaceC18836e interfaceC18836e) {
        this.f61374n.m50993J0(interfaceC18836e);
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.f61379s;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f61379s = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f61379s.setState(getDrawableState());
                }
                C21209a.m62330m(this.f61379s, C46023c1.m145044z(this));
                this.f61379s.setVisible(getVisibility() == 0, false);
                this.f61379s.setCallback(this);
                this.f61379s.setAlpha(this.f61380t);
            }
            C46023c1.m145003e0(this);
        }
    }

    public void setStatusBarScrimColor(int i14) {
        setStatusBarScrim(new ColorDrawable(i14));
    }

    public void setStatusBarScrimResource(int i14) {
        setStatusBarScrim(C0149a.getDrawable(getContext(), i14));
    }

    public void setTitle(CharSequence charSequence) {
        this.f61374n.m50995K0(charSequence);
        m49856r();
    }

    public void setTitleCollapseMode(int i14) throws Resources.NotFoundException {
        this.f61358C = i14;
        boolean zM49851l = m49851l();
        this.f61374n.m51062z0(zM49851l);
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            m49845c((AppBarLayout) parent);
        }
        if (zM49851l && this.f61378r == null) {
            setContentScrimColor(this.f61375o.m194961d(getResources().getDimension(C18818R.dimen.design_appbar_elevation)));
        }
    }

    public void setTitleEllipsize(@NonNull TextUtils.TruncateAt truncateAt) {
        this.f61374n.m50999M0(truncateAt);
    }

    public void setTitleEnabled(boolean z14) {
        if (z14 != this.f61376p) {
            this.f61376p = z14;
            m49856r();
            m49859u();
            requestLayout();
        }
    }

    public void setTitlePositionInterpolator(TimeInterpolator timeInterpolator) {
        this.f61374n.m50987G0(timeInterpolator);
    }

    @Override // android.view.View
    public void setVisibility(int i14) {
        super.setVisibility(i14);
        boolean z14 = i14 == 0;
        Drawable drawable = this.f61379s;
        if (drawable != null && drawable.isVisible() != z14) {
            this.f61379s.setVisible(z14, false);
        }
        Drawable drawable2 = this.f61378r;
        if (drawable2 == null || drawable2.isVisible() == z14) {
            return;
        }
        this.f61378r.setVisible(z14, false);
    }

    /* renamed from: t */
    public final void m49858t(@NonNull Drawable drawable, View view, int i14, int i15) {
        if (m49851l() && view != null && this.f61376p) {
            i15 = view.getBottom();
        }
        drawable.setBounds(0, 0, i14, i15);
    }

    /* renamed from: u */
    public final void m49859u() {
        View view;
        if (!this.f61376p && (view = this.f61368h) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f61368h);
            }
        }
        if (!this.f61376p || this.f61366f == null) {
            return;
        }
        if (this.f61368h == null) {
            this.f61368h = new View(getContext());
        }
        if (this.f61368h.getParent() == null) {
            this.f61366f.addView(this.f61368h, -1, -1);
        }
    }

    /* renamed from: v */
    public final void m49860v() {
        if (this.f61378r == null && this.f61379s == null) {
            return;
        }
        setScrimsShown(getHeight() + this.f61357B < getScrimVisibleHeightTrigger());
    }

    @Override // android.view.View
    public boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f61378r || drawable == this.f61379s;
    }

    /* renamed from: w */
    public final void m49861w(int i14, int i15, int i16, int i17, boolean z14) {
        View view;
        if (!this.f61376p || (view = this.f61368h) == null) {
            return;
        }
        boolean z15 = C46023c1.m144985R(view) && this.f61368h.getVisibility() == 0;
        this.f61377q = z15;
        if (z15 || z14) {
            boolean z16 = C46023c1.m145044z(this) == 1;
            m49855q(z16);
            this.f61374n.m51040o0(z16 ? this.f61371k : this.f61369i, this.f61373m.top + this.f61370j, (i16 - i14) - (z16 ? this.f61369i : this.f61371k), (i17 - i15) - this.f61372l);
            this.f61374n.m51015b0(z14);
        }
    }

    /* renamed from: x */
    public final void m49862x() {
        if (this.f61366f != null && this.f61376p && TextUtils.isEmpty(this.f61374n.m51002O())) {
            setTitle(m49840j(this.f61366f));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CollapsingToolbarLayout(@NonNull Context context, AttributeSet attributeSet, int i14) throws Resources.NotFoundException {
        int i15 = f61355I;
        super(C8393a.m34298c(context, attributeSet, i14, i15), attributeSet, i14);
        this.f61364d = true;
        this.f61373m = new Rect();
        this.f61386z = -1;
        this.f61360E = 0;
        this.f61362G = 0;
        Context context2 = getContext();
        C18963a c18963a = new C18963a(this);
        this.f61374n = c18963a;
        c18963a.m50997L0(C32369a.f121744e);
        c18963a.m50989H0(false);
        this.f61375o = new C62640a(context2);
        TypedArray typedArrayM51108i = C18975m.m51108i(context2, attributeSet, C18818R.styleable.CollapsingToolbarLayout, i14, i15, new int[0]);
        c18963a.m51052u0(typedArrayM51108i.getInt(C18818R.styleable.CollapsingToolbarLayout_expandedTitleGravity, MaterialCardView.CHECKED_ICON_GRAVITY_BOTTOM_START));
        c18963a.m51030j0(typedArrayM51108i.getInt(C18818R.styleable.CollapsingToolbarLayout_collapsedTitleGravity, 8388627));
        int dimensionPixelSize = typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.CollapsingToolbarLayout_expandedTitleMargin, 0);
        this.f61372l = dimensionPixelSize;
        this.f61371k = dimensionPixelSize;
        this.f61370j = dimensionPixelSize;
        this.f61369i = dimensionPixelSize;
        if (typedArrayM51108i.hasValue(C18818R.styleable.CollapsingToolbarLayout_expandedTitleMarginStart)) {
            this.f61369i = typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.CollapsingToolbarLayout_expandedTitleMarginStart, 0);
        }
        if (typedArrayM51108i.hasValue(C18818R.styleable.CollapsingToolbarLayout_expandedTitleMarginEnd)) {
            this.f61371k = typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.CollapsingToolbarLayout_expandedTitleMarginEnd, 0);
        }
        if (typedArrayM51108i.hasValue(C18818R.styleable.CollapsingToolbarLayout_expandedTitleMarginTop)) {
            this.f61370j = typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.CollapsingToolbarLayout_expandedTitleMarginTop, 0);
        }
        if (typedArrayM51108i.hasValue(C18818R.styleable.CollapsingToolbarLayout_expandedTitleMarginBottom)) {
            this.f61372l = typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.CollapsingToolbarLayout_expandedTitleMarginBottom, 0);
        }
        this.f61376p = typedArrayM51108i.getBoolean(C18818R.styleable.CollapsingToolbarLayout_titleEnabled, true);
        setTitle(typedArrayM51108i.getText(C18818R.styleable.CollapsingToolbarLayout_title));
        c18963a.m51046r0(C18818R.style.TextAppearance_Design_CollapsingToolbar_Expanded);
        c18963a.m51024g0(C1533R.style.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (typedArrayM51108i.hasValue(C18818R.styleable.CollapsingToolbarLayout_expandedTitleTextAppearance)) {
            c18963a.m51046r0(typedArrayM51108i.getResourceId(C18818R.styleable.CollapsingToolbarLayout_expandedTitleTextAppearance, 0));
        }
        if (typedArrayM51108i.hasValue(C18818R.styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance)) {
            c18963a.m51024g0(typedArrayM51108i.getResourceId(C18818R.styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance, 0));
        }
        if (typedArrayM51108i.hasValue(C18818R.styleable.CollapsingToolbarLayout_titleTextEllipsize)) {
            setTitleEllipsize(m49844b(typedArrayM51108i.getInt(C18818R.styleable.CollapsingToolbarLayout_titleTextEllipsize, -1)));
        }
        if (typedArrayM51108i.hasValue(C18818R.styleable.CollapsingToolbarLayout_expandedTitleTextColor)) {
            c18963a.m51050t0(C78028c.m245190a(context2, typedArrayM51108i, C18818R.styleable.CollapsingToolbarLayout_expandedTitleTextColor));
        }
        if (typedArrayM51108i.hasValue(C18818R.styleable.CollapsingToolbarLayout_collapsedTitleTextColor)) {
            c18963a.m51028i0(C78028c.m245190a(context2, typedArrayM51108i, C18818R.styleable.CollapsingToolbarLayout_collapsedTitleTextColor));
        }
        this.f61386z = typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.CollapsingToolbarLayout_scrimVisibleHeightTrigger, -1);
        if (typedArrayM51108i.hasValue(C18818R.styleable.CollapsingToolbarLayout_maxLines)) {
            c18963a.m50985F0(typedArrayM51108i.getInt(C18818R.styleable.CollapsingToolbarLayout_maxLines, 1));
        }
        if (typedArrayM51108i.hasValue(C18818R.styleable.CollapsingToolbarLayout_titlePositionInterpolator)) {
            c18963a.m50987G0(AnimationUtils.loadInterpolator(context2, typedArrayM51108i.getResourceId(C18818R.styleable.CollapsingToolbarLayout_titlePositionInterpolator, 0)));
        }
        this.f61383w = typedArrayM51108i.getInt(C18818R.styleable.CollapsingToolbarLayout_scrimAnimationDuration, 600);
        this.f61384x = C73236a.m230852g(context2, C18818R.attr.motionEasingStandardInterpolator, C32369a.f121742c);
        this.f61385y = C73236a.m230852g(context2, C18818R.attr.motionEasingStandardInterpolator, C32369a.f121743d);
        setContentScrim(typedArrayM51108i.getDrawable(C18818R.styleable.CollapsingToolbarLayout_contentScrim));
        setStatusBarScrim(typedArrayM51108i.getDrawable(C18818R.styleable.CollapsingToolbarLayout_statusBarScrim));
        setTitleCollapseMode(typedArrayM51108i.getInt(C18818R.styleable.CollapsingToolbarLayout_titleCollapseMode, 0));
        this.f61365e = typedArrayM51108i.getResourceId(C18818R.styleable.CollapsingToolbarLayout_toolbarId, -1);
        this.f61361F = typedArrayM51108i.getBoolean(C18818R.styleable.CollapsingToolbarLayout_forceApplySystemWindowInsetTop, false);
        this.f61363H = typedArrayM51108i.getBoolean(C18818R.styleable.CollapsingToolbarLayout_extraMultilineHeightEnabled, false);
        typedArrayM51108i.recycle();
        setWillNotDraw(false);
        C46023c1.m144960C0(this, new C18832a());
    }

    public void setCollapsedTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f61374n.m51028i0(colorStateList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C18834c(getContext(), attributeSet);
    }

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$c */
    public static class C18834c extends FrameLayout.LayoutParams {

        /* renamed from: a */
        public int f61389a;

        /* renamed from: b */
        public float f61390b;

        public C18834c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f61389a = 0;
            this.f61390b = 0.5f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18818R.styleable.CollapsingToolbarLayout_Layout);
            this.f61389a = typedArrayObtainStyledAttributes.getInt(C18818R.styleable.CollapsingToolbarLayout_Layout_layout_collapseMode, 0);
            m49863a(typedArrayObtainStyledAttributes.getFloat(C18818R.styleable.CollapsingToolbarLayout_Layout_layout_collapseParallaxMultiplier, 0.5f));
            typedArrayObtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public void m49863a(float f14) {
            this.f61390b = f14;
        }

        public C18834c(int i14, int i15) {
            super(i14, i15);
            this.f61389a = 0;
            this.f61390b = 0.5f;
        }

        public C18834c(@NonNull ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f61389a = 0;
            this.f61390b = 0.5f;
        }
    }
}

package com.google.android.material.tabs;

import android.R;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.core.widget.C3778i;
import androidx.viewpager.widget.AbstractC4845a;
import androidx.viewpager.widget.ViewPager;
import bm3.C6739a;
import bm3.C6740b;
import cm3.C8393a;
import com.google.android.material.C18818R;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.badge.C18847a;
import com.google.android.material.internal.C18975m;
import com.google.android.material.internal.C18977o;
import com.google.android.material.shape.MaterialShapeDrawable;
import hl3.C32369a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p167d3.C21209a;
import p273h.C31123a;
import p397l3.C42824g;
import p397l3.C42825h;
import p397l3.InterfaceC42823f;
import p423m3.C46023c1;
import p423m3.C46066n0;
import p438n3.C53645j;
import pl3.C60556a;
import tl3.C73236a;
import vl3.C78028c;
import wl3.C80033a;
import yl3.C85709g;

@ViewPager.InterfaceC4836e
/* loaded from: classes10.dex */
public class TabLayout extends HorizontalScrollView {

    /* renamed from: x0 */
    public static final int f62803x0 = C18818R.style.Widget_Design_TabLayout;

    /* renamed from: y0 */
    public static final InterfaceC42823f<C19045f> f62804y0 = new C42825h(16);

    /* renamed from: A */
    public final int f62805A;

    /* renamed from: B */
    public final int f62806B;

    /* renamed from: C */
    public int f62807C;

    /* renamed from: D */
    public int f62808D;

    /* renamed from: E */
    public int f62809E;

    /* renamed from: F */
    public int f62810F;

    /* renamed from: G */
    public int f62811G;

    /* renamed from: H */
    public boolean f62812H;

    /* renamed from: I */
    public boolean f62813I;

    /* renamed from: J */
    public int f62814J;

    /* renamed from: K */
    public int f62815K;

    /* renamed from: L */
    public boolean f62816L;

    /* renamed from: M */
    public C19048a f62817M;

    /* renamed from: N */
    public final TimeInterpolator f62818N;

    /* renamed from: O */
    public InterfaceC19042c f62819O;

    /* renamed from: P */
    public final ArrayList<InterfaceC19042c> f62820P;

    /* renamed from: Q */
    public InterfaceC19042c f62821Q;

    /* renamed from: R */
    public ValueAnimator f62822R;

    /* renamed from: S */
    public ViewPager f62823S;

    /* renamed from: T */
    public AbstractC4845a f62824T;

    /* renamed from: U */
    public DataSetObserver f62825U;

    /* renamed from: V */
    public C19046g f62826V;

    /* renamed from: W */
    public C19041b f62827W;

    /* renamed from: d */
    public int f62828d;

    /* renamed from: e */
    public final ArrayList<C19045f> f62829e;

    /* renamed from: f */
    public C19045f f62830f;

    /* renamed from: g */
    @NonNull
    public final SlidingTabIndicator f62831g;

    /* renamed from: h */
    public int f62832h;

    /* renamed from: i */
    public int f62833i;

    /* renamed from: j */
    public int f62834j;

    /* renamed from: k */
    public int f62835k;

    /* renamed from: l */
    public final int f62836l;

    /* renamed from: m */
    public final int f62837m;

    /* renamed from: n */
    public int f62838n;

    /* renamed from: o */
    public ColorStateList f62839o;

    /* renamed from: p */
    public ColorStateList f62840p;

    /* renamed from: q */
    public ColorStateList f62841q;

    /* renamed from: r */
    @NonNull
    public Drawable f62842r;

    /* renamed from: s */
    public int f62843s;

    /* renamed from: t */
    public PorterDuff.Mode f62844t;

    /* renamed from: u */
    public float f62845u;

    /* renamed from: u0 */
    public boolean f62846u0;

    /* renamed from: v */
    public float f62847v;

    /* renamed from: v0 */
    public int f62848v0;

    /* renamed from: w */
    public float f62849w;

    /* renamed from: w0 */
    public final InterfaceC42823f<TabView> f62850w0;

    /* renamed from: x */
    public final int f62851x;

    /* renamed from: y */
    public int f62852y;

    /* renamed from: z */
    public final int f62853z;

    public class SlidingTabIndicator extends LinearLayout {

        /* renamed from: d */
        public ValueAnimator f62854d;

        /* renamed from: e */
        public int f62855e;

        /* renamed from: com.google.android.material.tabs.TabLayout$SlidingTabIndicator$a */
        public class C19038a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: d */
            public final /* synthetic */ View f62857d;

            /* renamed from: e */
            public final /* synthetic */ View f62858e;

            public C19038a(View view, View view2) {
                this.f62857d = view;
                this.f62858e = view2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                SlidingTabIndicator.this.m51664j(this.f62857d, this.f62858e, valueAnimator.getAnimatedFraction());
            }
        }

        public SlidingTabIndicator(Context context) {
            super(context);
            this.f62855e = -1;
            setWillNotDraw(false);
        }

        /* renamed from: c */
        public void m51657c(int i14, int i15) {
            ValueAnimator valueAnimator = this.f62854d;
            if (valueAnimator != null && valueAnimator.isRunning() && TabLayout.this.f62828d != i14) {
                this.f62854d.cancel();
            }
            m51665k(true, i14, i15);
        }

        /* renamed from: d */
        public boolean m51658d() {
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                if (getChildAt(i14).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.view.View
        public void draw(@NonNull Canvas canvas) {
            int height;
            int iHeight = TabLayout.this.f62842r.getBounds().height();
            if (iHeight < 0) {
                iHeight = TabLayout.this.f62842r.getIntrinsicHeight();
            }
            int i14 = TabLayout.this.f62810F;
            if (i14 == 0) {
                height = getHeight() - iHeight;
                iHeight = getHeight();
            } else if (i14 != 1) {
                height = 0;
                if (i14 != 2) {
                    iHeight = i14 != 3 ? 0 : getHeight();
                }
            } else {
                height = (getHeight() - iHeight) / 2;
                iHeight = (getHeight() + iHeight) / 2;
            }
            if (TabLayout.this.f62842r.getBounds().width() > 0) {
                Rect bounds = TabLayout.this.f62842r.getBounds();
                TabLayout.this.f62842r.setBounds(bounds.left, height, bounds.right, iHeight);
                TabLayout.this.f62842r.draw(canvas);
            }
            super.draw(canvas);
        }

        /* renamed from: e */
        public final void m51659e() {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f62828d == -1) {
                tabLayout.f62828d = tabLayout.getSelectedTabPosition();
            }
            m51660f(TabLayout.this.f62828d);
        }

        /* renamed from: f */
        public final void m51660f(int i14) {
            if (TabLayout.this.f62848v0 == 0 || (TabLayout.this.getTabSelectedIndicator().getBounds().left == -1 && TabLayout.this.getTabSelectedIndicator().getBounds().right == -1)) {
                View childAt = getChildAt(i14);
                C19048a c19048a = TabLayout.this.f62817M;
                TabLayout tabLayout = TabLayout.this;
                c19048a.m51713c(tabLayout, childAt, tabLayout.f62842r);
                TabLayout.this.f62828d = i14;
            }
        }

        /* renamed from: g */
        public final void m51661g() {
            m51660f(TabLayout.this.getSelectedTabPosition());
        }

        /* renamed from: h */
        public void m51662h(int i14, float f14) {
            TabLayout.this.f62828d = Math.round(i14 + f14);
            ValueAnimator valueAnimator = this.f62854d;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f62854d.cancel();
            }
            m51664j(getChildAt(i14), getChildAt(i14 + 1), f14);
        }

        /* renamed from: i */
        public void m51663i(int i14) {
            Rect bounds = TabLayout.this.f62842r.getBounds();
            TabLayout.this.f62842r.setBounds(bounds.left, 0, bounds.right, i14);
            requestLayout();
        }

        /* renamed from: j */
        public final void m51664j(View view, View view2, float f14) {
            if (view == null || view.getWidth() <= 0) {
                Drawable drawable = TabLayout.this.f62842r;
                drawable.setBounds(-1, drawable.getBounds().top, -1, TabLayout.this.f62842r.getBounds().bottom);
            } else {
                C19048a c19048a = TabLayout.this.f62817M;
                TabLayout tabLayout = TabLayout.this;
                c19048a.mo29142d(tabLayout, view, view2, f14, tabLayout.f62842r);
            }
            C46023c1.m145003e0(this);
        }

        /* renamed from: k */
        public final void m51665k(boolean z14, int i14, int i15) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f62828d == i14) {
                return;
            }
            View childAt = getChildAt(tabLayout.getSelectedTabPosition());
            View childAt2 = getChildAt(i14);
            if (childAt2 == null) {
                m51661g();
                return;
            }
            TabLayout.this.f62828d = i14;
            C19038a c19038a = new C19038a(childAt, childAt2);
            if (!z14) {
                this.f62854d.removeAllUpdateListeners();
                this.f62854d.addUpdateListener(c19038a);
                return;
            }
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f62854d = valueAnimator;
            valueAnimator.setInterpolator(TabLayout.this.f62818N);
            valueAnimator.setDuration(i15);
            valueAnimator.setFloatValues(0.0f, 1.0f);
            valueAnimator.addUpdateListener(c19038a);
            valueAnimator.start();
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
            super.onLayout(z14, i14, i15, i16, i17);
            ValueAnimator valueAnimator = this.f62854d;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                m51659e();
            } else {
                m51665k(false, TabLayout.this.getSelectedTabPosition(), -1);
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i14, int i15) {
            super.onMeasure(i14, i15);
            if (View.MeasureSpec.getMode(i14) != 1073741824) {
                return;
            }
            TabLayout tabLayout = TabLayout.this;
            boolean z14 = true;
            if (tabLayout.f62808D == 1 || tabLayout.f62811G == 2) {
                int childCount = getChildCount();
                int iMax = 0;
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt = getChildAt(i16);
                    if (childAt.getVisibility() == 0) {
                        iMax = Math.max(iMax, childAt.getMeasuredWidth());
                    }
                }
                if (iMax <= 0) {
                    return;
                }
                if (iMax * childCount <= getMeasuredWidth() - (((int) C18977o.m51119c(getContext(), 16)) * 2)) {
                    boolean z15 = false;
                    for (int i17 = 0; i17 < childCount; i17++) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i17).getLayoutParams();
                        if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                            layoutParams.width = iMax;
                            layoutParams.weight = 0.0f;
                            z15 = true;
                        }
                    }
                    z14 = z15;
                } else {
                    TabLayout tabLayout2 = TabLayout.this;
                    tabLayout2.f62808D = 0;
                    tabLayout2.m51634Y(false);
                }
                if (z14) {
                    super.onMeasure(i14, i15);
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i14) {
            super.onRtlPropertiesChanged(i14);
        }
    }

    public final class TabView extends LinearLayout {

        /* renamed from: d */
        public C19045f f62860d;

        /* renamed from: e */
        public TextView f62861e;

        /* renamed from: f */
        public ImageView f62862f;

        /* renamed from: g */
        public View f62863g;

        /* renamed from: h */
        public BadgeDrawable f62864h;

        /* renamed from: i */
        public View f62865i;

        /* renamed from: j */
        public TextView f62866j;

        /* renamed from: k */
        public ImageView f62867k;

        /* renamed from: l */
        public Drawable f62868l;

        /* renamed from: m */
        public int f62869m;

        /* renamed from: com.google.android.material.tabs.TabLayout$TabView$a */
        public class ViewOnLayoutChangeListenerC19039a implements View.OnLayoutChangeListener {

            /* renamed from: d */
            public final /* synthetic */ View f62871d;

            public ViewOnLayoutChangeListenerC19039a(View view) {
                this.f62871d = view;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i14, int i15, int i16, int i17, int i18, int i19, int i24, int i25) {
                if (this.f62871d.getVisibility() == 0) {
                    TabView.this.m51684s(this.f62871d);
                }
            }
        }

        public TabView(@NonNull Context context) {
            super(context);
            this.f62869m = 2;
            m51686u(context);
            C46023c1.m144962D0(this, TabLayout.this.f62832h, TabLayout.this.f62833i, TabLayout.this.f62834j, TabLayout.this.f62835k);
            setGravity(17);
            setOrientation(!TabLayout.this.f62812H ? 1 : 0);
            setClickable(true);
            C46023c1.m144964E0(this, C46066n0.m145344b(getContext(), 1002));
        }

        private BadgeDrawable getBadge() {
            return this.f62864h;
        }

        @NonNull
        private BadgeDrawable getOrCreateBadge() {
            if (this.f62864h == null) {
                this.f62864h = BadgeDrawable.m49890c(getContext());
            }
            m51683r();
            BadgeDrawable badgeDrawable = this.f62864h;
            if (badgeDrawable != null) {
                return badgeDrawable;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        @Override // android.view.ViewGroup, android.view.View
        public void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f62868l;
            if ((drawable == null || !drawable.isStateful()) ? false : this.f62868l.setState(drawableState)) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        /* renamed from: f */
        public final void m51671f(View view) {
            if (view == null) {
                return;
            }
            view.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC19039a(view));
        }

        /* renamed from: g */
        public final float m51672g(@NonNull Layout layout, int i14, float f14) {
            return layout.getLineWidth(i14) * (f14 / layout.getPaint().getTextSize());
        }

        public int getContentHeight() {
            View[] viewArr = {this.f62861e, this.f62862f, this.f62865i};
            int iMax = 0;
            int iMin = 0;
            boolean z14 = false;
            for (int i14 = 0; i14 < 3; i14++) {
                View view = viewArr[i14];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z14 ? Math.min(iMin, view.getTop()) : view.getTop();
                    iMax = z14 ? Math.max(iMax, view.getBottom()) : view.getBottom();
                    z14 = true;
                }
            }
            return iMax - iMin;
        }

        public int getContentWidth() {
            View[] viewArr = {this.f62861e, this.f62862f, this.f62865i};
            int iMax = 0;
            int iMin = 0;
            boolean z14 = false;
            for (int i14 = 0; i14 < 3; i14++) {
                View view = viewArr[i14];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z14 ? Math.min(iMin, view.getLeft()) : view.getLeft();
                    iMax = z14 ? Math.max(iMax, view.getRight()) : view.getRight();
                    z14 = true;
                }
            }
            return iMax - iMin;
        }

        public C19045f getTab() {
            return this.f62860d;
        }

        /* renamed from: h */
        public final void m51673h(boolean z14) {
            setClipChildren(z14);
            setClipToPadding(z14);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(z14);
                viewGroup.setClipToPadding(z14);
            }
        }

        @NonNull
        /* renamed from: i */
        public final FrameLayout m51674i() {
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            return frameLayout;
        }

        /* renamed from: j */
        public final void m51675j(@NonNull Canvas canvas) {
            Drawable drawable = this.f62868l;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.f62868l.draw(canvas);
            }
        }

        /* renamed from: k */
        public final FrameLayout m51676k(@NonNull View view) {
            if ((view == this.f62862f || view == this.f62861e) && C18847a.f61474a) {
                return (FrameLayout) view.getParent();
            }
            return null;
        }

        /* renamed from: l */
        public final boolean m51677l() {
            return this.f62864h != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: m */
        public final void m51678m() {
            FrameLayout frameLayoutM51674i;
            if (C18847a.f61474a) {
                frameLayoutM51674i = m51674i();
                addView(frameLayoutM51674i, 0);
            } else {
                frameLayoutM51674i = this;
            }
            ImageView imageView = (ImageView) LayoutInflater.from(getContext()).inflate(C18818R.layout.design_layout_tab_icon, (ViewGroup) frameLayoutM51674i, false);
            this.f62862f = imageView;
            frameLayoutM51674i.addView(imageView, 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: n */
        public final void m51679n() {
            FrameLayout frameLayoutM51674i;
            if (C18847a.f61474a) {
                frameLayoutM51674i = m51674i();
                addView(frameLayoutM51674i);
            } else {
                frameLayoutM51674i = this;
            }
            TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(C18818R.layout.design_layout_tab_text, (ViewGroup) frameLayoutM51674i, false);
            this.f62861e = textView;
            frameLayoutM51674i.addView(textView);
        }

        /* renamed from: o */
        public void m51680o() {
            setTab(null);
            setSelected(false);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            BadgeDrawable badgeDrawable = this.f62864h;
            if (badgeDrawable != null && badgeDrawable.isVisible()) {
                accessibilityNodeInfo.setContentDescription(((Object) getContentDescription()) + ", " + ((Object) this.f62864h.m49898f()));
            }
            C53645j c53645jM168124W0 = C53645j.m168124W0(accessibilityNodeInfo);
            c53645jM168124W0.m168191j0(C53645j.f.m168253a(0, 1, this.f62860d.m51697g(), 1, false, isSelected()));
            if (isSelected()) {
                c53645jM168124W0.m168187h0(false);
                c53645jM168124W0.m168172Z(C53645j.a.f214885i);
            }
            c53645jM168124W0.m168141G0(getResources().getString(C18818R.string.item_view_role_description));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i14, int i15) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i14);
            int mode = View.MeasureSpec.getMode(i14);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i14 = View.MeasureSpec.makeMeasureSpec(TabLayout.this.f62852y, Integer.MIN_VALUE);
            }
            super.onMeasure(i14, i15);
            if (this.f62861e != null) {
                float f14 = TabLayout.this.f62845u;
                int i16 = this.f62869m;
                ImageView imageView = this.f62862f;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f62861e;
                    if (textView != null && textView.getLineCount() > 1) {
                        f14 = TabLayout.this.f62849w;
                    }
                } else {
                    i16 = 1;
                }
                float textSize = this.f62861e.getTextSize();
                int lineCount = this.f62861e.getLineCount();
                int iM16628d = C3778i.m16628d(this.f62861e);
                if (f14 != textSize || (iM16628d >= 0 && i16 != iM16628d)) {
                    if (TabLayout.this.f62811G != 1 || f14 <= textSize || lineCount != 1 || ((layout = this.f62861e.getLayout()) != null && m51672g(layout, 0, f14) <= (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                        this.f62861e.setTextSize(0, f14);
                        this.f62861e.setMaxLines(i16);
                        super.onMeasure(i14, i15);
                    }
                }
            }
        }

        /* renamed from: p */
        public final void m51681p(View view) {
            if (m51677l() && view != null) {
                m51673h(false);
                C18847a.m49992a(this.f62864h, view, m51676k(view));
                this.f62863g = view;
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean zPerformClick = super.performClick();
            if (this.f62860d == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            this.f62860d.m51702l();
            return true;
        }

        /* renamed from: q */
        public final void m51682q() {
            if (m51677l()) {
                m51673h(true);
                View view = this.f62863g;
                if (view != null) {
                    C18847a.m49993b(this.f62864h, view);
                    this.f62863g = null;
                }
            }
        }

        /* renamed from: r */
        public final void m51683r() {
            C19045f c19045f;
            C19045f c19045f2;
            if (m51677l()) {
                if (this.f62865i != null) {
                    m51682q();
                    return;
                }
                if (this.f62862f != null && (c19045f2 = this.f62860d) != null && c19045f2.m51696f() != null) {
                    View view = this.f62863g;
                    ImageView imageView = this.f62862f;
                    if (view == imageView) {
                        m51684s(imageView);
                        return;
                    } else {
                        m51682q();
                        m51681p(this.f62862f);
                        return;
                    }
                }
                if (this.f62861e == null || (c19045f = this.f62860d) == null || c19045f.m51698h() != 1) {
                    m51682q();
                    return;
                }
                View view2 = this.f62863g;
                TextView textView = this.f62861e;
                if (view2 == textView) {
                    m51684s(textView);
                } else {
                    m51682q();
                    m51681p(this.f62861e);
                }
            }
        }

        /* renamed from: s */
        public final void m51684s(@NonNull View view) {
            if (m51677l() && view == this.f62863g) {
                C18847a.m49994c(this.f62864h, view, m51676k(view));
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z14) {
            isSelected();
            super.setSelected(z14);
            TextView textView = this.f62861e;
            if (textView != null) {
                textView.setSelected(z14);
            }
            ImageView imageView = this.f62862f;
            if (imageView != null) {
                imageView.setSelected(z14);
            }
            View view = this.f62865i;
            if (view != null) {
                view.setSelected(z14);
            }
        }

        public void setTab(C19045f c19045f) {
            if (c19045f != this.f62860d) {
                this.f62860d = c19045f;
                m51685t();
            }
        }

        /* renamed from: t */
        public final void m51685t() {
            m51688w();
            C19045f c19045f = this.f62860d;
            setSelected(c19045f != null && c19045f.m51700j());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0, types: [android.graphics.drawable.RippleDrawable] */
        /* renamed from: u */
        public final void m51686u(Context context) {
            int i14 = TabLayout.this.f62851x;
            if (i14 != 0) {
                Drawable drawableM92802b = C31123a.m92802b(context, i14);
                this.f62868l = drawableM92802b;
                if (drawableM92802b != null && drawableM92802b.isStateful()) {
                    this.f62868l.setState(getDrawableState());
                }
            } else {
                this.f62868l = null;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(0);
            if (TabLayout.this.f62841q != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(1.0E-5f);
                gradientDrawable2.setColor(-1);
                ColorStateList colorStateListM252418a = C80033a.m252418a(TabLayout.this.f62841q);
                boolean z14 = TabLayout.this.f62816L;
                if (z14) {
                    gradientDrawable = null;
                }
                gradientDrawable = new RippleDrawable(colorStateListM252418a, gradientDrawable, z14 ? null : gradientDrawable2);
            }
            C46023c1.m145029r0(this, gradientDrawable);
            TabLayout.this.invalidate();
        }

        /* renamed from: v */
        public final void m51687v() {
            setOrientation(!TabLayout.this.f62812H ? 1 : 0);
            TextView textView = this.f62866j;
            if (textView == null && this.f62867k == null) {
                m51689x(this.f62861e, this.f62862f, true);
            } else {
                m51689x(textView, this.f62867k, false);
            }
        }

        /* renamed from: w */
        public final void m51688w() {
            ViewParent parent;
            C19045f c19045f = this.f62860d;
            View viewM51695e = c19045f != null ? c19045f.m51695e() : null;
            if (viewM51695e != null) {
                ViewParent parent2 = viewM51695e.getParent();
                if (parent2 != this) {
                    if (parent2 != null) {
                        ((ViewGroup) parent2).removeView(viewM51695e);
                    }
                    View view = this.f62865i;
                    if (view != null && (parent = view.getParent()) != null) {
                        ((ViewGroup) parent).removeView(this.f62865i);
                    }
                    addView(viewM51695e);
                }
                this.f62865i = viewM51695e;
                TextView textView = this.f62861e;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f62862f;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f62862f.setImageDrawable(null);
                }
                TextView textView2 = (TextView) viewM51695e.findViewById(R.id.text1);
                this.f62866j = textView2;
                if (textView2 != null) {
                    this.f62869m = C3778i.m16628d(textView2);
                }
                this.f62867k = (ImageView) viewM51695e.findViewById(R.id.icon);
            } else {
                View view2 = this.f62865i;
                if (view2 != null) {
                    removeView(view2);
                    this.f62865i = null;
                }
                this.f62866j = null;
                this.f62867k = null;
            }
            if (this.f62865i == null) {
                if (this.f62862f == null) {
                    m51678m();
                }
                if (this.f62861e == null) {
                    m51679n();
                    this.f62869m = C3778i.m16628d(this.f62861e);
                }
                C3778i.m16639o(this.f62861e, TabLayout.this.f62836l);
                if (!isSelected() || TabLayout.this.f62838n == -1) {
                    C3778i.m16639o(this.f62861e, TabLayout.this.f62837m);
                } else {
                    C3778i.m16639o(this.f62861e, TabLayout.this.f62838n);
                }
                ColorStateList colorStateList = TabLayout.this.f62839o;
                if (colorStateList != null) {
                    this.f62861e.setTextColor(colorStateList);
                }
                m51689x(this.f62861e, this.f62862f, true);
                m51683r();
                m51671f(this.f62862f);
                m51671f(this.f62861e);
            } else {
                TextView textView3 = this.f62866j;
                if (textView3 != null || this.f62867k != null) {
                    m51689x(textView3, this.f62867k, false);
                }
            }
            if (c19045f == null || TextUtils.isEmpty(c19045f.f62880d)) {
                return;
            }
            setContentDescription(c19045f.f62880d);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
        /* renamed from: x */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m51689x(android.widget.TextView r8, android.widget.ImageView r9, boolean r10) {
            /*
                r7 = this;
                com.google.android.material.tabs.TabLayout$f r0 = r7.f62860d
                r1 = 0
                if (r0 == 0) goto L1a
                android.graphics.drawable.Drawable r0 = r0.m51696f()
                if (r0 == 0) goto L1a
                com.google.android.material.tabs.TabLayout$f r0 = r7.f62860d
                android.graphics.drawable.Drawable r0 = r0.m51696f()
                android.graphics.drawable.Drawable r0 = p167d3.C21209a.m62335r(r0)
                android.graphics.drawable.Drawable r0 = r0.mutate()
                goto L1b
            L1a:
                r0 = r1
            L1b:
                if (r0 == 0) goto L2d
                com.google.android.material.tabs.TabLayout r2 = com.google.android.material.tabs.TabLayout.this
                android.content.res.ColorStateList r2 = r2.f62840p
                p167d3.C21209a.m62332o(r0, r2)
                com.google.android.material.tabs.TabLayout r2 = com.google.android.material.tabs.TabLayout.this
                android.graphics.PorterDuff$Mode r2 = r2.f62844t
                if (r2 == 0) goto L2d
                p167d3.C21209a.m62333p(r0, r2)
            L2d:
                com.google.android.material.tabs.TabLayout$f r2 = r7.f62860d
                if (r2 == 0) goto L36
                java.lang.CharSequence r2 = r2.m51699i()
                goto L37
            L36:
                r2 = r1
            L37:
                r3 = 8
                r4 = 0
                if (r9 == 0) goto L4e
                if (r0 == 0) goto L48
                r9.setImageDrawable(r0)
                r9.setVisibility(r4)
                r7.setVisibility(r4)
                goto L4e
            L48:
                r9.setVisibility(r3)
                r9.setImageDrawable(r1)
            L4e:
                boolean r0 = android.text.TextUtils.isEmpty(r2)
                if (r8 == 0) goto L77
                if (r0 != 0) goto L60
                com.google.android.material.tabs.TabLayout$f r5 = r7.f62860d
                int r5 = com.google.android.material.tabs.TabLayout.C19045f.m51692b(r5)
                r6 = 1
                if (r5 != r6) goto L60
                goto L61
            L60:
                r6 = r4
            L61:
                if (r0 != 0) goto L65
                r5 = r2
                goto L66
            L65:
                r5 = r1
            L66:
                r8.setText(r5)
                if (r6 == 0) goto L6d
                r5 = r4
                goto L6e
            L6d:
                r5 = r3
            L6e:
                r8.setVisibility(r5)
                if (r0 != 0) goto L78
                r7.setVisibility(r4)
                goto L78
            L77:
                r6 = r4
            L78:
                if (r10 == 0) goto Lbc
                if (r9 == 0) goto Lbc
                android.view.ViewGroup$LayoutParams r8 = r9.getLayoutParams()
                android.view.ViewGroup$MarginLayoutParams r8 = (android.view.ViewGroup.MarginLayoutParams) r8
                if (r6 == 0) goto L94
                int r10 = r9.getVisibility()
                if (r10 != 0) goto L94
                android.content.Context r10 = r7.getContext()
                float r10 = com.google.android.material.internal.C18977o.m51119c(r10, r3)
                int r10 = (int) r10
                goto L95
            L94:
                r10 = r4
            L95:
                com.google.android.material.tabs.TabLayout r3 = com.google.android.material.tabs.TabLayout.this
                boolean r3 = r3.f62812H
                if (r3 == 0) goto Lad
                int r3 = p423m3.C46100w.m145458a(r8)
                if (r10 == r3) goto Lbc
                p423m3.C46100w.m145460c(r8, r10)
                r8.bottomMargin = r4
                r9.setLayoutParams(r8)
                r9.requestLayout()
                goto Lbc
            Lad:
                int r3 = r8.bottomMargin
                if (r10 == r3) goto Lbc
                r8.bottomMargin = r10
                p423m3.C46100w.m145460c(r8, r4)
                r9.setLayoutParams(r8)
                r9.requestLayout()
            Lbc:
                com.google.android.material.tabs.TabLayout$f r8 = r7.f62860d
                if (r8 == 0) goto Lc4
                java.lang.CharSequence r1 = com.google.android.material.tabs.TabLayout.C19045f.m51693c(r8)
            Lc4:
                if (r0 != 0) goto Lc7
                goto Lc8
            Lc7:
                r2 = r1
            Lc8:
                androidx.appcompat.widget.C1699k0.m5742a(r7, r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.TabView.m51689x(android.widget.TextView, android.widget.ImageView, boolean):void");
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$a */
    public class C19040a implements ValueAnimator.AnimatorUpdateListener {
        public C19040a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$b */
    public class C19041b implements ViewPager.InterfaceC4840i {

        /* renamed from: a */
        public boolean f62874a;

        public C19041b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC4840i
        /* renamed from: a */
        public void mo23160a(@NonNull ViewPager viewPager, AbstractC4845a abstractC4845a, AbstractC4845a abstractC4845a2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f62823S == viewPager) {
                tabLayout.m51626Q(abstractC4845a2, this.f62874a);
            }
        }

        /* renamed from: b */
        public void m51690b(boolean z14) {
            this.f62874a = z14;
        }
    }

    @Deprecated
    /* renamed from: com.google.android.material.tabs.TabLayout$c */
    public interface InterfaceC19042c<T extends C19045f> {
        void onTabReselected(T t14);

        void onTabSelected(T t14);

        void onTabUnselected(T t14);
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$d */
    public interface InterfaceC19043d extends InterfaceC19042c<C19045f> {
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$e */
    public class C19044e extends DataSetObserver {
        public C19044e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            TabLayout.this.m51616G();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TabLayout.this.m51616G();
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$f */
    public static class C19045f {

        /* renamed from: a */
        public Object f62877a;

        /* renamed from: b */
        public Drawable f62878b;

        /* renamed from: c */
        public CharSequence f62879c;

        /* renamed from: d */
        public CharSequence f62880d;

        /* renamed from: f */
        public View f62882f;

        /* renamed from: h */
        public TabLayout f62884h;

        /* renamed from: i */
        @NonNull
        public TabView f62885i;

        /* renamed from: e */
        public int f62881e = -1;

        /* renamed from: g */
        public int f62883g = 1;

        /* renamed from: j */
        public int f62886j = -1;

        /* renamed from: e */
        public View m51695e() {
            return this.f62882f;
        }

        /* renamed from: f */
        public Drawable m51696f() {
            return this.f62878b;
        }

        /* renamed from: g */
        public int m51697g() {
            return this.f62881e;
        }

        /* renamed from: h */
        public int m51698h() {
            return this.f62883g;
        }

        /* renamed from: i */
        public CharSequence m51699i() {
            return this.f62879c;
        }

        /* renamed from: j */
        public boolean m51700j() {
            TabLayout tabLayout = this.f62884h;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            int selectedTabPosition = tabLayout.getSelectedTabPosition();
            return selectedTabPosition != -1 && selectedTabPosition == this.f62881e;
        }

        /* renamed from: k */
        public void m51701k() {
            this.f62884h = null;
            this.f62885i = null;
            this.f62877a = null;
            this.f62878b = null;
            this.f62886j = -1;
            this.f62879c = null;
            this.f62880d = null;
            this.f62881e = -1;
            this.f62882f = null;
        }

        /* renamed from: l */
        public void m51702l() {
            TabLayout tabLayout = this.f62884h;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.m51624O(this);
        }

        @NonNull
        /* renamed from: m */
        public C19045f m51703m(CharSequence charSequence) {
            this.f62880d = charSequence;
            m51709s();
            return this;
        }

        @NonNull
        /* renamed from: n */
        public C19045f m51704n(int i14) {
            return m51705o(LayoutInflater.from(this.f62885i.getContext()).inflate(i14, (ViewGroup) this.f62885i, false));
        }

        @NonNull
        /* renamed from: o */
        public C19045f m51705o(View view) {
            this.f62882f = view;
            m51709s();
            return this;
        }

        @NonNull
        /* renamed from: p */
        public C19045f m51706p(Drawable drawable) {
            this.f62878b = drawable;
            TabLayout tabLayout = this.f62884h;
            if (tabLayout.f62808D == 1 || tabLayout.f62811G == 2) {
                tabLayout.m51634Y(true);
            }
            m51709s();
            if (C18847a.f61474a && this.f62885i.m51677l() && this.f62885i.f62864h.isVisible()) {
                this.f62885i.invalidate();
            }
            return this;
        }

        /* renamed from: q */
        public void m51707q(int i14) {
            this.f62881e = i14;
        }

        @NonNull
        /* renamed from: r */
        public C19045f m51708r(CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f62880d) && !TextUtils.isEmpty(charSequence)) {
                this.f62885i.setContentDescription(charSequence);
            }
            this.f62879c = charSequence;
            m51709s();
            return this;
        }

        /* renamed from: s */
        public void m51709s() {
            TabView tabView = this.f62885i;
            if (tabView != null) {
                tabView.m51685t();
            }
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$g */
    public static class C19046g implements ViewPager.InterfaceC4841j {

        /* renamed from: a */
        @NonNull
        public final WeakReference<TabLayout> f62887a;

        /* renamed from: b */
        public int f62888b;

        /* renamed from: c */
        public int f62889c;

        public C19046g(TabLayout tabLayout) {
            this.f62887a = new WeakReference<>(tabLayout);
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC4841j
        /* renamed from: a */
        public void mo23161a(int i14, float f14, int i15) {
            boolean z14;
            TabLayout tabLayout = this.f62887a.get();
            if (tabLayout != null) {
                int i16 = this.f62889c;
                boolean z15 = true;
                if (i16 != 2 || this.f62888b == 1) {
                    z14 = true;
                } else {
                    z14 = true;
                    z15 = false;
                }
                if (i16 == 2 && this.f62888b == 0) {
                    z14 = false;
                }
                tabLayout.m51629T(i14, f14, z15, z14, false);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC4841j
        /* renamed from: b */
        public void mo23162b(int i14) {
            this.f62888b = this.f62889c;
            this.f62889c = i14;
            TabLayout tabLayout = this.f62887a.get();
            if (tabLayout != null) {
                tabLayout.m51635Z(this.f62889c);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC4841j
        /* renamed from: c */
        public void mo23163c(int i14) {
            TabLayout tabLayout = this.f62887a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i14 || i14 >= tabLayout.getTabCount()) {
                return;
            }
            int i15 = this.f62889c;
            tabLayout.m51625P(tabLayout.m51612C(i14), i15 == 0 || (i15 == 2 && this.f62888b == 0));
        }

        /* renamed from: d */
        public void m51710d() {
            this.f62889c = 0;
            this.f62888b = 0;
        }
    }

    public TabLayout(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C18818R.attr.tabStyle);
    }

    private int getDefaultHeight() {
        int size = this.f62829e.size();
        for (int i14 = 0; i14 < size; i14++) {
            C19045f c19045f = this.f62829e.get(i14);
            if (c19045f != null && c19045f.m51696f() != null && !TextUtils.isEmpty(c19045f.m51699i())) {
                return !this.f62812H ? 72 : 48;
            }
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i14 = this.f62853z;
        if (i14 != -1) {
            return i14;
        }
        int i15 = this.f62811G;
        if (i15 == 0 || i15 == 2) {
            return this.f62806B;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f62831g.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i14) {
        int childCount = this.f62831g.getChildCount();
        if (i14 < childCount) {
            int i15 = 0;
            while (i15 < childCount) {
                View childAt = this.f62831g.getChildAt(i15);
                if ((i15 != i14 || childAt.isSelected()) && (i15 == i14 || !childAt.isSelected())) {
                    childAt.setSelected(i15 == i14);
                    childAt.setActivated(i15 == i14);
                } else {
                    childAt.setSelected(i15 == i14);
                    childAt.setActivated(i15 == i14);
                    if (childAt instanceof TabView) {
                        ((TabView) childAt).m51688w();
                    }
                }
                i15++;
            }
        }
    }

    @NonNull
    /* renamed from: u */
    public static ColorStateList m51609u(int i14, int i15) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i15, i14});
    }

    /* renamed from: A */
    public final void m51610A(@NonNull C19045f c19045f) {
        for (int size = this.f62820P.size() - 1; size >= 0; size--) {
            this.f62820P.get(size).onTabUnselected(c19045f);
        }
    }

    /* renamed from: B */
    public final void m51611B() {
        if (this.f62822R == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f62822R = valueAnimator;
            valueAnimator.setInterpolator(this.f62818N);
            this.f62822R.setDuration(this.f62809E);
            this.f62822R.addUpdateListener(new C19040a());
        }
    }

    /* renamed from: C */
    public C19045f m51612C(int i14) {
        if (i14 < 0 || i14 >= getTabCount()) {
            return null;
        }
        return this.f62829e.get(i14);
    }

    /* renamed from: D */
    public final boolean m51613D() {
        return getTabMode() == 0 || getTabMode() == 2;
    }

    /* renamed from: E */
    public boolean m51614E() {
        return this.f62813I;
    }

    @NonNull
    /* renamed from: F */
    public C19045f m51615F() {
        C19045f c19045fM51651w = m51651w();
        c19045fM51651w.f62884h = this;
        c19045fM51651w.f62885i = m51652x(c19045fM51651w);
        if (c19045fM51651w.f62886j != -1) {
            c19045fM51651w.f62885i.setId(c19045fM51651w.f62886j);
        }
        return c19045fM51651w;
    }

    /* renamed from: G */
    public void m51616G() {
        int currentItem;
        m51618I();
        AbstractC4845a abstractC4845a = this.f62824T;
        if (abstractC4845a != null) {
            int count = abstractC4845a.getCount();
            for (int i14 = 0; i14 < count; i14++) {
                m51640k(m51615F().m51708r(this.f62824T.getPageTitle(i14)), false);
            }
            ViewPager viewPager = this.f62823S;
            if (viewPager == null || count <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            m51624O(m51612C(currentItem));
        }
    }

    /* renamed from: H */
    public boolean m51617H(C19045f c19045f) {
        return f62804y0.mo135052b(c19045f);
    }

    /* renamed from: I */
    public void m51618I() {
        for (int childCount = this.f62831g.getChildCount() - 1; childCount >= 0; childCount--) {
            m51623N(childCount);
        }
        Iterator<C19045f> it = this.f62829e.iterator();
        while (it.hasNext()) {
            C19045f next = it.next();
            it.remove();
            next.m51701k();
            m51617H(next);
        }
        this.f62830f = null;
    }

    @Deprecated
    /* renamed from: J */
    public void m51619J(InterfaceC19042c interfaceC19042c) {
        this.f62820P.remove(interfaceC19042c);
    }

    /* renamed from: K */
    public void m51620K(@NonNull InterfaceC19043d interfaceC19043d) {
        m51619J(interfaceC19043d);
    }

    /* renamed from: L */
    public void m51621L(@NonNull C19045f c19045f) {
        if (c19045f.f62884h != this) {
            throw new IllegalArgumentException("Tab does not belong to this TabLayout.");
        }
        m51622M(c19045f.m51697g());
    }

    /* renamed from: M */
    public void m51622M(int i14) {
        C19045f c19045f = this.f62830f;
        int iM51697g = c19045f != null ? c19045f.m51697g() : 0;
        m51623N(i14);
        C19045f c19045fRemove = this.f62829e.remove(i14);
        if (c19045fRemove != null) {
            c19045fRemove.m51701k();
            m51617H(c19045fRemove);
        }
        int size = this.f62829e.size();
        int i15 = -1;
        for (int i16 = i14; i16 < size; i16++) {
            if (this.f62829e.get(i16).m51697g() == this.f62828d) {
                i15 = i16;
            }
            this.f62829e.get(i16).m51707q(i16);
        }
        this.f62828d = i15;
        if (iM51697g == i14) {
            m51624O(this.f62829e.isEmpty() ? null : this.f62829e.get(Math.max(0, i14 - 1)));
        }
    }

    /* renamed from: N */
    public final void m51623N(int i14) {
        TabView tabView = (TabView) this.f62831g.getChildAt(i14);
        this.f62831g.removeViewAt(i14);
        if (tabView != null) {
            tabView.m51680o();
            this.f62850w0.mo135052b(tabView);
        }
        requestLayout();
    }

    /* renamed from: O */
    public void m51624O(C19045f c19045f) {
        m51625P(c19045f, true);
    }

    /* renamed from: P */
    public void m51625P(C19045f c19045f, boolean z14) {
        C19045f c19045f2 = this.f62830f;
        if (c19045f2 == c19045f) {
            if (c19045f2 != null) {
                m51653y(c19045f);
                m51644o(c19045f.m51697g());
                return;
            }
            return;
        }
        int iM51697g = c19045f != null ? c19045f.m51697g() : -1;
        if (z14) {
            if ((c19045f2 == null || c19045f2.m51697g() == -1) && iM51697g != -1) {
                m51627R(iM51697g, 0.0f, true);
            } else {
                m51644o(iM51697g);
            }
            if (iM51697g != -1) {
                setSelectedTabView(iM51697g);
            }
        }
        this.f62830f = c19045f;
        if (c19045f2 != null && c19045f2.f62884h != null) {
            m51610A(c19045f2);
        }
        if (c19045f != null) {
            m51654z(c19045f);
        }
    }

    /* renamed from: Q */
    public void m51626Q(AbstractC4845a abstractC4845a, boolean z14) {
        DataSetObserver dataSetObserver;
        AbstractC4845a abstractC4845a2 = this.f62824T;
        if (abstractC4845a2 != null && (dataSetObserver = this.f62825U) != null) {
            abstractC4845a2.unregisterDataSetObserver(dataSetObserver);
        }
        this.f62824T = abstractC4845a;
        if (z14 && abstractC4845a != null) {
            if (this.f62825U == null) {
                this.f62825U = new C19044e();
            }
            abstractC4845a.registerDataSetObserver(this.f62825U);
        }
        m51616G();
    }

    /* renamed from: R */
    public void m51627R(int i14, float f14, boolean z14) {
        m51628S(i14, f14, z14, true);
    }

    /* renamed from: S */
    public void m51628S(int i14, float f14, boolean z14, boolean z15) {
        m51629T(i14, f14, z14, z15, true);
    }

    /* renamed from: T */
    public void m51629T(int i14, float f14, boolean z14, boolean z15, boolean z16) {
        int iRound = Math.round(i14 + f14);
        if (iRound < 0 || iRound >= this.f62831g.getChildCount()) {
            return;
        }
        if (z15) {
            this.f62831g.m51662h(i14, f14);
        }
        ValueAnimator valueAnimator = this.f62822R;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f62822R.cancel();
        }
        int iM51647r = m51647r(i14, f14);
        int scrollX = getScrollX();
        boolean z17 = (i14 < getSelectedTabPosition() && iM51647r >= scrollX) || (i14 > getSelectedTabPosition() && iM51647r <= scrollX) || i14 == getSelectedTabPosition();
        if (C46023c1.m145044z(this) == 1) {
            z17 = (i14 < getSelectedTabPosition() && iM51647r <= scrollX) || (i14 > getSelectedTabPosition() && iM51647r >= scrollX) || i14 == getSelectedTabPosition();
        }
        if (z17 || this.f62848v0 == 1 || z16) {
            if (i14 < 0) {
                iM51647r = 0;
            }
            scrollTo(iM51647r, 0);
        }
        if (z14) {
            setSelectedTabView(iRound);
        }
    }

    /* renamed from: U */
    public void m51630U(ViewPager viewPager, boolean z14) {
        m51631V(viewPager, z14, false);
    }

    /* renamed from: V */
    public final void m51631V(ViewPager viewPager, boolean z14, boolean z15) {
        ViewPager viewPager2 = this.f62823S;
        if (viewPager2 != null) {
            C19046g c19046g = this.f62826V;
            if (c19046g != null) {
                viewPager2.removeOnPageChangeListener(c19046g);
            }
            C19041b c19041b = this.f62827W;
            if (c19041b != null) {
                this.f62823S.removeOnAdapterChangeListener(c19041b);
            }
        }
        InterfaceC19042c interfaceC19042c = this.f62821Q;
        if (interfaceC19042c != null) {
            m51619J(interfaceC19042c);
            this.f62821Q = null;
        }
        if (viewPager != null) {
            this.f62823S = viewPager;
            if (this.f62826V == null) {
                this.f62826V = new C19046g(this);
            }
            this.f62826V.m51710d();
            viewPager.addOnPageChangeListener(this.f62826V);
            C19047h c19047h = new C19047h(viewPager);
            this.f62821Q = c19047h;
            m51636g(c19047h);
            AbstractC4845a adapter = viewPager.getAdapter();
            if (adapter != null) {
                m51626Q(adapter, z14);
            }
            if (this.f62827W == null) {
                this.f62827W = new C19041b();
            }
            this.f62827W.m51690b(z14);
            viewPager.addOnAdapterChangeListener(this.f62827W);
            m51627R(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.f62823S = null;
            m51626Q(null, false);
        }
        this.f62846u0 = z15;
    }

    /* renamed from: W */
    public final void m51632W() {
        int size = this.f62829e.size();
        for (int i14 = 0; i14 < size; i14++) {
            this.f62829e.get(i14).m51709s();
        }
    }

    /* renamed from: X */
    public final void m51633X(@NonNull LinearLayout.LayoutParams layoutParams) {
        if (this.f62811G == 1 && this.f62808D == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
    }

    /* renamed from: Y */
    public void m51634Y(boolean z14) {
        for (int i14 = 0; i14 < this.f62831g.getChildCount(); i14++) {
            View childAt = this.f62831g.getChildAt(i14);
            childAt.setMinimumWidth(getTabMinWidth());
            m51633X((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z14) {
                childAt.requestLayout();
            }
        }
    }

    /* renamed from: Z */
    public void m51635Z(int i14) {
        this.f62848v0 = i14;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        m51643n(view);
    }

    @Deprecated
    /* renamed from: g */
    public void m51636g(InterfaceC19042c interfaceC19042c) {
        if (this.f62820P.contains(interfaceC19042c)) {
            return;
        }
        this.f62820P.add(interfaceC19042c);
    }

    public int getSelectedTabPosition() {
        C19045f c19045f = this.f62830f;
        if (c19045f != null) {
            return c19045f.m51697g();
        }
        return -1;
    }

    public int getTabCount() {
        return this.f62829e.size();
    }

    public int getTabGravity() {
        return this.f62808D;
    }

    public ColorStateList getTabIconTint() {
        return this.f62840p;
    }

    public int getTabIndicatorAnimationMode() {
        return this.f62815K;
    }

    public int getTabIndicatorGravity() {
        return this.f62810F;
    }

    public int getTabMaxWidth() {
        return this.f62852y;
    }

    public int getTabMode() {
        return this.f62811G;
    }

    public ColorStateList getTabRippleColor() {
        return this.f62841q;
    }

    @NonNull
    public Drawable getTabSelectedIndicator() {
        return this.f62842r;
    }

    public ColorStateList getTabTextColors() {
        return this.f62839o;
    }

    /* renamed from: h */
    public void m51637h(@NonNull InterfaceC19043d interfaceC19043d) {
        m51636g(interfaceC19043d);
    }

    /* renamed from: i */
    public void m51638i(@NonNull C19045f c19045f) {
        m51640k(c19045f, this.f62829e.isEmpty());
    }

    /* renamed from: j */
    public void m51639j(@NonNull C19045f c19045f, int i14, boolean z14) {
        if (c19045f.f62884h != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        m51649t(c19045f, i14);
        m51642m(c19045f);
        if (z14) {
            c19045f.m51702l();
        }
    }

    /* renamed from: k */
    public void m51640k(@NonNull C19045f c19045f, boolean z14) {
        m51639j(c19045f, this.f62829e.size(), z14);
    }

    /* renamed from: l */
    public final void m51641l(@NonNull TabItem tabItem) {
        C19045f c19045fM51615F = m51615F();
        CharSequence charSequence = tabItem.f62800d;
        if (charSequence != null) {
            c19045fM51615F.m51708r(charSequence);
        }
        Drawable drawable = tabItem.f62801e;
        if (drawable != null) {
            c19045fM51615F.m51706p(drawable);
        }
        int i14 = tabItem.f62802f;
        if (i14 != 0) {
            c19045fM51615F.m51704n(i14);
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            c19045fM51615F.m51703m(tabItem.getContentDescription());
        }
        m51638i(c19045fM51615F);
    }

    /* renamed from: m */
    public final void m51642m(@NonNull C19045f c19045f) {
        TabView tabView = c19045f.f62885i;
        tabView.setSelected(false);
        tabView.setActivated(false);
        this.f62831g.addView(tabView, c19045f.m51697g(), m51650v());
    }

    /* renamed from: n */
    public final void m51643n(View view) {
        if (!(view instanceof TabItem)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        m51641l((TabItem) view);
    }

    /* renamed from: o */
    public final void m51644o(int i14) {
        if (i14 == -1) {
            return;
        }
        if (getWindowToken() == null || !C46023c1.m144986S(this) || this.f62831g.m51658d()) {
            m51627R(i14, 0.0f, true);
            return;
        }
        int scrollX = getScrollX();
        int iM51647r = m51647r(i14, 0.0f);
        if (scrollX != iM51647r) {
            m51611B();
            this.f62822R.setIntValues(scrollX, iM51647r);
            this.f62822R.start();
        }
        this.f62831g.m51657c(i14, this.f62809E);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C85709g.m269167e(this);
        if (this.f62823S == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                m51631V((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f62846u0) {
            setupWithViewPager(null);
            this.f62846u0 = false;
        }
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        for (int i14 = 0; i14 < this.f62831g.getChildCount(); i14++) {
            View childAt = this.f62831g.getChildAt(i14);
            if (childAt instanceof TabView) {
                ((TabView) childAt).m51675j(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C53645j.m168124W0(accessibilityNodeInfo).m168189i0(C53645j.e.m168252a(1, getTabCount(), false, 1));
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return m51613D() && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            android.content.Context r0 = r6.getContext()
            int r1 = r6.getDefaultHeight()
            float r0 = com.google.android.material.internal.C18977o.m51119c(r0, r1)
            int r0 = java.lang.Math.round(r0)
            int r1 = android.view.View.MeasureSpec.getMode(r8)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 0
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = 1
            if (r1 == r2) goto L2e
            if (r1 == 0) goto L1f
            goto L41
        L1f:
            int r8 = r6.getPaddingTop()
            int r0 = r0 + r8
            int r8 = r6.getPaddingBottom()
            int r0 = r0 + r8
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r4)
            goto L41
        L2e:
            int r1 = r6.getChildCount()
            if (r1 != r5) goto L41
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            if (r1 < r0) goto L41
            android.view.View r1 = r6.getChildAt(r3)
            r1.setMinimumHeight(r0)
        L41:
            int r0 = android.view.View.MeasureSpec.getSize(r7)
            int r1 = android.view.View.MeasureSpec.getMode(r7)
            if (r1 == 0) goto L5f
            int r1 = r6.f62805A
            if (r1 <= 0) goto L50
            goto L5d
        L50:
            float r0 = (float) r0
            android.content.Context r1 = r6.getContext()
            r2 = 56
            float r1 = com.google.android.material.internal.C18977o.m51119c(r1, r2)
            float r0 = r0 - r1
            int r1 = (int) r0
        L5d:
            r6.f62852y = r1
        L5f:
            super.onMeasure(r7, r8)
            int r7 = r6.getChildCount()
            if (r7 != r5) goto Laa
            android.view.View r7 = r6.getChildAt(r3)
            int r0 = r6.f62811G
            if (r0 == 0) goto L82
            if (r0 == r5) goto L76
            r1 = 2
            if (r0 == r1) goto L82
            goto Laa
        L76:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 == r1) goto L81
            goto L8c
        L81:
            return
        L82:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 >= r1) goto Laa
        L8c:
            int r0 = r6.getPaddingTop()
            int r1 = r6.getPaddingBottom()
            int r0 = r0 + r1
            android.view.ViewGroup$LayoutParams r1 = r7.getLayoutParams()
            int r1 = r1.height
            int r8 = android.view.ViewGroup.getChildMeasureSpec(r8, r0, r1)
            int r6 = r6.getMeasuredWidth()
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r4)
            r7.measure(r6, r8)
        Laa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.onMeasure(int, int):void");
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || m51613D()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    /* renamed from: p */
    public final void m51645p(int i14) {
        if (i14 == 0) {
            Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
        } else if (i14 == 1) {
            this.f62831g.setGravity(1);
            return;
        } else if (i14 != 2) {
            return;
        }
        this.f62831g.setGravity(8388611);
    }

    /* renamed from: q */
    public final void m51646q() {
        int i14 = this.f62811G;
        C46023c1.m144962D0(this.f62831g, (i14 == 0 || i14 == 2) ? Math.max(0, this.f62807C - this.f62832h) : 0, 0, 0, 0);
        int i15 = this.f62811G;
        if (i15 == 0) {
            m51645p(this.f62808D);
        } else if (i15 == 1 || i15 == 2) {
            if (this.f62808D == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            this.f62831g.setGravity(1);
        }
        m51634Y(true);
    }

    /* renamed from: r */
    public final int m51647r(int i14, float f14) {
        View childAt;
        int i15 = this.f62811G;
        if ((i15 != 0 && i15 != 2) || (childAt = this.f62831g.getChildAt(i14)) == null) {
            return 0;
        }
        int i16 = i14 + 1;
        View childAt2 = i16 < this.f62831g.getChildCount() ? this.f62831g.getChildAt(i16) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i17 = (int) ((width + width2) * 0.5f * f14);
        return C46023c1.m145044z(this) == 0 ? left + i17 : left - i17;
    }

    /* renamed from: s */
    public void m51648s() {
        this.f62820P.clear();
    }

    @Override // android.view.View
    public void setElevation(float f14) {
        super.setElevation(f14);
        C85709g.m269166d(this, f14);
    }

    public void setInlineLabel(boolean z14) {
        if (this.f62812H != z14) {
            this.f62812H = z14;
            for (int i14 = 0; i14 < this.f62831g.getChildCount(); i14++) {
                View childAt = this.f62831g.getChildAt(i14);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).m51687v();
                }
            }
            m51646q();
        }
    }

    public void setInlineLabelResource(int i14) {
        setInlineLabel(getResources().getBoolean(i14));
    }

    @Deprecated
    public void setOnTabSelectedListener(InterfaceC19043d interfaceC19043d) {
        setOnTabSelectedListener((InterfaceC19042c) interfaceC19043d);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        m51611B();
        this.f62822R.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable drawableMutate = C21209a.m62335r(drawable).mutate();
        this.f62842r = drawableMutate;
        C60556a.m189144g(drawableMutate, this.f62843s);
        int intrinsicHeight = this.f62814J;
        if (intrinsicHeight == -1) {
            intrinsicHeight = this.f62842r.getIntrinsicHeight();
        }
        this.f62831g.m51663i(intrinsicHeight);
    }

    public void setSelectedTabIndicatorColor(int i14) {
        this.f62843s = i14;
        C60556a.m189144g(this.f62842r, i14);
        m51634Y(false);
    }

    public void setSelectedTabIndicatorGravity(int i14) {
        if (this.f62810F != i14) {
            this.f62810F = i14;
            C46023c1.m145003e0(this.f62831g);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i14) {
        this.f62814J = i14;
        this.f62831g.m51663i(i14);
    }

    public void setTabGravity(int i14) {
        if (this.f62808D != i14) {
            this.f62808D = i14;
            m51646q();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f62840p != colorStateList) {
            this.f62840p = colorStateList;
            m51632W();
        }
    }

    public void setTabIconTintResource(int i14) {
        setTabIconTint(C31123a.m92801a(getContext(), i14));
    }

    public void setTabIndicatorAnimationMode(int i14) {
        this.f62815K = i14;
        if (i14 == 0) {
            this.f62817M = new C19048a();
            return;
        }
        if (i14 == 1) {
            this.f62817M = new C6739a();
        } else {
            if (i14 == 2) {
                this.f62817M = new C6740b();
                return;
            }
            throw new IllegalArgumentException(i14 + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z14) {
        this.f62813I = z14;
        this.f62831g.m51661g();
        C46023c1.m145003e0(this.f62831g);
    }

    public void setTabMode(int i14) {
        if (i14 != this.f62811G) {
            this.f62811G = i14;
            m51646q();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f62841q != colorStateList) {
            this.f62841q = colorStateList;
            for (int i14 = 0; i14 < this.f62831g.getChildCount(); i14++) {
                View childAt = this.f62831g.getChildAt(i14);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).m51686u(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(int i14) {
        setTabRippleColor(C31123a.m92801a(getContext(), i14));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f62839o != colorStateList) {
            this.f62839o = colorStateList;
            m51632W();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(AbstractC4845a abstractC4845a) {
        m51626Q(abstractC4845a, false);
    }

    public void setUnboundedRipple(boolean z14) {
        if (this.f62816L != z14) {
            this.f62816L = z14;
            for (int i14 = 0; i14 < this.f62831g.getChildCount(); i14++) {
                View childAt = this.f62831g.getChildAt(i14);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).m51686u(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(int i14) {
        setUnboundedRipple(getResources().getBoolean(i14));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        m51630U(viewPager, true);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    /* renamed from: t */
    public final void m51649t(@NonNull C19045f c19045f, int i14) {
        c19045f.m51707q(i14);
        this.f62829e.add(i14, c19045f);
        int size = this.f62829e.size();
        int i15 = -1;
        for (int i16 = i14 + 1; i16 < size; i16++) {
            if (this.f62829e.get(i16).m51697g() == this.f62828d) {
                i15 = i16;
            }
            this.f62829e.get(i16).m51707q(i16);
        }
        this.f62828d = i15;
    }

    @NonNull
    /* renamed from: v */
    public final LinearLayout.LayoutParams m51650v() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        m51633X(layoutParams);
        return layoutParams;
    }

    /* renamed from: w */
    public C19045f m51651w() {
        C19045f c19045fMo135051a = f62804y0.mo135051a();
        return c19045fMo135051a == null ? new C19045f() : c19045fMo135051a;
    }

    @NonNull
    /* renamed from: x */
    public final TabView m51652x(@NonNull C19045f c19045f) {
        InterfaceC42823f<TabView> interfaceC42823f = this.f62850w0;
        TabView tabViewMo135051a = interfaceC42823f != null ? interfaceC42823f.mo135051a() : null;
        if (tabViewMo135051a == null) {
            tabViewMo135051a = new TabView(getContext());
        }
        tabViewMo135051a.setTab(c19045f);
        tabViewMo135051a.setFocusable(true);
        tabViewMo135051a.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(c19045f.f62880d)) {
            tabViewMo135051a.setContentDescription(c19045f.f62879c);
            return tabViewMo135051a;
        }
        tabViewMo135051a.setContentDescription(c19045f.f62880d);
        return tabViewMo135051a;
    }

    /* renamed from: y */
    public final void m51653y(@NonNull C19045f c19045f) {
        for (int size = this.f62820P.size() - 1; size >= 0; size--) {
            this.f62820P.get(size).onTabReselected(c19045f);
        }
    }

    /* renamed from: z */
    public final void m51654z(@NonNull C19045f c19045f) {
        for (int size = this.f62820P.size() - 1; size >= 0; size--) {
            this.f62820P.get(size).onTabSelected(c19045f);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TabLayout(@NonNull Context context, AttributeSet attributeSet, int i14) throws Resources.NotFoundException {
        int i15 = f62803x0;
        super(C8393a.m34298c(context, attributeSet, i14, i15), attributeSet, i14);
        this.f62828d = -1;
        this.f62829e = new ArrayList<>();
        this.f62838n = -1;
        this.f62843s = 0;
        this.f62852y = Integer.MAX_VALUE;
        this.f62814J = -1;
        this.f62820P = new ArrayList<>();
        this.f62850w0 = new C42824g(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        SlidingTabIndicator slidingTabIndicator = new SlidingTabIndicator(context2);
        this.f62831g = slidingTabIndicator;
        super.addView(slidingTabIndicator, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayM51108i = C18975m.m51108i(context2, attributeSet, C18818R.styleable.TabLayout, i14, i15, C18818R.styleable.TabLayout_tabTextAppearance);
        if (getBackground() instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) getBackground();
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
            materialShapeDrawable.m51285b0(ColorStateList.valueOf(colorDrawable.getColor()));
            materialShapeDrawable.m51275Q(context2);
            materialShapeDrawable.m51284a0(C46023c1.m145034u(this));
            C46023c1.m145029r0(this, materialShapeDrawable);
        }
        setSelectedTabIndicator(C78028c.m245194e(context2, typedArrayM51108i, C18818R.styleable.TabLayout_tabIndicator));
        setSelectedTabIndicatorColor(typedArrayM51108i.getColor(C18818R.styleable.TabLayout_tabIndicatorColor, 0));
        slidingTabIndicator.m51663i(typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.TabLayout_tabIndicatorHeight, -1));
        setSelectedTabIndicatorGravity(typedArrayM51108i.getInt(C18818R.styleable.TabLayout_tabIndicatorGravity, 0));
        setTabIndicatorAnimationMode(typedArrayM51108i.getInt(C18818R.styleable.TabLayout_tabIndicatorAnimationMode, 0));
        setTabIndicatorFullWidth(typedArrayM51108i.getBoolean(C18818R.styleable.TabLayout_tabIndicatorFullWidth, true));
        int dimensionPixelSize = typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.TabLayout_tabPadding, 0);
        this.f62835k = dimensionPixelSize;
        this.f62834j = dimensionPixelSize;
        this.f62833i = dimensionPixelSize;
        this.f62832h = dimensionPixelSize;
        this.f62832h = typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.TabLayout_tabPaddingStart, dimensionPixelSize);
        this.f62833i = typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.TabLayout_tabPaddingTop, this.f62833i);
        this.f62834j = typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.TabLayout_tabPaddingEnd, this.f62834j);
        this.f62835k = typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.TabLayout_tabPaddingBottom, this.f62835k);
        if (C18975m.m51106g(context2)) {
            this.f62836l = C18818R.attr.textAppearanceTitleSmall;
        } else {
            this.f62836l = C18818R.attr.textAppearanceButton;
        }
        int resourceId = typedArrayM51108i.getResourceId(C18818R.styleable.TabLayout_tabTextAppearance, C18818R.style.TextAppearance_Design_Tab);
        this.f62837m = resourceId;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, C1533R.styleable.TextAppearance);
        try {
            this.f62845u = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1533R.styleable.TextAppearance_android_textSize, 0);
            this.f62839o = C78028c.m245190a(context2, typedArrayObtainStyledAttributes, C1533R.styleable.TextAppearance_android_textColor);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayM51108i.hasValue(C18818R.styleable.TabLayout_tabSelectedTextAppearance)) {
                this.f62838n = typedArrayM51108i.getResourceId(C18818R.styleable.TabLayout_tabSelectedTextAppearance, resourceId);
            }
            int i16 = this.f62838n;
            if (i16 != -1) {
                typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(i16, C1533R.styleable.TextAppearance);
                try {
                    this.f62847v = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1533R.styleable.TextAppearance_android_textSize, (int) this.f62845u);
                    ColorStateList colorStateListM245190a = C78028c.m245190a(context2, typedArrayObtainStyledAttributes, C1533R.styleable.TextAppearance_android_textColor);
                    if (colorStateListM245190a != null) {
                        this.f62839o = m51609u(this.f62839o.getDefaultColor(), colorStateListM245190a.getColorForState(new int[]{R.attr.state_selected}, colorStateListM245190a.getDefaultColor()));
                    }
                } finally {
                }
            }
            if (typedArrayM51108i.hasValue(C18818R.styleable.TabLayout_tabTextColor)) {
                this.f62839o = C78028c.m245190a(context2, typedArrayM51108i, C18818R.styleable.TabLayout_tabTextColor);
            }
            if (typedArrayM51108i.hasValue(C18818R.styleable.TabLayout_tabSelectedTextColor)) {
                this.f62839o = m51609u(this.f62839o.getDefaultColor(), typedArrayM51108i.getColor(C18818R.styleable.TabLayout_tabSelectedTextColor, 0));
            }
            this.f62840p = C78028c.m245190a(context2, typedArrayM51108i, C18818R.styleable.TabLayout_tabIconTint);
            this.f62844t = C18977o.m51126j(typedArrayM51108i.getInt(C18818R.styleable.TabLayout_tabIconTintMode, -1), null);
            this.f62841q = C78028c.m245190a(context2, typedArrayM51108i, C18818R.styleable.TabLayout_tabRippleColor);
            this.f62809E = typedArrayM51108i.getInt(C18818R.styleable.TabLayout_tabIndicatorAnimationDuration, 300);
            this.f62818N = C73236a.m230852g(context2, C18818R.attr.motionEasingEmphasizedInterpolator, C32369a.f121741b);
            this.f62853z = typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.TabLayout_tabMinWidth, -1);
            this.f62805A = typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.TabLayout_tabMaxWidth, -1);
            this.f62851x = typedArrayM51108i.getResourceId(C18818R.styleable.TabLayout_tabBackground, 0);
            this.f62807C = typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.TabLayout_tabContentStart, 0);
            this.f62811G = typedArrayM51108i.getInt(C18818R.styleable.TabLayout_tabMode, 1);
            this.f62808D = typedArrayM51108i.getInt(C18818R.styleable.TabLayout_tabGravity, 0);
            this.f62812H = typedArrayM51108i.getBoolean(C18818R.styleable.TabLayout_tabInlineLabel, false);
            this.f62816L = typedArrayM51108i.getBoolean(C18818R.styleable.TabLayout_tabUnboundedRipple, false);
            typedArrayM51108i.recycle();
            Resources resources = getResources();
            this.f62849w = resources.getDimensionPixelSize(C18818R.dimen.design_tab_text_size_2line);
            this.f62806B = resources.getDimensionPixelSize(C18818R.dimen.design_tab_scrollable_min_width);
            m51646q();
        } finally {
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i14) {
        m51643n(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(InterfaceC19042c interfaceC19042c) {
        InterfaceC19042c interfaceC19042c2 = this.f62819O;
        if (interfaceC19042c2 != null) {
            m51619J(interfaceC19042c2);
        }
        this.f62819O = interfaceC19042c;
        if (interfaceC19042c != null) {
            m51636g(interfaceC19042c);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m51643n(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i14, ViewGroup.LayoutParams layoutParams) {
        m51643n(view);
    }

    public void setSelectedTabIndicator(int i14) {
        if (i14 != 0) {
            setSelectedTabIndicator(C31123a.m92802b(getContext(), i14));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$h */
    public static class C19047h implements InterfaceC19043d {

        /* renamed from: d */
        public final ViewPager f62890d;

        public C19047h(ViewPager viewPager) {
            this.f62890d = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC19042c
        public void onTabSelected(@NonNull C19045f c19045f) throws Resources.NotFoundException {
            this.f62890d.setCurrentItem(c19045f.m51697g());
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC19042c
        public void onTabReselected(C19045f c19045f) {
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC19042c
        public void onTabUnselected(C19045f c19045f) {
        }
    }
}

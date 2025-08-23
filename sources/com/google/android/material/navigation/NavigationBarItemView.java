package com.google.android.material.navigation;

import android.R;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.C1596g;
import androidx.appcompat.view.menu.InterfaceC1599j;
import androidx.appcompat.widget.C1699k0;
import androidx.core.widget.C3778i;
import com.google.android.material.C18818R;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.badge.C18847a;
import hl3.C32369a;
import p005a3.C0149a;
import p167d3.C21209a;
import p423m3.C46023c1;
import p423m3.C46066n0;
import p438n3.C53645j;
import tl3.C73236a;
import vl3.C78028c;
import wl3.C80033a;

/* loaded from: classes10.dex */
public abstract class NavigationBarItemView extends FrameLayout implements InterfaceC1599j.a {

    /* renamed from: H */
    public static final int[] f62413H = {R.attr.state_checked};

    /* renamed from: I */
    public static final C18981c f62414I;

    /* renamed from: J */
    public static final C18981c f62415J;

    /* renamed from: A */
    public float f62416A;

    /* renamed from: B */
    public boolean f62417B;

    /* renamed from: C */
    public int f62418C;

    /* renamed from: D */
    public int f62419D;

    /* renamed from: E */
    public boolean f62420E;

    /* renamed from: F */
    public int f62421F;

    /* renamed from: G */
    public BadgeDrawable f62422G;

    /* renamed from: d */
    public boolean f62423d;

    /* renamed from: e */
    public ColorStateList f62424e;

    /* renamed from: f */
    public Drawable f62425f;

    /* renamed from: g */
    public int f62426g;

    /* renamed from: h */
    public int f62427h;

    /* renamed from: i */
    public float f62428i;

    /* renamed from: j */
    public float f62429j;

    /* renamed from: k */
    public float f62430k;

    /* renamed from: l */
    public int f62431l;

    /* renamed from: m */
    public boolean f62432m;

    /* renamed from: n */
    public final FrameLayout f62433n;

    /* renamed from: o */
    public final View f62434o;

    /* renamed from: p */
    public final ImageView f62435p;

    /* renamed from: q */
    public final ViewGroup f62436q;

    /* renamed from: r */
    public final TextView f62437r;

    /* renamed from: s */
    public final TextView f62438s;

    /* renamed from: t */
    public int f62439t;

    /* renamed from: u */
    public C1596g f62440u;

    /* renamed from: v */
    public ColorStateList f62441v;

    /* renamed from: w */
    public Drawable f62442w;

    /* renamed from: x */
    public Drawable f62443x;

    /* renamed from: y */
    public ValueAnimator f62444y;

    /* renamed from: z */
    public C18981c f62445z;

    /* renamed from: com.google.android.material.navigation.NavigationBarItemView$a */
    public class RunnableC18979a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ int f62446d;

        public RunnableC18979a(int i14) {
            this.f62446d = i14;
        }

        @Override // java.lang.Runnable
        public void run() {
            NavigationBarItemView.this.m51151s(this.f62446d);
        }
    }

    /* renamed from: com.google.android.material.navigation.NavigationBarItemView$b */
    public class C18980b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: d */
        public final /* synthetic */ float f62448d;

        public C18980b(float f14) {
            this.f62448d = f14;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            NavigationBarItemView.this.m51148m(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f62448d);
        }
    }

    /* renamed from: com.google.android.material.navigation.NavigationBarItemView$c */
    public static class C18981c {
        public C18981c() {
        }

        /* renamed from: a */
        public float m51153a(float f14, float f15) {
            return C32369a.m95829b(0.0f, 1.0f, f15 == 0.0f ? 0.8f : 0.0f, f15 == 0.0f ? 1.0f : 0.2f, f14);
        }

        /* renamed from: b */
        public float m51154b(float f14, float f15) {
            return C32369a.m95828a(0.4f, 1.0f, f14);
        }

        /* renamed from: c */
        public float mo51155c(float f14, float f15) {
            return 1.0f;
        }

        /* renamed from: d */
        public void m51156d(float f14, float f15, @NonNull View view) {
            view.setScaleX(m51154b(f14, f15));
            view.setScaleY(mo51155c(f14, f15));
            view.setAlpha(m51153a(f14, f15));
        }

        public /* synthetic */ C18981c(ViewOnLayoutChangeListenerC18986a viewOnLayoutChangeListenerC18986a) {
            this();
        }
    }

    /* renamed from: com.google.android.material.navigation.NavigationBarItemView$d */
    public static class C18982d extends C18981c {
        public C18982d() {
            super(null);
        }

        @Override // com.google.android.material.navigation.NavigationBarItemView.C18981c
        /* renamed from: c */
        public float mo51155c(float f14, float f15) {
            return m51154b(f14, f15);
        }

        public /* synthetic */ C18982d(ViewOnLayoutChangeListenerC18986a viewOnLayoutChangeListenerC18986a) {
            this();
        }
    }

    static {
        ViewOnLayoutChangeListenerC18986a viewOnLayoutChangeListenerC18986a = null;
        f62414I = new C18981c(viewOnLayoutChangeListenerC18986a);
        f62415J = new C18982d(viewOnLayoutChangeListenerC18986a);
    }

    /* renamed from: f */
    public static Drawable m51136f(@NonNull ColorStateList colorStateList) {
        return new RippleDrawable(C80033a.m252418a(colorStateList), null, null);
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.f62433n;
        return frameLayout != null ? frameLayout : this.f62435p;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i14 = 0;
        for (int i15 = 0; i15 < iIndexOfChild; i15++) {
            View childAt = viewGroup.getChildAt(i15);
            if ((childAt instanceof NavigationBarItemView) && childAt.getVisibility() == 0) {
                i14++;
            }
        }
        return i14;
    }

    private int getSuggestedIconHeight() {
        BadgeDrawable badgeDrawable = this.f62422G;
        int minimumHeight = badgeDrawable != null ? badgeDrawable.getMinimumHeight() / 2 : 0;
        return Math.max(minimumHeight, ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin) + this.f62435p.getMeasuredWidth() + minimumHeight;
    }

    private int getSuggestedIconWidth() {
        BadgeDrawable badgeDrawable = this.f62422G;
        int minimumWidth = badgeDrawable == null ? 0 : badgeDrawable.getMinimumWidth() - this.f62422G.m49900h();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        return Math.max(minimumWidth, layoutParams.leftMargin) + this.f62435p.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.rightMargin);
    }

    /* renamed from: n */
    public static void m51137n(TextView textView, int i14) throws Resources.NotFoundException {
        C3778i.m16639o(textView, i14);
        int iM245197h = C78028c.m245197h(textView.getContext(), i14, 0);
        if (iM245197h != 0) {
            textView.setTextSize(0, iM245197h);
        }
    }

    /* renamed from: o */
    public static void m51138o(@NonNull View view, float f14, float f15, int i14) {
        view.setScaleX(f14);
        view.setScaleY(f15);
        view.setVisibility(i14);
    }

    /* renamed from: p */
    public static void m51139p(@NonNull View view, int i14, int i15) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i14;
        layoutParams.bottomMargin = i14;
        layoutParams.gravity = i15;
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: u */
    public static void m51140u(@NonNull View view, int i14) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i14);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1599j.a
    /* renamed from: c */
    public boolean mo5150c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1599j.a
    /* renamed from: d */
    public void mo5151d(@NonNull C1596g c1596g, int i14) {
        this.f62440u = c1596g;
        setCheckable(c1596g.isCheckable());
        setChecked(c1596g.isChecked());
        setEnabled(c1596g.isEnabled());
        setIcon(c1596g.getIcon());
        setTitle(c1596g.getTitle());
        setId(c1596g.getItemId());
        if (!TextUtils.isEmpty(c1596g.getContentDescription())) {
            setContentDescription(c1596g.getContentDescription());
        }
        C1699k0.m5742a(this, !TextUtils.isEmpty(c1596g.getTooltipText()) ? c1596g.getTooltipText() : c1596g.getTitle());
        setVisibility(c1596g.isVisible() ? 0 : 8);
        this.f62423d = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.f62433n;
        if (frameLayout != null && this.f62417B) {
            frameLayout.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e */
    public final void m51141e(float f14, float f15) {
        this.f62428i = f14 - f15;
        this.f62429j = (f15 * 1.0f) / f14;
        this.f62430k = (f14 * 1.0f) / f15;
    }

    /* renamed from: g */
    public final FrameLayout m51142g(View view) {
        ImageView imageView = this.f62435p;
        if (view == imageView && C18847a.f61474a) {
            return (FrameLayout) imageView.getParent();
        }
        return null;
    }

    public Drawable getActiveIndicatorDrawable() {
        View view = this.f62434o;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    public BadgeDrawable getBadge() {
        return this.f62422G;
    }

    public int getItemBackgroundResId() {
        return C18818R.drawable.mtrl_navigation_bar_item_background;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1599j.a
    public C1596g getItemData() {
        return this.f62440u;
    }

    public int getItemDefaultMarginResId() {
        return C18818R.dimen.mtrl_navigation_bar_item_default_margin;
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.f62439t;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f62436q.getLayoutParams();
        return getSuggestedIconHeight() + layoutParams.topMargin + this.f62436q.getMeasuredHeight() + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f62436q.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), layoutParams.leftMargin + this.f62436q.getMeasuredWidth() + layoutParams.rightMargin);
    }

    /* renamed from: h */
    public final boolean m51143h() {
        return this.f62422G != null;
    }

    /* renamed from: i */
    public final boolean m51144i() {
        return this.f62420E && this.f62431l == 2;
    }

    /* renamed from: j */
    public final void m51145j(float f14) {
        if (!this.f62417B || !this.f62423d || !C46023c1.m144985R(this)) {
            m51148m(f14, f14);
            return;
        }
        ValueAnimator valueAnimator = this.f62444y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f62444y = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f62416A, f14);
        this.f62444y = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new C18980b(f14));
        this.f62444y.setInterpolator(C73236a.m230852g(getContext(), C18818R.attr.motionEasingEmphasizedInterpolator, C32369a.f121741b));
        this.f62444y.setDuration(C73236a.m230851f(getContext(), C18818R.attr.motionDurationLong2, getResources().getInteger(C18818R.integer.material_motion_duration_long_1)));
        this.f62444y.start();
    }

    /* renamed from: k */
    public final void m51146k() {
        C1596g c1596g = this.f62440u;
        if (c1596g != null) {
            setChecked(c1596g.isChecked());
        }
    }

    /* renamed from: l */
    public final void m51147l() {
        Drawable drawableM51136f = this.f62425f;
        RippleDrawable rippleDrawable = null;
        boolean z14 = true;
        if (this.f62424e != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.f62417B && getActiveIndicatorDrawable() != null && this.f62433n != null && activeIndicatorDrawable != null) {
                rippleDrawable = new RippleDrawable(C80033a.m252421d(this.f62424e), null, activeIndicatorDrawable);
                z14 = false;
            } else if (drawableM51136f == null) {
                drawableM51136f = m51136f(this.f62424e);
            }
        }
        FrameLayout frameLayout = this.f62433n;
        if (frameLayout != null) {
            C46023c1.m145029r0(frameLayout, rippleDrawable);
        }
        C46023c1.m145029r0(this, drawableM51136f);
        setDefaultFocusHighlightEnabled(z14);
    }

    /* renamed from: m */
    public final void m51148m(float f14, float f15) {
        View view = this.f62434o;
        if (view != null) {
            this.f62445z.m51156d(f14, f15, view);
        }
        this.f62416A = f14;
    }

    @Override // android.view.ViewGroup, android.view.View
    @NonNull
    public int[] onCreateDrawableState(int i14) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i14 + 1);
        C1596g c1596g = this.f62440u;
        if (c1596g != null && c1596g.isCheckable() && this.f62440u.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f62413H);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        BadgeDrawable badgeDrawable = this.f62422G;
        if (badgeDrawable != null && badgeDrawable.isVisible()) {
            CharSequence title = this.f62440u.getTitle();
            if (!TextUtils.isEmpty(this.f62440u.getContentDescription())) {
                title = this.f62440u.getContentDescription();
            }
            accessibilityNodeInfo.setContentDescription(((Object) title) + ", " + ((Object) this.f62422G.m49898f()));
        }
        C53645j c53645jM168124W0 = C53645j.m168124W0(accessibilityNodeInfo);
        c53645jM168124W0.m168191j0(C53645j.f.m168253a(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
        if (isSelected()) {
            c53645jM168124W0.m168187h0(false);
            c53645jM168124W0.m168172Z(C53645j.a.f214885i);
        }
        c53645jM168124W0.m168141G0(getResources().getString(C18818R.string.item_view_role_description));
    }

    @Override // android.view.View
    public void onSizeChanged(int i14, int i15, int i16, int i17) {
        super.onSizeChanged(i14, i15, i16, i17);
        post(new RunnableC18979a(i14));
    }

    /* renamed from: q */
    public final void m51149q(View view) {
        if (m51143h() && view != null) {
            setClipChildren(false);
            setClipToPadding(false);
            C18847a.m49992a(this.f62422G, view, m51142g(view));
        }
    }

    /* renamed from: r */
    public final void m51150r(View view) {
        if (m51143h()) {
            if (view != null) {
                setClipChildren(true);
                setClipToPadding(true);
                C18847a.m49993b(this.f62422G, view);
            }
            this.f62422G = null;
        }
    }

    /* renamed from: s */
    public final void m51151s(int i14) {
        if (this.f62434o == null) {
            return;
        }
        int iMin = Math.min(this.f62418C, i14 - (this.f62421F * 2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f62434o.getLayoutParams();
        layoutParams.height = m51144i() ? iMin : this.f62419D;
        layoutParams.width = iMin;
        this.f62434o.setLayoutParams(layoutParams);
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        View view = this.f62434o;
        if (view == null) {
            return;
        }
        view.setBackgroundDrawable(drawable);
        m51147l();
    }

    public void setActiveIndicatorEnabled(boolean z14) {
        this.f62417B = z14;
        m51147l();
        View view = this.f62434o;
        if (view != null) {
            view.setVisibility(z14 ? 0 : 8);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i14) {
        this.f62419D = i14;
        m51151s(getWidth());
    }

    public void setActiveIndicatorMarginHorizontal(int i14) {
        this.f62421F = i14;
        m51151s(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z14) {
        this.f62420E = z14;
    }

    public void setActiveIndicatorWidth(int i14) {
        this.f62418C = i14;
        m51151s(getWidth());
    }

    public void setBadge(@NonNull BadgeDrawable badgeDrawable) {
        if (this.f62422G == badgeDrawable) {
            return;
        }
        if (m51143h() && this.f62435p != null) {
            Log.w("NavigationBar", "Multiple badges shouldn't be attached to one item.");
            m51150r(this.f62435p);
        }
        this.f62422G = badgeDrawable;
        ImageView imageView = this.f62435p;
        if (imageView != null) {
            m51149q(imageView);
        }
    }

    public void setCheckable(boolean z14) {
        refreshDrawableState();
    }

    public void setChecked(boolean z14) {
        this.f62438s.setPivotX(r0.getWidth() / 2);
        this.f62438s.setPivotY(r0.getBaseline());
        this.f62437r.setPivotX(r0.getWidth() / 2);
        this.f62437r.setPivotY(r0.getBaseline());
        m51145j(z14 ? 1.0f : 0.0f);
        int i14 = this.f62431l;
        if (i14 != -1) {
            if (i14 == 0) {
                if (z14) {
                    m51139p(getIconOrContainer(), this.f62426g, 49);
                    m51140u(this.f62436q, this.f62427h);
                    this.f62438s.setVisibility(0);
                } else {
                    m51139p(getIconOrContainer(), this.f62426g, 17);
                    m51140u(this.f62436q, 0);
                    this.f62438s.setVisibility(4);
                }
                this.f62437r.setVisibility(4);
            } else if (i14 == 1) {
                m51140u(this.f62436q, this.f62427h);
                if (z14) {
                    m51139p(getIconOrContainer(), (int) (this.f62426g + this.f62428i), 49);
                    m51138o(this.f62438s, 1.0f, 1.0f, 0);
                    TextView textView = this.f62437r;
                    float f14 = this.f62429j;
                    m51138o(textView, f14, f14, 4);
                } else {
                    m51139p(getIconOrContainer(), this.f62426g, 49);
                    TextView textView2 = this.f62438s;
                    float f15 = this.f62430k;
                    m51138o(textView2, f15, f15, 4);
                    m51138o(this.f62437r, 1.0f, 1.0f, 0);
                }
            } else if (i14 == 2) {
                m51139p(getIconOrContainer(), this.f62426g, 17);
                this.f62438s.setVisibility(8);
                this.f62437r.setVisibility(8);
            }
        } else if (this.f62432m) {
            if (z14) {
                m51139p(getIconOrContainer(), this.f62426g, 49);
                m51140u(this.f62436q, this.f62427h);
                this.f62438s.setVisibility(0);
            } else {
                m51139p(getIconOrContainer(), this.f62426g, 17);
                m51140u(this.f62436q, 0);
                this.f62438s.setVisibility(4);
            }
            this.f62437r.setVisibility(4);
        } else {
            m51140u(this.f62436q, this.f62427h);
            if (z14) {
                m51139p(getIconOrContainer(), (int) (this.f62426g + this.f62428i), 49);
                m51138o(this.f62438s, 1.0f, 1.0f, 0);
                TextView textView3 = this.f62437r;
                float f16 = this.f62429j;
                m51138o(textView3, f16, f16, 4);
            } else {
                m51139p(getIconOrContainer(), this.f62426g, 49);
                TextView textView4 = this.f62438s;
                float f17 = this.f62430k;
                m51138o(textView4, f17, f17, 4);
                m51138o(this.f62437r, 1.0f, 1.0f, 0);
            }
        }
        refreshDrawableState();
        setSelected(z14);
    }

    @Override // android.view.View
    public void setEnabled(boolean z14) {
        super.setEnabled(z14);
        this.f62437r.setEnabled(z14);
        this.f62438s.setEnabled(z14);
        this.f62435p.setEnabled(z14);
        if (z14) {
            C46023c1.m144964E0(this, C46066n0.m145344b(getContext(), 1002));
        } else {
            C46023c1.m144964E0(this, null);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.f62442w) {
            return;
        }
        this.f62442w = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = C21209a.m62335r(drawable).mutate();
            this.f62443x = drawable;
            ColorStateList colorStateList = this.f62441v;
            if (colorStateList != null) {
                C21209a.m62332o(drawable, colorStateList);
            }
        }
        this.f62435p.setImageDrawable(drawable);
    }

    public void setIconSize(int i14) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f62435p.getLayoutParams();
        layoutParams.width = i14;
        layoutParams.height = i14;
        this.f62435p.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f62441v = colorStateList;
        if (this.f62440u == null || (drawable = this.f62443x) == null) {
            return;
        }
        C21209a.m62332o(drawable, colorStateList);
        this.f62443x.invalidateSelf();
    }

    public void setItemBackground(int i14) {
        setItemBackground(i14 == 0 ? null : C0149a.getDrawable(getContext(), i14));
    }

    public void setItemPaddingBottom(int i14) {
        if (this.f62427h != i14) {
            this.f62427h = i14;
            m51146k();
        }
    }

    public void setItemPaddingTop(int i14) {
        if (this.f62426g != i14) {
            this.f62426g = i14;
            m51146k();
        }
    }

    public void setItemPosition(int i14) {
        this.f62439t = i14;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f62424e = colorStateList;
        m51147l();
    }

    public void setLabelVisibilityMode(int i14) {
        if (this.f62431l != i14) {
            this.f62431l = i14;
            m51152t();
            m51151s(getWidth());
            m51146k();
        }
    }

    public void setShifting(boolean z14) {
        if (this.f62432m != z14) {
            this.f62432m = z14;
            m51146k();
        }
    }

    public void setTextAppearanceActive(int i14) throws Resources.NotFoundException {
        m51137n(this.f62438s, i14);
        m51141e(this.f62437r.getTextSize(), this.f62438s.getTextSize());
        TextView textView = this.f62438s;
        textView.setTypeface(textView.getTypeface(), 1);
    }

    public void setTextAppearanceInactive(int i14) throws Resources.NotFoundException {
        m51137n(this.f62437r, i14);
        m51141e(this.f62437r.getTextSize(), this.f62438s.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f62437r.setTextColor(colorStateList);
            this.f62438s.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f62437r.setText(charSequence);
        this.f62438s.setText(charSequence);
        C1596g c1596g = this.f62440u;
        if (c1596g == null || TextUtils.isEmpty(c1596g.getContentDescription())) {
            setContentDescription(charSequence);
        }
        C1596g c1596g2 = this.f62440u;
        if (c1596g2 != null && !TextUtils.isEmpty(c1596g2.getTooltipText())) {
            charSequence = this.f62440u.getTooltipText();
        }
        C1699k0.m5742a(this, charSequence);
    }

    /* renamed from: t */
    public final void m51152t() {
        if (m51144i()) {
            this.f62445z = f62415J;
        } else {
            this.f62445z = f62414I;
        }
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.f62425f = drawable;
        m51147l();
    }
}

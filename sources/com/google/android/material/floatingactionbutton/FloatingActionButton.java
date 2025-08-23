package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.C1684d;
import androidx.appcompat.widget.C1692h;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import cm3.C8393a;
import com.google.android.material.C18818R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.C18955a;
import com.google.android.material.internal.C18965c;
import com.google.android.material.internal.C18975m;
import com.google.android.material.internal.C18977o;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.shape.C19006a;
import com.google.android.material.stateful.ExtendableSavedState;
import hl3.C32376h;
import hl3.InterfaceC32379k;
import java.util.List;
import p167d3.C21209a;
import p397l3.C42826i;
import p423m3.C46023c1;
import rl3.C65710b;
import rl3.InterfaceC65709a;
import vl3.C78028c;
import xl3.InterfaceC83223b;
import yl3.InterfaceC85712j;

/* loaded from: classes10.dex */
public class FloatingActionButton extends VisibilityAwareImageButton implements InterfaceC65709a, InterfaceC85712j, CoordinatorLayout.InterfaceC3721b {

    /* renamed from: u */
    public static final int f62152u = C18818R.style.Widget_Design_FloatingActionButton;

    /* renamed from: e */
    public ColorStateList f62153e;

    /* renamed from: f */
    public PorterDuff.Mode f62154f;

    /* renamed from: g */
    public ColorStateList f62155g;

    /* renamed from: h */
    public PorterDuff.Mode f62156h;

    /* renamed from: i */
    public ColorStateList f62157i;

    /* renamed from: j */
    public int f62158j;

    /* renamed from: k */
    public int f62159k;

    /* renamed from: l */
    public int f62160l;

    /* renamed from: m */
    public int f62161m;

    /* renamed from: n */
    public int f62162n;

    /* renamed from: o */
    public boolean f62163o;

    /* renamed from: p */
    public final Rect f62164p;

    /* renamed from: q */
    public final Rect f62165q;

    /* renamed from: r */
    @NonNull
    public final C1692h f62166r;

    /* renamed from: s */
    @NonNull
    public final C65710b f62167s;

    /* renamed from: t */
    public C18955a f62168t;

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean getInsetDodgeRect(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, @NonNull Rect rect) {
            return super.getInsetDodgeRect(coordinatorLayout, floatingActionButton, rect);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: d */
        public /* bridge */ /* synthetic */ boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, View view) {
            return super.onDependentViewChanged(coordinatorLayout, floatingActionButton, view);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: e */
        public /* bridge */ /* synthetic */ boolean onLayoutChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, int i14) {
            return super.onLayoutChild(coordinatorLayout, floatingActionButton, i14);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        public /* bridge */ /* synthetic */ void onAttachedToLayoutParams(@NonNull CoordinatorLayout.C3725f c3725f) {
            super.onAttachedToLayoutParams(c3725f);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$a */
    public class C18951a implements C18955a.j {

        /* renamed from: a */
        public final /* synthetic */ AbstractC18952b f62172a;

        public C18951a(AbstractC18952b abstractC18952b) {
            this.f62172a = abstractC18952b;
        }

        @Override // com.google.android.material.floatingactionbutton.C18955a.j
        /* renamed from: a */
        public void mo50872a() {
            this.f62172a.mo50073a(FloatingActionButton.this);
        }

        @Override // com.google.android.material.floatingactionbutton.C18955a.j
        public void onShown() {
            this.f62172a.mo50074b(FloatingActionButton.this);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$c */
    public class C18953c implements InterfaceC83223b {
        public C18953c() {
        }

        @Override // xl3.InterfaceC83223b
        /* renamed from: a */
        public void mo50873a(int i14, int i15, int i16, int i17) {
            FloatingActionButton.this.f62164p.set(i14, i15, i16, i17);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            floatingActionButton.setPadding(i14 + floatingActionButton.f62161m, i15 + FloatingActionButton.this.f62161m, i16 + FloatingActionButton.this.f62161m, i17 + FloatingActionButton.this.f62161m);
        }

        @Override // xl3.InterfaceC83223b
        /* renamed from: b */
        public void mo50874b(Drawable drawable) {
            if (drawable != null) {
                FloatingActionButton.super.setBackgroundDrawable(drawable);
            }
        }

        @Override // xl3.InterfaceC83223b
        /* renamed from: c */
        public boolean mo50875c() {
            return FloatingActionButton.this.f62163o;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$d */
    public class C18954d<T extends FloatingActionButton> implements C18955a.i {
        public C18954d(@NonNull InterfaceC32379k<T> interfaceC32379k) {
        }

        @Override // com.google.android.material.floatingactionbutton.C18955a.i
        /* renamed from: a */
        public void mo50876a() {
            throw null;
        }

        @Override // com.google.android.material.floatingactionbutton.C18955a.i
        /* renamed from: b */
        public void mo50877b() {
            throw null;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C18954d)) {
                return false;
            }
            ((C18954d) obj).getClass();
            throw null;
        }

        public int hashCode() {
            throw null;
        }
    }

    public FloatingActionButton(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C18818R.attr.floatingActionButtonStyle);
    }

    private C18955a getImpl() {
        if (this.f62168t == null) {
            this.f62168t = m50849h();
        }
        return this.f62168t;
    }

    @Override // rl3.InterfaceC65709a
    /* renamed from: a */
    public boolean mo50845a() {
        return this.f62167s.m205920c();
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().mo50879D(getDrawableState());
    }

    /* renamed from: e */
    public void m50846e(@NonNull Animator.AnimatorListener animatorListener) {
        getImpl().m50920e(animatorListener);
    }

    /* renamed from: f */
    public void m50847f(@NonNull Animator.AnimatorListener animatorListener) {
        getImpl().m50922f(animatorListener);
    }

    /* renamed from: g */
    public void m50848g(@NonNull InterfaceC32379k<? extends FloatingActionButton> interfaceC32379k) {
        getImpl().m50924g(new C18954d(interfaceC32379k));
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f62153e;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f62154f;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC3721b
    @NonNull
    public CoordinatorLayout.AbstractC3722c<FloatingActionButton> getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().mo50889m();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().m50933p();
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().m50935s();
    }

    public Drawable getContentBackground() {
        return getImpl().m50930l();
    }

    public int getCustomSize() {
        return this.f62160l;
    }

    public int getExpandedComponentIdHint() {
        return this.f62167s.m205919b();
    }

    public C32376h getHideMotionSpec() {
        return getImpl().m50932o();
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f62157i;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f62157i;
    }

    @NonNull
    public C19006a getShapeAppearanceModel() {
        return (C19006a) C42826i.m135060g(getImpl().m50936t());
    }

    public C32376h getShowMotionSpec() {
        return getImpl().m50937u();
    }

    public int getSize() {
        return this.f62159k;
    }

    public int getSizeDimension() {
        return m50852k(this.f62159k);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.f62155g;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f62156h;
    }

    public boolean getUseCompatPadding() {
        return this.f62163o;
    }

    @NonNull
    /* renamed from: h */
    public final C18955a m50849h() {
        return new FloatingActionButtonImplLollipop(this, new C18953c());
    }

    @Deprecated
    /* renamed from: i */
    public boolean m50850i(@NonNull Rect rect) {
        if (!C46023c1.m144986S(this)) {
            return false;
        }
        rect.set(0, 0, getWidth(), getHeight());
        m50858q(rect);
        return true;
    }

    /* renamed from: j */
    public void m50851j(@NonNull Rect rect) {
        rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        m50858q(rect);
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().mo50892z();
    }

    /* renamed from: k */
    public final int m50852k(int i14) {
        int i15 = this.f62160l;
        if (i15 != 0) {
            return i15;
        }
        Resources resources = getResources();
        return i14 != -1 ? i14 != 1 ? resources.getDimensionPixelSize(C18818R.dimen.design_fab_size_normal) : resources.getDimensionPixelSize(C18818R.dimen.design_fab_size_mini) : Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? m50852k(1) : m50852k(0);
    }

    /* renamed from: l */
    public void m50853l() {
        m50854m(null);
    }

    /* renamed from: m */
    public void m50854m(AbstractC18952b abstractC18952b) {
        m50855n(abstractC18952b, true);
    }

    /* renamed from: n */
    public void m50855n(AbstractC18952b abstractC18952b, boolean z14) {
        getImpl().m50938v(m50863v(abstractC18952b), z14);
    }

    /* renamed from: o */
    public boolean m50856o() {
        return getImpl().m50939x();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().m50897A();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().m50898C();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i14, int i15) {
        int sizeDimension = getSizeDimension();
        this.f62161m = (sizeDimension - this.f62162n) / 2;
        getImpl().m50921e0();
        int iMin = Math.min(View.resolveSize(sizeDimension, i14), View.resolveSize(sizeDimension, i15));
        Rect rect = this.f62164p;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ExtendableSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ExtendableSavedState extendableSavedState = (ExtendableSavedState) parcelable;
        super.onRestoreInstanceState(extendableSavedState.m16870a());
        this.f62167s.m205921d((Bundle) C42826i.m135060g(extendableSavedState.f62799f.get("expandableWidgetHelper")));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        ExtendableSavedState extendableSavedState = new ExtendableSavedState(parcelableOnSaveInstanceState);
        extendableSavedState.f62799f.put("expandableWidgetHelper", this.f62167s.m205922e());
        return extendableSavedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && m50850i(this.f62165q) && !this.f62165q.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: p */
    public boolean m50857p() {
        return getImpl().m50940y();
    }

    /* renamed from: q */
    public final void m50858q(@NonNull Rect rect) {
        int i14 = rect.left;
        Rect rect2 = this.f62164p;
        rect.left = i14 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    /* renamed from: r */
    public final void m50859r() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f62155g;
        if (colorStateList == null) {
            C21209a.m62320c(drawable);
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f62156h;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(C1684d.m5622e(colorForState, mode));
    }

    /* renamed from: s */
    public void m50860s() {
        m50861t(null);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i14) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i14) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f62153e != colorStateList) {
            this.f62153e = colorStateList;
            getImpl().m50903K(colorStateList);
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f62154f != mode) {
            this.f62154f = mode;
            getImpl().m50904L(mode);
        }
    }

    public void setCompatElevation(float f14) {
        getImpl().m50905M(f14);
    }

    public void setCompatElevationResource(int i14) {
        setCompatElevation(getResources().getDimension(i14));
    }

    public void setCompatHoveredFocusedTranslationZ(float f14) {
        getImpl().m50908P(f14);
    }

    public void setCompatHoveredFocusedTranslationZResource(int i14) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i14));
    }

    public void setCompatPressedTranslationZ(float f14) {
        getImpl().m50912T(f14);
    }

    public void setCompatPressedTranslationZResource(int i14) {
        setCompatPressedTranslationZ(getResources().getDimension(i14));
    }

    public void setCustomSize(int i14) {
        if (i14 < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if (i14 != this.f62160l) {
            this.f62160l = i14;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setElevation(float f14) {
        super.setElevation(f14);
        getImpl().m50923f0(f14);
    }

    public void setEnsureMinTouchTargetSize(boolean z14) {
        if (z14 != getImpl().m50931n()) {
            getImpl().m50906N(z14);
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i14) {
        this.f62167s.m205923f(i14);
    }

    public void setHideMotionSpec(C32376h c32376h) {
        getImpl().m50907O(c32376h);
    }

    public void setHideMotionSpecResource(int i14) {
        setHideMotionSpec(C32376h.m95842c(getContext(), i14));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            getImpl().m50919d0();
            if (this.f62155g != null) {
                m50859r();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i14) {
        this.f62166r.m5688i(i14);
        m50859r();
    }

    public void setMaxImageSize(int i14) {
        this.f62162n = i14;
        getImpl().m50910R(i14);
    }

    public void setRippleColor(int i14) {
        setRippleColor(ColorStateList.valueOf(i14));
    }

    @Override // android.view.View
    public void setScaleX(float f14) {
        super.setScaleX(f14);
        getImpl().m50901H();
    }

    @Override // android.view.View
    public void setScaleY(float f14) {
        super.setScaleY(f14);
        getImpl().m50901H();
    }

    public void setShadowPaddingEnabled(boolean z14) {
        getImpl().m50913V(z14);
    }

    @Override // yl3.InterfaceC85712j
    public void setShapeAppearanceModel(@NonNull C19006a c19006a) {
        getImpl().m50914W(c19006a);
    }

    public void setShowMotionSpec(C32376h c32376h) {
        getImpl().m50915X(c32376h);
    }

    public void setShowMotionSpecResource(int i14) {
        setShowMotionSpec(C32376h.m95842c(getContext(), i14));
    }

    public void setSize(int i14) {
        this.f62160l = 0;
        if (i14 != this.f62159k) {
            this.f62159k = i14;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f62155g != colorStateList) {
            this.f62155g = colorStateList;
            m50859r();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f62156h != mode) {
            this.f62156h = mode;
            m50859r();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f14) {
        super.setTranslationX(f14);
        getImpl().m50902I();
    }

    @Override // android.view.View
    public void setTranslationY(float f14) {
        super.setTranslationY(f14);
        getImpl().m50902I();
    }

    @Override // android.view.View
    public void setTranslationZ(float f14) {
        super.setTranslationZ(f14);
        getImpl().m50902I();
    }

    public void setUseCompatPadding(boolean z14) {
        if (this.f62163o != z14) {
            this.f62163o = z14;
            getImpl().mo50878B();
        }
    }

    @Override // com.google.android.material.internal.VisibilityAwareImageButton, android.widget.ImageView, android.view.View
    public void setVisibility(int i14) {
        super.setVisibility(i14);
    }

    /* renamed from: t */
    public void m50861t(AbstractC18952b abstractC18952b) {
        m50862u(abstractC18952b, true);
    }

    /* renamed from: u */
    public void m50862u(AbstractC18952b abstractC18952b, boolean z14) {
        getImpl().m50918b0(m50863v(abstractC18952b), z14);
    }

    /* renamed from: v */
    public final C18955a.j m50863v(AbstractC18952b abstractC18952b) {
        if (abstractC18952b == null) {
            return null;
        }
        return new C18951a(abstractC18952b);
    }

    public static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.AbstractC3722c<T> {

        /* renamed from: a */
        public Rect f62169a;

        /* renamed from: b */
        public AbstractC18952b f62170b;

        /* renamed from: c */
        public boolean f62171c;

        public BaseBehavior() {
            this.f62171c = true;
        }

        /* renamed from: b */
        private static boolean m50864b(@NonNull View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C3725f) {
                return ((CoordinatorLayout.C3725f) layoutParams).m16185f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean getInsetDodgeRect(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, @NonNull Rect rect) {
            Rect rect2 = floatingActionButton.f62164p;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        /* renamed from: c */
        public final void m50866c(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton) {
            Rect rect = floatingActionButton.f62164p;
            if (rect == null || rect.centerX() <= 0 || rect.centerY() <= 0) {
                return;
            }
            CoordinatorLayout.C3725f c3725f = (CoordinatorLayout.C3725f) floatingActionButton.getLayoutParams();
            int i14 = 0;
            int i15 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) c3725f).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) c3725f).leftMargin ? -rect.left : 0;
            if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) c3725f).bottomMargin) {
                i14 = rect.bottom;
            } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) c3725f).topMargin) {
                i14 = -rect.top;
            }
            if (i14 != 0) {
                C46023c1.m144992Y(floatingActionButton, i14);
            }
            if (i15 != 0) {
                C46023c1.m144991X(floatingActionButton, i15);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m50870g(coordinatorLayout, (AppBarLayout) view, floatingActionButton);
                return false;
            }
            if (!m50864b(view)) {
                return false;
            }
            m50871h(view, floatingActionButton);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean onLayoutChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, int i14) {
            List<View> listM16162l = coordinatorLayout.m16162l(floatingActionButton);
            int size = listM16162l.size();
            for (int i15 = 0; i15 < size; i15++) {
                View view = listM16162l.get(i15);
                if (!(view instanceof AppBarLayout)) {
                    if (m50864b(view) && m50871h(view, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (m50870g(coordinatorLayout, (AppBarLayout) view, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.m16142C(floatingActionButton, i14);
            m50866c(coordinatorLayout, floatingActionButton);
            return true;
        }

        /* renamed from: f */
        public final boolean m50869f(@NonNull View view, @NonNull FloatingActionButton floatingActionButton) {
            return this.f62171c && ((CoordinatorLayout.C3725f) floatingActionButton.getLayoutParams()).m16184e() == view.getId() && floatingActionButton.getUserSetVisibility() == 0;
        }

        /* renamed from: g */
        public final boolean m50870g(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull FloatingActionButton floatingActionButton) {
            if (!m50869f(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f62169a == null) {
                this.f62169a = new Rect();
            }
            Rect rect = this.f62169a;
            C18965c.m51065a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.m50855n(this.f62170b, false);
                return true;
            }
            floatingActionButton.m50862u(this.f62170b, false);
            return true;
        }

        /* renamed from: h */
        public final boolean m50871h(@NonNull View view, @NonNull FloatingActionButton floatingActionButton) {
            if (!m50869f(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C3725f) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.m50855n(this.f62170b, false);
                return true;
            }
            floatingActionButton.m50862u(this.f62170b, false);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        public void onAttachedToLayoutParams(@NonNull CoordinatorLayout.C3725f c3725f) {
            if (c3725f.f21006h == 0) {
                c3725f.f21006h = 80;
            }
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18818R.styleable.FloatingActionButton_Behavior_Layout);
            this.f62171c = typedArrayObtainStyledAttributes.getBoolean(C18818R.styleable.FloatingActionButton_Behavior_Layout_behavior_autoHide, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FloatingActionButton(@NonNull Context context, AttributeSet attributeSet, int i14) throws Resources.NotFoundException {
        int i15 = f62152u;
        super(C8393a.m34298c(context, attributeSet, i14, i15), attributeSet, i14);
        this.f62164p = new Rect();
        this.f62165q = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayM51108i = C18975m.m51108i(context2, attributeSet, C18818R.styleable.FloatingActionButton, i14, i15, new int[0]);
        this.f62153e = C78028c.m245190a(context2, typedArrayM51108i, C18818R.styleable.FloatingActionButton_backgroundTint);
        this.f62154f = C18977o.m51126j(typedArrayM51108i.getInt(C18818R.styleable.FloatingActionButton_backgroundTintMode, -1), null);
        this.f62157i = C78028c.m245190a(context2, typedArrayM51108i, C18818R.styleable.FloatingActionButton_rippleColor);
        this.f62159k = typedArrayM51108i.getInt(C18818R.styleable.FloatingActionButton_fabSize, -1);
        this.f62160l = typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.FloatingActionButton_fabCustomSize, 0);
        this.f62158j = typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.FloatingActionButton_borderWidth, 0);
        float dimension = typedArrayM51108i.getDimension(C18818R.styleable.FloatingActionButton_elevation, 0.0f);
        float dimension2 = typedArrayM51108i.getDimension(C18818R.styleable.FloatingActionButton_hoveredFocusedTranslationZ, 0.0f);
        float dimension3 = typedArrayM51108i.getDimension(C18818R.styleable.FloatingActionButton_pressedTranslationZ, 0.0f);
        this.f62163o = typedArrayM51108i.getBoolean(C18818R.styleable.FloatingActionButton_useCompatPadding, false);
        int dimensionPixelSize = getResources().getDimensionPixelSize(C18818R.dimen.mtrl_fab_min_touch_target);
        setMaxImageSize(typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.FloatingActionButton_maxImageSize, 0));
        C32376h c32376hM95841b = C32376h.m95841b(context2, typedArrayM51108i, C18818R.styleable.FloatingActionButton_showMotionSpec);
        C32376h c32376hM95841b2 = C32376h.m95841b(context2, typedArrayM51108i, C18818R.styleable.FloatingActionButton_hideMotionSpec);
        C19006a c19006aM51365m = C19006a.m51327g(context2, attributeSet, i14, i15, C19006a.f62604m).m51365m();
        boolean z14 = typedArrayM51108i.getBoolean(C18818R.styleable.FloatingActionButton_ensureMinTouchTargetSize, false);
        setEnabled(typedArrayM51108i.getBoolean(C18818R.styleable.FloatingActionButton_android_enabled, true));
        typedArrayM51108i.recycle();
        C1692h c1692h = new C1692h(this);
        this.f62166r = c1692h;
        c1692h.m5686g(attributeSet, i14);
        this.f62167s = new C65710b(this);
        getImpl().m50914W(c19006aM51365m);
        getImpl().mo50891w(this.f62153e, this.f62154f, this.f62157i, this.f62158j);
        getImpl().m50911S(dimensionPixelSize);
        getImpl().m50905M(dimension);
        getImpl().m50908P(dimension2);
        getImpl().m50912T(dimension3);
        getImpl().m50915X(c32376hM95841b);
        getImpl().m50907O(c32376hM95841b2);
        getImpl().m50906N(z14);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f62157i != colorStateList) {
            this.f62157i = colorStateList;
            getImpl().mo50882U(this.f62157i);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$b */
    public static abstract class AbstractC18952b {
        /* renamed from: a */
        public void mo50073a(FloatingActionButton floatingActionButton) {
        }

        /* renamed from: b */
        public void mo50074b(FloatingActionButton floatingActionButton) {
        }
    }
}

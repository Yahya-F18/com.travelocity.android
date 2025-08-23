package com.google.android.material.search;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.C18818R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.C18976n;
import com.google.android.material.shape.MaterialShapeDrawable;
import nl3.C55414a;
import p167d3.C21209a;
import p423m3.C46023c1;
import yl3.C85709g;

/* loaded from: classes10.dex */
public class SearchBar extends Toolbar {

    /* renamed from: p */
    public static final int f62512p = C18818R.style.Widget_Material3_SearchBar;

    /* renamed from: d */
    public final TextView f62513d;

    /* renamed from: e */
    public final boolean f62514e;

    /* renamed from: f */
    public final boolean f62515f;

    /* renamed from: g */
    public final Drawable f62516g;

    /* renamed from: h */
    public final boolean f62517h;

    /* renamed from: i */
    public final boolean f62518i;

    /* renamed from: j */
    public View f62519j;

    /* renamed from: k */
    public Integer f62520k;

    /* renamed from: l */
    public Drawable f62521l;

    /* renamed from: m */
    public int f62522m;

    /* renamed from: n */
    public boolean f62523n;

    /* renamed from: o */
    public MaterialShapeDrawable f62524o;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C18999a();

        /* renamed from: f */
        public String f62525f;

        /* renamed from: com.google.android.material.search.SearchBar$SavedState$a */
        public class C18999a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i14) {
                return new SavedState[i14];
            }
        }

        public SavedState(Parcel parcel) {
            this(parcel, null);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            parcel.writeString(this.f62525f);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f62525f = parcel.readString();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* renamed from: d */
    private Drawable m51232d(Drawable drawable) {
        int iM172601d;
        if (!this.f62517h || drawable == null) {
            return drawable;
        }
        Integer num = this.f62520k;
        if (num != null) {
            iM172601d = num.intValue();
        } else {
            iM172601d = C55414a.m172601d(this, drawable == this.f62516g ? C18818R.attr.colorOnSurfaceVariant : C18818R.attr.colorOnSurface);
        }
        Drawable drawableM62335r = C21209a.m62335r(drawable.mutate());
        C21209a.m62331n(drawableM62335r, iM172601d);
        return drawableM62335r;
    }

    private void setNavigationIconDecorative(boolean z14) {
        ImageButton imageButtonM51112c = C18976n.m51112c(this);
        if (imageButtonM51112c == null) {
            return;
        }
        imageButtonM51112c.setClickable(!z14);
        imageButtonM51112c.setFocusable(!z14);
        Drawable background = imageButtonM51112c.getBackground();
        if (background != null) {
            this.f62521l = background;
        }
        imageButtonM51112c.setBackgroundDrawable(z14 ? null : this.f62521l);
    }

    /* renamed from: a */
    public final int m51233a(int i14, int i15) {
        return i14 == 0 ? i15 : i14;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i14, ViewGroup.LayoutParams layoutParams) {
        if (this.f62514e && this.f62519j == null && !(view instanceof ActionMenuView)) {
            this.f62519j = view;
            view.setAlpha(0.0f);
        }
        super.addView(view, i14, layoutParams);
    }

    /* renamed from: b */
    public final void m51234b() {
        View view = this.f62519j;
        if (view == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
        int i14 = measuredWidth2 + measuredWidth;
        int measuredHeight = this.f62519j.getMeasuredHeight();
        int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
        m51235c(this.f62519j, measuredWidth2, measuredHeight2, i14, measuredHeight2 + measuredHeight);
    }

    /* renamed from: c */
    public final void m51235c(View view, int i14, int i15, int i16, int i17) {
        if (C46023c1.m145044z(this) == 1) {
            view.layout(getMeasuredWidth() - i16, i15, getMeasuredWidth() - i14, i17);
        } else {
            view.layout(i14, i15, i16, i17);
        }
    }

    /* renamed from: e */
    public final void m51236e(int i14, int i15) {
        View view = this.f62519j;
        if (view != null) {
            view.measure(i14, i15);
        }
    }

    /* renamed from: f */
    public final void m51237f() throws Resources.NotFoundException {
        if (this.f62515f && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(C18818R.dimen.m3_searchbar_margin_horizontal);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(C18818R.dimen.m3_searchbar_margin_vertical);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            marginLayoutParams.leftMargin = m51233a(marginLayoutParams.leftMargin, dimensionPixelSize);
            marginLayoutParams.topMargin = m51233a(marginLayoutParams.topMargin, dimensionPixelSize2);
            marginLayoutParams.rightMargin = m51233a(marginLayoutParams.rightMargin, dimensionPixelSize);
            marginLayoutParams.bottomMargin = m51233a(marginLayoutParams.bottomMargin, dimensionPixelSize2);
        }
    }

    /* renamed from: g */
    public final void m51238g() {
        if (getLayoutParams() instanceof AppBarLayout.C18829e) {
            AppBarLayout.C18829e c18829e = (AppBarLayout.C18829e) getLayoutParams();
            if (this.f62523n) {
                if (c18829e.m49833c() == 0) {
                    c18829e.m49837g(53);
                }
            } else if (c18829e.m49833c() == 53) {
                c18829e.m49837g(0);
            }
        }
    }

    public View getCenterView() {
        return this.f62519j;
    }

    public float getCompatElevation() {
        MaterialShapeDrawable materialShapeDrawable = this.f62524o;
        return materialShapeDrawable != null ? materialShapeDrawable.m51314w() : C46023c1.m145034u(this);
    }

    public float getCornerSize() {
        return this.f62524o.m51268J();
    }

    public CharSequence getHint() {
        return this.f62513d.getHint();
    }

    public int getMenuResId() {
        return this.f62522m;
    }

    public int getStrokeColor() {
        return this.f62524o.m51264F().getDefaultColor();
    }

    public float getStrokeWidth() {
        return this.f62524o.m51266H();
    }

    public CharSequence getText() {
        return this.f62513d.getText();
    }

    @NonNull
    public TextView getTextView() {
        return this.f62513d;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void inflateMenu(int i14) {
        super.inflateMenu(i14);
        this.f62522m = i14;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException {
        super.onAttachedToWindow();
        C85709g.m269168f(this, this.f62524o);
        m51237f();
        m51238g();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getCanonicalName());
        CharSequence text = getText();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        accessibilityNodeInfo.setHintText(getHint());
        accessibilityNodeInfo.setShowingHintText(zIsEmpty);
        if (zIsEmpty) {
            text = getHint();
        }
        accessibilityNodeInfo.setText(text);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        super.onLayout(z14, i14, i15, i16, i17);
        m51234b();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onMeasure(int i14, int i15) {
        super.onMeasure(i14, i15);
        m51236e(i14, i15);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m16870a());
        setText(savedState.f62525f);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    @NonNull
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        CharSequence text = getText();
        savedState.f62525f = text == null ? null : text.toString();
        return savedState;
    }

    public void setCenterView(View view) {
        View view2 = this.f62519j;
        if (view2 != null) {
            removeView(view2);
            this.f62519j = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z14) {
        this.f62523n = z14;
        m51238g();
    }

    @Override // android.view.View
    public void setElevation(float f14) {
        super.setElevation(f14);
        MaterialShapeDrawable materialShapeDrawable = this.f62524o;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.m51284a0(f14);
        }
    }

    public void setHint(CharSequence charSequence) {
        this.f62513d.setHint(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(m51232d(drawable));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        if (this.f62518i) {
            return;
        }
        super.setNavigationOnClickListener(onClickListener);
        setNavigationIconDecorative(onClickListener == null);
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z14) {
        throw null;
    }

    public void setStrokeColor(int i14) {
        if (getStrokeColor() != i14) {
            this.f62524o.m51298j0(ColorStateList.valueOf(i14));
        }
    }

    public void setStrokeWidth(float f14) {
        if (getStrokeWidth() != f14) {
            this.f62524o.m51300k0(f14);
        }
    }

    public void setText(CharSequence charSequence) {
        this.f62513d.setText(charSequence);
    }

    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {

        /* renamed from: e */
        public boolean f62526e;

        public ScrollingViewBehavior() {
            this.f62526e = false;
        }

        @Override // com.google.android.material.appbar.AbstractC18841e
        /* renamed from: i */
        public boolean mo49875i() {
            return true;
        }

        /* renamed from: n */
        public final void m51242n(AppBarLayout appBarLayout) throws Resources.NotFoundException {
            appBarLayout.setBackgroundColor(0);
            appBarLayout.setTargetElevation(0.0f);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        public boolean onDependentViewChanged(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) throws Resources.NotFoundException {
            boolean zOnDependentViewChanged = super.onDependentViewChanged(coordinatorLayout, view, view2);
            if (!this.f62526e && (view2 instanceof AppBarLayout)) {
                this.f62526e = true;
                m51242n((AppBarLayout) view2);
            }
            return zOnDependentViewChanged;
        }

        public ScrollingViewBehavior(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f62526e = false;
        }
    }

    public void setHint(int i14) {
        this.f62513d.setHint(i14);
    }

    public void setText(int i14) {
        this.f62513d.setText(i14);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }
}

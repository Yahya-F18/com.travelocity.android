package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.C1594e;
import androidx.appcompat.widget.Toolbar;
import cm3.C8393a;
import com.google.android.material.C18818R;
import com.google.android.material.internal.C18975m;
import com.google.android.material.internal.C18976n;
import com.google.android.material.shape.MaterialShapeDrawable;
import p167d3.C21209a;
import p423m3.C46023c1;
import yl3.C85709g;

/* loaded from: classes10.dex */
public class MaterialToolbar extends Toolbar {

    /* renamed from: i */
    public static final int f61392i = C18818R.style.Widget_MaterialComponents_Toolbar;

    /* renamed from: j */
    public static final ImageView.ScaleType[] f61393j = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: d */
    public Integer f61394d;

    /* renamed from: e */
    public boolean f61395e;

    /* renamed from: f */
    public boolean f61396f;

    /* renamed from: g */
    public ImageView.ScaleType f61397g;

    /* renamed from: h */
    public Boolean f61398h;

    public MaterialToolbar(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C18818R.attr.toolbarStyle);
    }

    /* renamed from: e */
    private Drawable m49864e(Drawable drawable) {
        if (drawable == null || this.f61394d == null) {
            return drawable;
        }
        Drawable drawableM62335r = C21209a.m62335r(drawable.mutate());
        C21209a.m62331n(drawableM62335r, this.f61394d.intValue());
        return drawableM62335r;
    }

    /* renamed from: a */
    public final Pair<Integer, Integer> m49865a(TextView textView, TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i14 = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i15 = 0; i15 < getChildCount(); i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i14 && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i14 && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair<>(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    /* renamed from: b */
    public final void m49866b(Context context) {
        Drawable background = getBackground();
        if (background == null || (background instanceof ColorDrawable)) {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
            materialShapeDrawable.m51285b0(ColorStateList.valueOf(background != null ? ((ColorDrawable) background).getColor() : 0));
            materialShapeDrawable.m51275Q(context);
            materialShapeDrawable.m51284a0(C46023c1.m145034u(this));
            C46023c1.m145029r0(this, materialShapeDrawable);
        }
    }

    /* renamed from: c */
    public final void m49867c(View view, Pair<Integer, Integer> pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i14 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i15 = measuredWidth2 + i14;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i14, 0), Math.max(i15 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i14 += iMax;
            i15 -= iMax;
            view.measure(View.MeasureSpec.makeMeasureSpec(i15 - i14, 1073741824), view.getMeasuredHeightAndState());
        }
        view.layout(i14, view.getTop(), i15, view.getBottom());
    }

    /* renamed from: d */
    public final void m49868d() {
        if (this.f61395e || this.f61396f) {
            TextView textViewM51115f = C18976n.m51115f(this);
            TextView textViewM51113d = C18976n.m51113d(this);
            if (textViewM51115f == null && textViewM51113d == null) {
                return;
            }
            Pair<Integer, Integer> pairM49865a = m49865a(textViewM51115f, textViewM51113d);
            if (this.f61395e && textViewM51115f != null) {
                m49867c(textViewM51115f, pairM49865a);
            }
            if (!this.f61396f || textViewM51113d == null) {
                return;
            }
            m49867c(textViewM51113d, pairM49865a);
        }
    }

    /* renamed from: f */
    public final void m49869f() {
        ImageView imageViewM51111b = C18976n.m51111b(this);
        if (imageViewM51111b != null) {
            Boolean bool = this.f61398h;
            if (bool != null) {
                imageViewM51111b.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f61397g;
            if (scaleType != null) {
                imageViewM51111b.setScaleType(scaleType);
            }
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f61397g;
    }

    public Integer getNavigationIconTint() {
        return this.f61394d;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void inflateMenu(int i14) {
        Menu menu = getMenu();
        boolean z14 = menu instanceof C1594e;
        if (z14) {
            ((C1594e) menu).m5260e0();
        }
        super.inflateMenu(i14);
        if (z14) {
            ((C1594e) menu).m5258d0();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C85709g.m269167e(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        super.onLayout(z14, i14, i15, i16, i17);
        m49868d();
        m49869f();
    }

    @Override // android.view.View
    public void setElevation(float f14) {
        super.setElevation(f14);
        C85709g.m269166d(this, f14);
    }

    public void setLogoAdjustViewBounds(boolean z14) {
        Boolean bool = this.f61398h;
        if (bool == null || bool.booleanValue() != z14) {
            this.f61398h = Boolean.valueOf(z14);
            requestLayout();
        }
    }

    public void setLogoScaleType(@NonNull ImageView.ScaleType scaleType) {
        if (this.f61397g != scaleType) {
            this.f61397g = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(m49864e(drawable));
    }

    public void setNavigationIconTint(int i14) {
        this.f61394d = Integer.valueOf(i14);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z14) {
        if (this.f61396f != z14) {
            this.f61396f = z14;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z14) {
        if (this.f61395e != z14) {
            this.f61395e = z14;
            requestLayout();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialToolbar(@NonNull Context context, AttributeSet attributeSet, int i14) {
        int i15 = f61392i;
        super(C8393a.m34298c(context, attributeSet, i14, i15), attributeSet, i14);
        Context context2 = getContext();
        TypedArray typedArrayM51108i = C18975m.m51108i(context2, attributeSet, C18818R.styleable.MaterialToolbar, i14, i15, new int[0]);
        if (typedArrayM51108i.hasValue(C18818R.styleable.MaterialToolbar_navigationIconTint)) {
            setNavigationIconTint(typedArrayM51108i.getColor(C18818R.styleable.MaterialToolbar_navigationIconTint, -1));
        }
        this.f61395e = typedArrayM51108i.getBoolean(C18818R.styleable.MaterialToolbar_titleCentered, false);
        this.f61396f = typedArrayM51108i.getBoolean(C18818R.styleable.MaterialToolbar_subtitleCentered, false);
        int i16 = typedArrayM51108i.getInt(C18818R.styleable.MaterialToolbar_logoScaleType, -1);
        if (i16 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f61393j;
            if (i16 < scaleTypeArr.length) {
                this.f61397g = scaleTypeArr[i16];
            }
        }
        if (typedArrayM51108i.hasValue(C18818R.styleable.MaterialToolbar_logoAdjustViewBounds)) {
            this.f61398h = Boolean.valueOf(typedArrayM51108i.getBoolean(C18818R.styleable.MaterialToolbar_logoAdjustViewBounds, false));
        }
        typedArrayM51108i.recycle();
        m49866b(context2);
    }
}

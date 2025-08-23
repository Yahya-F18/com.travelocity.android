package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.appcompat.view.menu.C1596g;
import androidx.appcompat.view.menu.InterfaceC1599j;
import androidx.appcompat.widget.C1699k0;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.widget.C3778i;
import com.google.android.material.C18818R;
import p034b3.C5939h;
import p167d3.C21209a;
import p423m3.C46013a;
import p423m3.C46023c1;
import p438n3.C53645j;

/* loaded from: classes10.dex */
public class NavigationMenuItemView extends ForegroundLinearLayout implements InterfaceC1599j.a {

    /* renamed from: I */
    public static final int[] f62286I = {R.attr.state_checked};

    /* renamed from: A */
    public boolean f62287A;

    /* renamed from: B */
    public final CheckedTextView f62288B;

    /* renamed from: C */
    public FrameLayout f62289C;

    /* renamed from: D */
    public C1596g f62290D;

    /* renamed from: E */
    public ColorStateList f62291E;

    /* renamed from: F */
    public boolean f62292F;

    /* renamed from: G */
    public Drawable f62293G;

    /* renamed from: H */
    public final C46013a f62294H;

    /* renamed from: y */
    public int f62295y;

    /* renamed from: z */
    public boolean f62296z;

    /* renamed from: com.google.android.material.internal.NavigationMenuItemView$a */
    public class C18959a extends C46013a {
        public C18959a() {
        }

        @Override // p423m3.C46013a
        public void onInitializeAccessibilityNodeInfo(View view, @NonNull C53645j c53645j) {
            super.onInitializeAccessibilityNodeInfo(view, c53645j);
            c53645j.m168182e0(NavigationMenuItemView.this.f62287A);
        }
    }

    public NavigationMenuItemView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f62289C == null) {
                this.f62289C = (FrameLayout) ((ViewStub) findViewById(C18818R.id.design_menu_item_action_area_stub)).inflate();
            }
            this.f62289C.removeAllViews();
            this.f62289C.addView(view);
        }
    }

    /* renamed from: A */
    public final StateListDrawable m50959A() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(C1533R.attr.colorControlHighlight, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f62286I, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    /* renamed from: B */
    public final boolean m50960B() {
        return this.f62290D.getTitle() == null && this.f62290D.getIcon() == null && this.f62290D.getActionView() != null;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1599j.a
    /* renamed from: c */
    public boolean mo5150c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1599j.a
    /* renamed from: d */
    public void mo5151d(@NonNull C1596g c1596g, int i14) throws Resources.NotFoundException {
        this.f62290D = c1596g;
        if (c1596g.getItemId() > 0) {
            setId(c1596g.getItemId());
        }
        setVisibility(c1596g.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            C46023c1.m145029r0(this, m50959A());
        }
        setCheckable(c1596g.isCheckable());
        setChecked(c1596g.isChecked());
        setEnabled(c1596g.isEnabled());
        setTitle(c1596g.getTitle());
        setIcon(c1596g.getIcon());
        setActionView(c1596g.getActionView());
        setContentDescription(c1596g.getContentDescription());
        C1699k0.m5742a(this, c1596g.getTooltipText());
        m50961z();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1599j.a
    public C1596g getItemData() {
        return this.f62290D;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i14) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i14 + 1);
        C1596g c1596g = this.f62290D;
        if (c1596g != null && c1596g.isCheckable() && this.f62290D.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f62286I);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z14) {
        refreshDrawableState();
        if (this.f62287A != z14) {
            this.f62287A = z14;
            this.f62294H.sendAccessibilityEvent(this.f62288B, 2048);
        }
    }

    public void setChecked(boolean z14) {
        refreshDrawableState();
        this.f62288B.setChecked(z14);
        CheckedTextView checkedTextView = this.f62288B;
        checkedTextView.setTypeface(checkedTextView.getTypeface(), z14 ? 1 : 0);
    }

    public void setHorizontalPadding(int i14) {
        setPadding(i14, getPaddingTop(), i14, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) throws Resources.NotFoundException {
        if (drawable != null) {
            if (this.f62292F) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = C21209a.m62335r(drawable).mutate();
                C21209a.m62332o(drawable, this.f62291E);
            }
            int i14 = this.f62295y;
            drawable.setBounds(0, 0, i14, i14);
        } else if (this.f62296z) {
            if (this.f62293G == null) {
                Drawable drawableM26623e = C5939h.m26623e(getResources(), C18818R.drawable.navigation_empty_icon, getContext().getTheme());
                this.f62293G = drawableM26623e;
                if (drawableM26623e != null) {
                    int i15 = this.f62295y;
                    drawableM26623e.setBounds(0, 0, i15, i15);
                }
            }
            drawable = this.f62293G;
        }
        C3778i.m16633i(this.f62288B, drawable, null, null, null);
    }

    public void setIconPadding(int i14) {
        this.f62288B.setCompoundDrawablePadding(i14);
    }

    public void setIconSize(int i14) {
        this.f62295y = i14;
    }

    public void setIconTintList(ColorStateList colorStateList) throws Resources.NotFoundException {
        this.f62291E = colorStateList;
        this.f62292F = colorStateList != null;
        C1596g c1596g = this.f62290D;
        if (c1596g != null) {
            setIcon(c1596g.getIcon());
        }
    }

    public void setMaxLines(int i14) {
        this.f62288B.setMaxLines(i14);
    }

    public void setNeedsEmptyIcon(boolean z14) {
        this.f62296z = z14;
    }

    public void setTextAppearance(int i14) {
        C3778i.m16639o(this.f62288B, i14);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f62288B.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f62288B.setText(charSequence);
    }

    /* renamed from: z */
    public final void m50961z() {
        if (m50960B()) {
            this.f62288B.setVisibility(8);
            FrameLayout frameLayout = this.f62289C;
            if (frameLayout != null) {
                LinearLayoutCompat.C1642a c1642a = (LinearLayoutCompat.C1642a) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) c1642a).width = -1;
                this.f62289C.setLayoutParams(c1642a);
                return;
            }
            return;
        }
        this.f62288B.setVisibility(0);
        FrameLayout frameLayout2 = this.f62289C;
        if (frameLayout2 != null) {
            LinearLayoutCompat.C1642a c1642a2 = (LinearLayoutCompat.C1642a) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) c1642a2).width = -2;
            this.f62289C.setLayoutParams(c1642a2);
        }
    }

    public NavigationMenuItemView(@NonNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        C18959a c18959a = new C18959a();
        this.f62294H = c18959a;
        setOrientation(0);
        LayoutInflater.from(context).inflate(C18818R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(C18818R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(C18818R.id.design_menu_item_text);
        this.f62288B = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        C46023c1.m145021n0(checkedTextView, c18959a);
    }
}

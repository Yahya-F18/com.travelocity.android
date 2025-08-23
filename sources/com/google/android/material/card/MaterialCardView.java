package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import cm3.C8393a;
import com.google.android.material.C18818R;
import com.google.android.material.internal.C18975m;
import com.google.android.material.shape.C19006a;
import p273h.C31123a;
import yl3.C85709g;
import yl3.InterfaceC85712j;

/* loaded from: classes10.dex */
public class MaterialCardView extends CardView implements Checkable, InterfaceC85712j {
    private static final String ACCESSIBILITY_CLASS_NAME = "androidx.cardview.widget.CardView";
    public static final int CHECKED_ICON_GRAVITY_BOTTOM_END = 8388693;
    public static final int CHECKED_ICON_GRAVITY_BOTTOM_START = 8388691;
    public static final int CHECKED_ICON_GRAVITY_TOP_END = 8388661;
    public static final int CHECKED_ICON_GRAVITY_TOP_START = 8388659;
    private static final String LOG_TAG = "MaterialCardView";

    @NonNull
    private final MaterialCardViewHelper cardViewHelper;
    private boolean checked;
    private boolean dragged;
    private boolean isParentCardViewDoneInitializing;
    private InterfaceC18884a onCheckedChangeListener;
    private static final int[] CHECKABLE_STATE_SET = {R.attr.state_checkable};
    private static final int[] CHECKED_STATE_SET = {R.attr.state_checked};
    private static final int[] DRAGGED_STATE_SET = {C18818R.attr.state_dragged};
    private static final int DEF_STYLE_RES = C18818R.style.Widget_MaterialComponents_CardView;

    /* renamed from: com.google.android.material.card.MaterialCardView$a */
    public interface InterfaceC18884a {
    }

    public MaterialCardView(Context context) {
        this(context, null);
    }

    private void forceRippleRedrawIfNeeded() {
        this.cardViewHelper.m50315k();
    }

    @NonNull
    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.cardViewHelper.m50317l().getBounds());
        return rectF;
    }

    @Override // androidx.cardview.widget.CardView
    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return this.cardViewHelper.m50318m();
    }

    @NonNull
    public ColorStateList getCardForegroundColor() {
        return this.cardViewHelper.m50319n();
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.cardViewHelper.m50320o();
    }

    public int getCheckedIconGravity() {
        return this.cardViewHelper.m50321p();
    }

    public int getCheckedIconMargin() {
        return this.cardViewHelper.m50322q();
    }

    public int getCheckedIconSize() {
        return this.cardViewHelper.m50323r();
    }

    public ColorStateList getCheckedIconTint() {
        return this.cardViewHelper.m50324s();
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.cardViewHelper.m50272C().bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.cardViewHelper.m50272C().left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.cardViewHelper.m50272C().right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.cardViewHelper.m50272C().top;
    }

    public float getProgress() {
        return this.cardViewHelper.m50328w();
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.cardViewHelper.m50326u();
    }

    public ColorStateList getRippleColor() {
        return this.cardViewHelper.m50329x();
    }

    @NonNull
    public C19006a getShapeAppearanceModel() {
        return this.cardViewHelper.m50330y();
    }

    @Deprecated
    public int getStrokeColor() {
        return this.cardViewHelper.m50331z();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.cardViewHelper.m50270A();
    }

    public int getStrokeWidth() {
        return this.cardViewHelper.m50271B();
    }

    public boolean isCheckable() {
        MaterialCardViewHelper materialCardViewHelper = this.cardViewHelper;
        return materialCardViewHelper != null && materialCardViewHelper.m50275F();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.checked;
    }

    public boolean isDragged() {
        return this.dragged;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C85709g.m269168f(this, this.cardViewHelper.m50317l());
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i14) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i14 + 3);
        if (isCheckable()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, CHECKABLE_STATE_SET);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, CHECKED_STATE_SET);
        }
        if (isDragged()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, DRAGGED_STATE_SET);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(ACCESSIBILITY_CLASS_NAME);
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(ACCESSIBILITY_CLASS_NAME);
        accessibilityNodeInfo.setCheckable(isCheckable());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i14, int i15) {
        super.onMeasure(i14, i15);
        this.cardViewHelper.m50279J(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setAncestorContentPadding(int i14, int i15, int i16, int i17) {
        super.setContentPadding(i14, i15, i16, i17);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.isParentCardViewDoneInitializing) {
            if (!this.cardViewHelper.m50274E()) {
                Log.i(LOG_TAG, "Setting a custom background is not supported.");
                this.cardViewHelper.m50280K(true);
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i14) {
        this.cardViewHelper.m50281L(ColorStateList.valueOf(i14));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f14) {
        super.setCardElevation(f14);
        this.cardViewHelper.m50308g0();
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        this.cardViewHelper.m50282M(colorStateList);
    }

    public void setCheckable(boolean z14) {
        this.cardViewHelper.m50283N(z14);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z14) {
        if (this.checked != z14) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.cardViewHelper.m50286Q(drawable);
    }

    public void setCheckedIconGravity(int i14) {
        if (this.cardViewHelper.m50321p() != i14) {
            this.cardViewHelper.m50287R(i14);
        }
    }

    public void setCheckedIconMargin(int i14) {
        this.cardViewHelper.m50288S(i14);
    }

    public void setCheckedIconMarginResource(int i14) {
        if (i14 != -1) {
            this.cardViewHelper.m50288S(getResources().getDimensionPixelSize(i14));
        }
    }

    public void setCheckedIconResource(int i14) {
        this.cardViewHelper.m50286Q(C31123a.m92802b(getContext(), i14));
    }

    public void setCheckedIconSize(int i14) {
        this.cardViewHelper.m50289T(i14);
    }

    public void setCheckedIconSizeResource(int i14) {
        if (i14 != 0) {
            this.cardViewHelper.m50289T(getResources().getDimensionPixelSize(i14));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        this.cardViewHelper.m50290U(colorStateList);
    }

    @Override // android.view.View
    public void setClickable(boolean z14) {
        super.setClickable(z14);
        MaterialCardViewHelper materialCardViewHelper = this.cardViewHelper;
        if (materialCardViewHelper != null) {
            materialCardViewHelper.m50304e0();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setContentPadding(int i14, int i15, int i16, int i17) {
        this.cardViewHelper.m50298b0(i14, i15, i16, i17);
    }

    public void setDragged(boolean z14) {
        if (this.dragged != z14) {
            this.dragged = z14;
            refreshDrawableState();
            forceRippleRedrawIfNeeded();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f14) {
        super.setMaxCardElevation(f14);
        this.cardViewHelper.m50312i0();
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z14) {
        super.setPreventCornerOverlap(z14);
        this.cardViewHelper.m50312i0();
        this.cardViewHelper.m50306f0();
    }

    public void setProgress(float f14) {
        this.cardViewHelper.m50292W(f14);
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f14) {
        super.setRadius(f14);
        this.cardViewHelper.m50291V(f14);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        this.cardViewHelper.m50293X(colorStateList);
    }

    public void setRippleColorResource(int i14) {
        this.cardViewHelper.m50293X(C31123a.m92801a(getContext(), i14));
    }

    @Override // yl3.InterfaceC85712j
    public void setShapeAppearanceModel(@NonNull C19006a c19006a) {
        setClipToOutline(c19006a.m51341u(getBoundsAsRectF()));
        this.cardViewHelper.m50294Y(c19006a);
    }

    public void setStrokeColor(int i14) {
        setStrokeColor(ColorStateList.valueOf(i14));
    }

    public void setStrokeWidth(int i14) {
        this.cardViewHelper.m50296a0(i14);
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z14) {
        super.setUseCompatPadding(z14);
        this.cardViewHelper.m50312i0();
        this.cardViewHelper.m50306f0();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (isCheckable() && isEnabled()) {
            this.checked = !this.checked;
            refreshDrawableState();
            forceRippleRedrawIfNeeded();
            this.cardViewHelper.m50285P(this.checked, true);
        }
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C18818R.attr.materialCardViewStyle);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.cardViewHelper.m50281L(colorStateList);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.cardViewHelper.m50295Z(colorStateList);
        invalidate();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialCardView(Context context, AttributeSet attributeSet, int i14) {
        int i15 = DEF_STYLE_RES;
        super(C8393a.m34298c(context, attributeSet, i14, i15), attributeSet, i14);
        this.checked = false;
        this.dragged = false;
        this.isParentCardViewDoneInitializing = true;
        TypedArray typedArrayM51108i = C18975m.m51108i(getContext(), attributeSet, C18818R.styleable.MaterialCardView, i14, i15, new int[0]);
        MaterialCardViewHelper materialCardViewHelper = new MaterialCardViewHelper(this, attributeSet, i14, i15);
        this.cardViewHelper = materialCardViewHelper;
        materialCardViewHelper.m50281L(super.getCardBackgroundColor());
        materialCardViewHelper.m50298b0(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        materialCardViewHelper.m50278I(typedArrayM51108i);
        typedArrayM51108i.recycle();
    }

    public void setOnCheckedChangeListener(InterfaceC18884a interfaceC18884a) {
    }
}

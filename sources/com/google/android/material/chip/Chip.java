package com.google.android.material.chip;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.customview.widget.AbstractC3856a;
import cm3.C8393a;
import com.google.android.material.C18818R;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipDrawable;
import com.google.android.material.internal.C18975m;
import com.google.android.material.internal.C18977o;
import com.google.android.material.internal.InterfaceC18969g;
import com.google.android.material.shape.C19006a;
import hl3.C32376h;
import java.util.List;
import p423m3.C46023c1;
import p438n3.C53645j;
import vl3.AbstractC78031f;
import vl3.C78029d;
import wl3.C80033a;
import yl3.C85709g;
import yl3.InterfaceC85712j;

/* loaded from: classes10.dex */
public class Chip extends AppCompatCheckBox implements ChipDrawable.InterfaceC18900a, InterfaceC85712j, Checkable {

    /* renamed from: h */
    public ChipDrawable f61830h;

    /* renamed from: i */
    public InsetDrawable f61831i;

    /* renamed from: j */
    public RippleDrawable f61832j;

    /* renamed from: k */
    public View.OnClickListener f61833k;

    /* renamed from: l */
    public CompoundButton.OnCheckedChangeListener f61834l;

    /* renamed from: m */
    public boolean f61835m;

    /* renamed from: n */
    public boolean f61836n;

    /* renamed from: o */
    public boolean f61837o;

    /* renamed from: p */
    public boolean f61838p;

    /* renamed from: q */
    public boolean f61839q;

    /* renamed from: r */
    public int f61840r;

    /* renamed from: s */
    public int f61841s;

    /* renamed from: t */
    public CharSequence f61842t;

    /* renamed from: u */
    @NonNull
    public final C18899c f61843u;

    /* renamed from: v */
    public boolean f61844v;

    /* renamed from: w */
    public final Rect f61845w;

    /* renamed from: x */
    public final RectF f61846x;

    /* renamed from: y */
    public final AbstractC78031f f61847y;

    /* renamed from: z */
    public static final int f61829z = C18818R.style.Widget_MaterialComponents_Chip_Action;

    /* renamed from: A */
    public static final Rect f61826A = new Rect();

    /* renamed from: B */
    public static final int[] f61827B = {R.attr.state_selected};

    /* renamed from: C */
    public static final int[] f61828C = {R.attr.state_checkable};

    /* renamed from: com.google.android.material.chip.Chip$b */
    public class C18898b extends ViewOutlineProvider {
        public C18898b() {
        }

        @Override // android.view.ViewOutlineProvider
        @TargetApi(21)
        public void getOutline(View view, @NonNull Outline outline) {
            if (Chip.this.f61830h != null) {
                Chip.this.f61830h.getOutline(outline);
            } else {
                outline.setAlpha(0.0f);
            }
        }
    }

    /* renamed from: com.google.android.material.chip.Chip$c */
    public class C18899c extends AbstractC3856a {
        public C18899c(Chip chip) {
            super(chip);
        }

        @Override // androidx.customview.widget.AbstractC3856a
        public int getVirtualViewAt(float f14, float f15) {
            return (Chip.this.m50444n() && Chip.this.getCloseIconTouchBounds().contains(f14, f15)) ? 1 : 0;
        }

        @Override // androidx.customview.widget.AbstractC3856a
        public void getVisibleVirtualViews(@NonNull List<Integer> list) {
            list.add(0);
            if (Chip.this.m50444n() && Chip.this.m50449s() && Chip.this.f61833k != null) {
                list.add(1);
            }
        }

        @Override // androidx.customview.widget.AbstractC3856a
        public boolean onPerformActionForVirtualView(int i14, int i15, Bundle bundle) {
            if (i15 != 16) {
                return false;
            }
            if (i14 == 0) {
                return Chip.this.performClick();
            }
            if (i14 == 1) {
                return Chip.this.m50450t();
            }
            return false;
        }

        @Override // androidx.customview.widget.AbstractC3856a
        public void onPopulateNodeForHost(@NonNull C53645j c53645j) {
            c53645j.m168182e0(Chip.this.m50448r());
            c53645j.m168187h0(Chip.this.isClickable());
            c53645j.m168186g0(Chip.this.getAccessibilityClassName());
            c53645j.m168155N0(Chip.this.getText());
        }

        @Override // androidx.customview.widget.AbstractC3856a
        public void onPopulateNodeForVirtualView(int i14, @NonNull C53645j c53645j) {
            if (i14 != 1) {
                c53645j.m168193k0("");
                c53645j.m168178c0(Chip.f61826A);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                c53645j.m168193k0(closeIconContentDescription);
            } else {
                CharSequence text = Chip.this.getText();
                c53645j.m168193k0(Chip.this.getContext().getString(C18818R.string.mtrl_chip_close_icon_content_description, TextUtils.isEmpty(text) ? "" : text).trim());
            }
            c53645j.m168178c0(Chip.this.getCloseIconTouchBoundsInt());
            c53645j.m168175b(C53645j.a.f214885i);
            c53645j.m168201o0(Chip.this.isEnabled());
        }

        @Override // androidx.customview.widget.AbstractC3856a
        public void onVirtualViewKeyboardFocusChanged(int i14, boolean z14) {
            if (i14 == 1) {
                Chip.this.f61838p = z14;
                Chip.this.refreshDrawableState();
            }
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C18818R.attr.chipStyle);
    }

    /* renamed from: b */
    public static /* synthetic */ void m50428b(Chip chip, CompoundButton compoundButton, boolean z14) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.f61834l;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z14);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public RectF getCloseIconTouchBounds() {
        this.f61846x.setEmpty();
        if (m50444n() && this.f61833k != null) {
            this.f61830h.m50543c1(this.f61846x);
        }
        return this.f61846x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.f61845w.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.f61845w;
    }

    private C78029d getTextAppearance() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50563m1();
        }
        return null;
    }

    private void setCloseIconHovered(boolean z14) {
        if (this.f61837o != z14) {
            this.f61837o = z14;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z14) {
        if (this.f61836n != z14) {
            this.f61836n = z14;
            refreshDrawableState();
        }
    }

    /* renamed from: A */
    public final void m50436A() {
        ChipDrawable chipDrawable;
        if (TextUtils.isEmpty(getText()) || (chipDrawable = this.f61830h) == null) {
            return;
        }
        int iM50503N0 = (int) (chipDrawable.m50503N0() + this.f61830h.m50565n1() + this.f61830h.m50584u0());
        int iM50518S0 = (int) (this.f61830h.m50518S0() + this.f61830h.m50568o1() + this.f61830h.m50573q0());
        if (this.f61831i != null) {
            Rect rect = new Rect();
            this.f61831i.getPadding(rect);
            iM50518S0 += rect.left;
            iM50503N0 += rect.right;
        }
        C46023c1.m144962D0(this, iM50518S0, getPaddingTop(), iM50503N0, getPaddingBottom());
    }

    /* renamed from: B */
    public final void m50437B() {
        TextPaint paint = getPaint();
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            paint.drawableState = chipDrawable.getState();
        }
        C78029d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.m245213n(getContext(), paint, this.f61847y);
        }
    }

    /* renamed from: C */
    public final void m50438C(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        }
    }

    @Override // com.google.android.material.chip.ChipDrawable.InterfaceC18900a
    /* renamed from: a */
    public void mo50439a() {
        m50442l(this.f61841s);
        requestLayout();
        invalidateOutline();
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(@NonNull MotionEvent motionEvent) {
        return !this.f61844v ? super.dispatchHoverEvent(motionEvent) : this.f61843u.dispatchHoverEvent(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f61844v) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (!this.f61843u.dispatchKeyEvent(keyEvent) || this.f61843u.getKeyboardFocusedVirtualViewId() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        ChipDrawable chipDrawable = this.f61830h;
        if ((chipDrawable == null || !chipDrawable.m50582t1()) ? false : this.f61830h.m50572p2(m50441k())) {
            invalidate();
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    @NonNull
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f61842t)) {
            return this.f61842t;
        }
        if (!m50448r()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        ViewParent parent = getParent();
        return ((parent instanceof ChipGroup) && ((ChipGroup) parent).m50601f()) ? "android.widget.RadioButton" : "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f61831i;
        return insetDrawable == null ? this.f61830h : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50491J0();
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50494K0();
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50497L0();
        }
        return null;
    }

    public float getChipCornerRadius() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return Math.max(0.0f, chipDrawable.m50500M0());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f61830h;
    }

    public float getChipEndPadding() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50503N0();
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50506O0();
        }
        return null;
    }

    public float getChipIconSize() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50509P0();
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50512Q0();
        }
        return null;
    }

    public float getChipMinHeight() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50515R0();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50518S0();
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50521T0();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50524U0();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50527V0();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50530W0();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50533X0();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50535Y0();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50537Z0();
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50541b1();
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50549f1();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(@NonNull Rect rect) {
        if (this.f61844v && (this.f61843u.getKeyboardFocusedVirtualViewId() == 1 || this.f61843u.getAccessibilityFocusedVirtualViewId() == 1)) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public C32376h getHideMotionSpec() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50551g1();
        }
        return null;
    }

    public float getIconEndPadding() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50553h1();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50555i1();
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50557j1();
        }
        return null;
    }

    @NonNull
    public C19006a getShapeAppearanceModel() {
        return this.f61830h.m51263E();
    }

    public C32376h getShowMotionSpec() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50559k1();
        }
        return null;
    }

    public float getTextEndPadding() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50565n1();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            return chipDrawable.m50568o1();
        }
        return 0.0f;
    }

    /* renamed from: j */
    public final void m50440j(@NonNull ChipDrawable chipDrawable) {
        chipDrawable.m50583t2(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    @NonNull
    /* renamed from: k */
    public final int[] m50441k() {
        ?? IsEnabled = isEnabled();
        int i14 = IsEnabled;
        if (this.f61838p) {
            i14 = IsEnabled + 1;
        }
        int i15 = i14;
        if (this.f61837o) {
            i15 = i14 + 1;
        }
        int i16 = i15;
        if (this.f61836n) {
            i16 = i15 + 1;
        }
        int i17 = i16;
        if (isChecked()) {
            i17 = i16 + 1;
        }
        int[] iArr = new int[i17];
        int i18 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i18 = 1;
        }
        if (this.f61838p) {
            iArr[i18] = 16842908;
            i18++;
        }
        if (this.f61837o) {
            iArr[i18] = 16843623;
            i18++;
        }
        if (this.f61836n) {
            iArr[i18] = 16842919;
            i18++;
        }
        if (isChecked()) {
            iArr[i18] = 16842913;
        }
        return iArr;
    }

    /* renamed from: l */
    public boolean m50442l(int i14) {
        this.f61841s = i14;
        if (!m50452v()) {
            if (this.f61831i != null) {
                m50451u();
            } else {
                m50455y();
            }
            return false;
        }
        int iMax = Math.max(0, i14 - this.f61830h.getIntrinsicHeight());
        int iMax2 = Math.max(0, i14 - this.f61830h.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            if (this.f61831i != null) {
                m50451u();
            } else {
                m50455y();
            }
            return false;
        }
        int i15 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i16 = iMax > 0 ? iMax / 2 : 0;
        if (this.f61831i != null) {
            Rect rect = new Rect();
            this.f61831i.getPadding(rect);
            if (rect.top == i16 && rect.bottom == i16 && rect.left == i15 && rect.right == i15) {
                m50455y();
                return true;
            }
        }
        if (getMinHeight() != i14) {
            setMinHeight(i14);
        }
        if (getMinWidth() != i14) {
            setMinWidth(i14);
        }
        m50447q(i15, i16, i15, i16);
        m50455y();
        return true;
    }

    /* renamed from: m */
    public final void m50443m() {
        if (getBackgroundDrawable() == this.f61831i && this.f61830h.getCallback() == null) {
            this.f61830h.setCallback(this.f61831i);
        }
    }

    /* renamed from: n */
    public final boolean m50444n() {
        ChipDrawable chipDrawable = this.f61830h;
        return (chipDrawable == null || chipDrawable.m50527V0() == null) ? false : true;
    }

    /* renamed from: o */
    public final void m50445o(Context context, AttributeSet attributeSet, int i14) {
        TypedArray typedArrayM51108i = C18975m.m51108i(context, attributeSet, C18818R.styleable.Chip, i14, f61829z, new int[0]);
        this.f61839q = typedArrayM51108i.getBoolean(C18818R.styleable.Chip_ensureMinTouchTargetSize, false);
        this.f61841s = (int) Math.ceil(typedArrayM51108i.getDimension(C18818R.styleable.Chip_chipMinTouchTargetSize, (float) Math.ceil(C18977o.m51119c(getContext(), 48))));
        typedArrayM51108i.recycle();
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C85709g.m269168f(this, this.f61830h);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i14) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i14 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f61827B);
        }
        if (m50448r()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f61828C);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z14, int i14, Rect rect) {
        super.onFocusChanged(z14, i14, rect);
        if (this.f61844v) {
            this.f61843u.onFocusChanged(z14, i14, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(@NonNull MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(m50448r());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            C53645j.m168124W0(accessibilityNodeInfo).m168191j0(C53645j.f.m168253a(chipGroup.m50958b(this), 1, chipGroup.mo50598c() ? chipGroup.m50599d(this) : -1, 1, false, isChecked()));
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @TargetApi(24)
    public PointerIcon onResolvePointerIcon(@NonNull MotionEvent motionEvent, int i14) {
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            return PointerIcon.getSystemIcon(getContext(), 1002);
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    @TargetApi(17)
    public void onRtlPropertiesChanged(int i14) {
        super.onRtlPropertiesChanged(i14);
        if (this.f61840r != i14) {
            this.f61840r = i14;
            m50436A();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r0 != 3) goto L22;
     */
    @Override // android.widget.TextView, android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(@androidx.annotation.NonNull android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L3a
            if (r0 == r2) goto L2c
            r4 = 2
            if (r0 == r4) goto L21
            r1 = 3
            if (r0 == r1) goto L35
            goto L40
        L21:
            boolean r0 = r5.f61836n
            if (r0 == 0) goto L40
            if (r1 != 0) goto L2a
            r5.setCloseIconPressed(r3)
        L2a:
            r0 = r2
            goto L41
        L2c:
            boolean r0 = r5.f61836n
            if (r0 == 0) goto L35
            r5.m50450t()
            r0 = r2
            goto L36
        L35:
            r0 = r3
        L36:
            r5.setCloseIconPressed(r3)
            goto L41
        L3a:
            if (r1 == 0) goto L40
            r5.setCloseIconPressed(r2)
            goto L2a
        L40:
            r0 = r3
        L41:
            if (r0 != 0) goto L4b
            boolean r5 = super.onTouchEvent(r6)
            if (r5 == 0) goto L4a
            goto L4b
        L4a:
            return r3
        L4b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: p */
    public final void m50446p() {
        setOutlineProvider(new C18898b());
    }

    /* renamed from: q */
    public final void m50447q(int i14, int i15, int i16, int i17) {
        this.f61831i = new InsetDrawable((Drawable) this.f61830h, i14, i15, i16, i17);
    }

    /* renamed from: r */
    public boolean m50448r() {
        ChipDrawable chipDrawable = this.f61830h;
        return chipDrawable != null && chipDrawable.m50579s1();
    }

    /* renamed from: s */
    public boolean m50449s() {
        ChipDrawable chipDrawable = this.f61830h;
        return chipDrawable != null && chipDrawable.m50585u1();
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f61842t = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f61832j) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i14) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f61832j) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i14) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50468B1(z14);
        }
    }

    public void setCheckableResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50471C1(i14);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable == null) {
            this.f61835m = z14;
        } else if (chipDrawable.m50579s1()) {
            super.setChecked(z14);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50474D1(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z14) {
        setCheckedIconVisible(z14);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i14) {
        setCheckedIconVisible(i14);
    }

    public void setCheckedIconResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50477E1(i14);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50480F1(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50483G1(i14);
        }
    }

    public void setCheckedIconVisible(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50486H1(i14);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50492J1(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50495K1(i14);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50498L1(f14);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50501M1(i14);
        }
    }

    public void setChipDrawable(@NonNull ChipDrawable chipDrawable) {
        ChipDrawable chipDrawable2 = this.f61830h;
        if (chipDrawable2 != chipDrawable) {
            m50453w(chipDrawable2);
            this.f61830h = chipDrawable;
            chipDrawable.m50478E2(false);
            m50440j(this.f61830h);
            m50442l(this.f61841s);
        }
    }

    public void setChipEndPadding(float f14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50504N1(f14);
        }
    }

    public void setChipEndPaddingResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50507O1(i14);
        }
    }

    public void setChipIcon(Drawable drawable) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50510P1(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z14) {
        setChipIconVisible(z14);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i14) {
        setChipIconVisible(i14);
    }

    public void setChipIconResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50513Q1(i14);
        }
    }

    public void setChipIconSize(float f14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50516R1(f14);
        }
    }

    public void setChipIconSizeResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50519S1(i14);
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50522T1(colorStateList);
        }
    }

    public void setChipIconTintResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50525U1(i14);
        }
    }

    public void setChipIconVisible(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50528V1(i14);
        }
    }

    public void setChipMinHeight(float f14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50534X1(f14);
        }
    }

    public void setChipMinHeightResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50536Y1(i14);
        }
    }

    public void setChipStartPadding(float f14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50538Z1(f14);
        }
    }

    public void setChipStartPaddingResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50540a2(i14);
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50542b2(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50544c2(i14);
        }
    }

    public void setChipStrokeWidth(float f14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50546d2(f14);
        }
    }

    public void setChipStrokeWidthResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50548e2(i14);
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i14) {
        setText(getResources().getString(i14));
    }

    public void setCloseIcon(Drawable drawable) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50552g2(drawable);
        }
        m50454x();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50554h2(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z14) {
        setCloseIconVisible(z14);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i14) {
        setCloseIconVisible(i14);
    }

    public void setCloseIconEndPadding(float f14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50556i2(f14);
        }
    }

    public void setCloseIconEndPaddingResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50558j2(i14);
        }
    }

    public void setCloseIconResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50560k2(i14);
        }
        m50454x();
    }

    public void setCloseIconSize(float f14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50562l2(f14);
        }
    }

    public void setCloseIconSizeResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50564m2(i14);
        }
    }

    public void setCloseIconStartPadding(float f14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50566n2(f14);
        }
    }

    public void setCloseIconStartPaddingResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50569o2(i14);
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50575q2(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50577r2(i14);
        }
    }

    public void setCloseIconVisible(int i14) {
        setCloseIconVisible(getResources().getBoolean(i14));
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i14, int i15, int i16, int i17) {
        if (i14 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i16 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i14, i15, i16, i17);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i14, int i15, int i16, int i17) {
        if (i14 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i16 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i14, i15, i16, i17);
    }

    @Override // android.view.View
    public void setElevation(float f14) {
        super.setElevation(f14);
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m51284a0(f14);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f61830h == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50586u2(truncateAt);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z14) {
        this.f61839q = z14;
        m50442l(this.f61841s);
    }

    @Override // android.widget.TextView
    public void setGravity(int i14) {
        if (i14 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i14);
        }
    }

    public void setHideMotionSpec(C32376h c32376h) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50588v2(c32376h);
        }
    }

    public void setHideMotionSpecResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50590w2(i14);
        }
    }

    public void setIconEndPadding(float f14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50592x2(f14);
        }
    }

    public void setIconEndPaddingResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50595y2(i14);
        }
    }

    public void setIconStartPadding(float f14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50597z2(f14);
        }
    }

    public void setIconStartPaddingResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50466A2(i14);
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i14) {
        if (this.f61830h == null) {
            return;
        }
        super.setLayoutDirection(i14);
    }

    @Override // android.widget.TextView
    public void setLines(int i14) {
        if (i14 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i14);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i14) {
        if (i14 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i14);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i14) {
        super.setMaxWidth(i14);
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50469B2(i14);
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i14) {
        if (i14 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i14);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f61834l = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f61833k = onClickListener;
        m50454x();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50472C2(colorStateList);
        }
        if (this.f61830h.m50574q1()) {
            return;
        }
        m50456z();
    }

    public void setRippleColorResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50475D2(i14);
            if (this.f61830h.m50574q1()) {
                return;
            }
            m50456z();
        }
    }

    @Override // yl3.InterfaceC85712j
    public void setShapeAppearanceModel(@NonNull C19006a c19006a) {
        this.f61830h.setShapeAppearanceModel(c19006a);
    }

    public void setShowMotionSpec(C32376h c32376h) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50481F2(c32376h);
        }
    }

    public void setShowMotionSpecResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50484G2(i14);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z14) {
        if (!z14) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z14);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(chipDrawable.m50514Q2() ? null : charSequence, bufferType);
        ChipDrawable chipDrawable2 = this.f61830h;
        if (chipDrawable2 != null) {
            chipDrawable2.m50487H2(charSequence);
        }
    }

    public void setTextAppearance(C78029d c78029d) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50490I2(c78029d);
        }
        m50437B();
    }

    public void setTextAppearanceResource(int i14) {
        setTextAppearance(getContext(), i14);
    }

    public void setTextEndPadding(float f14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50496K2(f14);
        }
    }

    public void setTextEndPaddingResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50499L2(i14);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i14, float f14) {
        super.setTextSize(i14, f14);
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50502M2(TypedValue.applyDimension(i14, f14, getResources().getDisplayMetrics()));
        }
        m50437B();
    }

    public void setTextStartPadding(float f14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50505N2(f14);
        }
    }

    public void setTextStartPaddingResource(int i14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50508O2(i14);
        }
    }

    /* renamed from: t */
    public boolean m50450t() {
        boolean z14 = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f61833k;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z14 = true;
        }
        if (this.f61844v) {
            this.f61843u.sendEventForVirtualView(1, 1);
        }
        return z14;
    }

    /* renamed from: u */
    public final void m50451u() {
        if (this.f61831i != null) {
            this.f61831i = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            m50455y();
        }
    }

    /* renamed from: v */
    public boolean m50452v() {
        return this.f61839q;
    }

    /* renamed from: w */
    public final void m50453w(ChipDrawable chipDrawable) {
        if (chipDrawable != null) {
            chipDrawable.m50583t2(null);
        }
    }

    /* renamed from: x */
    public final void m50454x() {
        if (m50444n() && m50449s() && this.f61833k != null) {
            C46023c1.m145021n0(this, this.f61843u);
            this.f61844v = true;
        } else {
            C46023c1.m145021n0(this, null);
            this.f61844v = false;
        }
    }

    /* renamed from: y */
    public final void m50455y() {
        if (C80033a.f330257a) {
            m50456z();
            return;
        }
        this.f61830h.m50511P2(true);
        C46023c1.m145029r0(this, getBackgroundDrawable());
        m50436A();
        m50443m();
    }

    /* renamed from: z */
    public final void m50456z() {
        this.f61832j = new RippleDrawable(C80033a.m252421d(this.f61830h.m50557j1()), getBackgroundDrawable(), null);
        this.f61830h.m50511P2(false);
        C46023c1.m145029r0(this, this.f61832j);
        m50436A();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Chip(Context context, AttributeSet attributeSet, int i14) {
        int i15 = f61829z;
        super(C8393a.m34298c(context, attributeSet, i14, i15), attributeSet, i14);
        this.f61845w = new Rect();
        this.f61846x = new RectF();
        this.f61847y = new C18897a();
        Context context2 = getContext();
        m50438C(attributeSet);
        ChipDrawable chipDrawableM50463z0 = ChipDrawable.m50463z0(context2, attributeSet, i14, i15);
        m50445o(context2, attributeSet, i14);
        setChipDrawable(chipDrawableM50463z0);
        chipDrawableM50463z0.m51284a0(C46023c1.m145034u(this));
        TypedArray typedArrayM51108i = C18975m.m51108i(context2, attributeSet, C18818R.styleable.Chip, i14, i15, new int[0]);
        boolean zHasValue = typedArrayM51108i.hasValue(C18818R.styleable.Chip_shapeAppearance);
        typedArrayM51108i.recycle();
        this.f61843u = new C18899c(this);
        m50454x();
        if (!zHasValue) {
            m50446p();
        }
        setChecked(this.f61835m);
        setText(chipDrawableM50463z0.m50561l1());
        setEllipsize(chipDrawableM50463z0.m50549f1());
        m50437B();
        if (!this.f61830h.m50514Q2()) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        m50436A();
        if (m50452v()) {
            setMinHeight(this.f61841s);
        }
        this.f61840r = C46023c1.m145044z(this);
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ml3.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
                Chip.m50428b(this.f210493a, compoundButton, z14);
            }
        });
    }

    public void setCloseIconVisible(boolean z14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50580s2(z14);
        }
        m50454x();
    }

    public void setCheckedIconVisible(boolean z14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50489I1(z14);
        }
    }

    public void setChipIconVisible(boolean z14) {
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50531W1(z14);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i14) {
        super.setTextAppearance(context, i14);
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50493J2(i14);
        }
        m50437B();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i14) {
        super.setTextAppearance(i14);
        ChipDrawable chipDrawable = this.f61830h;
        if (chipDrawable != null) {
            chipDrawable.m50493J2(i14);
        }
        m50437B();
    }

    /* renamed from: com.google.android.material.chip.Chip$a */
    public class C18897a extends AbstractC78031f {
        public C18897a() {
        }

        @Override // vl3.AbstractC78031f
        /* renamed from: b */
        public void mo50458b(@NonNull Typeface typeface, boolean z14) {
            Chip chip = Chip.this;
            chip.setText(chip.f61830h.m50514Q2() ? Chip.this.f61830h.m50561l1() : Chip.this.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }

        @Override // vl3.AbstractC78031f
        /* renamed from: a */
        public void mo50457a(int i14) {
        }
    }

    public void setInternalOnCheckedChangeListener(InterfaceC18969g<Chip> interfaceC18969g) {
    }
}

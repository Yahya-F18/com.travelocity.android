package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.widget.C3778i;
import androidx.customview.view.AbsSavedState;
import cm3.C8393a;
import com.google.android.material.C18818R;
import com.google.android.material.internal.C18975m;
import com.google.android.material.internal.C18977o;
import com.google.android.material.shape.C19006a;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p167d3.C21209a;
import p273h.C31123a;
import p423m3.C46023c1;
import vl3.C78028c;
import yl3.C85709g;
import yl3.InterfaceC85712j;

/* loaded from: classes10.dex */
public class MaterialButton extends AppCompatButton implements Checkable, InterfaceC85712j {

    /* renamed from: r */
    public static final int[] f61661r = {R.attr.state_checkable};

    /* renamed from: s */
    public static final int[] f61662s = {R.attr.state_checked};

    /* renamed from: t */
    public static final int f61663t = C18818R.style.Widget_MaterialComponents_Button;

    /* renamed from: d */
    @NonNull
    public final C18883a f61664d;

    /* renamed from: e */
    @NonNull
    public final LinkedHashSet<InterfaceC18876a> f61665e;

    /* renamed from: f */
    public InterfaceC18877b f61666f;

    /* renamed from: g */
    public PorterDuff.Mode f61667g;

    /* renamed from: h */
    public ColorStateList f61668h;

    /* renamed from: i */
    public Drawable f61669i;

    /* renamed from: j */
    public String f61670j;

    /* renamed from: k */
    public int f61671k;

    /* renamed from: l */
    public int f61672l;

    /* renamed from: m */
    public int f61673m;

    /* renamed from: n */
    public int f61674n;

    /* renamed from: o */
    public boolean f61675o;

    /* renamed from: p */
    public boolean f61676p;

    /* renamed from: q */
    public int f61677q;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C18875a();

        /* renamed from: f */
        public boolean f61678f;

        /* renamed from: com.google.android.material.button.MaterialButton$SavedState$a */
        public class C18875a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            @NonNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(@NonNull Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i14) {
                return new SavedState[i14];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: b */
        public final void m50198b(@NonNull Parcel parcel) {
            this.f61678f = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            parcel.writeInt(this.f61678f ? 1 : 0);
        }

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            m50198b(parcel);
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButton$a */
    public interface InterfaceC18876a {
        /* renamed from: a */
        void m50202a(MaterialButton materialButton, boolean z14);
    }

    /* renamed from: com.google.android.material.button.MaterialButton$b */
    public interface InterfaceC18877b {
        /* renamed from: a */
        void mo50203a(MaterialButton materialButton, boolean z14);
    }

    public MaterialButton(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C18818R.attr.materialButtonStyle);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        return textAlignment != 1 ? (textAlignment == 6 || textAlignment == 3) ? Layout.Alignment.ALIGN_OPPOSITE : textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER : getGravityTextAlignment();
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        return gravity != 1 ? (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i14 = 0; i14 < lineCount; i14++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i14));
        }
        return (int) Math.ceil(fMax);
    }

    /* renamed from: a */
    public boolean m50189a() {
        C18883a c18883a = this.f61664d;
        return c18883a != null && c18883a.m50258p();
    }

    /* renamed from: b */
    public final boolean m50190b() {
        int i14 = this.f61677q;
        return i14 == 3 || i14 == 4;
    }

    /* renamed from: c */
    public final boolean m50191c() {
        int i14 = this.f61677q;
        return i14 == 1 || i14 == 2;
    }

    /* renamed from: d */
    public final boolean m50192d() {
        int i14 = this.f61677q;
        return i14 == 16 || i14 == 32;
    }

    /* renamed from: e */
    public final boolean m50193e() {
        return C46023c1.m145044z(this) == 1;
    }

    /* renamed from: f */
    public final boolean m50194f() {
        C18883a c18883a = this.f61664d;
        return (c18883a == null || c18883a.m50257o()) ? false : true;
    }

    /* renamed from: g */
    public final void m50195g() {
        if (m50191c()) {
            C3778i.m16633i(this, this.f61669i, null, null, null);
        } else if (m50190b()) {
            C3778i.m16633i(this, null, null, this.f61669i, null);
        } else if (m50192d()) {
            C3778i.m16633i(this, null, this.f61669i, null, null);
        }
    }

    @NonNull
    public String getA11yClassName() {
        if (TextUtils.isEmpty(this.f61670j)) {
            return (m50189a() ? CompoundButton.class : Button.class).getName();
        }
        return this.f61670j;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (m50194f()) {
            return this.f61664d.m50244b();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f61669i;
    }

    public int getIconGravity() {
        return this.f61677q;
    }

    public int getIconPadding() {
        return this.f61674n;
    }

    public int getIconSize() {
        return this.f61671k;
    }

    public ColorStateList getIconTint() {
        return this.f61668h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f61667g;
    }

    public int getInsetBottom() {
        return this.f61664d.m50245c();
    }

    public int getInsetTop() {
        return this.f61664d.m50246d();
    }

    public ColorStateList getRippleColor() {
        if (m50194f()) {
            return this.f61664d.m50250h();
        }
        return null;
    }

    @NonNull
    public C19006a getShapeAppearanceModel() {
        if (m50194f()) {
            return this.f61664d.m50251i();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (m50194f()) {
            return this.f61664d.m50252j();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (m50194f()) {
            return this.f61664d.m50253k();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public ColorStateList getSupportBackgroundTintList() {
        return m50194f() ? this.f61664d.m50254l() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return m50194f() ? this.f61664d.m50255m() : super.getSupportBackgroundTintMode();
    }

    /* renamed from: h */
    public final void m50196h(boolean z14) {
        Drawable drawable = this.f61669i;
        if (drawable != null) {
            Drawable drawableMutate = C21209a.m62335r(drawable).mutate();
            this.f61669i = drawableMutate;
            C21209a.m62332o(drawableMutate, this.f61668h);
            PorterDuff.Mode mode = this.f61667g;
            if (mode != null) {
                C21209a.m62333p(this.f61669i, mode);
            }
            int intrinsicWidth = this.f61671k;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f61669i.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f61671k;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f61669i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f61669i;
            int i14 = this.f61672l;
            int i15 = this.f61673m;
            drawable2.setBounds(i14, i15, intrinsicWidth + i14, intrinsicHeight + i15);
            this.f61669i.setVisible(true, z14);
        }
        if (z14) {
            m50195g();
            return;
        }
        Drawable[] drawableArrM16625a = C3778i.m16625a(this);
        Drawable drawable3 = drawableArrM16625a[0];
        Drawable drawable4 = drawableArrM16625a[1];
        Drawable drawable5 = drawableArrM16625a[2];
        if ((!m50191c() || drawable3 == this.f61669i) && ((!m50190b() || drawable5 == this.f61669i) && (!m50192d() || drawable4 == this.f61669i))) {
            return;
        }
        m50195g();
    }

    /* renamed from: i */
    public final void m50197i(int i14, int i15) {
        if (this.f61669i == null || getLayout() == null) {
            return;
        }
        if (!m50191c() && !m50190b()) {
            if (m50192d()) {
                this.f61672l = 0;
                if (this.f61677q == 16) {
                    this.f61673m = 0;
                    m50196h(false);
                    return;
                }
                int intrinsicHeight = this.f61671k;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f61669i.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i15 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f61674n) - getPaddingBottom()) / 2);
                if (this.f61673m != iMax) {
                    this.f61673m = iMax;
                    m50196h(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f61673m = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i16 = this.f61677q;
        if (i16 == 1 || i16 == 3 || ((i16 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i16 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f61672l = 0;
            m50196h(false);
            return;
        }
        int intrinsicWidth = this.f61671k;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f61669i.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i14 - getTextLayoutWidth()) - C46023c1.m144961D(this)) - intrinsicWidth) - this.f61674n) - C46023c1.m144963E(this);
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if (m50193e() != (this.f61677q == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.f61672l != textLayoutWidth) {
            this.f61672l = textLayoutWidth;
            m50196h(false);
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f61675o;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m50194f()) {
            C85709g.m269168f(this, this.f61664d.m50248f());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i14) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i14 + 2);
        if (m50189a()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f61661r);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f61662s);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(m50189a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        super.onLayout(z14, i14, i15, i16, i17);
        m50197i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m16870a());
        setChecked(savedState.f61678f);
    }

    @Override // android.widget.TextView, android.view.View
    @NonNull
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f61678f = this.f61675o;
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i14, int i15, int i16) {
        super.onTextChanged(charSequence, i14, i15, i16);
        m50197i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.f61664d.m50259q()) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f61669i != null) {
            if (this.f61669i.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.f61670j = str;
    }

    @Override // android.view.View
    public void setBackground(@NonNull Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i14) {
        if (m50194f()) {
            this.f61664d.m50261s(i14);
        } else {
            super.setBackgroundColor(i14);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(@NonNull Drawable drawable) {
        if (!m50194f()) {
            super.setBackgroundDrawable(drawable);
        } else {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            this.f61664d.m50262t();
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i14) {
        setBackgroundDrawable(i14 != 0 ? C31123a.m92802b(getContext(), i14) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z14) {
        if (m50194f()) {
            this.f61664d.m50263u(z14);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z14) {
        if (m50189a() && isEnabled() && this.f61675o != z14) {
            this.f61675o = z14;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                ((MaterialButtonToggleGroup) getParent()).m50217m(this, this.f61675o);
            }
            if (this.f61676p) {
                return;
            }
            this.f61676p = true;
            Iterator<InterfaceC18876a> it = this.f61665e.iterator();
            while (it.hasNext()) {
                it.next().m50202a(this, this.f61675o);
            }
            this.f61676p = false;
        }
    }

    public void setCornerRadius(int i14) {
        if (m50194f()) {
            this.f61664d.m50264v(i14);
        }
    }

    public void setCornerRadiusResource(int i14) {
        if (m50194f()) {
            setCornerRadius(getResources().getDimensionPixelSize(i14));
        }
    }

    @Override // android.view.View
    public void setElevation(float f14) {
        super.setElevation(f14);
        if (m50194f()) {
            this.f61664d.m50248f().m51284a0(f14);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f61669i != drawable) {
            this.f61669i = drawable;
            m50196h(true);
            m50197i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i14) {
        if (this.f61677q != i14) {
            this.f61677q = i14;
            m50197i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i14) {
        if (this.f61674n != i14) {
            this.f61674n = i14;
            setCompoundDrawablePadding(i14);
        }
    }

    public void setIconResource(int i14) {
        setIcon(i14 != 0 ? C31123a.m92802b(getContext(), i14) : null);
    }

    public void setIconSize(int i14) {
        if (i14 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f61671k != i14) {
            this.f61671k = i14;
            m50196h(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f61668h != colorStateList) {
            this.f61668h = colorStateList;
            m50196h(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f61667g != mode) {
            this.f61667g = mode;
            m50196h(false);
        }
    }

    public void setIconTintResource(int i14) {
        setIconTint(C31123a.m92801a(getContext(), i14));
    }

    public void setInsetBottom(int i14) {
        this.f61664d.m50265w(i14);
    }

    public void setInsetTop(int i14) {
        this.f61664d.m50266x(i14);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(InterfaceC18877b interfaceC18877b) {
        this.f61666f = interfaceC18877b;
    }

    @Override // android.view.View
    public void setPressed(boolean z14) {
        InterfaceC18877b interfaceC18877b = this.f61666f;
        if (interfaceC18877b != null) {
            interfaceC18877b.mo50203a(this, z14);
        }
        super.setPressed(z14);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (m50194f()) {
            this.f61664d.m50267y(colorStateList);
        }
    }

    public void setRippleColorResource(int i14) {
        if (m50194f()) {
            setRippleColor(C31123a.m92801a(getContext(), i14));
        }
    }

    @Override // yl3.InterfaceC85712j
    public void setShapeAppearanceModel(@NonNull C19006a c19006a) {
        if (!m50194f()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f61664d.m50268z(c19006a);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z14) {
        if (m50194f()) {
            this.f61664d.m50232A(z14);
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (m50194f()) {
            this.f61664d.m50233B(colorStateList);
        }
    }

    public void setStrokeColorResource(int i14) {
        if (m50194f()) {
            setStrokeColor(C31123a.m92801a(getContext(), i14));
        }
    }

    public void setStrokeWidth(int i14) {
        if (m50194f()) {
            this.f61664d.m50234C(i14);
        }
    }

    public void setStrokeWidthResource(int i14) {
        if (m50194f()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i14));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (m50194f()) {
            this.f61664d.m50235D(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (m50194f()) {
            this.f61664d.m50236E(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i14) {
        super.setTextAlignment(i14);
        m50197i(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z14) {
        this.f61664d.m50237F(z14);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f61675o);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(@NonNull Context context, AttributeSet attributeSet, int i14) {
        int i15 = f61663t;
        super(C8393a.m34298c(context, attributeSet, i14, i15), attributeSet, i14);
        this.f61665e = new LinkedHashSet<>();
        this.f61675o = false;
        this.f61676p = false;
        Context context2 = getContext();
        TypedArray typedArrayM51108i = C18975m.m51108i(context2, attributeSet, C18818R.styleable.MaterialButton, i14, i15, new int[0]);
        this.f61674n = typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.MaterialButton_iconPadding, 0);
        this.f61667g = C18977o.m51126j(typedArrayM51108i.getInt(C18818R.styleable.MaterialButton_iconTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.f61668h = C78028c.m245190a(getContext(), typedArrayM51108i, C18818R.styleable.MaterialButton_iconTint);
        this.f61669i = C78028c.m245194e(getContext(), typedArrayM51108i, C18818R.styleable.MaterialButton_icon);
        this.f61677q = typedArrayM51108i.getInteger(C18818R.styleable.MaterialButton_iconGravity, 1);
        this.f61671k = typedArrayM51108i.getDimensionPixelSize(C18818R.styleable.MaterialButton_iconSize, 0);
        C18883a c18883a = new C18883a(this, C19006a.m51325e(context2, attributeSet, i14, i15).m51365m());
        this.f61664d = c18883a;
        c18883a.m50260r(typedArrayM51108i);
        typedArrayM51108i.recycle();
        setCompoundDrawablePadding(this.f61674n);
        m50196h(this.f61669i != null);
    }
}

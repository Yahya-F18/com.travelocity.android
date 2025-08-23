package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.core.widget.C3778i;
import androidx.emoji2.text.C3948c;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import p167d3.C21209a;
import p273h.C31123a;
import p304i.C33418a;
import p423m3.C46023c1;

/* loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* renamed from: V */
    public static final Property<SwitchCompat, Float> f8181V = new C1666a(Float.class, "thumbPos");

    /* renamed from: W */
    public static final int[] f8182W = {R.attr.state_checked};

    /* renamed from: A */
    public VelocityTracker f8183A;

    /* renamed from: B */
    public int f8184B;

    /* renamed from: C */
    public float f8185C;

    /* renamed from: D */
    public int f8186D;

    /* renamed from: E */
    public int f8187E;

    /* renamed from: F */
    public int f8188F;

    /* renamed from: G */
    public int f8189G;

    /* renamed from: H */
    public int f8190H;

    /* renamed from: I */
    public int f8191I;

    /* renamed from: J */
    public int f8192J;

    /* renamed from: K */
    public boolean f8193K;

    /* renamed from: L */
    public final TextPaint f8194L;

    /* renamed from: M */
    public ColorStateList f8195M;

    /* renamed from: N */
    public Layout f8196N;

    /* renamed from: O */
    public Layout f8197O;

    /* renamed from: P */
    public TransformationMethod f8198P;

    /* renamed from: Q */
    public ObjectAnimator f8199Q;

    /* renamed from: R */
    public final C1704n f8200R;

    /* renamed from: S */
    @NonNull
    public C1688f f8201S;

    /* renamed from: T */
    public C1667b f8202T;

    /* renamed from: U */
    public final Rect f8203U;

    /* renamed from: d */
    public Drawable f8204d;

    /* renamed from: e */
    public ColorStateList f8205e;

    /* renamed from: f */
    public PorterDuff.Mode f8206f;

    /* renamed from: g */
    public boolean f8207g;

    /* renamed from: h */
    public boolean f8208h;

    /* renamed from: i */
    public Drawable f8209i;

    /* renamed from: j */
    public ColorStateList f8210j;

    /* renamed from: k */
    public PorterDuff.Mode f8211k;

    /* renamed from: l */
    public boolean f8212l;

    /* renamed from: m */
    public boolean f8213m;

    /* renamed from: n */
    public int f8214n;

    /* renamed from: o */
    public int f8215o;

    /* renamed from: p */
    public int f8216p;

    /* renamed from: q */
    public boolean f8217q;

    /* renamed from: r */
    public CharSequence f8218r;

    /* renamed from: s */
    public CharSequence f8219s;

    /* renamed from: t */
    public CharSequence f8220t;

    /* renamed from: u */
    public CharSequence f8221u;

    /* renamed from: v */
    public boolean f8222v;

    /* renamed from: w */
    public int f8223w;

    /* renamed from: x */
    public int f8224x;

    /* renamed from: y */
    public float f8225y;

    /* renamed from: z */
    public float f8226z;

    /* renamed from: androidx.appcompat.widget.SwitchCompat$a */
    public class C1666a extends Property<SwitchCompat, Float> {
        public C1666a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.f8185C);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(SwitchCompat switchCompat, Float f14) {
            switchCompat.setThumbPosition(f14.floatValue());
        }
    }

    /* renamed from: androidx.appcompat.widget.SwitchCompat$b */
    public static class C1667b extends C3948c.f {

        /* renamed from: a */
        public final Reference<SwitchCompat> f8227a;

        public C1667b(SwitchCompat switchCompat) {
            this.f8227a = new WeakReference(switchCompat);
        }

        @Override // androidx.emoji2.text.C3948c.f
        /* renamed from: a */
        public void mo5576a(Throwable th4) {
            SwitchCompat switchCompat = this.f8227a.get();
            if (switchCompat != null) {
                switchCompat.m5566j();
            }
        }

        @Override // androidx.emoji2.text.C3948c.f
        /* renamed from: b */
        public void mo5577b() {
            SwitchCompat switchCompat = this.f8227a.get();
            if (switchCompat != null) {
                switchCompat.m5566j();
            }
        }
    }

    public SwitchCompat(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1533R.attr.switchStyle);
    }

    /* renamed from: f */
    public static float m5557f(float f14, float f15, float f16) {
        return f14 < f15 ? f15 : f14 > f16 ? f16 : f14;
    }

    @NonNull
    private C1688f getEmojiTextViewHelper() {
        if (this.f8201S == null) {
            this.f8201S = new C1688f(this);
        }
        return this.f8201S;
    }

    private boolean getTargetCheckedState() {
        return this.f8185C > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((C1703m0.m5752b(this) ? 1.0f - this.f8185C : this.f8185C) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f8209i;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f8203U;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f8204d;
        Rect rectM5826d = drawable2 != null ? C1709r.m5826d(drawable2) : C1709r.f8376c;
        return ((((this.f8186D - this.f8188F) - rect.left) - rect.right) - rectM5826d.left) - rectM5826d.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f8220t = charSequence;
        this.f8221u = m5563g(charSequence);
        this.f8197O = null;
        if (this.f8222v) {
            m5572p();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f8218r = charSequence;
        this.f8219s = m5563g(charSequence);
        this.f8196N = null;
        if (this.f8222v) {
            m5572p();
        }
    }

    /* renamed from: a */
    public final void m5558a(boolean z14) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f8181V, z14 ? 1.0f : 0.0f);
        this.f8199Q = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.f8199Q.setAutoCancel(true);
        this.f8199Q.start();
    }

    /* renamed from: b */
    public final void m5559b() {
        Drawable drawable = this.f8204d;
        if (drawable != null) {
            if (this.f8207g || this.f8208h) {
                Drawable drawableMutate = C21209a.m62335r(drawable).mutate();
                this.f8204d = drawableMutate;
                if (this.f8207g) {
                    C21209a.m62332o(drawableMutate, this.f8205e);
                }
                if (this.f8208h) {
                    C21209a.m62333p(this.f8204d, this.f8206f);
                }
                if (this.f8204d.isStateful()) {
                    this.f8204d.setState(getDrawableState());
                }
            }
        }
    }

    /* renamed from: c */
    public final void m5560c() {
        Drawable drawable = this.f8209i;
        if (drawable != null) {
            if (this.f8212l || this.f8213m) {
                Drawable drawableMutate = C21209a.m62335r(drawable).mutate();
                this.f8209i = drawableMutate;
                if (this.f8212l) {
                    C21209a.m62332o(drawableMutate, this.f8210j);
                }
                if (this.f8213m) {
                    C21209a.m62333p(this.f8209i, this.f8211k);
                }
                if (this.f8209i.isStateful()) {
                    this.f8209i.setState(getDrawableState());
                }
            }
        }
    }

    /* renamed from: d */
    public final void m5561d() {
        ObjectAnimator objectAnimator = this.f8199Q;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        int i14;
        int i15;
        Rect rect = this.f8203U;
        int i16 = this.f8189G;
        int i17 = this.f8190H;
        int i18 = this.f8191I;
        int i19 = this.f8192J;
        int thumbOffset = getThumbOffset() + i16;
        Drawable drawable = this.f8204d;
        Rect rectM5826d = drawable != null ? C1709r.m5826d(drawable) : C1709r.f8376c;
        Drawable drawable2 = this.f8209i;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i24 = rect.left;
            thumbOffset += i24;
            if (rectM5826d != null) {
                int i25 = rectM5826d.left;
                if (i25 > i24) {
                    i16 += i25 - i24;
                }
                int i26 = rectM5826d.top;
                int i27 = rect.top;
                i14 = i26 > i27 ? (i26 - i27) + i17 : i17;
                int i28 = rectM5826d.right;
                int i29 = rect.right;
                if (i28 > i29) {
                    i18 -= i28 - i29;
                }
                int i34 = rectM5826d.bottom;
                int i35 = rect.bottom;
                if (i34 > i35) {
                    i15 = i19 - (i34 - i35);
                }
                this.f8209i.setBounds(i16, i14, i18, i15);
            } else {
                i14 = i17;
            }
            i15 = i19;
            this.f8209i.setBounds(i16, i14, i18, i15);
        }
        Drawable drawable3 = this.f8204d;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i36 = thumbOffset - rect.left;
            int i37 = thumbOffset + this.f8188F + rect.right;
            this.f8204d.setBounds(i36, i17, i37, i19);
            Drawable background = getBackground();
            if (background != null) {
                C21209a.m62329l(background, i36, i17, i37, i19);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f14, float f15) {
        super.drawableHotspotChanged(f14, f15);
        Drawable drawable = this.f8204d;
        if (drawable != null) {
            C21209a.m62328k(drawable, f14, f15);
        }
        Drawable drawable2 = this.f8209i;
        if (drawable2 != null) {
            C21209a.m62328k(drawable2, f14, f15);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f8204d;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f8209i;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    /* renamed from: e */
    public final void m5562e(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(3);
        super.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    /* renamed from: g */
    public final CharSequence m5563g(CharSequence charSequence) {
        TransformationMethod transformationMethodM5654f = getEmojiTextViewHelper().m5654f(this.f8198P);
        return transformationMethodM5654f != null ? transformationMethodM5654f.getTransformation(charSequence, this) : charSequence;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!C1703m0.m5752b(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f8186D;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f8216p : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (C1703m0.m5752b(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f8186D;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f8216p : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C3778i.m16641q(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f8222v;
    }

    public boolean getSplitTrack() {
        return this.f8217q;
    }

    public int getSwitchMinWidth() {
        return this.f8215o;
    }

    public int getSwitchPadding() {
        return this.f8216p;
    }

    public CharSequence getTextOff() {
        return this.f8220t;
    }

    public CharSequence getTextOn() {
        return this.f8218r;
    }

    public Drawable getThumbDrawable() {
        return this.f8204d;
    }

    public final float getThumbPosition() {
        return this.f8185C;
    }

    public int getThumbTextPadding() {
        return this.f8214n;
    }

    public ColorStateList getThumbTintList() {
        return this.f8205e;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f8206f;
    }

    public Drawable getTrackDrawable() {
        return this.f8209i;
    }

    public ColorStateList getTrackTintList() {
        return this.f8210j;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f8211k;
    }

    /* renamed from: h */
    public final boolean m5564h(float f14, float f15) {
        if (this.f8204d == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.f8204d.getPadding(this.f8203U);
        int i14 = this.f8190H;
        int i15 = this.f8224x;
        int i16 = i14 - i15;
        int i17 = (this.f8189G + thumbOffset) - i15;
        int i18 = this.f8188F + i17;
        Rect rect = this.f8203U;
        return f14 > ((float) i17) && f14 < ((float) (((i18 + rect.left) + rect.right) + i15)) && f15 > ((float) i16) && f15 < ((float) (this.f8192J + i15));
    }

    /* renamed from: i */
    public final Layout m5565i(CharSequence charSequence) {
        return new StaticLayout(charSequence, this.f8194L, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, r2)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    /* renamed from: j */
    public void m5566j() {
        setTextOnInternal(this.f8218r);
        setTextOffInternal(this.f8220t);
        requestLayout();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f8204d;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f8209i;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f8199Q;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f8199Q.end();
        this.f8199Q = null;
    }

    /* renamed from: k */
    public final void m5567k() throws Resources.NotFoundException {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.f8220t;
            if (string == null) {
                string = getResources().getString(C1533R.string.abc_capital_off);
            }
            C46023c1.m144968G0(this, string);
        }
    }

    /* renamed from: l */
    public final void m5568l() throws Resources.NotFoundException {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.f8218r;
            if (string == null) {
                string = getResources().getString(C1533R.string.abc_capital_on);
            }
            C46023c1.m144968G0(this, string);
        }
    }

    /* renamed from: m */
    public void m5569m(Context context, int i14) {
        C1689f0 c1689f0M5655t = C1689f0.m5655t(context, i14, C1533R.styleable.TextAppearance);
        ColorStateList colorStateListM5660c = c1689f0M5655t.m5660c(C1533R.styleable.TextAppearance_android_textColor);
        if (colorStateListM5660c != null) {
            this.f8195M = colorStateListM5660c;
        } else {
            this.f8195M = getTextColors();
        }
        int iM5663f = c1689f0M5655t.m5663f(C1533R.styleable.TextAppearance_android_textSize, 0);
        if (iM5663f != 0) {
            float f14 = iM5663f;
            if (f14 != this.f8194L.getTextSize()) {
                this.f8194L.setTextSize(f14);
                requestLayout();
            }
        }
        m5571o(c1689f0M5655t.m5668k(C1533R.styleable.TextAppearance_android_typeface, -1), c1689f0M5655t.m5668k(C1533R.styleable.TextAppearance_android_textStyle, -1));
        if (c1689f0M5655t.m5658a(C1533R.styleable.TextAppearance_textAllCaps, false)) {
            this.f8198P = new C33418a(getContext());
        } else {
            this.f8198P = null;
        }
        setTextOnInternal(this.f8218r);
        setTextOffInternal(this.f8220t);
        c1689f0M5655t.m5678x();
    }

    /* renamed from: n */
    public void m5570n(Typeface typeface, int i14) {
        if (i14 <= 0) {
            this.f8194L.setFakeBoldText(false);
            this.f8194L.setTextSkewX(0.0f);
            setSwitchTypeface(typeface);
        } else {
            Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i14) : Typeface.create(typeface, i14);
            setSwitchTypeface(typefaceDefaultFromStyle);
            int i15 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i14;
            this.f8194L.setFakeBoldText((i15 & 1) != 0);
            this.f8194L.setTextSkewX((i15 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    /* renamed from: o */
    public final void m5571o(int i14, int i15) {
        m5570n(i14 != 1 ? i14 != 2 ? i14 != 3 ? null : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF, i15);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i14) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i14 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f8182W);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.f8203U;
        Drawable drawable = this.f8209i;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i14 = this.f8190H;
        int i15 = this.f8192J;
        int i16 = i14 + rect.top;
        int i17 = i15 - rect.bottom;
        Drawable drawable2 = this.f8204d;
        if (drawable != null) {
            if (!this.f8217q || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectM5826d = C1709r.m5826d(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectM5826d.left;
                rect.right -= rectM5826d.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = getTargetCheckedState() ? this.f8196N : this.f8197O;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f8195M;
            if (colorStateList != null) {
                this.f8194L.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.f8194L.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i16 + i17) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f8218r : this.f8220t;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb4 = new StringBuilder();
            sb4.append(text);
            sb4.append(' ');
            sb4.append(charSequence);
            accessibilityNodeInfo.setText(sb4);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        int iMax;
        int width;
        int paddingLeft;
        int i18;
        int paddingTop;
        int height;
        super.onLayout(z14, i14, i15, i16, i17);
        int iMax2 = 0;
        if (this.f8204d != null) {
            Rect rect = this.f8203U;
            Drawable drawable = this.f8209i;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectM5826d = C1709r.m5826d(this.f8204d);
            iMax = Math.max(0, rectM5826d.left - rect.left);
            iMax2 = Math.max(0, rectM5826d.right - rect.right);
        } else {
            iMax = 0;
        }
        if (C1703m0.m5752b(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.f8186D + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.f8186D) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int paddingTop2 = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
            i18 = this.f8187E;
            paddingTop = paddingTop2 - (i18 / 2);
        } else {
            if (gravity == 80) {
                height = getHeight() - getPaddingBottom();
                paddingTop = height - this.f8187E;
                this.f8189G = paddingLeft;
                this.f8190H = paddingTop;
                this.f8192J = height;
                this.f8191I = width;
            }
            paddingTop = getPaddingTop();
            i18 = this.f8187E;
        }
        height = i18 + paddingTop;
        this.f8189G = paddingLeft;
        this.f8190H = paddingTop;
        this.f8192J = height;
        this.f8191I = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i14, int i15) {
        int intrinsicWidth;
        int intrinsicHeight;
        if (this.f8222v) {
            if (this.f8196N == null) {
                this.f8196N = m5565i(this.f8219s);
            }
            if (this.f8197O == null) {
                this.f8197O = m5565i(this.f8221u);
            }
        }
        Rect rect = this.f8203U;
        Drawable drawable = this.f8204d;
        int intrinsicHeight2 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f8204d.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f8204d.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        this.f8188F = Math.max(this.f8222v ? Math.max(this.f8196N.getWidth(), this.f8197O.getWidth()) + (this.f8214n * 2) : 0, intrinsicWidth);
        Drawable drawable2 = this.f8209i;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f8209i.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax = rect.left;
        int iMax2 = rect.right;
        Drawable drawable3 = this.f8204d;
        if (drawable3 != null) {
            Rect rectM5826d = C1709r.m5826d(drawable3);
            iMax = Math.max(iMax, rectM5826d.left);
            iMax2 = Math.max(iMax2, rectM5826d.right);
        }
        int iMax3 = this.f8193K ? Math.max(this.f8215o, (this.f8188F * 2) + iMax + iMax2) : this.f8215o;
        int iMax4 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.f8186D = iMax3;
        this.f8187E = iMax4;
        super.onMeasure(i14, i15);
        if (getMeasuredHeight() < iMax4) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax4);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f8218r : this.f8220t;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0089  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            android.view.VelocityTracker r0 = r6.f8183A
            r0.addMovement(r7)
            int r0 = r7.getActionMasked()
            r1 = 1
            if (r0 == 0) goto L9d
            r2 = 2
            if (r0 == r1) goto L89
            if (r0 == r2) goto L16
            r3 = 3
            if (r0 == r3) goto L89
            goto Lb7
        L16:
            int r0 = r6.f8223w
            if (r0 == r1) goto L55
            if (r0 == r2) goto L1e
            goto Lb7
        L1e:
            float r7 = r7.getX()
            int r0 = r6.getThumbScrollRange()
            float r2 = r6.f8225y
            float r2 = r7 - r2
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            if (r0 == 0) goto L32
            float r0 = (float) r0
            float r2 = r2 / r0
            goto L3b
        L32:
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L38
            r2 = r3
            goto L3b
        L38:
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2 = r0
        L3b:
            boolean r0 = androidx.appcompat.widget.C1703m0.m5752b(r6)
            if (r0 == 0) goto L42
            float r2 = -r2
        L42:
            float r0 = r6.f8185C
            float r0 = r0 + r2
            float r0 = m5557f(r0, r4, r3)
            float r2 = r6.f8185C
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L54
            r6.f8225y = r7
            r6.setThumbPosition(r0)
        L54:
            return r1
        L55:
            float r0 = r7.getX()
            float r3 = r7.getY()
            float r4 = r6.f8225y
            float r4 = r0 - r4
            float r4 = java.lang.Math.abs(r4)
            int r5 = r6.f8224x
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 > 0) goto L7b
            float r4 = r6.f8226z
            float r4 = r3 - r4
            float r4 = java.lang.Math.abs(r4)
            int r5 = r6.f8224x
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto Lb7
        L7b:
            r6.f8223w = r2
            android.view.ViewParent r7 = r6.getParent()
            r7.requestDisallowInterceptTouchEvent(r1)
            r6.f8225y = r0
            r6.f8226z = r3
            return r1
        L89:
            int r0 = r6.f8223w
            if (r0 != r2) goto L94
            r6.m5573q(r7)
            super.onTouchEvent(r7)
            return r1
        L94:
            r0 = 0
            r6.f8223w = r0
            android.view.VelocityTracker r0 = r6.f8183A
            r0.clear()
            goto Lb7
        L9d:
            float r0 = r7.getX()
            float r2 = r7.getY()
            boolean r3 = r6.isEnabled()
            if (r3 == 0) goto Lb7
            boolean r3 = r6.m5564h(r0, r2)
            if (r3 == 0) goto Lb7
            r6.f8223w = r1
            r6.f8225y = r0
            r6.f8226z = r2
        Lb7:
            boolean r6 = super.onTouchEvent(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: p */
    public final void m5572p() {
        if (this.f8202T == null && this.f8201S.m5650b() && C3948c.m17958k()) {
            C3948c c3948cM17954c = C3948c.m17954c();
            int iM17962g = c3948cM17954c.m17962g();
            if (iM17962g == 3 || iM17962g == 0) {
                C1667b c1667b = new C1667b(this);
                this.f8202T = c1667b;
                c3948cM17954c.m17973v(c1667b);
            }
        }
    }

    /* renamed from: q */
    public final void m5573q(MotionEvent motionEvent) throws Resources.NotFoundException {
        this.f8223w = 0;
        boolean targetCheckedState = true;
        boolean z14 = motionEvent.getAction() == 1 && isEnabled();
        boolean zIsChecked = isChecked();
        if (z14) {
            this.f8183A.computeCurrentVelocity(1000);
            float xVelocity = this.f8183A.getXVelocity();
            if (Math.abs(xVelocity) <= this.f8184B) {
                targetCheckedState = getTargetCheckedState();
            } else if (!C1703m0.m5752b(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                targetCheckedState = false;
            }
        } else {
            targetCheckedState = zIsChecked;
        }
        if (targetCheckedState != zIsChecked) {
            playSoundEffect(0);
        }
        setChecked(targetCheckedState);
        m5562e(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z14) {
        super.setAllCaps(z14);
        getEmojiTextViewHelper().m5652d(z14);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z14) throws Resources.NotFoundException {
        super.setChecked(z14);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            m5568l();
        } else {
            m5567k();
        }
        if (getWindowToken() != null && isLaidOut()) {
            m5558a(zIsChecked);
        } else {
            m5561d();
            setThumbPosition(zIsChecked ? 1.0f : 0.0f);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C3778i.m16642r(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z14) {
        getEmojiTextViewHelper().m5653e(z14);
        setTextOnInternal(this.f8218r);
        setTextOffInternal(this.f8220t);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z14) {
        this.f8193K = z14;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m5649a(inputFilterArr));
    }

    public void setShowText(boolean z14) {
        if (this.f8222v != z14) {
            this.f8222v = z14;
            requestLayout();
            if (z14) {
                m5572p();
            }
        }
    }

    public void setSplitTrack(boolean z14) {
        this.f8217q = z14;
        invalidate();
    }

    public void setSwitchMinWidth(int i14) {
        this.f8215o = i14;
        requestLayout();
    }

    public void setSwitchPadding(int i14) {
        this.f8216p = i14;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.f8194L.getTypeface() == null || this.f8194L.getTypeface().equals(typeface)) && (this.f8194L.getTypeface() != null || typeface == null)) {
            return;
        }
        this.f8194L.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) throws Resources.NotFoundException {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            return;
        }
        m5567k();
    }

    public void setTextOn(CharSequence charSequence) throws Resources.NotFoundException {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            m5568l();
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f8204d;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f8204d = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f14) {
        this.f8185C = f14;
        invalidate();
    }

    public void setThumbResource(int i14) {
        setThumbDrawable(C31123a.m92802b(getContext(), i14));
    }

    public void setThumbTextPadding(int i14) {
        this.f8214n = i14;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f8205e = colorStateList;
        this.f8207g = true;
        m5559b();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f8206f = mode;
        this.f8208h = true;
        m5559b();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f8209i;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f8209i = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i14) {
        setTrackDrawable(C31123a.m92802b(getContext(), i14));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f8210j = colorStateList;
        this.f8212l = true;
        m5560c();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f8211k = mode;
        this.f8213m = true;
        m5560c();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() throws Resources.NotFoundException {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f8204d || drawable == this.f8209i;
    }

    public SwitchCompat(@NonNull Context context, AttributeSet attributeSet, int i14) throws Resources.NotFoundException {
        super(context, attributeSet, i14);
        this.f8205e = null;
        this.f8206f = null;
        this.f8207g = false;
        this.f8208h = false;
        this.f8210j = null;
        this.f8211k = null;
        this.f8212l = false;
        this.f8213m = false;
        this.f8183A = VelocityTracker.obtain();
        this.f8193K = true;
        this.f8203U = new Rect();
        C1679a0.m5598a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f8194L = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        C1689f0 c1689f0M5657v = C1689f0.m5657v(context, attributeSet, C1533R.styleable.SwitchCompat, i14, 0);
        C46023c1.m145017l0(this, context, C1533R.styleable.SwitchCompat, attributeSet, c1689f0M5657v.m5675r(), i14, 0);
        Drawable drawableM5664g = c1689f0M5657v.m5664g(C1533R.styleable.SwitchCompat_android_thumb);
        this.f8204d = drawableM5664g;
        if (drawableM5664g != null) {
            drawableM5664g.setCallback(this);
        }
        Drawable drawableM5664g2 = c1689f0M5657v.m5664g(C1533R.styleable.SwitchCompat_track);
        this.f8209i = drawableM5664g2;
        if (drawableM5664g2 != null) {
            drawableM5664g2.setCallback(this);
        }
        setTextOnInternal(c1689f0M5657v.m5673p(C1533R.styleable.SwitchCompat_android_textOn));
        setTextOffInternal(c1689f0M5657v.m5673p(C1533R.styleable.SwitchCompat_android_textOff));
        this.f8222v = c1689f0M5657v.m5658a(C1533R.styleable.SwitchCompat_showText, true);
        this.f8214n = c1689f0M5657v.m5663f(C1533R.styleable.SwitchCompat_thumbTextPadding, 0);
        this.f8215o = c1689f0M5657v.m5663f(C1533R.styleable.SwitchCompat_switchMinWidth, 0);
        this.f8216p = c1689f0M5657v.m5663f(C1533R.styleable.SwitchCompat_switchPadding, 0);
        this.f8217q = c1689f0M5657v.m5658a(C1533R.styleable.SwitchCompat_splitTrack, false);
        ColorStateList colorStateListM5660c = c1689f0M5657v.m5660c(C1533R.styleable.SwitchCompat_thumbTint);
        if (colorStateListM5660c != null) {
            this.f8205e = colorStateListM5660c;
            this.f8207g = true;
        }
        PorterDuff.Mode modeM5827e = C1709r.m5827e(c1689f0M5657v.m5668k(C1533R.styleable.SwitchCompat_thumbTintMode, -1), null);
        if (this.f8206f != modeM5827e) {
            this.f8206f = modeM5827e;
            this.f8208h = true;
        }
        if (this.f8207g || this.f8208h) {
            m5559b();
        }
        ColorStateList colorStateListM5660c2 = c1689f0M5657v.m5660c(C1533R.styleable.SwitchCompat_trackTint);
        if (colorStateListM5660c2 != null) {
            this.f8210j = colorStateListM5660c2;
            this.f8212l = true;
        }
        PorterDuff.Mode modeM5827e2 = C1709r.m5827e(c1689f0M5657v.m5668k(C1533R.styleable.SwitchCompat_trackTintMode, -1), null);
        if (this.f8211k != modeM5827e2) {
            this.f8211k = modeM5827e2;
            this.f8213m = true;
        }
        if (this.f8212l || this.f8213m) {
            m5560c();
        }
        int iM5671n = c1689f0M5657v.m5671n(C1533R.styleable.SwitchCompat_switchTextAppearance, 0);
        if (iM5671n != 0) {
            m5569m(context, iM5671n);
        }
        C1704n c1704n = new C1704n(this);
        this.f8200R = c1704n;
        c1704n.m5770m(attributeSet, i14);
        c1689f0M5657v.m5678x();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f8224x = viewConfiguration.getScaledTouchSlop();
        this.f8184B = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().m5651c(attributeSet, i14);
        refreshDrawableState();
        setChecked(isChecked());
    }
}

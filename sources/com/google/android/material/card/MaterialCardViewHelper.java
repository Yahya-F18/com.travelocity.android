package com.google.android.material.card;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.expedia.bookings.data.SuggestionResultType;
import com.google.android.material.C18818R;
import com.google.android.material.card.MaterialCardViewHelper;
import com.google.android.material.shape.C19006a;
import com.google.android.material.shape.MaterialShapeDrawable;
import hl3.C32369a;
import nl3.C55414a;
import p167d3.C21209a;
import p423m3.C46023c1;
import tl3.C73236a;
import vl3.C78028c;
import wl3.C80033a;
import yl3.C85706d;
import yl3.C85707e;
import yl3.C85711i;

/* loaded from: classes10.dex */
public class MaterialCardViewHelper {

    /* renamed from: a */
    @NonNull
    public final MaterialCardView f61722a;

    /* renamed from: c */
    @NonNull
    public final MaterialShapeDrawable f61724c;

    /* renamed from: d */
    @NonNull
    public final MaterialShapeDrawable f61725d;

    /* renamed from: e */
    public int f61726e;

    /* renamed from: f */
    public int f61727f;

    /* renamed from: g */
    public int f61728g;

    /* renamed from: h */
    public int f61729h;

    /* renamed from: i */
    public Drawable f61730i;

    /* renamed from: j */
    public Drawable f61731j;

    /* renamed from: k */
    public ColorStateList f61732k;

    /* renamed from: l */
    public ColorStateList f61733l;

    /* renamed from: m */
    public C19006a f61734m;

    /* renamed from: n */
    public ColorStateList f61735n;

    /* renamed from: o */
    public Drawable f61736o;

    /* renamed from: p */
    public LayerDrawable f61737p;

    /* renamed from: q */
    public MaterialShapeDrawable f61738q;

    /* renamed from: r */
    public MaterialShapeDrawable f61739r;

    /* renamed from: t */
    public boolean f61741t;

    /* renamed from: u */
    public ValueAnimator f61742u;

    /* renamed from: v */
    public final TimeInterpolator f61743v;

    /* renamed from: w */
    public final int f61744w;

    /* renamed from: x */
    public final int f61745x;

    /* renamed from: z */
    public static final double f61721z = Math.cos(Math.toRadians(45.0d));

    /* renamed from: A */
    public static final Drawable f61720A = null;

    /* renamed from: b */
    @NonNull
    public final Rect f61723b = new Rect();

    /* renamed from: s */
    public boolean f61740s = false;

    /* renamed from: y */
    public float f61746y = 0.0f;

    public MaterialCardViewHelper(@NonNull MaterialCardView materialCardView, AttributeSet attributeSet, int i14, int i15) {
        this.f61722a = materialCardView;
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(materialCardView.getContext(), attributeSet, i14, i15);
        this.f61724c = materialShapeDrawable;
        materialShapeDrawable.m51275Q(materialCardView.getContext());
        materialShapeDrawable.m51292g0(-12303292);
        C19006a.b bVarM51342v = materialShapeDrawable.m51263E().m51342v();
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, C18818R.styleable.CardView, i14, C18818R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(C18818R.styleable.CardView_cardCornerRadius)) {
            bVarM51342v.m51366o(typedArrayObtainStyledAttributes.getDimension(C18818R.styleable.CardView_cardCornerRadius, 0.0f));
        }
        this.f61725d = new MaterialShapeDrawable();
        m50294Y(bVarM51342v.m51365m());
        this.f61743v = C73236a.m230852g(materialCardView.getContext(), C18818R.attr.motionEasingLinearInterpolator, C32369a.f121740a);
        this.f61744w = C73236a.m230851f(materialCardView.getContext(), C18818R.attr.motionDurationShort2, 300);
        this.f61745x = C73236a.m230851f(materialCardView.getContext(), C18818R.attr.motionDurationShort1, 300);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public static /* synthetic */ void m50269a(MaterialCardViewHelper materialCardViewHelper, ValueAnimator valueAnimator) {
        materialCardViewHelper.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        materialCardViewHelper.f61731j.setAlpha((int) (255.0f * fFloatValue));
        materialCardViewHelper.f61746y = fFloatValue;
    }

    /* renamed from: A */
    public ColorStateList m50270A() {
        return this.f61735n;
    }

    /* renamed from: B */
    public int m50271B() {
        return this.f61729h;
    }

    @NonNull
    /* renamed from: C */
    public Rect m50272C() {
        return this.f61723b;
    }

    @NonNull
    /* renamed from: D */
    public final Drawable m50273D(Drawable drawable) {
        int iCeil;
        int iCeil2;
        if (this.f61722a.getUseCompatPadding()) {
            iCeil2 = (int) Math.ceil(m50305f());
            iCeil = (int) Math.ceil(m50303e());
        } else {
            iCeil = 0;
            iCeil2 = 0;
        }
        return new InsetDrawable(drawable, iCeil, iCeil2, iCeil, iCeil2) { // from class: com.google.android.material.card.MaterialCardViewHelper.1
            @Override // android.graphics.drawable.Drawable
            public int getMinimumHeight() {
                return -1;
            }

            @Override // android.graphics.drawable.Drawable
            public int getMinimumWidth() {
                return -1;
            }

            @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
            public boolean getPadding(Rect rect) {
                return false;
            }
        };
    }

    /* renamed from: E */
    public boolean m50274E() {
        return this.f61740s;
    }

    /* renamed from: F */
    public boolean m50275F() {
        return this.f61741t;
    }

    /* renamed from: G */
    public final boolean m50276G() {
        return (this.f61728g & 80) == 80;
    }

    /* renamed from: H */
    public final boolean m50277H() {
        return (this.f61728g & 8388613) == 8388613;
    }

    /* renamed from: I */
    public void m50278I(@NonNull TypedArray typedArray) {
        ColorStateList colorStateListM245190a = C78028c.m245190a(this.f61722a.getContext(), typedArray, C18818R.styleable.MaterialCardView_strokeColor);
        this.f61735n = colorStateListM245190a;
        if (colorStateListM245190a == null) {
            this.f61735n = ColorStateList.valueOf(-1);
        }
        this.f61729h = typedArray.getDimensionPixelSize(C18818R.styleable.MaterialCardView_strokeWidth, 0);
        boolean z14 = typedArray.getBoolean(C18818R.styleable.MaterialCardView_android_checkable, false);
        this.f61741t = z14;
        this.f61722a.setLongClickable(z14);
        this.f61733l = C78028c.m245190a(this.f61722a.getContext(), typedArray, C18818R.styleable.MaterialCardView_checkedIconTint);
        m50286Q(C78028c.m245194e(this.f61722a.getContext(), typedArray, C18818R.styleable.MaterialCardView_checkedIcon));
        m50289T(typedArray.getDimensionPixelSize(C18818R.styleable.MaterialCardView_checkedIconSize, 0));
        m50288S(typedArray.getDimensionPixelSize(C18818R.styleable.MaterialCardView_checkedIconMargin, 0));
        this.f61728g = typedArray.getInteger(C18818R.styleable.MaterialCardView_checkedIconGravity, MaterialCardView.CHECKED_ICON_GRAVITY_TOP_END);
        ColorStateList colorStateListM245190a2 = C78028c.m245190a(this.f61722a.getContext(), typedArray, C18818R.styleable.MaterialCardView_rippleColor);
        this.f61732k = colorStateListM245190a2;
        if (colorStateListM245190a2 == null) {
            this.f61732k = ColorStateList.valueOf(C55414a.m172601d(this.f61722a, C18818R.attr.colorControlHighlight));
        }
        m50282M(C78028c.m245190a(this.f61722a.getContext(), typedArray, C18818R.styleable.MaterialCardView_cardForegroundColor));
        m50314j0();
        m50308g0();
        m50316k0();
        this.f61722a.setBackgroundInternal(m50273D(this.f61724c));
        Drawable drawableM50325t = this.f61722a.isClickable() ? m50325t() : this.f61725d;
        this.f61730i = drawableM50325t;
        this.f61722a.setForeground(m50273D(drawableM50325t));
    }

    /* renamed from: J */
    public void m50279J(int i14, int i15) {
        int iCeil;
        int iCeil2;
        int i16;
        int i17;
        if (this.f61737p != null) {
            if (this.f61722a.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(m50305f() * 2.0f);
                iCeil2 = (int) Math.ceil(m50303e() * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i18 = m50277H() ? ((i14 - this.f61726e) - this.f61727f) - iCeil2 : this.f61726e;
            int i19 = m50276G() ? this.f61726e : ((i15 - this.f61726e) - this.f61727f) - iCeil;
            int i24 = m50277H() ? this.f61726e : ((i14 - this.f61726e) - this.f61727f) - iCeil2;
            int i25 = m50276G() ? ((i15 - this.f61726e) - this.f61727f) - iCeil : this.f61726e;
            if (C46023c1.m145044z(this.f61722a) == 1) {
                i17 = i24;
                i16 = i18;
            } else {
                i16 = i24;
                i17 = i18;
            }
            this.f61737p.setLayerInset(2, i17, i25, i16, i19);
        }
    }

    /* renamed from: K */
    public void m50280K(boolean z14) {
        this.f61740s = z14;
    }

    /* renamed from: L */
    public void m50281L(ColorStateList colorStateList) {
        this.f61724c.m51285b0(colorStateList);
    }

    /* renamed from: M */
    public void m50282M(ColorStateList colorStateList) {
        MaterialShapeDrawable materialShapeDrawable = this.f61725d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        materialShapeDrawable.m51285b0(colorStateList);
    }

    /* renamed from: N */
    public void m50283N(boolean z14) {
        this.f61741t = z14;
    }

    /* renamed from: O */
    public void m50284O(boolean z14) {
        m50285P(z14, false);
    }

    /* renamed from: P */
    public void m50285P(boolean z14, boolean z15) {
        Drawable drawable = this.f61731j;
        if (drawable != null) {
            if (z15) {
                m50297b(z14);
            } else {
                drawable.setAlpha(z14 ? SuggestionResultType.REGION : 0);
                this.f61746y = z14 ? 1.0f : 0.0f;
            }
        }
    }

    /* renamed from: Q */
    public void m50286Q(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = C21209a.m62335r(drawable).mutate();
            this.f61731j = drawableMutate;
            C21209a.m62332o(drawableMutate, this.f61733l);
            m50284O(this.f61722a.isChecked());
        } else {
            this.f61731j = f61720A;
        }
        LayerDrawable layerDrawable = this.f61737p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(C18818R.id.mtrl_card_checked_layer_id, this.f61731j);
        }
    }

    /* renamed from: R */
    public void m50287R(int i14) {
        this.f61728g = i14;
        m50279J(this.f61722a.getMeasuredWidth(), this.f61722a.getMeasuredHeight());
    }

    /* renamed from: S */
    public void m50288S(int i14) {
        this.f61726e = i14;
    }

    /* renamed from: T */
    public void m50289T(int i14) {
        this.f61727f = i14;
    }

    /* renamed from: U */
    public void m50290U(ColorStateList colorStateList) {
        this.f61733l = colorStateList;
        Drawable drawable = this.f61731j;
        if (drawable != null) {
            C21209a.m62332o(drawable, colorStateList);
        }
    }

    /* renamed from: V */
    public void m50291V(float f14) {
        m50294Y(this.f61734m.m51343w(f14));
        this.f61730i.invalidateSelf();
        if (m50302d0() || m50300c0()) {
            m50306f0();
        }
        if (m50302d0()) {
            m50312i0();
        }
    }

    /* renamed from: W */
    public void m50292W(float f14) {
        this.f61724c.m51286c0(f14);
        MaterialShapeDrawable materialShapeDrawable = this.f61725d;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.m51286c0(f14);
        }
        MaterialShapeDrawable materialShapeDrawable2 = this.f61739r;
        if (materialShapeDrawable2 != null) {
            materialShapeDrawable2.m51286c0(f14);
        }
    }

    /* renamed from: X */
    public void m50293X(ColorStateList colorStateList) {
        this.f61732k = colorStateList;
        m50314j0();
    }

    /* renamed from: Y */
    public void m50294Y(@NonNull C19006a c19006a) {
        this.f61734m = c19006a;
        this.f61724c.setShapeAppearanceModel(c19006a);
        this.f61724c.m51290f0(!r0.m51278T());
        MaterialShapeDrawable materialShapeDrawable = this.f61725d;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setShapeAppearanceModel(c19006a);
        }
        MaterialShapeDrawable materialShapeDrawable2 = this.f61739r;
        if (materialShapeDrawable2 != null) {
            materialShapeDrawable2.setShapeAppearanceModel(c19006a);
        }
        MaterialShapeDrawable materialShapeDrawable3 = this.f61738q;
        if (materialShapeDrawable3 != null) {
            materialShapeDrawable3.setShapeAppearanceModel(c19006a);
        }
    }

    /* renamed from: Z */
    public void m50295Z(ColorStateList colorStateList) {
        if (this.f61735n == colorStateList) {
            return;
        }
        this.f61735n = colorStateList;
        m50316k0();
    }

    /* renamed from: a0 */
    public void m50296a0(int i14) {
        if (i14 == this.f61729h) {
            return;
        }
        this.f61729h = i14;
        m50316k0();
    }

    /* renamed from: b */
    public void m50297b(boolean z14) {
        float f14 = z14 ? 1.0f : 0.0f;
        float f15 = z14 ? 1.0f - this.f61746y : this.f61746y;
        ValueAnimator valueAnimator = this.f61742u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f61742u = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f61746y, f14);
        this.f61742u = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kl3.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                MaterialCardViewHelper.m50269a(this.f158763d, valueAnimator2);
            }
        });
        this.f61742u.setInterpolator(this.f61743v);
        this.f61742u.setDuration((long) ((z14 ? this.f61744w : this.f61745x) * f15));
        this.f61742u.start();
    }

    /* renamed from: b0 */
    public void m50298b0(int i14, int i15, int i16, int i17) {
        this.f61723b.set(i14, i15, i16, i17);
        m50306f0();
    }

    /* renamed from: c */
    public final float m50299c() {
        return Math.max(Math.max(m50301d(this.f61734m.m51337q(), this.f61724c.m51268J()), m50301d(this.f61734m.m51339s(), this.f61724c.m51269K())), Math.max(m50301d(this.f61734m.m51332k(), this.f61724c.m51311t()), m50301d(this.f61734m.m51330i(), this.f61724c.m51310s())));
    }

    /* renamed from: c0 */
    public final boolean m50300c0() {
        return this.f61722a.getPreventCornerOverlap() && !m50307g();
    }

    /* renamed from: d */
    public final float m50301d(C85706d c85706d, float f14) {
        if (c85706d instanceof C85711i) {
            return (float) ((1.0d - f61721z) * f14);
        }
        if (c85706d instanceof C85707e) {
            return f14 / 2.0f;
        }
        return 0.0f;
    }

    /* renamed from: d0 */
    public final boolean m50302d0() {
        return this.f61722a.getPreventCornerOverlap() && m50307g() && this.f61722a.getUseCompatPadding();
    }

    /* renamed from: e */
    public final float m50303e() {
        return this.f61722a.getMaxCardElevation() + (m50302d0() ? m50299c() : 0.0f);
    }

    /* renamed from: e0 */
    public void m50304e0() {
        Drawable drawable = this.f61730i;
        Drawable drawableM50325t = this.f61722a.isClickable() ? m50325t() : this.f61725d;
        this.f61730i = drawableM50325t;
        if (drawable != drawableM50325t) {
            m50310h0(drawableM50325t);
        }
    }

    /* renamed from: f */
    public final float m50305f() {
        return (this.f61722a.getMaxCardElevation() * 1.5f) + (m50302d0() ? m50299c() : 0.0f);
    }

    /* renamed from: f0 */
    public void m50306f0() {
        int iM50299c = (int) (((m50300c0() || m50302d0()) ? m50299c() : 0.0f) - m50327v());
        MaterialCardView materialCardView = this.f61722a;
        Rect rect = this.f61723b;
        materialCardView.setAncestorContentPadding(rect.left + iM50299c, rect.top + iM50299c, rect.right + iM50299c, rect.bottom + iM50299c);
    }

    /* renamed from: g */
    public final boolean m50307g() {
        return this.f61724c.m51278T();
    }

    /* renamed from: g0 */
    public void m50308g0() {
        this.f61724c.m51284a0(this.f61722a.getCardElevation());
    }

    @NonNull
    /* renamed from: h */
    public final Drawable m50309h() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        MaterialShapeDrawable materialShapeDrawableM50313j = m50313j();
        this.f61738q = materialShapeDrawableM50313j;
        materialShapeDrawableM50313j.m51285b0(this.f61732k);
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, this.f61738q);
        return stateListDrawable;
    }

    /* renamed from: h0 */
    public final void m50310h0(Drawable drawable) {
        if (this.f61722a.getForeground() instanceof InsetDrawable) {
            ((InsetDrawable) this.f61722a.getForeground()).setDrawable(drawable);
        } else {
            this.f61722a.setForeground(m50273D(drawable));
        }
    }

    @NonNull
    /* renamed from: i */
    public final Drawable m50311i() {
        if (!C80033a.f330257a) {
            return m50309h();
        }
        this.f61739r = m50313j();
        return new RippleDrawable(this.f61732k, null, this.f61739r);
    }

    /* renamed from: i0 */
    public void m50312i0() {
        if (!m50274E()) {
            this.f61722a.setBackgroundInternal(m50273D(this.f61724c));
        }
        this.f61722a.setForeground(m50273D(this.f61730i));
    }

    @NonNull
    /* renamed from: j */
    public final MaterialShapeDrawable m50313j() {
        return new MaterialShapeDrawable(this.f61734m);
    }

    /* renamed from: j0 */
    public final void m50314j0() {
        Drawable drawable;
        if (C80033a.f330257a && (drawable = this.f61736o) != null) {
            ((RippleDrawable) drawable).setColor(this.f61732k);
            return;
        }
        MaterialShapeDrawable materialShapeDrawable = this.f61738q;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.m51285b0(this.f61732k);
        }
    }

    /* renamed from: k */
    public void m50315k() {
        Drawable drawable = this.f61736o;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i14 = bounds.bottom;
            this.f61736o.setBounds(bounds.left, bounds.top, bounds.right, i14 - 1);
            this.f61736o.setBounds(bounds.left, bounds.top, bounds.right, i14);
        }
    }

    /* renamed from: k0 */
    public void m50316k0() {
        this.f61725d.m51296i0(this.f61729h, this.f61735n);
    }

    @NonNull
    /* renamed from: l */
    public MaterialShapeDrawable m50317l() {
        return this.f61724c;
    }

    /* renamed from: m */
    public ColorStateList m50318m() {
        return this.f61724c.m51315x();
    }

    /* renamed from: n */
    public ColorStateList m50319n() {
        return this.f61725d.m51315x();
    }

    /* renamed from: o */
    public Drawable m50320o() {
        return this.f61731j;
    }

    /* renamed from: p */
    public int m50321p() {
        return this.f61728g;
    }

    /* renamed from: q */
    public int m50322q() {
        return this.f61726e;
    }

    /* renamed from: r */
    public int m50323r() {
        return this.f61727f;
    }

    /* renamed from: s */
    public ColorStateList m50324s() {
        return this.f61733l;
    }

    @NonNull
    /* renamed from: t */
    public final Drawable m50325t() {
        if (this.f61736o == null) {
            this.f61736o = m50311i();
        }
        if (this.f61737p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f61736o, this.f61725d, this.f61731j});
            this.f61737p = layerDrawable;
            layerDrawable.setId(2, C18818R.id.mtrl_card_checked_layer_id);
        }
        return this.f61737p;
    }

    /* renamed from: u */
    public float m50326u() {
        return this.f61724c.m51268J();
    }

    /* renamed from: v */
    public final float m50327v() {
        if (this.f61722a.getPreventCornerOverlap() && this.f61722a.getUseCompatPadding()) {
            return (float) ((1.0d - f61721z) * this.f61722a.getCardViewRadius());
        }
        return 0.0f;
    }

    /* renamed from: w */
    public float m50328w() {
        return this.f61724c.m51316y();
    }

    /* renamed from: x */
    public ColorStateList m50329x() {
        return this.f61732k;
    }

    /* renamed from: y */
    public C19006a m50330y() {
        return this.f61734m;
    }

    /* renamed from: z */
    public int m50331z() {
        ColorStateList colorStateList = this.f61735n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }
}

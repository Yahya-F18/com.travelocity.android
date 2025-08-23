package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.cardview.C1732R;

/* loaded from: classes.dex */
public class CardView extends FrameLayout {
    private static final int[] COLOR_BACKGROUND_ATTR = {R.attr.colorBackground};
    private static final InterfaceC1736c IMPL;
    private final InterfaceC1735b mCardViewDelegate;
    private boolean mCompatPadding;
    final Rect mContentPadding;
    private boolean mPreventCornerOverlap;
    final Rect mShadowBounds;
    int mUserSetMinHeight;
    int mUserSetMinWidth;

    /* renamed from: androidx.cardview.widget.CardView$a */
    public class C1733a implements InterfaceC1735b {

        /* renamed from: a */
        public Drawable f8481a;

        public C1733a() {
        }

        @Override // androidx.cardview.widget.InterfaceC1735b
        /* renamed from: a */
        public void mo5940a(int i14, int i15, int i16, int i17) {
            CardView.this.mShadowBounds.set(i14, i15, i16, i17);
            CardView cardView = CardView.this;
            Rect rect = cardView.mContentPadding;
            CardView.super.setPadding(i14 + rect.left, i15 + rect.top, i16 + rect.right, i17 + rect.bottom);
        }

        @Override // androidx.cardview.widget.InterfaceC1735b
        /* renamed from: b */
        public boolean mo5941b() {
            return CardView.this.getUseCompatPadding();
        }

        @Override // androidx.cardview.widget.InterfaceC1735b
        /* renamed from: c */
        public void mo5942c(Drawable drawable) {
            this.f8481a = drawable;
            CardView.this.setBackgroundDrawable(drawable);
        }

        @Override // androidx.cardview.widget.InterfaceC1735b
        /* renamed from: d */
        public Drawable mo5943d() {
            return this.f8481a;
        }

        @Override // androidx.cardview.widget.InterfaceC1735b
        /* renamed from: e */
        public boolean mo5944e() {
            return CardView.this.getPreventCornerOverlap();
        }

        @Override // androidx.cardview.widget.InterfaceC1735b
        /* renamed from: f */
        public View mo5945f() {
            return CardView.this;
        }
    }

    static {
        C1734a c1734a = new C1734a();
        IMPL = c1734a;
        c1734a.mo5970n();
    }

    public CardView(@NonNull Context context) {
        this(context, null);
    }

    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return IMPL.mo5966j(this.mCardViewDelegate);
    }

    public float getCardElevation() {
        return IMPL.mo5960d(this.mCardViewDelegate);
    }

    public int getContentPaddingBottom() {
        return this.mContentPadding.bottom;
    }

    public int getContentPaddingLeft() {
        return this.mContentPadding.left;
    }

    public int getContentPaddingRight() {
        return this.mContentPadding.right;
    }

    public int getContentPaddingTop() {
        return this.mContentPadding.top;
    }

    public float getMaxCardElevation() {
        return IMPL.mo5958b(this.mCardViewDelegate);
    }

    public boolean getPreventCornerOverlap() {
        return this.mPreventCornerOverlap;
    }

    public float getRadius() {
        return IMPL.mo5957a(this.mCardViewDelegate);
    }

    public boolean getUseCompatPadding() {
        return this.mCompatPadding;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i14, int i15) {
        if (IMPL instanceof C1734a) {
            super.onMeasure(i14, i15);
            return;
        }
        int mode = View.MeasureSpec.getMode(i14);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i14 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.mo5962f(this.mCardViewDelegate)), View.MeasureSpec.getSize(i14)), mode);
        }
        int mode2 = View.MeasureSpec.getMode(i15);
        if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
            i15 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.mo5959c(this.mCardViewDelegate)), View.MeasureSpec.getSize(i15)), mode2);
        }
        super.onMeasure(i14, i15);
    }

    public void setCardBackgroundColor(int i14) {
        IMPL.mo5971o(this.mCardViewDelegate, ColorStateList.valueOf(i14));
    }

    public void setCardElevation(float f14) {
        IMPL.mo5965i(this.mCardViewDelegate, f14);
    }

    public void setContentPadding(int i14, int i15, int i16, int i17) {
        this.mContentPadding.set(i14, i15, i16, i17);
        IMPL.mo5961e(this.mCardViewDelegate);
    }

    public void setMaxCardElevation(float f14) {
        IMPL.mo5963g(this.mCardViewDelegate, f14);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i14) {
        this.mUserSetMinHeight = i14;
        super.setMinimumHeight(i14);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i14) {
        this.mUserSetMinWidth = i14;
        super.setMinimumWidth(i14);
    }

    public void setPreventCornerOverlap(boolean z14) {
        if (z14 != this.mPreventCornerOverlap) {
            this.mPreventCornerOverlap = z14;
            IMPL.mo5967k(this.mCardViewDelegate);
        }
    }

    public void setRadius(float f14) {
        IMPL.mo5964h(this.mCardViewDelegate, f14);
    }

    public void setUseCompatPadding(boolean z14) {
        if (this.mCompatPadding != z14) {
            this.mCompatPadding = z14;
            IMPL.mo5969m(this.mCardViewDelegate);
        }
    }

    public CardView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1732R.attr.cardViewStyle);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        IMPL.mo5971o(this.mCardViewDelegate, colorStateList);
    }

    public CardView(@NonNull Context context, AttributeSet attributeSet, int i14) throws Resources.NotFoundException {
        int color;
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i14);
        Rect rect = new Rect();
        this.mContentPadding = rect;
        this.mShadowBounds = new Rect();
        C1733a c1733a = new C1733a();
        this.mCardViewDelegate = c1733a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1732R.styleable.CardView, i14, C1732R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(C1732R.styleable.CardView_cardBackgroundColor)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(C1732R.styleable.CardView_cardBackgroundColor);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(COLOR_BACKGROUND_ATTR);
            int color2 = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color2, fArr);
            if (fArr[2] > 0.5f) {
                color = getResources().getColor(C1732R.color.cardview_light_background);
            } else {
                color = getResources().getColor(C1732R.color.cardview_dark_background);
            }
            colorStateListValueOf = ColorStateList.valueOf(color);
        }
        ColorStateList colorStateList = colorStateListValueOf;
        float dimension = typedArrayObtainStyledAttributes.getDimension(C1732R.styleable.CardView_cardCornerRadius, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(C1732R.styleable.CardView_cardElevation, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(C1732R.styleable.CardView_cardMaxElevation, 0.0f);
        this.mCompatPadding = typedArrayObtainStyledAttributes.getBoolean(C1732R.styleable.CardView_cardUseCompatPadding, false);
        this.mPreventCornerOverlap = typedArrayObtainStyledAttributes.getBoolean(C1732R.styleable.CardView_cardPreventCornerOverlap, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1732R.styleable.CardView_contentPadding, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1732R.styleable.CardView_contentPaddingLeft, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1732R.styleable.CardView_contentPaddingTop, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1732R.styleable.CardView_contentPaddingRight, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1732R.styleable.CardView_contentPaddingBottom, dimensionPixelSize);
        float f14 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.mUserSetMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1732R.styleable.CardView_android_minWidth, 0);
        this.mUserSetMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1732R.styleable.CardView_android_minHeight, 0);
        typedArrayObtainStyledAttributes.recycle();
        IMPL.mo5968l(c1733a, context, colorStateList, dimension, dimension2, f14);
    }

    @Override // android.view.View
    public void setPadding(int i14, int i15, int i16, int i17) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i14, int i15, int i16, int i17) {
    }
}

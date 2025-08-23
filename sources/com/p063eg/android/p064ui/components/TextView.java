package com.p063eg.android.p064ui.components;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.expediagroup.egds.tokens.AbstractC18527l;

/* loaded from: classes17.dex */
public class TextView extends AppCompatTextView {
    private static final int BOLD = 1;
    private static final int LIGHT = 2;
    private static final int MEDIUM = 3;
    private static final int NORMAL = 0;
    private int cornerRadius;
    private int lineHeight;
    private Path path;
    private boolean wrapText;

    /* renamed from: com.eg.android.ui.components.TextView$b */
    public static class C8879b {

        /* renamed from: a */
        public int f44350a;

        public C8879b() {
            this.f44350a = 0;
        }
    }

    public TextView(Context context) throws Resources.NotFoundException {
        super(context);
        this.wrapText = false;
        init(context, null, 0);
    }

    private float getMaxLineWidth(Layout layout) {
        int lineCount = layout.getLineCount();
        float lineMax = 0.0f;
        for (int i14 = 0; i14 < lineCount; i14++) {
            if (layout.getLineWidth(i14) > lineMax) {
                lineMax = layout.getLineMax(i14) + layout.getPrimaryHorizontal(i14);
            }
        }
        return lineMax;
    }

    private void init(Context context, AttributeSet attributeSet, int i14) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8877R.styleable.TextView, i14, 0);
        C8879b c8879b = new C8879b();
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C8877R.styleable.TextView_android_textAppearance, 0);
        if (resourceId != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, C8877R.styleable.TextAppearance);
            c8879b.f44350a = typedArrayObtainStyledAttributes2.getInt(C8877R.styleable.TextAppearance_textWeight, 0);
            typedArrayObtainStyledAttributes2.recycle();
        }
        c8879b.f44350a = typedArrayObtainStyledAttributes.getInt(C8877R.styleable.TextView_textWeight, c8879b.f44350a);
        int color = typedArrayObtainStyledAttributes.getColor(C8877R.styleable.TextView_drawableTintColor, 0);
        this.wrapText = typedArrayObtainStyledAttributes.getBoolean(C8877R.styleable.TextView_wrapText, false);
        this.cornerRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8877R.styleable.TextView_cornerRadius, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8877R.styleable.TextView_android_lineHeight, getLineHeight());
        this.lineHeight = dimensionPixelSize;
        if (dimensionPixelSize != getLineHeight()) {
            setLineHeight(this.lineHeight);
        }
        boolean z14 = typedArrayObtainStyledAttributes.getBoolean(C8877R.styleable.TextView_strikethrough, false);
        typedArrayObtainStyledAttributes.recycle();
        setTypefaceByStyle(c8879b.f44350a);
        if (color != 0 && getCompoundDrawables()[0] != null) {
            setTintedDrawable(getCompoundDrawables()[0], color);
        }
        if (z14) {
            setPaintFlags(getPaintFlags() | 16);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (this.cornerRadius <= 0 || this.path == null) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(this.path);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i14, int i15) {
        Layout layout;
        super.onMeasure(i14, i15);
        if (!this.wrapText || (layout = getLayout()) == null) {
            return;
        }
        setMeasuredDimension(((int) Math.ceil(getMaxLineWidth(layout))) + getCompoundPaddingLeft() + getCompoundPaddingRight(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void onSizeChanged(int i14, int i15, int i16, int i17) {
        super.onSizeChanged(i14, i15, i16, i17);
        if (this.cornerRadius > 0) {
            Path path = new Path();
            this.path = path;
            RectF rectF = new RectF(0.0f, 0.0f, i14, i15);
            int i18 = this.cornerRadius;
            path.addRoundRect(rectF, i18, i18, Path.Direction.CW);
        }
    }

    public void setCompoundDrawablesTint(int i14) {
        for (Drawable drawable : getCompoundDrawables()) {
            if (drawable != null) {
                drawable.mutate().setColorFilter(new PorterDuffColorFilter(i14, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setLineHeight(int i14) {
        if (i14 > 0) {
            setLineSpacing(i14 - getTextSize(), getResources().getConfiguration().fontScale);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextAppearance(Context context, int i14) throws Resources.NotFoundException {
        super.setTextAppearance(context, i14);
        C8879b c8879b = new C8879b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i14, C8877R.styleable.TextAppearance);
        c8879b.f44350a = typedArrayObtainStyledAttributes.getInt(C8877R.styleable.TextAppearance_textWeight, 0);
        typedArrayObtainStyledAttributes.recycle();
        setTypefaceByStyle(c8879b.f44350a);
    }

    public void setTintedDrawable(Drawable drawable, int i14) {
        drawable.setColorFilter(new PorterDuffColorFilter(i14, PorterDuff.Mode.SRC_IN));
        setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public void setTypeface(AbstractC18527l abstractC18527l) {
        if (isInEditMode()) {
            return;
        }
        setTypeface(abstractC18527l.getTypeface());
    }

    public void setTypefaceByStyle(int i14) {
        if (i14 == 0) {
            setTypeface(new AbstractC18527l.d(getContext()));
            return;
        }
        if (i14 == 1) {
            setTypeface(new AbstractC18527l.a(getContext()));
            return;
        }
        if (i14 == 2) {
            setTypeface(new AbstractC18527l.b(getContext()));
        } else if (i14 != 3) {
            setTypeface(new AbstractC18527l.d(getContext()));
        } else {
            setTypeface(new AbstractC18527l.c(getContext()));
        }
    }

    public TextView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.wrapText = false;
        init(context, attributeSet, 0);
    }

    public TextView(Context context, AttributeSet attributeSet, int i14) throws Resources.NotFoundException {
        super(context, attributeSet, i14);
        this.wrapText = false;
        init(context, attributeSet, i14);
    }
}

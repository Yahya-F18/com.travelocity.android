package com.expediagroup.egds.components.core.views;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.Layout;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.C3778i;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.AbstractC18527l;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sb3.EnumC68197v;

/* compiled from: EGDSTextView.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u000eJ\u0019\u0010\u0014\u001a\u00020\f2\b\b\u0001\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\f2\b\b\u0001\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u0019\u0010\u0019\u001a\u00020\f2\b\b\u0001\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0015J\u001f\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\"\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b(\u0010\u0015J\u0015\u0010+\u001a\u00020\f2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\f2\b\b\u0001\u0010-\u001a\u00020\u0006¢\u0006\u0004\b.\u0010\u0015J\u0017\u00102\u001a\u0002012\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b2\u00103R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00109R\u0016\u0010=\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010?\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010<R\u0016\u0010A\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010<¨\u0006B"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/views/EGDSTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/content/res/TypedArray;", C20314k.a.f69536h, "", "e", "(Landroid/content/res/TypedArray;)V", "setStrikeThrough", "setDrawableTint", "setTextLineHeight", "setTypeFaceWeight", "style", "setTypeFaceByStyle", "(I)V", "lineHeight", "setLineHeight", "resId", "setTextAppearance", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "oldWidth", "oldHeight", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "setTypefaceByWeight", "Lcom/expediagroup/egds/tokens/l;", "font", "setTypeFaceByFont", "(Lcom/expediagroup/egds/tokens/l;)V", "color", "setCompoundDrawablesTint", "Landroid/text/Layout;", "layout", "", "getMaxLineWidth", "(Landroid/text/Layout;)F", "", "d", "Z", "_wrapText", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "_path", PhoneLaunchActivity.TAG, "I", "_cornerRadius", "g", "_lineHeight", "h", "_textWeight", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes7.dex */
public class EGDSTextView extends AppCompatTextView {

    /* renamed from: d, reason: from kotlin metadata */
    public boolean _wrapText;

    /* renamed from: e, reason: from kotlin metadata */
    public Path _path;

    /* renamed from: f, reason: from kotlin metadata */
    public int _cornerRadius;

    /* renamed from: g, reason: from kotlin metadata */
    public int _lineHeight;

    /* renamed from: h, reason: from kotlin metadata */
    public int _textWeight;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EGDSTextView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: e */
    private final void m46710e(TypedArray attributes) throws Resources.NotFoundException {
        this._wrapText = attributes.getBoolean(C18376R.styleable.EGDSTextView_wrapText, false);
        this._cornerRadius = attributes.getDimensionPixelSize(C18376R.styleable.EGDSTextView_cornerRadius, 0);
        setTypeFaceWeight(attributes);
        setTextLineHeight(attributes);
        setDrawableTint(attributes);
        setStrikeThrough(attributes);
    }

    private final void setDrawableTint(TypedArray attributes) {
        int color = attributes.getColor(C18376R.styleable.EGDSTextView_drawableTintColor, 0);
        if (color != 0) {
            setCompoundDrawablesTint(color);
        }
    }

    private final void setStrikeThrough(TypedArray attributes) {
        if (attributes.getBoolean(C18376R.styleable.EGDSTextView_strikethrough, false)) {
            setPaintFlags(getPaintFlags() | 16);
        }
    }

    private final void setTextLineHeight(TypedArray attributes) {
        int dimensionPixelSize = attributes.getDimensionPixelSize(C18376R.styleable.EGDSTextView_lineHeight, getLineHeight());
        this._lineHeight = dimensionPixelSize;
        if (dimensionPixelSize != getLineHeight()) {
            setLineHeight(this._lineHeight);
        }
    }

    private final void setTypeFaceByStyle(int style) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(style, C18376R.styleable.EGDSTextAppearance);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setTypefaceByWeight(typedArrayObtainStyledAttributes.getInt(C18376R.styleable.EGDSTextAppearance_textWeight, this._textWeight));
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void setTypeFaceWeight(TypedArray attributes) throws Resources.NotFoundException {
        this._textWeight = attributes.getInt(C18376R.styleable.EGDSTextView_textWeight, this._textWeight);
        int resourceId = attributes.getResourceId(C18376R.styleable.EGDSTextView_android_textAppearance, 0);
        if (resourceId != 0) {
            setTypeFaceByStyle(resourceId);
        } else {
            setTypefaceByWeight(this._textWeight);
        }
    }

    @Override // android.view.View
    public void draw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Path path = this._path;
        if (this._cornerRadius <= 0 || path == null) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(path);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    public final float getMaxLineWidth(Layout layout) {
        int lineCount = layout.getLineCount();
        float lineMax = 0.0f;
        for (int i14 = 0; i14 < lineCount; i14++) {
            if (layout.getLineWidth(i14) > lineMax) {
                lineMax = layout.getLineMax(i14) + layout.getPrimaryHorizontal(i14);
            }
        }
        return lineMax;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (!this._wrapText || getLayout() == null) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(getLayout(), "getLayout(...)");
        setMeasuredDimension(((int) Math.ceil(getMaxLineWidth(r1))) + getCompoundPaddingLeft() + getCompoundPaddingRight(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void onSizeChanged(int width, int height, int oldWidth, int oldHeight) {
        super.onSizeChanged(width, height, oldWidth, oldHeight);
        if (this._cornerRadius > 0) {
            Path path = new Path();
            this._path = path;
            RectF rectF = new RectF(0.0f, 0.0f, width, height);
            int i14 = this._cornerRadius;
            path.addRoundRect(rectF, i14, i14, Path.Direction.CW);
        }
    }

    public final void setCompoundDrawablesTint(int color) {
        C3778i.m16631g(this, ColorStateList.valueOf(color));
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setLineHeight(int lineHeight) {
        if (lineHeight > 0) {
            setLineSpacing(lineHeight - getTextSize(), getResources().getConfiguration().fontScale);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int resId) throws Resources.NotFoundException {
        super.setTextAppearance(resId);
        setTypeFaceByStyle(resId);
    }

    public final void setTypeFaceByFont(@NotNull AbstractC18527l font) {
        Intrinsics.checkNotNullParameter(font, "font");
        if (isInEditMode()) {
            return;
        }
        setTypeface(font.getTypeface());
    }

    public final void setTypefaceByWeight(int style) {
        AbstractC18527l dVar;
        if (style == EnumC68197v.f272868e.ordinal()) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            dVar = new AbstractC18527l.a(context);
        } else if (style == EnumC68197v.f272869f.ordinal()) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            dVar = new AbstractC18527l.b(context2);
        } else if (style == EnumC68197v.f272870g.ordinal()) {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            dVar = new AbstractC18527l.c(context3);
        } else if (style == EnumC68197v.f272867d.ordinal()) {
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            dVar = new AbstractC18527l.d(context4);
        } else {
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            dVar = new AbstractC18527l.d(context5);
        }
        setTypeFaceByFont(dVar);
    }

    public /* synthetic */ EGDSTextView(Context context, AttributeSet attributeSet, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i15 & 2) != 0 ? null : attributeSet, (i15 & 4) != 0 ? 0 : i14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EGDSTextView(@NotNull Context context, AttributeSet attributeSet, int i14) throws Resources.NotFoundException {
        super(context, attributeSet, i14);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18376R.styleable.EGDSTextView, i14, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        m46710e(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }
}

package com.expedia.android.design.component;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSScrim.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 42\u00020\u0001:\u00014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0019\u001a\u00020\u001aH\u0003J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010 \u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020#H\u0014J\u0018\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u0014H\u0014J\b\u0010'\u001a\u00020\u001aH\u0002J\b\u0010(\u001a\u00020\u001aH\u0002J\u0015\u00102\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b3R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010)\u001a\u00020\u0012*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0018\u0010,\u001a\u00020\u0012*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010+R\u0018\u0010.\u001a\u00020\u0012*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u0010+R\u0018\u00100\u001a\u00020\u0012*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u0010+¨\u00065"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSScrim;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getAttrs", "()Landroid/util/AttributeSet;", "staticPaint", "Landroid/graphics/Paint;", "percentagePaint", "staticBounds", "Landroid/graphics/Rect;", "percentageBounds", "staticStops", "", "", "staticColors", "", "percentageStops", "percentageColors", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "gradientType", "setupAttributes", "", "isMissingGradientAttributes", "", C20314k.a.f69536h, "Landroid/content/res/TypedArray;", "setupStopsAndColorsForStaticLengthGradient", "setupStopsAndColorsForDynamicLengthGradient", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "setupGradientBounds", "setupGradientShaders", "x0", "getX0", "(Landroid/graphics/Rect;)F", "x1", "getX1", "y0", "getY0", "y1", "getY1", "doOnDraw", "doOnDraw$design_release", "Companion", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class UDSScrim extends View {
    private static final int BOTTOM_TO_TOP = 0;
    private static final int LEFT_TO_RIGHT = 90;
    private static final int RIGHT_TO_LEFT = 270;
    private static final int TOP_TO_BOTTOM = 180;
    private static final int TYPE_DYNAMIC_LENGTH = 2;
    private static final int TYPE_SOLID_COLOR = 0;
    private static final int TYPE_STATIC_LENGTH = 1;

    @NotNull
    private final AttributeSet attrs;
    private int direction;
    private int gradientType;

    @NotNull
    private final Rect percentageBounds;

    @NotNull
    private final List<Integer> percentageColors;

    @NotNull
    private final Paint percentagePaint;

    @NotNull
    private final List<Float> percentageStops;

    @NotNull
    private final Rect staticBounds;

    @NotNull
    private final List<Integer> staticColors;

    @NotNull
    private final Paint staticPaint;

    @NotNull
    private final List<Float> staticStops;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSScrim(@NotNull Context context, @NotNull AttributeSet attrs) throws Resources.NotFoundException {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.attrs = attrs;
        Paint paint = new Paint();
        this.staticPaint = paint;
        Paint paint2 = new Paint();
        this.percentagePaint = paint2;
        this.staticBounds = new Rect();
        this.percentageBounds = new Rect();
        this.staticStops = new ArrayList();
        this.staticColors = new ArrayList();
        this.percentageStops = new ArrayList();
        this.percentageColors = new ArrayList();
        this.direction = TOP_TO_BOTTOM;
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint2.setAntiAlias(true);
        paint2.setStyle(style);
        setupAttributes();
    }

    private final float getX0(Rect rect) {
        return this.direction == RIGHT_TO_LEFT ? rect.right : rect.left;
    }

    private final float getX1(Rect rect) {
        return this.direction == 90 ? rect.right : rect.left;
    }

    private final float getY0(Rect rect) {
        return this.direction == 0 ? rect.bottom : rect.top;
    }

    private final float getY1(Rect rect) {
        return this.direction == TOP_TO_BOTTOM ? rect.bottom : rect.top;
    }

    private final boolean isMissingGradientAttributes(TypedArray attributes) {
        return (attributes.hasValue(C18515R.styleable.Scrim_scrim__stops) && attributes.hasValue(C18515R.styleable.Scrim_scrim__colors)) ? false : true;
    }

    @SuppressLint({"CustomViewStyleable"})
    private final void setupAttributes() throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(this.attrs, C18515R.styleable.Scrim);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int integer = typedArrayObtainStyledAttributes.getInteger(C18515R.styleable.Scrim_scrim__gradient_type, 0);
        this.gradientType = integer;
        if (integer == 0 || isMissingGradientAttributes(typedArrayObtainStyledAttributes)) {
            this.gradientType = 0;
        } else {
            int i14 = this.gradientType;
            if (i14 == 1) {
                setupStopsAndColorsForStaticLengthGradient(typedArrayObtainStyledAttributes);
            } else if (i14 == 2) {
                setupStopsAndColorsForDynamicLengthGradient(typedArrayObtainStyledAttributes);
            }
        }
        int i15 = C18515R.styleable.Scrim_scrim__direction;
        int i16 = TOP_TO_BOTTOM;
        int integer2 = typedArrayObtainStyledAttributes.getInteger(i15, TOP_TO_BOTTOM);
        if (integer2 == 0 || integer2 == 90 || integer2 == TOP_TO_BOTTOM || integer2 == RIGHT_TO_LEFT) {
            i16 = integer2;
        }
        this.direction = i16;
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void setupGradientBounds() {
        int iFloatValue = (int) ((Number) CollectionsKt.m123304G0(this.staticStops)).floatValue();
        int i14 = this.direction;
        if (i14 == 0) {
            this.staticBounds.top = getMeasuredHeight() - iFloatValue;
            Rect rect = this.staticBounds;
            rect.left = 0;
            rect.right = getMeasuredWidth();
            this.staticBounds.bottom = getMeasuredHeight();
            Rect rect2 = this.percentageBounds;
            rect2.top = 0;
            rect2.left = 0;
            rect2.right = getMeasuredWidth();
            this.percentageBounds.bottom = this.staticBounds.top;
            return;
        }
        if (i14 == 90) {
            Rect rect3 = this.staticBounds;
            rect3.top = 0;
            rect3.left = 0;
            rect3.right = iFloatValue;
            rect3.bottom = getMeasuredHeight();
            Rect rect4 = this.percentageBounds;
            rect4.top = 0;
            rect4.left = this.staticBounds.right;
            rect4.right = getMeasuredWidth();
            this.percentageBounds.bottom = getMeasuredHeight();
            return;
        }
        if (i14 != RIGHT_TO_LEFT) {
            Rect rect5 = this.staticBounds;
            rect5.top = 0;
            rect5.left = 0;
            rect5.right = getMeasuredWidth();
            this.staticBounds.bottom = iFloatValue;
            Rect rect6 = this.percentageBounds;
            rect6.top = iFloatValue;
            rect6.left = 0;
            rect6.right = getMeasuredWidth();
            this.percentageBounds.bottom = getMeasuredHeight();
            return;
        }
        Rect rect7 = this.staticBounds;
        rect7.top = 0;
        rect7.left = getMeasuredWidth() - iFloatValue;
        this.staticBounds.right = getMeasuredWidth();
        this.staticBounds.bottom = getMeasuredHeight();
        Rect rect8 = this.percentageBounds;
        rect8.top = 0;
        rect8.left = 0;
        rect8.right = this.staticBounds.left;
        rect8.bottom = getMeasuredHeight();
    }

    private final void setupGradientShaders() {
        float fFloatValue = ((Number) CollectionsKt.m123304G0(this.staticStops)).floatValue();
        if (fFloatValue > 0.0f) {
            int[] iArrP1 = CollectionsKt.m123350p1(this.staticColors);
            List<Float> list = this.staticStops;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Float.valueOf(((Number) it.next()).floatValue() / fFloatValue));
            }
            this.staticPaint.setShader(new LinearGradient(getX0(this.staticBounds), getY0(this.staticBounds), getX1(this.staticBounds), getY1(this.staticBounds), iArrP1, CollectionsKt.m123346n1(arrayList), Shader.TileMode.CLAMP));
        }
        this.percentagePaint.setShader(new LinearGradient(getX0(this.percentageBounds), getY0(this.percentageBounds), getX1(this.percentageBounds), getY1(this.percentageBounds), CollectionsKt.m123350p1(this.percentageColors), CollectionsKt.m123346n1(this.percentageStops), Shader.TileMode.CLAMP));
    }

    private final void setupStopsAndColorsForDynamicLengthGradient(TypedArray attributes) throws Resources.NotFoundException {
        this.staticStops.add(Float.valueOf(0.0f));
        this.staticColors.add(0);
        TypedArray typedArrayObtainTypedArray = getResources().obtainTypedArray(attributes.getResourceId(C18515R.styleable.Scrim_scrim__stops, 0));
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainTypedArray, "obtainTypedArray(...)");
        int length = typedArrayObtainTypedArray.length();
        for (int i14 = 0; i14 < length; i14++) {
            this.percentageStops.add(Float.valueOf(typedArrayObtainTypedArray.getFloat(i14, 0.0f)));
        }
        typedArrayObtainTypedArray.recycle();
        if (this.percentageStops.size() < 2) {
            throw new IllegalStateException("stops must have at least two elements");
        }
        TypedArray typedArrayObtainTypedArray2 = getResources().obtainTypedArray(attributes.getResourceId(C18515R.styleable.Scrim_scrim__colors, 0));
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainTypedArray2, "obtainTypedArray(...)");
        int length2 = typedArrayObtainTypedArray2.length();
        for (int i15 = 0; i15 < length2; i15++) {
            this.percentageColors.add(Integer.valueOf(typedArrayObtainTypedArray2.getColor(i15, 0)));
        }
        typedArrayObtainTypedArray2.recycle();
        if (this.percentageStops.size() != this.percentageColors.size()) {
            throw new IllegalStateException("colors and stops must have the same number of elements");
        }
    }

    private final void setupStopsAndColorsForStaticLengthGradient(TypedArray attributes) throws Resources.NotFoundException {
        TypedArray typedArrayObtainTypedArray = getResources().obtainTypedArray(attributes.getResourceId(C18515R.styleable.Scrim_scrim__stops, 0));
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainTypedArray, "obtainTypedArray(...)");
        int length = typedArrayObtainTypedArray.length();
        for (int i14 = 0; i14 < length; i14++) {
            this.staticStops.add(Float.valueOf(typedArrayObtainTypedArray.getDimension(i14, 0.0f)));
        }
        typedArrayObtainTypedArray.recycle();
        if (this.staticStops.size() < 2) {
            throw new IllegalStateException("stops must have at least two elements");
        }
        TypedArray typedArrayObtainTypedArray2 = getResources().obtainTypedArray(attributes.getResourceId(C18515R.styleable.Scrim_scrim__colors, 0));
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainTypedArray2, "obtainTypedArray(...)");
        int length2 = typedArrayObtainTypedArray2.length();
        for (int i15 = 0; i15 < length2; i15++) {
            this.staticColors.add(Integer.valueOf(typedArrayObtainTypedArray2.getColor(i15, 0)));
        }
        typedArrayObtainTypedArray2.recycle();
        if (this.staticStops.size() != this.staticColors.size()) {
            throw new IllegalStateException("colors and stops must have the same number of elements");
        }
        this.percentageStops.add(Float.valueOf(0.0f));
        this.percentageStops.add(Float.valueOf(1.0f));
        int iIntValue = ((Number) CollectionsKt.m123304G0(this.staticColors)).intValue();
        this.percentageColors.add(Integer.valueOf(iIntValue));
        this.percentageColors.add(Integer.valueOf(iIntValue));
    }

    public final void doOnDraw$design_release(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        draw(canvas);
    }

    @NotNull
    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.gradientType != 0) {
            if (this.staticBounds.height() > 0) {
                canvas.drawRect(this.staticBounds, this.staticPaint);
            }
            if (this.percentageBounds.height() > 0) {
                canvas.drawRect(this.percentageBounds, this.percentagePaint);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (this.gradientType != 0) {
            setupGradientBounds();
            setupGradientShaders();
        }
    }
}

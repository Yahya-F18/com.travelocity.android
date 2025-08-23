package com.expediagroup.egds.components.core.views;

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
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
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

/* compiled from: Scrim.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u0007\n\u0002\b\u0018\b\u0007\u0018\u0000 @2\u00020\u0001:\u00018B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u0018J\u000f\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010!R\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010!R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010%R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010%R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00120(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010+R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010+R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00120(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010+R\u0016\u00105\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00104R\u0018\u0010:\u001a\u00020)*\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0018\u0010<\u001a\u00020)*\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u00109R\u0018\u0010>\u001a\u00020)*\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u00109R\u0018\u0010?\u001a\u00020)*\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u00109¨\u0006A"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/views/Scrim;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/content/res/TypedArray;", C20314k.a.f69536h, "", "setupStopsAndColorsForStaticLengthGradient", "(Landroid/content/res/TypedArray;)V", "setupStopsAndColorsForDynamicLengthGradient", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", PhoneLaunchActivity.TAG, "()V", "", "e", "(Landroid/content/res/TypedArray;)Z", "g", "h", "d", "Landroid/util/AttributeSet;", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "staticPaint", "percentagePaint", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "staticBounds", "percentageBounds", "", "", "i", "Ljava/util/List;", "staticStops", "j", "staticColors", "k", "percentageStops", "l", "percentageColors", "m", "I", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "n", "gradientType", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/graphics/Rect;)F", "x0", "b", "x1", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "y0", "y1", "o", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes7.dex */
public final class Scrim extends View {

    /* renamed from: p */
    public static final int f58886p = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AttributeSet attrs;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Paint staticPaint;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Paint percentagePaint;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Rect staticBounds;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Rect percentageBounds;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<Float> staticStops;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> staticColors;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final List<Float> percentageStops;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> percentageColors;

    /* renamed from: m, reason: from kotlin metadata */
    public int direction;

    /* renamed from: n, reason: from kotlin metadata */
    public int gradientType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Scrim(@NotNull Context context, @NotNull AttributeSet attrs) throws Resources.NotFoundException {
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
        this.direction = 180;
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint2.setAntiAlias(true);
        paint2.setStyle(style);
        m46716f();
    }

    private final void setupStopsAndColorsForDynamicLengthGradient(TypedArray attributes) throws Resources.NotFoundException {
        this.staticStops.add(Float.valueOf(0.0f));
        this.staticColors.add(0);
        TypedArray typedArrayObtainTypedArray = getResources().obtainTypedArray(attributes.getResourceId(C18376R.styleable.Scrim_scrim__stops, 0));
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainTypedArray, "obtainTypedArray(...)");
        int length = typedArrayObtainTypedArray.length();
        for (int i14 = 0; i14 < length; i14++) {
            this.percentageStops.add(Float.valueOf(typedArrayObtainTypedArray.getFloat(i14, 0.0f)));
        }
        typedArrayObtainTypedArray.recycle();
        if (this.percentageStops.size() < 2) {
            throw new IllegalStateException("stops must have at least two elements");
        }
        TypedArray typedArrayObtainTypedArray2 = getResources().obtainTypedArray(attributes.getResourceId(C18376R.styleable.Scrim_scrim__colors, 0));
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
        TypedArray typedArrayObtainTypedArray = getResources().obtainTypedArray(attributes.getResourceId(C18376R.styleable.Scrim_scrim__stops, 0));
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainTypedArray, "obtainTypedArray(...)");
        int length = typedArrayObtainTypedArray.length();
        for (int i14 = 0; i14 < length; i14++) {
            this.staticStops.add(Float.valueOf(typedArrayObtainTypedArray.getDimension(i14, 0.0f)));
        }
        typedArrayObtainTypedArray.recycle();
        if (this.staticStops.size() < 2) {
            throw new IllegalStateException("stops must have at least two elements");
        }
        TypedArray typedArrayObtainTypedArray2 = getResources().obtainTypedArray(attributes.getResourceId(C18376R.styleable.Scrim_scrim__colors, 0));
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

    /* renamed from: a */
    public final float m46711a(Rect rect) {
        return this.direction == 270 ? rect.right : rect.left;
    }

    /* renamed from: b */
    public final float m46712b(Rect rect) {
        return this.direction == 90 ? rect.right : rect.left;
    }

    /* renamed from: c */
    public final float m46713c(Rect rect) {
        return this.direction == 0 ? rect.bottom : rect.top;
    }

    /* renamed from: d */
    public final float m46714d(Rect rect) {
        return this.direction == 180 ? rect.bottom : rect.top;
    }

    /* renamed from: e */
    public final boolean m46715e(TypedArray attributes) {
        return (attributes.hasValue(C18376R.styleable.Scrim_scrim__stops) && attributes.hasValue(C18376R.styleable.Scrim_scrim__colors)) ? false : true;
    }

    /* renamed from: f */
    public final void m46716f() throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(this.attrs, C18376R.styleable.Scrim);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int integer = typedArrayObtainStyledAttributes.getInteger(C18376R.styleable.Scrim_scrim__gradient_type, 0);
        this.gradientType = integer;
        if (integer == 0 || m46715e(typedArrayObtainStyledAttributes)) {
            this.gradientType = 0;
        } else {
            int i14 = this.gradientType;
            if (i14 == 1) {
                setupStopsAndColorsForStaticLengthGradient(typedArrayObtainStyledAttributes);
            } else if (i14 == 2) {
                setupStopsAndColorsForDynamicLengthGradient(typedArrayObtainStyledAttributes);
            }
        }
        int integer2 = typedArrayObtainStyledAttributes.getInteger(C18376R.styleable.Scrim_scrim__direction, 180);
        this.direction = (integer2 == 0 || integer2 == 90 || integer2 == 180 || integer2 == 270) ? integer2 : 180;
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: g */
    public final void m46717g() {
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
        if (i14 != 270) {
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

    /* renamed from: h */
    public final void m46718h() {
        float fFloatValue = ((Number) CollectionsKt.m123304G0(this.staticStops)).floatValue();
        if (fFloatValue > 0.0f) {
            int[] iArrP1 = CollectionsKt.m123350p1(this.staticColors);
            List<Float> list = this.staticStops;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Float.valueOf(((Number) it.next()).floatValue() / fFloatValue));
            }
            this.staticPaint.setShader(new LinearGradient(m46711a(this.staticBounds), m46713c(this.staticBounds), m46712b(this.staticBounds), m46714d(this.staticBounds), iArrP1, CollectionsKt.m123346n1(arrayList), Shader.TileMode.CLAMP));
        }
        this.percentagePaint.setShader(new LinearGradient(m46711a(this.percentageBounds), m46713c(this.percentageBounds), m46712b(this.percentageBounds), m46714d(this.percentageBounds), CollectionsKt.m123350p1(this.percentageColors), CollectionsKt.m123346n1(this.percentageStops), Shader.TileMode.CLAMP));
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
            m46717g();
            m46718h();
        }
    }
}

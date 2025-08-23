package com.expedia.bookings.utils.graphics;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Keep;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.utils.Constants;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: MessageProgressView.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020LH\u0014J(\u0010M\u001a\u00020J2\u0006\u0010N\u001a\u00020\r2\u0006\u0010O\u001a\u00020\r2\u0006\u0010P\u001a\u00020\r2\u0006\u0010Q\u001a\u00020\rH\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR+\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R+\u0010\u0015\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0017\u0010\u0012R+\u0010\u0019\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R+\u0010\u001d\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\u0014\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010\u0012R+\u0010!\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010\u0014\u001a\u0004\b\"\u0010\u0010\"\u0004\b#\u0010\u0012R+\u0010%\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010\u0014\u001a\u0004\b&\u0010\u0010\"\u0004\b'\u0010\u0012R\u0014\u0010)\u001a\u00020*X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020*X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b.\u0010,R\u0011\u0010/\u001a\u000200¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u00103\u001a\u000200¢\u0006\b\n\u0000\u001a\u0004\b4\u00102R\u0011\u00105\u001a\u000200¢\u0006\b\n\u0000\u001a\u0004\b6\u00102R\u001a\u00107\u001a\u000208X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010=\u001a\u000208X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010:\"\u0004\b?\u0010<R\u001a\u0010@\u001a\u000208X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010:\"\u0004\bB\u0010<R\u000e\u0010C\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010E\u001a\u00020*2\u0006\u0010D\u001a\u00020*@GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010,\"\u0004\bG\u0010H¨\u0006R"}, m122960d2 = {"Lcom/expedia/bookings/utils/graphics/MessageProgressView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "linesPaint", "Landroid/graphics/Paint;", "getLinesPaint", "()Landroid/graphics/Paint;", "<set-?>", "", "verticalPaddingGap", "getVerticalPaddingGap", "()I", "setVerticalPaddingGap", "(I)V", "verticalPaddingGap$delegate", "Lkotlin/properties/ReadWriteProperty;", "horizontalPaddingGap", "getHorizontalPaddingGap", "setHorizontalPaddingGap", "horizontalPaddingGap$delegate", "lineHeight", "getLineHeight", "setLineHeight", "lineHeight$delegate", "lineGap", "getLineGap", "setLineGap", "lineGap$delegate", "primaryLineMaxWidth", "getPrimaryLineMaxWidth", "setPrimaryLineMaxWidth", "primaryLineMaxWidth$delegate", "shortLineMaxWidth", "getShortLineMaxWidth", "setShortLineMaxWidth", "shortLineMaxWidth$delegate", "longLinePercentLimit", "", "getLongLinePercentLimit", "()F", "shortLinePercentLimit", "getShortLinePercentLimit", "line1Rect", "Landroid/graphics/Rect;", "getLine1Rect", "()Landroid/graphics/Rect;", "line2Rect", "getLine2Rect", "line3Rect", "getLine3Rect", "drawLine1", "", "getDrawLine1", "()Z", "setDrawLine1", "(Z)V", "drawLine2", "getDrawLine2", "setDrawLine2", "drawLine3", "getDrawLine3", "setDrawLine3", "isDimensionSet", "value", "progress", "getProgress", "setProgress", "(F)V", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "onSizeChanged", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "oldWidth", "oldHeight", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public class MessageProgressView extends View {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(MessageProgressView.class, "verticalPaddingGap", "getVerticalPaddingGap()I", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(MessageProgressView.class, "horizontalPaddingGap", "getHorizontalPaddingGap()I", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(MessageProgressView.class, "lineHeight", "getLineHeight()I", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(MessageProgressView.class, "lineGap", "getLineGap()I", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(MessageProgressView.class, "primaryLineMaxWidth", "getPrimaryLineMaxWidth()I", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(MessageProgressView.class, "shortLineMaxWidth", "getShortLineMaxWidth()I", 0))};
    public static final int $stable = 8;
    private boolean drawLine1;
    private boolean drawLine2;
    private boolean drawLine3;

    /* renamed from: horizontalPaddingGap$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty horizontalPaddingGap;
    private boolean isDimensionSet;

    @NotNull
    private final Rect line1Rect;

    @NotNull
    private final Rect line2Rect;

    @NotNull
    private final Rect line3Rect;

    /* renamed from: lineGap$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty lineGap;

    /* renamed from: lineHeight$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty lineHeight;

    @NotNull
    private final Paint linesPaint;
    private final float longLinePercentLimit;

    /* renamed from: primaryLineMaxWidth$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty primaryLineMaxWidth;
    private float progress;

    /* renamed from: shortLineMaxWidth$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty shortLineMaxWidth;
    private final float shortLinePercentLimit;

    /* renamed from: verticalPaddingGap$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty verticalPaddingGap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageProgressView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.linesPaint = paint;
        Delegates delegates = Delegates.f160366a;
        this.verticalPaddingGap = delegates.m123904a();
        this.horizontalPaddingGap = delegates.m123904a();
        this.lineHeight = delegates.m123904a();
        this.lineGap = delegates.m123904a();
        this.primaryLineMaxWidth = delegates.m123904a();
        this.shortLineMaxWidth = delegates.m123904a();
        this.longLinePercentLimit = 0.375f;
        this.shortLinePercentLimit = 0.25f;
        this.line1Rect = new Rect();
        this.line2Rect = new Rect();
        this.line3Rect = new Rect();
        setBackgroundResource(C10001R.drawable.bg_message_loading);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C10001R.styleable.MessageProgressView, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            paint.setColor(typedArrayObtainStyledAttributes.getColor(C10001R.styleable.MessageProgressView_line_color, Color.rgb(Constants.SWIPE_THRESHOLD_VELOCITY, Constants.SWIPE_THRESHOLD_VELOCITY, Constants.SWIPE_THRESHOLD_VELOCITY)));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final boolean getDrawLine1() {
        return this.drawLine1;
    }

    public final boolean getDrawLine2() {
        return this.drawLine2;
    }

    public final boolean getDrawLine3() {
        return this.drawLine3;
    }

    public final int getHorizontalPaddingGap() {
        return ((Number) this.horizontalPaddingGap.getValue(this, $$delegatedProperties[1])).intValue();
    }

    @NotNull
    public final Rect getLine1Rect() {
        return this.line1Rect;
    }

    @NotNull
    public final Rect getLine2Rect() {
        return this.line2Rect;
    }

    @NotNull
    public final Rect getLine3Rect() {
        return this.line3Rect;
    }

    public final int getLineGap() {
        return ((Number) this.lineGap.getValue(this, $$delegatedProperties[3])).intValue();
    }

    public final int getLineHeight() {
        return ((Number) this.lineHeight.getValue(this, $$delegatedProperties[2])).intValue();
    }

    @NotNull
    public final Paint getLinesPaint() {
        return this.linesPaint;
    }

    public final float getLongLinePercentLimit() {
        return this.longLinePercentLimit;
    }

    public final int getPrimaryLineMaxWidth() {
        return ((Number) this.primaryLineMaxWidth.getValue(this, $$delegatedProperties[4])).intValue();
    }

    public final float getProgress() {
        return this.progress;
    }

    public final int getShortLineMaxWidth() {
        return ((Number) this.shortLineMaxWidth.getValue(this, $$delegatedProperties[5])).intValue();
    }

    public final float getShortLinePercentLimit() {
        return this.shortLinePercentLimit;
    }

    public final int getVerticalPaddingGap() {
        return ((Number) this.verticalPaddingGap.getValue(this, $$delegatedProperties[0])).intValue();
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.drawLine1) {
            canvas.drawRect(this.line1Rect, this.linesPaint);
        }
        if (this.drawLine2) {
            canvas.drawRect(this.line2Rect, this.linesPaint);
        }
        if (this.drawLine3) {
            canvas.drawRect(this.line3Rect, this.linesPaint);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int width, int height, int oldWidth, int oldHeight) {
        setVerticalPaddingGap(height / 5);
        setHorizontalPaddingGap(width / 5);
        setLineHeight(height / 10);
        setLineGap(height / 20);
        setPrimaryLineMaxWidth((width * 3) / 5);
        setShortLineMaxWidth((width * 2) / 5);
        this.isDimensionSet = true;
    }

    public final void setDrawLine1(boolean z14) {
        this.drawLine1 = z14;
    }

    public final void setDrawLine2(boolean z14) {
        this.drawLine2 = z14;
    }

    public final void setDrawLine3(boolean z14) {
        this.drawLine3 = z14;
    }

    public final void setHorizontalPaddingGap(int i14) {
        this.horizontalPaddingGap.setValue(this, $$delegatedProperties[1], Integer.valueOf(i14));
    }

    public final void setLineGap(int i14) {
        this.lineGap.setValue(this, $$delegatedProperties[3], Integer.valueOf(i14));
    }

    public final void setLineHeight(int i14) {
        this.lineHeight.setValue(this, $$delegatedProperties[2], Integer.valueOf(i14));
    }

    public final void setPrimaryLineMaxWidth(int i14) {
        this.primaryLineMaxWidth.setValue(this, $$delegatedProperties[4], Integer.valueOf(i14));
    }

    @Keep
    public final void setProgress(float f14) {
        this.progress = f14;
        if (this.isDimensionSet) {
            this.drawLine1 = false;
            this.drawLine2 = false;
            this.drawLine3 = false;
            if (f14 <= 0.0f) {
                invalidate();
                return;
            }
            float f15 = this.longLinePercentLimit;
            this.line1Rect.set(getHorizontalPaddingGap(), getVerticalPaddingGap(), getHorizontalPaddingGap() + ((int) ((f14 > f15 ? 1.0f : f14 / f15) * getPrimaryLineMaxWidth())), getVerticalPaddingGap() + getLineHeight());
            float f16 = this.longLinePercentLimit;
            float f17 = f14 - f16;
            this.drawLine1 = true;
            if (f17 <= 0.0f) {
                invalidate();
                return;
            }
            this.line2Rect.set(getHorizontalPaddingGap(), getVerticalPaddingGap() + getLineHeight() + getLineGap(), getHorizontalPaddingGap() + ((int) ((f17 > f16 ? 1.0f : f17 / f16) * getPrimaryLineMaxWidth())), getVerticalPaddingGap() + (getLineHeight() * 2) + getLineGap());
            float f18 = f17 - this.longLinePercentLimit;
            this.drawLine2 = true;
            if (f18 <= 0.0f) {
                invalidate();
                return;
            }
            float f19 = this.shortLinePercentLimit;
            this.line3Rect.set(getHorizontalPaddingGap(), getVerticalPaddingGap() + (getLineHeight() * 2) + (getLineGap() * 2), getHorizontalPaddingGap() + ((int) ((f18 <= f19 ? f18 / f19 : 1.0f) * getShortLineMaxWidth())), getVerticalPaddingGap() + (getLineHeight() * 3) + (getLineGap() * 2));
            this.drawLine3 = true;
            invalidate();
        }
    }

    public final void setShortLineMaxWidth(int i14) {
        this.shortLineMaxWidth.setValue(this, $$delegatedProperties[5], Integer.valueOf(i14));
    }

    public final void setVerticalPaddingGap(int i14) {
        this.verticalPaddingGap.setValue(this, $$delegatedProperties[0], Integer.valueOf(i14));
    }
}

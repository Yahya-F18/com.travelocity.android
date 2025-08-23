package com.expediagroup.egds.components.core.views;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import java.util.Iterator;
import jb3.C36373b;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSRatingView.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\b*\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010\u001fR\u0016\u0010)\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010\u001fR\u0016\u00101\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010(R*\u0010:\u001a\u0002022\u0006\u00103\u001a\u0002028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010?\u001a\u00020\b2\u0006\u0010;\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b<\u0010\n\"\u0004\b=\u0010>¨\u0006@"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/views/EGDSRatingView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "getRatingSpacing", "()F", "Landroid/graphics/Canvas;", "canvas", "", "onDraw", "(Landroid/graphics/Canvas;)V", "", "getContentDescription", "()Ljava/lang/CharSequence;", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "left", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/graphics/Canvas;I)V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(F)F", "d", "F", "ratingSpacing", "Landroid/graphics/Paint;", "e", "Landroid/graphics/Paint;", "ratingPaint", PhoneLaunchActivity.TAG, "maxRating", "g", "I", "_ratingColor", "Landroid/graphics/drawable/Drawable;", "h", "Landroid/graphics/drawable/Drawable;", "_ratingDrawable", "i", "_rating", "j", "_ratingSize", "", "useAlternate", "k", "Z", "getUseAlternateIcon", "()Z", "setUseAlternateIcon", "(Z)V", "useAlternateIcon", "value", "getRating", "setRating", "(F)V", "rating", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes7.dex */
public final class EGDSRatingView extends View {

    /* renamed from: d, reason: from kotlin metadata */
    public final float ratingSpacing;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Paint ratingPaint;

    /* renamed from: f, reason: from kotlin metadata */
    public final float maxRating;

    /* renamed from: g, reason: from kotlin metadata */
    public int _ratingColor;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public Drawable _ratingDrawable;

    /* renamed from: i, reason: from kotlin metadata */
    public float _rating;

    /* renamed from: j, reason: from kotlin metadata */
    public int _ratingSize;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean useAlternateIcon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EGDSRatingView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.ratingSpacing = getResources().getDimension(C18376R.dimen.rating__spacing_between);
        Paint paint = new Paint();
        paint.setColor(0);
        this.ratingPaint = paint;
        this.maxRating = 5.0f;
        C36373b c36373b = C36373b.f139656a;
        this._ratingColor = c36373b.m108747a(context, C18376R.color.rating__icon__fill_color);
        Drawable drawableM108749c = c36373b.m108749c(context, C18376R.drawable.icon__star);
        Intrinsics.m123812g(drawableM108749c);
        this._ratingDrawable = drawableM108749c;
        this._ratingSize = getResources().getDimensionPixelSize(C18376R.dimen.rating__icon__sizing);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18376R.styleable.EGDSRatingView, 0, C18376R.style.EGDSRatingView_Default);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setRating(m46674c(typedArrayObtainStyledAttributes.getFloat(C18376R.styleable.EGDSRatingView_android_rating, this._rating)));
        setUseAlternateIcon(typedArrayObtainStyledAttributes.getBoolean(C18376R.styleable.EGDSRatingView_useAlternateIcon, false));
        this._ratingDrawable.mutate().setTint(this._ratingColor);
        typedArrayObtainStyledAttributes.recycle();
        setFocusable(true);
        setFocusableInTouchMode(true);
    }

    /* renamed from: a */
    public final void m46672a(Canvas canvas, int left) {
        this._ratingDrawable.mutate().setTint(this._ratingColor);
        Drawable drawable = this._ratingDrawable;
        int i14 = this._ratingSize;
        drawable.setBounds(left, 0, left + i14, i14);
        this._ratingDrawable.draw(canvas);
    }

    /* renamed from: b */
    public final void m46673b(Canvas canvas, int left) {
        float f14 = left;
        canvas.drawRect(f14, 0.0f, f14 + this.ratingSpacing, this._ratingSize, this.ratingPaint);
    }

    /* renamed from: c */
    public final float m46674c(float f14) {
        return (float) (((float) Math.rint(f14 * 2)) / 2.0d);
    }

    @Override // android.view.View
    @SuppressLint({"GetContentDescriptionOverride"})
    @NotNull
    public CharSequence getContentDescription() {
        CharSequence charSequenceM113657b = C37921a.m113651c(getContext(), C18376R.string.rating_bar_cont_desc_TEMPLATE).m113662l("rating", String.valueOf(this._rating)).m113662l("total", String.valueOf(this.maxRating)).m113657b();
        Intrinsics.checkNotNullExpressionValue(charSequenceM113657b, "format(...)");
        return charSequenceM113657b;
    }

    public final float getRating() {
        return m46674c(this._rating);
    }

    public final float getRatingSpacing() {
        return this.ratingSpacing;
    }

    public final boolean getUseAlternateIcon() {
        return this.useAlternateIcon;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Iterator<Integer> it = new IntRange(1, (int) Math.ceil(this._rating)).iterator();
        int i14 = 0;
        while (it.hasNext()) {
            ((IntIterator) it).nextInt();
            m46672a(canvas, i14);
            i14 += this._ratingSize;
            m46673b(canvas, i14);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int iMin = this._ratingSize;
        float f14 = this._rating;
        float f15 = (f14 * this.ratingSpacing) + (iMin * f14);
        if (View.MeasureSpec.getMode(widthMeasureSpec) != 0) {
            iMin = Math.min((int) f15, View.MeasureSpec.getSize(widthMeasureSpec));
        }
        int iMin2 = this._ratingSize;
        if (View.MeasureSpec.getMode(heightMeasureSpec) != 0) {
            iMin2 = Math.min(iMin2, View.MeasureSpec.getSize(heightMeasureSpec));
        }
        setMeasuredDimension(iMin, iMin2);
    }

    public final void setRating(float f14) {
        float fM46674c = this.maxRating;
        if (f14 <= fM46674c) {
            fM46674c = m46674c(f14);
        }
        this._rating = fM46674c;
        requestLayout();
    }

    public final void setUseAlternateIcon(boolean z14) {
        this.useAlternateIcon = z14;
        if (z14) {
            C36373b c36373b = C36373b.f139656a;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Drawable drawableM108749c = c36373b.m108749c(context, C18376R.drawable.icon__brightness_1);
            Intrinsics.m123812g(drawableM108749c);
            this._ratingDrawable = drawableM108749c;
            invalidate();
        }
    }

    public /* synthetic */ EGDSRatingView(Context context, AttributeSet attributeSet, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i14 & 2) != 0 ? null : attributeSet);
    }
}

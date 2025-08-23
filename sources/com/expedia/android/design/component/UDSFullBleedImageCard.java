package com.expedia.android.design.component;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.ViewInflaterProvider;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.google.android.material.card.MaterialCardView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSFullBleedImageCard.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\b\b\u0001\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0016\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001dJ\u0010\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSFullBleedImageCard;", "Lcom/google/android/material/card/MaterialCardView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getAttrs", "()Landroid/util/AttributeSet;", "fullBleedImage", "Lcom/expedia/android/design/component/UDSImage;", "getFullBleedImage", "()Lcom/expedia/android/design/component/UDSImage;", "fullBleedImage$delegate", "Lkotlin/properties/ReadOnlyProperty;", "viewInflaterSource", "Lcom/expedia/bookings/utils/ViewInflaterProvider;", "setImageResource", "", "resId", "", "setImageDrawable", CarConstants.KEY_DRAWABLE, "Landroid/graphics/drawable/Drawable;", "getImageView", "Landroid/widget/ImageView;", "setAspectRatio", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "Lcom/expedia/android/design/component/UDSAspectRatio;", "bindAttributes", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSFullBleedImageCard extends MaterialCardView {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(UDSFullBleedImageCard.class, "fullBleedImage", "getFullBleedImage()Lcom/expedia/android/design/component/UDSImage;", 0))};

    @NotNull
    private final AttributeSet attrs;

    /* renamed from: fullBleedImage$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty fullBleedImage;

    @NotNull
    private final ViewInflaterProvider viewInflaterSource;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSFullBleedImageCard(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.attrs = attrs;
        this.fullBleedImage = KotterKnifeKt.bindView(this, C9671R.id.full_bleed_image);
        ViewInflaterProvider viewInflaterProvider = new ViewInflaterProvider(context);
        this.viewInflaterSource = viewInflaterProvider;
        viewInflaterProvider.inflate(C9671R.layout.uds_full_bleed_image_card, this);
        bindAttributes(context);
    }

    private final void bindAttributes(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(this.attrs, C9671R.styleable.UDSFullBleedImageCard);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int i14 = C9671R.styleable.UDSFullBleedImageCard_aspectRatio;
        UDSAspectRatio uDSAspectRatio = UDSAspectRatio.ASPECT_RATIO_NOT_SET;
        int i15 = typedArrayObtainStyledAttributes.getInt(i14, uDSAspectRatio.getAttrValue());
        if (i15 != uDSAspectRatio.getAttrValue()) {
            getFullBleedImage().setAspectRatio(UDSAspectRatio.INSTANCE.get(i15));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C9671R.styleable.UDSFullBleedImageCard_backgroundResId)) {
            setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(C9671R.styleable.UDSFullBleedImageCard_backgroundResId));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private final UDSImage getFullBleedImage() {
        return (UDSImage) this.fullBleedImage.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    @NotNull
    public final ImageView getImageView() {
        return getFullBleedImage().getImageView();
    }

    public final void setAspectRatio(@NotNull UDSAspectRatio aspectRatio) {
        Intrinsics.checkNotNullParameter(aspectRatio, "aspectRatio");
        getFullBleedImage().setAspectRatio(aspectRatio);
    }

    public final void setImageDrawable(Drawable drawable) {
        getFullBleedImage().setImageDrawable(drawable);
    }

    public final void setImageResource(int resId) {
        getFullBleedImage().setImageResource(resId);
    }
}

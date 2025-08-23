package com.expedia.android.design.component;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.ViewInflaterProvider;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSImage.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u00020\u00112\b\b\u0001\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSImage;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "imageView", "Landroid/widget/ImageView;", "getImageView", "()Landroid/widget/ImageView;", "imageView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "viewInflaterSource", "Lcom/expedia/bookings/utils/ViewInflaterProvider;", "setAspectRatio", "", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "Lcom/expedia/android/design/component/UDSAspectRatio;", "setImageResource", "resId", "", "setImageDrawable", CarConstants.KEY_DRAWABLE, "Landroid/graphics/drawable/Drawable;", "bindAttributes", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSImage extends ConstraintLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(UDSImage.class, "imageView", "getImageView()Landroid/widget/ImageView;", 0))};

    @NotNull
    private final AttributeSet attrs;

    /* renamed from: imageView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty imageView;

    @NotNull
    private final ViewInflaterProvider viewInflaterSource;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSImage(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.attrs = attrs;
        this.imageView = KotterKnifeKt.bindView(this, C9671R.id.image_view);
        ViewInflaterProvider viewInflaterProvider = new ViewInflaterProvider(context);
        this.viewInflaterSource = viewInflaterProvider;
        viewInflaterProvider.inflate(C9671R.layout.uds_image, this);
        bindAttributes(context);
    }

    private final void bindAttributes(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(this.attrs, C9671R.styleable.UDSImage);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setAspectRatio(UDSAspectRatio.INSTANCE.get(typedArrayObtainStyledAttributes.getInt(C9671R.styleable.UDSImage_aspectRatio, UDSAspectRatio.ASPECT_RATIO_NOT_SET.getAttrValue())));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C9671R.styleable.UDSImage_imageResId);
        if (drawable != null) {
            setImageDrawable(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @NotNull
    public final ImageView getImageView() {
        return (ImageView) this.imageView.getValue(this, $$delegatedProperties[0]);
    }

    public final void setAspectRatio(@NotNull UDSAspectRatio aspectRatio) {
        Intrinsics.checkNotNullParameter(aspectRatio, "aspectRatio");
        ViewGroup.LayoutParams layoutParams = getImageView().getLayoutParams();
        Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.C3708b c3708b = (ConstraintLayout.C3708b) layoutParams;
        if (aspectRatio == UDSAspectRatio.ASPECT_RATIO_NOT_SET) {
            ((ViewGroup.MarginLayoutParams) c3708b).width = -2;
            ((ViewGroup.MarginLayoutParams) c3708b).height = -2;
        } else {
            ((ViewGroup.MarginLayoutParams) c3708b).width = 0;
            ((ViewGroup.MarginLayoutParams) c3708b).height = 0;
            c3708b.f20685I = aspectRatio.getDimensionRatio();
        }
    }

    public final void setImageDrawable(Drawable drawable) {
        getImageView().setImageDrawable(drawable);
    }

    public final void setImageResource(int resId) {
        getImageView().setImageResource(resId);
    }
}

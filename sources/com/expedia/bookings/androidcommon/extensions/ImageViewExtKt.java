package com.expedia.bookings.androidcommon.extensions;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.expedia.bookings.androidcommon.shared.data.DrawableProvider;
import com.expedia.bookings.androidcommon.utils.imageloader.ImageLoader;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImageViewExt.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a&\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, m122960d2 = {"setDrawableProvider", "", "Landroid/widget/ImageView;", "imageLoader", "Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoader;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider;", "placeHolder", "Landroid/graphics/drawable/Drawable;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ImageViewExtKt {
    public static final void setDrawableProvider(@NotNull ImageView imageView, @NotNull ImageLoader imageLoader, DrawableProvider drawableProvider, Drawable drawable) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        if (drawableProvider instanceof DrawableProvider.URLHolder) {
            DrawableProvider.URLHolder uRLHolder = (DrawableProvider.URLHolder) drawableProvider;
            if (uRLHolder.isCenterInside()) {
                ImageLoader.DefaultImpls.setImageFromUrlCenterInside$default(imageLoader, imageView, uRLHolder.getUrl(), drawable, null, null, 24, null);
                return;
            } else {
                imageLoader.setImageFromUrlCenterCrop(imageView, uRLHolder.getUrl(), drawable);
                return;
            }
        }
        if (drawableProvider instanceof DrawableProvider.ResIDHolder) {
            imageLoader.setImageFromResIdCenterCrop(imageView, ((DrawableProvider.ResIDHolder) drawableProvider).getId());
        } else if (drawableProvider instanceof DrawableProvider.DrawableHolder) {
            imageView.setImageDrawable(((DrawableProvider.DrawableHolder) drawableProvider).getDrawable());
        } else {
            if (drawableProvider != null) {
                throw new NoWhenBranchMatchedException();
            }
            imageView.setImageDrawable(drawable);
        }
    }
}

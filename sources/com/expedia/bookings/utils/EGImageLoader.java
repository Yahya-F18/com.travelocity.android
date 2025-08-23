package com.expedia.bookings.utils;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGImageLoader.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH&¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/utils/EGImageLoader;", "", "load", "", "imageView", "Landroid/widget/ImageView;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lcom/expedia/bookings/data/DrawableResource;", "placeholder", "Landroid/graphics/drawable/Drawable;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/expedia/bookings/utils/RequestListener;", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface EGImageLoader {

    /* compiled from: EGImageLoader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void load$default(EGImageLoader eGImageLoader, ImageView imageView, DrawableResource drawableResource, Drawable drawable, RequestListener requestListener, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
            }
            if ((i14 & 4) != 0) {
                drawable = null;
            }
            if ((i14 & 8) != 0) {
                requestListener = null;
            }
            eGImageLoader.load(imageView, drawableResource, drawable, requestListener);
        }
    }

    void load(@NotNull ImageView imageView, DrawableResource image, Drawable placeholder, RequestListener listener);
}

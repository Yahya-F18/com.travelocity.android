package com.expedia.bookings.androidcommon.utils.imageloader;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.utils.EGImageLoader;
import com.expedia.bookings.utils.RequestListener;
import com.expedia.cars.utils.CarConstants;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import n33.C53660b;
import org.jetbrains.annotations.NotNull;

/* compiled from: SVGImageLoader.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J$\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/imageloader/SVGImageLoaderImpl;", "Lcom/expedia/bookings/utils/EGImageLoader;", "<init>", "()V", "load", "", "imageView", "Landroid/widget/ImageView;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lcom/expedia/bookings/data/DrawableResource;", "placeholder", "Landroid/graphics/drawable/Drawable;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/expedia/bookings/utils/RequestListener;", "loadDrawable", CarConstants.KEY_DRAWABLE, "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SVGImageLoaderImpl implements EGImageLoader {
    public static final int $stable = 0;

    private final void loadDrawable(ImageView imageView, Drawable drawable, RequestListener listener) {
        DefaultCommonGlideRequestManagerFactory.INSTANCE.create(imageView).m35225p(drawable).m226560d().m35205n0(new C53660b(listener)).m35217z0(imageView);
    }

    @Override // com.expedia.bookings.utils.EGImageLoader
    public void load(@NotNull ImageView imageView, DrawableResource image, Drawable placeholder, RequestListener listener) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (image instanceof DrawableResource.UrlHolder) {
            Intrinsics.m123812g(DefaultCommonGlideRequestManagerFactory.INSTANCE.create(imageView).m35227r(((DrawableResource.UrlHolder) image).getUrl()).m35205n0(new C53660b(listener)).m226560d().m35217z0(imageView));
        } else if (image instanceof DrawableResource.ResIdHolder) {
            Intrinsics.m123812g(DefaultCommonGlideRequestManagerFactory.INSTANCE.create(imageView).m35226q(Integer.valueOf(((DrawableResource.ResIdHolder) image).getId())).m35205n0(new C53660b(listener)).m226560d().m35217z0(imageView));
        } else if (image instanceof DrawableResource.DrawableHolder) {
            loadDrawable(imageView, ((DrawableResource.DrawableHolder) image).getDrawable(), listener);
        } else {
            if (image != null) {
                throw new NoWhenBranchMatchedException();
            }
            loadDrawable(imageView, placeholder, listener);
        }
        imageView.setContentDescription(image != null ? image.getContentDescription() : null);
    }
}

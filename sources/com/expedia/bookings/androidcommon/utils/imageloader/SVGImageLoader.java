package com.expedia.bookings.androidcommon.utils.imageloader;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.utils.EGImageLoader;
import com.expedia.bookings.utils.RequestListener;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SVGImageLoader.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0001J.\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/imageloader/SVGImageLoader;", "Lcom/expedia/bookings/utils/EGImageLoader;", "<init>", "()V", "delegate", "setDelegate", "", "loader", "load", "imageView", "Landroid/widget/ImageView;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lcom/expedia/bookings/data/DrawableResource;", "placeholder", "Landroid/graphics/drawable/Drawable;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/expedia/bookings/utils/RequestListener;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SVGImageLoader implements EGImageLoader {

    @NotNull
    public static final SVGImageLoader INSTANCE = new SVGImageLoader();

    @NotNull
    private static EGImageLoader delegate = new SVGImageLoaderImpl();
    public static final int $stable = 8;

    private SVGImageLoader() {
    }

    @Override // com.expedia.bookings.utils.EGImageLoader
    public void load(@NotNull ImageView imageView, DrawableResource image, Drawable placeholder, RequestListener listener) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        delegate.load(imageView, image, placeholder, listener);
    }

    public final void setDelegate(@NotNull EGImageLoader loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        delegate = loader;
    }
}

package com.expedia.bookings.sdui.factory;

import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIImage;
import com.expedia.bookings.sdui.TripsCarouselImageViewModel;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import e53.AbstractC24121a;
import j23.AbstractC36062d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsMediaGalleryImageFactory.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsMediaGalleryImageFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsMediaGalleryImageFactory;", "<init>", "()V", "Lcom/expedia/bookings/data/sdui/SDUIImage;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Landroid/view/View$OnClickListener;", "clickListener", "Lj23/d$i0;", "create", "(Lcom/expedia/bookings/data/sdui/SDUIImage;Landroid/view/View$OnClickListener;)Lj23/d$i0;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsMediaGalleryImageFactoryImpl implements TripsMediaGalleryImageFactory {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.sdui.factory.TripsMediaGalleryImageFactory
    @NotNull
    public AbstractC36062d.Image create(@NotNull SDUIImage image, @NotNull View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        DrawableResource.UrlHolder urlHolder = new DrawableResource.UrlHolder(image.getUrl(), image.getDescription(), false);
        AbstractC24121a.a aVar = AbstractC24121a.a.f85168a;
        return new AbstractC36062d.Image(new TripsCarouselImageViewModel(urlHolder, aVar, aVar, null, clickListener, 8, null));
    }
}

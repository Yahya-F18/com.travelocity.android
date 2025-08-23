package n33;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.PictureDrawable;
import android.widget.ImageView;
import com.bumptech.glide.C8788i;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.utils.EGImageLoader;
import com.expedia.bookings.utils.RequestListener;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultEGImageLoader.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ln33/f;", "Lcom/expedia/bookings/utils/EGImageLoader;", "<init>", "()V", "Landroid/widget/ImageView;", "imageView", "Lcom/expedia/bookings/data/DrawableResource;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Landroid/graphics/drawable/Drawable;", "placeholder", "Lcom/expedia/bookings/utils/RequestListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "load", "(Landroid/widget/ImageView;Lcom/expedia/bookings/data/DrawableResource;Landroid/graphics/drawable/Drawable;Lcom/expedia/bookings/utils/RequestListener;)V", CarConstants.KEY_DRAWABLE, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/widget/ImageView;Landroid/graphics/drawable/Drawable;Lcom/expedia/bookings/utils/RequestListener;)V", "Lcom/expedia/bookings/data/DrawableResource$UrlHolder;", "resource", "b", "(Landroid/widget/ImageView;Lcom/expedia/bookings/data/DrawableResource$UrlHolder;Landroid/graphics/drawable/Drawable;Lcom/expedia/bookings/utils/RequestListener;)V", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n33.f */
/* loaded from: classes3.dex */
public final class C53664f implements EGImageLoader {

    /* renamed from: a */
    @NotNull
    public static final C53664f f214992a = new C53664f();

    /* renamed from: a */
    public final void m168279a(ImageView imageView, Drawable drawable, RequestListener listener) {
        C53661c.f214985a.create(imageView).m35225p(drawable).m35205n0(new C53660b(listener)).m226560d().m35217z0(imageView);
    }

    /* renamed from: b */
    public final void m168280b(ImageView imageView, DrawableResource.UrlHolder resource, Drawable placeholder, RequestListener listener) {
        if (C41405k.m130421z(resource.getUrl(), ".svg", false, 2, null)) {
            Intrinsics.m123812g(C53661c.f214985a.create(imageView).m35218i(PictureDrawable.class).m35196B0(new C53671m()).m35200F0(resource.getUrl()).m35217z0(imageView));
            return;
        }
        C8788i<Drawable> c8788iM35227r = C53661c.f214985a.create(imageView).m35227r(resource.getUrl());
        C8788i c8788iM226562e = resource.getCenterInside() ? c8788iM35227r.m226562e() : c8788iM35227r.m226560d();
        Intrinsics.m123812g(c8788iM35227r.m226551V(placeholder).m35205n0(new C53660b(listener)).m35217z0(imageView));
    }

    @Override // com.expedia.bookings.utils.EGImageLoader
    public void load(@NotNull ImageView imageView, DrawableResource image, Drawable placeholder, RequestListener listener) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (image instanceof DrawableResource.UrlHolder) {
            m168280b(imageView, (DrawableResource.UrlHolder) image, placeholder, listener);
        } else if (image instanceof DrawableResource.ResIdHolder) {
            DrawableResource.ResIdHolder resIdHolder = (DrawableResource.ResIdHolder) image;
            C8788i<Drawable> c8788iM35226q = C53661c.f214985a.create(imageView).m35226q(Integer.valueOf(resIdHolder.getId()));
            if (resIdHolder.getCenterInside()) {
                c8788iM35226q.m226562e();
            } else {
                c8788iM35226q.m226560d();
            }
            Intrinsics.m123812g(c8788iM35226q.m35205n0(new C53660b(listener)).m35217z0(imageView));
        } else if (image instanceof DrawableResource.DrawableHolder) {
            m168279a(imageView, ((DrawableResource.DrawableHolder) image).getDrawable(), listener);
        } else {
            if (image != null) {
                throw new NoWhenBranchMatchedException();
            }
            m168279a(imageView, placeholder, listener);
        }
        imageView.setContentDescription(image != null ? image.getContentDescription() : null);
    }
}

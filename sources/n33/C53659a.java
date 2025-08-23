package n33;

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

/* compiled from: DefaultEGImageLoader.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Ln33/a;", "Lcom/expedia/bookings/utils/EGImageLoader;", "<init>", "()V", "Landroid/widget/ImageView;", "imageView", "Lcom/expedia/bookings/data/DrawableResource;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Landroid/graphics/drawable/Drawable;", "placeholder", "Lcom/expedia/bookings/utils/RequestListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "load", "(Landroid/widget/ImageView;Lcom/expedia/bookings/data/DrawableResource;Landroid/graphics/drawable/Drawable;Lcom/expedia/bookings/utils/RequestListener;)V", "b", "Lcom/expedia/bookings/utils/EGImageLoader;", "delegate", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n33.a */
/* loaded from: classes3.dex */
public final class C53659a implements EGImageLoader {

    /* renamed from: a */
    @NotNull
    public static final C53659a f214981a = new C53659a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static EGImageLoader delegate = C53664f.f214992a;

    /* renamed from: c */
    public static final int f214983c = 8;

    @Override // com.expedia.bookings.utils.EGImageLoader
    public void load(@NotNull ImageView imageView, DrawableResource image, Drawable placeholder, RequestListener listener) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        delegate.load(imageView, image, placeholder, listener);
    }
}

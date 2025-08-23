package com.expedia.bookings.androidcommon.utils.imageloader;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.squareup.picasso.InterfaceC20368e;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImageLoader.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\nJC\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoader;", "", "Landroid/widget/ImageView;", "view", "", "url", "Landroid/graphics/drawable/Drawable;", "placeholder", "", "setImageFromUrlCenterCrop", "(Landroid/widget/ImageView;Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V", "Lcom/squareup/picasso/e;", "callback", "Lcom/expedia/bookings/androidcommon/utils/imageloader/PicassoTransformation;", "picassoTransformation", "setImageFromUrlCenterInside", "(Landroid/widget/ImageView;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Lcom/squareup/picasso/e;Lcom/expedia/bookings/androidcommon/utils/imageloader/PicassoTransformation;)V", "", "resId", "setImageFromResIdCenterCrop", "(Landroid/widget/ImageView;I)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ImageLoader {

    /* compiled from: ImageLoader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void setImageFromUrlCenterCrop$default(ImageLoader imageLoader, ImageView imageView, String str, Drawable drawable, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setImageFromUrlCenterCrop");
            }
            if ((i14 & 4) != 0) {
                drawable = null;
            }
            imageLoader.setImageFromUrlCenterCrop(imageView, str, drawable);
        }

        public static /* synthetic */ void setImageFromUrlCenterInside$default(ImageLoader imageLoader, ImageView imageView, String str, Drawable drawable, InterfaceC20368e interfaceC20368e, PicassoTransformation picassoTransformation, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setImageFromUrlCenterInside");
            }
            if ((i14 & 4) != 0) {
                drawable = null;
            }
            if ((i14 & 8) != 0) {
                interfaceC20368e = null;
            }
            if ((i14 & 16) != 0) {
                picassoTransformation = null;
            }
            imageLoader.setImageFromUrlCenterInside(imageView, str, drawable, interfaceC20368e, picassoTransformation);
        }
    }

    void setImageFromResIdCenterCrop(@NotNull ImageView view, int resId);

    void setImageFromUrlCenterCrop(@NotNull ImageView view, @NotNull String url, Drawable placeholder);

    void setImageFromUrlCenterInside(@NotNull ImageView view, @NotNull String url, Drawable placeholder, InterfaceC20368e callback, PicassoTransformation picassoTransformation);
}

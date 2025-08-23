package com.expedia.bookings.androidcommon.utils.imageloader;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.squareup.picasso.C20383s;
import com.squareup.picasso.C20386v;
import com.squareup.picasso.InterfaceC20368e;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PicassoImageLoader.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J=\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0017\u0010#\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/imageloader/PicassoImageLoader;", "Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoader;", "Lcom/squareup/picasso/s;", "picasso", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "<init>", "(Lcom/squareup/picasso/s;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "", "url", "Landroid/graphics/drawable/Drawable;", "placeholder", "Lcom/squareup/picasso/v;", "createRequestCreator", "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;)Lcom/squareup/picasso/v;", "Landroid/widget/ImageView;", "view", "", "logException", "(Landroid/widget/ImageView;Ljava/lang/String;)V", "setImageFromUrlCenterCrop", "(Landroid/widget/ImageView;Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V", "Lcom/squareup/picasso/e;", "callback", "Lcom/expedia/bookings/androidcommon/utils/imageloader/PicassoTransformation;", "picassoTransformation", "setImageFromUrlCenterInside", "(Landroid/widget/ImageView;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Lcom/squareup/picasso/e;Lcom/expedia/bookings/androidcommon/utils/imageloader/PicassoTransformation;)V", "", "resId", "setImageFromResIdCenterCrop", "(Landroid/widget/ImageView;I)V", "Lcom/squareup/picasso/s;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoaderSystemEvent;", "imageLoaderSystemEvent", "Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoaderSystemEvent;", "getImageLoaderSystemEvent", "()Lcom/expedia/bookings/androidcommon/utils/imageloader/ImageLoaderSystemEvent;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PicassoImageLoader implements ImageLoader {
    public static final int $stable = 8;

    @NotNull
    private final ImageLoaderSystemEvent imageLoaderSystemEvent;

    @NotNull
    private final C20383s picasso;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    public PicassoImageLoader(@NotNull C20383s picasso, @NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(picasso, "picasso");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.picasso = picasso;
        this.systemEventLogger = systemEventLogger;
        this.imageLoaderSystemEvent = new ImageLoaderSystemEvent();
    }

    private final C20386v createRequestCreator(String url, Drawable placeholder) {
        C20386v c20386vM59274d = this.picasso.m59241o(Uri.parse(url)).m59274d();
        if (placeholder != null) {
            c20386vM59274d.m59283m(placeholder);
        }
        Intrinsics.m123812g(c20386vM59274d);
        return c20386vM59274d;
    }

    private final void logException(ImageView view, String url) {
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, this.imageLoaderSystemEvent, C41077t.m123594n(TuplesKt.m122991a("view", view.getClass().getName()), TuplesKt.m122991a("url", url)), null, 4, null);
    }

    @NotNull
    public final ImageLoaderSystemEvent getImageLoaderSystemEvent() {
        return this.imageLoaderSystemEvent;
    }

    @Override // com.expedia.bookings.androidcommon.utils.imageloader.ImageLoader
    public void setImageFromResIdCenterCrop(@NotNull ImageView view, int resId) {
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            this.picasso.m59240n(resId).m59274d().m59271a().m59277g(view);
        } catch (Exception unused) {
            SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, this.imageLoaderSystemEvent, C41077t.m123594n(TuplesKt.m122991a("view", view.getClass().getName()), TuplesKt.m122991a("resId", String.valueOf(resId))), null, 4, null);
        }
    }

    @Override // com.expedia.bookings.androidcommon.utils.imageloader.ImageLoader
    public void setImageFromUrlCenterCrop(@NotNull ImageView view, @NotNull String url, Drawable placeholder) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            createRequestCreator(url, placeholder).m59271a().m59277g(view);
        } catch (Exception unused) {
            logException(view, url);
        }
    }

    @Override // com.expedia.bookings.androidcommon.utils.imageloader.ImageLoader
    public void setImageFromUrlCenterInside(@NotNull ImageView view, @NotNull String url, Drawable placeholder, InterfaceC20368e callback, PicassoTransformation picassoTransformation) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            C20386v c20386vM59272b = createRequestCreator(url, placeholder).m59272b();
            if (picassoTransformation != null) {
                c20386vM59272b.m59286p(picassoTransformation.getTransformation());
            }
            if (callback != null) {
                c20386vM59272b.m59278h(view, callback);
            } else {
                c20386vM59272b.m59277g(view);
            }
        } catch (Exception unused) {
            logException(view, url);
        }
    }
}

package com.expedia.flights.shared.imageLoader;

import android.net.Uri;
import android.widget.ImageView;
import com.squareup.picasso.C20383s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PicassoImageLoaderImpl.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/flights/shared/imageLoader/PicassoImageLoaderImpl;", "Lcom/expedia/flights/shared/imageLoader/PicassoImageLoader;", "Lcom/squareup/picasso/s;", "picasso", "<init>", "(Lcom/squareup/picasso/s;)V", "Landroid/widget/ImageView;", "view", "", "url", "", "placeholder", "", "loadImageWithUrl", "(Landroid/widget/ImageView;Ljava/lang/String;I)V", "(Landroid/widget/ImageView;Ljava/lang/String;)V", "Lcom/squareup/picasso/s;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PicassoImageLoaderImpl implements PicassoImageLoader {
    public static final int $stable = 8;

    @NotNull
    private final C20383s picasso;

    public PicassoImageLoaderImpl(@NotNull C20383s picasso) {
        Intrinsics.checkNotNullParameter(picasso, "picasso");
        this.picasso = picasso;
    }

    @Override // com.expedia.flights.shared.imageLoader.PicassoImageLoader
    public void loadImageWithUrl(@NotNull ImageView view, @NotNull String url, int placeholder) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        this.picasso.m59241o(Uri.parse(url)).m59282l(placeholder).m59277g(view);
    }

    @Override // com.expedia.flights.shared.imageLoader.PicassoImageLoader
    public void loadImageWithUrl(@NotNull ImageView view, @NotNull String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        this.picasso.m59241o(Uri.parse(url)).m59277g(view);
    }
}

package com.expedia.flights.shared.imageLoader;

import android.widget.ImageView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PicassoImageLoader.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/flights/shared/imageLoader/PicassoImageLoader;", "", "loadImageWithUrl", "", "view", "Landroid/widget/ImageView;", "url", "", "placeholder", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface PicassoImageLoader {
    void loadImageWithUrl(@NotNull ImageView view, @NotNull String url);

    void loadImageWithUrl(@NotNull ImageView view, @NotNull String url, int placeholder);
}

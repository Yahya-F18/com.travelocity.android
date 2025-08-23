package com.expedia.bookings.androidcommon.bitmaps;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FallbackImageLoader.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH&¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/bitmaps/FallbackImageLoader;", "", "load", "", "imageView", "Landroid/widget/ImageView;", "urls", "", "", "placeholder", "Landroid/graphics/drawable/Drawable;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface FallbackImageLoader {
    void load(@NotNull ImageView imageView, @NotNull List<String> urls, Drawable placeholder);
}

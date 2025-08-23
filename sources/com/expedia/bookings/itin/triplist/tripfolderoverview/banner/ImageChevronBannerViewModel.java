package com.expedia.bookings.itin.triplist.tripfolderoverview.banner;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImageChevronBannerViewModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0010\u001a\u00020\u0011H&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/itin/triplist/tripfolderoverview/banner/ImageChevronBannerViewModel;", "Lcom/expedia/bookings/itin/triplist/tripfolderoverview/banner/BannerViewModel;", "leftIconDrawable", "Landroid/graphics/drawable/Drawable;", "getLeftIconDrawable", "()Landroid/graphics/drawable/Drawable;", "fallbackDrawable", "getFallbackDrawable", "shouldUseFallbackImage", "", "getShouldUseFallbackImage", "()Z", "contentDescription", "", "getContentDescription", "()Ljava/lang/String;", "handleClick", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ImageChevronBannerViewModel extends BannerViewModel {
    @NotNull
    String getContentDescription();

    Drawable getFallbackDrawable();

    Drawable getLeftIconDrawable();

    boolean getShouldUseFallbackImage();

    void handleClick();
}

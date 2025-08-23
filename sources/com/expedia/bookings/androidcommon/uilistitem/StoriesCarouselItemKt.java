package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.stories.StoriesCarousel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoriesCarouselItem.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m122960d2 = {"toStoriesCarouselItem", "Lcom/expedia/bookings/androidcommon/uilistitem/StoriesCarouselItem;", "Lcom/expedia/bookings/stories/StoriesCarousel;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class StoriesCarouselItemKt {
    @NotNull
    public static final StoriesCarouselItem toStoriesCarouselItem(@NotNull StoriesCarousel storiesCarousel) {
        Intrinsics.checkNotNullParameter(storiesCarousel, "<this>");
        return new StoriesCarouselItem(storiesCarousel.getTitle(), storiesCarousel.getSubTitle(), storiesCarousel.getCarousel(), storiesCarousel.getWatchAllItem());
    }
}

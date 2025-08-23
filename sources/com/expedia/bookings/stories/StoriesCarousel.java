package com.expedia.bookings.stories;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Story.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/stories/StoriesCarousel;", "", "title", "", "subTitle", "carousel", "", "Lcom/expedia/bookings/stories/Story;", "watchAllItem", "Lcom/expedia/bookings/stories/WatchAll;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/stories/WatchAll;)V", "getTitle", "()Ljava/lang/String;", "getSubTitle", "getCarousel", "()Ljava/util/List;", "getWatchAllItem", "()Lcom/expedia/bookings/stories/WatchAll;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class StoriesCarousel {

    @NotNull
    private final List<Story> carousel;

    @NotNull
    private final String subTitle;

    @NotNull
    private final String title;

    @NotNull
    private final WatchAll watchAllItem;

    public StoriesCarousel(@NotNull String title, @NotNull String subTitle, @NotNull List<Story> carousel, @NotNull WatchAll watchAllItem) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(carousel, "carousel");
        Intrinsics.checkNotNullParameter(watchAllItem, "watchAllItem");
        this.title = title;
        this.subTitle = subTitle;
        this.carousel = carousel;
        this.watchAllItem = watchAllItem;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoriesCarousel copy$default(StoriesCarousel storiesCarousel, String str, String str2, List list, WatchAll watchAll, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = storiesCarousel.title;
        }
        if ((i14 & 2) != 0) {
            str2 = storiesCarousel.subTitle;
        }
        if ((i14 & 4) != 0) {
            list = storiesCarousel.carousel;
        }
        if ((i14 & 8) != 0) {
            watchAll = storiesCarousel.watchAllItem;
        }
        return storiesCarousel.copy(str, str2, list, watchAll);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    public final List<Story> component3() {
        return this.carousel;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final WatchAll getWatchAllItem() {
        return this.watchAllItem;
    }

    @NotNull
    public final StoriesCarousel copy(@NotNull String title, @NotNull String subTitle, @NotNull List<Story> carousel, @NotNull WatchAll watchAllItem) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(carousel, "carousel");
        Intrinsics.checkNotNullParameter(watchAllItem, "watchAllItem");
        return new StoriesCarousel(title, subTitle, carousel, watchAllItem);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoriesCarousel)) {
            return false;
        }
        StoriesCarousel storiesCarousel = (StoriesCarousel) other;
        return Intrinsics.m123810e(this.title, storiesCarousel.title) && Intrinsics.m123810e(this.subTitle, storiesCarousel.subTitle) && Intrinsics.m123810e(this.carousel, storiesCarousel.carousel) && Intrinsics.m123810e(this.watchAllItem, storiesCarousel.watchAllItem);
    }

    @NotNull
    public final List<Story> getCarousel() {
        return this.carousel;
    }

    @NotNull
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final WatchAll getWatchAllItem() {
        return this.watchAllItem;
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + this.subTitle.hashCode()) * 31) + this.carousel.hashCode()) * 31) + this.watchAllItem.hashCode();
    }

    @NotNull
    public String toString() {
        return "StoriesCarousel(title=" + this.title + ", subTitle=" + this.subTitle + ", carousel=" + this.carousel + ", watchAllItem=" + this.watchAllItem + ")";
    }
}

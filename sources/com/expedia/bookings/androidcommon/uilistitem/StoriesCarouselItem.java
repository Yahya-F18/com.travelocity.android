package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.stories.Story;
import com.expedia.bookings.stories.StoryType;
import com.expedia.bookings.stories.WatchAll;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoriesCarouselItem.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÂ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J7\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00068F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\rR\u0014\u0010\u0017\u001a\u00020\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/StoriesCarouselItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "title", "", "subTitle", "fullCarousel", "", "Lcom/expedia/bookings/stories/Story;", "watchAll", "Lcom/expedia/bookings/stories/WatchAll;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/stories/WatchAll;)V", "getTitle", "()Ljava/lang/String;", "getSubTitle", "getWatchAll", "()Lcom/expedia/bookings/stories/WatchAll;", "carousel", "Lcom/expedia/bookings/stories/StoryType;", "getCarousel", "()Ljava/util/List;", "id", "getId", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class StoriesCarouselItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final BlockViewType blockViewType;

    @NotNull
    private final List<Story> fullCarousel;

    @NotNull
    private final String id;

    @NotNull
    private final String subTitle;

    @NotNull
    private final String title;

    @NotNull
    private final WatchAll watchAll;

    public StoriesCarouselItem(@NotNull String title, @NotNull String subTitle, @NotNull List<Story> fullCarousel, @NotNull WatchAll watchAll) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(fullCarousel, "fullCarousel");
        Intrinsics.checkNotNullParameter(watchAll, "watchAll");
        this.title = title;
        this.subTitle = subTitle;
        this.fullCarousel = fullCarousel;
        this.watchAll = watchAll;
        this.id = UIListItemIds.STORIES_CAROUSEL;
        this.blockViewType = BlockViewType.STORIES_CAROUSEL;
    }

    private final List<Story> component3() {
        return this.fullCarousel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoriesCarouselItem copy$default(StoriesCarouselItem storiesCarouselItem, String str, String str2, List list, WatchAll watchAll, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = storiesCarouselItem.title;
        }
        if ((i14 & 2) != 0) {
            str2 = storiesCarouselItem.subTitle;
        }
        if ((i14 & 4) != 0) {
            list = storiesCarouselItem.fullCarousel;
        }
        if ((i14 & 8) != 0) {
            watchAll = storiesCarouselItem.watchAll;
        }
        return storiesCarouselItem.copy(str, str2, list, watchAll);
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
    /* renamed from: component4, reason: from getter */
    public final WatchAll getWatchAll() {
        return this.watchAll;
    }

    @NotNull
    public final StoriesCarouselItem copy(@NotNull String title, @NotNull String subTitle, @NotNull List<Story> fullCarousel, @NotNull WatchAll watchAll) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(fullCarousel, "fullCarousel");
        Intrinsics.checkNotNullParameter(watchAll, "watchAll");
        return new StoriesCarouselItem(title, subTitle, fullCarousel, watchAll);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoriesCarouselItem)) {
            return false;
        }
        StoriesCarouselItem storiesCarouselItem = (StoriesCarouselItem) other;
        return Intrinsics.m123810e(this.title, storiesCarouselItem.title) && Intrinsics.m123810e(this.subTitle, storiesCarouselItem.subTitle) && Intrinsics.m123810e(this.fullCarousel, storiesCarouselItem.fullCarousel) && Intrinsics.m123810e(this.watchAll, storiesCarouselItem.watchAll);
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    @NotNull
    public final List<StoryType> getCarousel() {
        return CollectionsKt.m123320W0(this.fullCarousel.size() > 5 ? this.fullCarousel.subList(0, 5) : this.fullCarousel, this.watchAll);
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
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
    public final WatchAll getWatchAll() {
        return this.watchAll;
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + this.subTitle.hashCode()) * 31) + this.fullCarousel.hashCode()) * 31) + this.watchAll.hashCode();
    }

    @NotNull
    public String toString() {
        return "StoriesCarouselItem(title=" + this.title + ", subTitle=" + this.subTitle + ", fullCarousel=" + this.fullCarousel + ", watchAll=" + this.watchAll + ")";
    }
}

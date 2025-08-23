package com.expedia.bookings.stories;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Story.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0012\u0010\f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0012\u0010\u000e\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005R\u0012\u0010\u0010\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0005R\u0012\u0010\u0012\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0005\u0082\u0001\u0002\u0014\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/stories/StoryType;", "", "videoId", "", "getVideoId", "()Ljava/lang/String;", "regionId", "getRegionId", "place", "getPlace", "caption", "getCaption", "thumbnailURL", "getThumbnailURL", "fullScreenVideoURL", "getFullScreenVideoURL", "exploreButtonTitle", "getExploreButtonTitle", "findStaysButtonTitle", "getFindStaysButtonTitle", "Lcom/expedia/bookings/stories/Story;", "Lcom/expedia/bookings/stories/WatchAll;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface StoryType {
    @NotNull
    String getCaption();

    @NotNull
    String getExploreButtonTitle();

    @NotNull
    String getFindStaysButtonTitle();

    @NotNull
    String getFullScreenVideoURL();

    @NotNull
    String getPlace();

    @NotNull
    String getRegionId();

    @NotNull
    String getThumbnailURL();

    @NotNull
    String getVideoId();
}

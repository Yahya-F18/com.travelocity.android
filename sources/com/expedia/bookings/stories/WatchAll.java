package com.expedia.bookings.stories;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Story.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003Jm\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0014\u0010\t\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0014\u0010\f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/stories/WatchAll;", "Lcom/expedia/bookings/stories/StoryType;", "regionId", "", "place", "caption", "thumbnailURL", "fullScreenVideoURL", "exploreButtonTitle", "findStaysButtonTitle", "playIconName", "watchAllTitle", "videoId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRegionId", "()Ljava/lang/String;", "getPlace", "getCaption", "getThumbnailURL", "getFullScreenVideoURL", "getExploreButtonTitle", "getFindStaysButtonTitle", "getPlayIconName", "getWatchAllTitle", "getVideoId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WatchAll implements StoryType {

    @NotNull
    private final String caption;

    @NotNull
    private final String exploreButtonTitle;

    @NotNull
    private final String findStaysButtonTitle;

    @NotNull
    private final String fullScreenVideoURL;

    @NotNull
    private final String place;

    @NotNull
    private final String playIconName;

    @NotNull
    private final String regionId;

    @NotNull
    private final String thumbnailURL;

    @NotNull
    private final String videoId;

    @NotNull
    private final String watchAllTitle;

    public WatchAll(@NotNull String regionId, @NotNull String place, @NotNull String caption, @NotNull String thumbnailURL, @NotNull String fullScreenVideoURL, @NotNull String exploreButtonTitle, @NotNull String findStaysButtonTitle, @NotNull String playIconName, @NotNull String watchAllTitle, @NotNull String videoId) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(place, "place");
        Intrinsics.checkNotNullParameter(caption, "caption");
        Intrinsics.checkNotNullParameter(thumbnailURL, "thumbnailURL");
        Intrinsics.checkNotNullParameter(fullScreenVideoURL, "fullScreenVideoURL");
        Intrinsics.checkNotNullParameter(exploreButtonTitle, "exploreButtonTitle");
        Intrinsics.checkNotNullParameter(findStaysButtonTitle, "findStaysButtonTitle");
        Intrinsics.checkNotNullParameter(playIconName, "playIconName");
        Intrinsics.checkNotNullParameter(watchAllTitle, "watchAllTitle");
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        this.regionId = regionId;
        this.place = place;
        this.caption = caption;
        this.thumbnailURL = thumbnailURL;
        this.fullScreenVideoURL = fullScreenVideoURL;
        this.exploreButtonTitle = exploreButtonTitle;
        this.findStaysButtonTitle = findStaysButtonTitle;
        this.playIconName = playIconName;
        this.watchAllTitle = watchAllTitle;
        this.videoId = videoId;
    }

    public static /* synthetic */ WatchAll copy$default(WatchAll watchAll, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = watchAll.regionId;
        }
        if ((i14 & 2) != 0) {
            str2 = watchAll.place;
        }
        if ((i14 & 4) != 0) {
            str3 = watchAll.caption;
        }
        if ((i14 & 8) != 0) {
            str4 = watchAll.thumbnailURL;
        }
        if ((i14 & 16) != 0) {
            str5 = watchAll.fullScreenVideoURL;
        }
        if ((i14 & 32) != 0) {
            str6 = watchAll.exploreButtonTitle;
        }
        if ((i14 & 64) != 0) {
            str7 = watchAll.findStaysButtonTitle;
        }
        if ((i14 & 128) != 0) {
            str8 = watchAll.playIconName;
        }
        if ((i14 & 256) != 0) {
            str9 = watchAll.watchAllTitle;
        }
        if ((i14 & 512) != 0) {
            str10 = watchAll.videoId;
        }
        String str11 = str9;
        String str12 = str10;
        String str13 = str7;
        String str14 = str8;
        String str15 = str5;
        String str16 = str6;
        return watchAll.copy(str, str2, str3, str4, str15, str16, str13, str14, str11, str12);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final String getVideoId() {
        return this.videoId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getPlace() {
        return this.place;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getCaption() {
        return this.caption;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getThumbnailURL() {
        return this.thumbnailURL;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getFullScreenVideoURL() {
        return this.fullScreenVideoURL;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getExploreButtonTitle() {
        return this.exploreButtonTitle;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getFindStaysButtonTitle() {
        return this.findStaysButtonTitle;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getPlayIconName() {
        return this.playIconName;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getWatchAllTitle() {
        return this.watchAllTitle;
    }

    @NotNull
    public final WatchAll copy(@NotNull String regionId, @NotNull String place, @NotNull String caption, @NotNull String thumbnailURL, @NotNull String fullScreenVideoURL, @NotNull String exploreButtonTitle, @NotNull String findStaysButtonTitle, @NotNull String playIconName, @NotNull String watchAllTitle, @NotNull String videoId) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(place, "place");
        Intrinsics.checkNotNullParameter(caption, "caption");
        Intrinsics.checkNotNullParameter(thumbnailURL, "thumbnailURL");
        Intrinsics.checkNotNullParameter(fullScreenVideoURL, "fullScreenVideoURL");
        Intrinsics.checkNotNullParameter(exploreButtonTitle, "exploreButtonTitle");
        Intrinsics.checkNotNullParameter(findStaysButtonTitle, "findStaysButtonTitle");
        Intrinsics.checkNotNullParameter(playIconName, "playIconName");
        Intrinsics.checkNotNullParameter(watchAllTitle, "watchAllTitle");
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        return new WatchAll(regionId, place, caption, thumbnailURL, fullScreenVideoURL, exploreButtonTitle, findStaysButtonTitle, playIconName, watchAllTitle, videoId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchAll)) {
            return false;
        }
        WatchAll watchAll = (WatchAll) other;
        return Intrinsics.m123810e(this.regionId, watchAll.regionId) && Intrinsics.m123810e(this.place, watchAll.place) && Intrinsics.m123810e(this.caption, watchAll.caption) && Intrinsics.m123810e(this.thumbnailURL, watchAll.thumbnailURL) && Intrinsics.m123810e(this.fullScreenVideoURL, watchAll.fullScreenVideoURL) && Intrinsics.m123810e(this.exploreButtonTitle, watchAll.exploreButtonTitle) && Intrinsics.m123810e(this.findStaysButtonTitle, watchAll.findStaysButtonTitle) && Intrinsics.m123810e(this.playIconName, watchAll.playIconName) && Intrinsics.m123810e(this.watchAllTitle, watchAll.watchAllTitle) && Intrinsics.m123810e(this.videoId, watchAll.videoId);
    }

    @Override // com.expedia.bookings.stories.StoryType
    @NotNull
    public String getCaption() {
        return this.caption;
    }

    @Override // com.expedia.bookings.stories.StoryType
    @NotNull
    public String getExploreButtonTitle() {
        return this.exploreButtonTitle;
    }

    @Override // com.expedia.bookings.stories.StoryType
    @NotNull
    public String getFindStaysButtonTitle() {
        return this.findStaysButtonTitle;
    }

    @Override // com.expedia.bookings.stories.StoryType
    @NotNull
    public String getFullScreenVideoURL() {
        return this.fullScreenVideoURL;
    }

    @Override // com.expedia.bookings.stories.StoryType
    @NotNull
    public String getPlace() {
        return this.place;
    }

    @NotNull
    public final String getPlayIconName() {
        return this.playIconName;
    }

    @Override // com.expedia.bookings.stories.StoryType
    @NotNull
    public String getRegionId() {
        return this.regionId;
    }

    @Override // com.expedia.bookings.stories.StoryType
    @NotNull
    public String getThumbnailURL() {
        return this.thumbnailURL;
    }

    @Override // com.expedia.bookings.stories.StoryType
    @NotNull
    public String getVideoId() {
        return this.videoId;
    }

    @NotNull
    public final String getWatchAllTitle() {
        return this.watchAllTitle;
    }

    public int hashCode() {
        return (((((((((((((((((this.regionId.hashCode() * 31) + this.place.hashCode()) * 31) + this.caption.hashCode()) * 31) + this.thumbnailURL.hashCode()) * 31) + this.fullScreenVideoURL.hashCode()) * 31) + this.exploreButtonTitle.hashCode()) * 31) + this.findStaysButtonTitle.hashCode()) * 31) + this.playIconName.hashCode()) * 31) + this.watchAllTitle.hashCode()) * 31) + this.videoId.hashCode();
    }

    @NotNull
    public String toString() {
        return "WatchAll(regionId=" + this.regionId + ", place=" + this.place + ", caption=" + this.caption + ", thumbnailURL=" + this.thumbnailURL + ", fullScreenVideoURL=" + this.fullScreenVideoURL + ", exploreButtonTitle=" + this.exploreButtonTitle + ", findStaysButtonTitle=" + this.findStaysButtonTitle + ", playIconName=" + this.playIconName + ", watchAllTitle=" + this.watchAllTitle + ", videoId=" + this.videoId + ")";
    }
}

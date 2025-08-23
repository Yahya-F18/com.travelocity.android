package com.expedia.bookings.stories;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoriesImpressionProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/stories/StandardImpressionProvider;", "Lcom/expedia/bookings/stories/StoriesImpressionProvider;", "start", "", "<init>", "(Ljava/lang/String;)V", "fullScreenImpression", "videoImpression", "videoId", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class StandardImpressionProvider implements StoriesImpressionProvider {
    public static final int $stable = 0;

    @NotNull
    private final String fullScreenImpression;

    public StandardImpressionProvider(@NotNull String start) {
        Intrinsics.checkNotNullParameter(start, "start");
        this.fullScreenImpression = "App.EGStories.VideoThumbnailID_" + start + ".VideoID_<videoId>.Impression";
    }

    @Override // com.expedia.bookings.stories.StoriesImpressionProvider
    @NotNull
    public String videoImpression(@NotNull String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        return C41405k.m130407J(this.fullScreenImpression, "<videoId>", videoId, false, 4, null);
    }
}

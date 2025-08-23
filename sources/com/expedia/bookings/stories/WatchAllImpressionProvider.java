package com.expedia.bookings.stories;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoriesImpressionProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/stories/WatchAllImpressionProvider;", "Lcom/expedia/bookings/stories/StoriesImpressionProvider;", "<init>", "()V", "FULL_SCREEN_WATCH_ALL_IMPRESSION", "", "videoImpression", "videoId", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class WatchAllImpressionProvider implements StoriesImpressionProvider {
    public static final int $stable = 0;

    @NotNull
    private static final String FULL_SCREEN_WATCH_ALL_IMPRESSION = "App.EGStories.WatchAll.VideoID_<videoId>.Impression";

    @NotNull
    public static final WatchAllImpressionProvider INSTANCE = new WatchAllImpressionProvider();

    private WatchAllImpressionProvider() {
    }

    @Override // com.expedia.bookings.stories.StoriesImpressionProvider
    @NotNull
    public String videoImpression(@NotNull String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        return C41405k.m130407J(FULL_SCREEN_WATCH_ALL_IMPRESSION, "<videoId>", videoId, false, 4, null);
    }
}

package com.expedia.bookings.androidcommon.stories;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoriesCarouselTracking.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/stories/StoriesCarouselTracking;", "", "egStoriesImpression", "", "carouselCellClick", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "videoId", "", "watchAllCarouselClick", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface StoriesCarouselTracking {
    void carouselCellClick(int index, @NotNull String videoId);

    void egStoriesImpression();

    void watchAllCarouselClick();
}

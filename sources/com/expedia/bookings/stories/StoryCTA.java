package com.expedia.bookings.stories;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoryCTA.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003H&\u0082\u0001\u0002\f\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/stories/StoryCTA;", "", "getTitle", "", "story", "Lcom/expedia/bookings/stories/Story;", "clicked", "", "context", "Landroid/content/Context;", "getReferrerId", "videoId", "Lcom/expedia/bookings/stories/DestinationCTA;", "Lcom/expedia/bookings/stories/HotelCTA;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface StoryCTA {
    void clicked(@NotNull Story story, @NotNull Context context);

    @NotNull
    String getReferrerId(@NotNull String videoId);

    @NotNull
    String getTitle(@NotNull Story story);
}

package com.expedia.bookings.stories;

import android.content.Context;
import com.expedia.bookings.deeplink.DestinationDeepLink;
import com.expedia.destination.DestinationDeeplinkRouter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoryCTA.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/stories/DestinationCTA;", "Lcom/expedia/bookings/stories/StoryCTA;", "destinationRouter", "Lcom/expedia/destination/DestinationDeeplinkRouter;", "<init>", "(Lcom/expedia/destination/DestinationDeeplinkRouter;)V", "getTitle", "", "story", "Lcom/expedia/bookings/stories/Story;", "clicked", "", "context", "Landroid/content/Context;", "getReferrerId", "videoId", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DestinationCTA implements StoryCTA {

    @NotNull
    private static final String EXPLORE_BUTTON_CLICK = "App.EGStories.VideoID_<videoId>.Explore.Click";

    @NotNull
    private final DestinationDeeplinkRouter destinationRouter;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = DestinationDeeplinkRouter.$stable;

    /* compiled from: StoryCTA.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/stories/DestinationCTA$Companion;", "", "<init>", "()V", "EXPLORE_BUTTON_CLICK", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public DestinationCTA(@NotNull DestinationDeeplinkRouter destinationRouter) {
        Intrinsics.checkNotNullParameter(destinationRouter, "destinationRouter");
        this.destinationRouter = destinationRouter;
    }

    @Override // com.expedia.bookings.stories.StoryCTA
    public void clicked(@NotNull Story story, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(story, "story");
        Intrinsics.checkNotNullParameter(context, "context");
        this.destinationRouter.route(context, new DestinationDeepLink(story.getRegionId(), null));
    }

    @Override // com.expedia.bookings.stories.StoryCTA
    @NotNull
    public String getReferrerId(@NotNull String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        return C41405k.m130407J(EXPLORE_BUTTON_CLICK, "<videoId>", videoId, false, 4, null);
    }

    @Override // com.expedia.bookings.stories.StoryCTA
    @NotNull
    public String getTitle(@NotNull Story story) {
        Intrinsics.checkNotNullParameter(story, "story");
        return story.getExploreButtonTitle();
    }
}

package com.expedia.bookings.stories;

import android.content.Context;
import com.expedia.bookings.deeplink.HotelDeepLink;
import com.expedia.hotels.deeplink.HotelIntentBuilder;
import com.expedia.util.LocalDateProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoryCTA.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/stories/HotelCTA;", "Lcom/expedia/bookings/stories/StoryCTA;", "hotelIntentBuilder", "Lcom/expedia/hotels/deeplink/HotelIntentBuilder;", "dateProvider", "Lcom/expedia/util/LocalDateProvider;", "<init>", "(Lcom/expedia/hotels/deeplink/HotelIntentBuilder;Lcom/expedia/util/LocalDateProvider;)V", "getTitle", "", "story", "Lcom/expedia/bookings/stories/Story;", "clicked", "", "context", "Landroid/content/Context;", "getReferrerId", "videoId", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelCTA implements StoryCTA {

    @NotNull
    private static final String FIND_STAYS_BUTTON_CLICK = "App.EGStories.VideoID_<videoId>.FindStays.Click";

    @NotNull
    private final LocalDateProvider dateProvider;

    @NotNull
    private final HotelIntentBuilder hotelIntentBuilder;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: StoryCTA.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/stories/HotelCTA$Companion;", "", "<init>", "()V", "FIND_STAYS_BUTTON_CLICK", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public HotelCTA(@NotNull HotelIntentBuilder hotelIntentBuilder, @NotNull LocalDateProvider dateProvider) {
        Intrinsics.checkNotNullParameter(hotelIntentBuilder, "hotelIntentBuilder");
        Intrinsics.checkNotNullParameter(dateProvider, "dateProvider");
        this.hotelIntentBuilder = hotelIntentBuilder;
        this.dateProvider = dateProvider;
    }

    @Override // com.expedia.bookings.stories.StoryCTA
    public void clicked(@NotNull Story story, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(story, "story");
        Intrinsics.checkNotNullParameter(context, "context");
        context.startActivity(HotelIntentBuilder.DefaultImpls.from$default(this.hotelIntentBuilder, new HotelDeepLink(null, null, null, story.getRegionId(), null, null, null, null, null, this.dateProvider.now().plusDays(14), null, 2, null, null, null, null, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, -2569, -1, 63, null), false, false, true, false, false, 52, null).build());
    }

    @Override // com.expedia.bookings.stories.StoryCTA
    @NotNull
    public String getReferrerId(@NotNull String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        return C41405k.m130407J(FIND_STAYS_BUTTON_CLICK, "<videoId>", videoId, false, 4, null);
    }

    @Override // com.expedia.bookings.stories.StoryCTA
    @NotNull
    public String getTitle(@NotNull Story story) {
        Intrinsics.checkNotNullParameter(story, "story");
        return story.getFindStaysButtonTitle();
    }
}

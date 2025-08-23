package com.expedia.bookings.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.dagger.ViewModelKey;
import com.expedia.bookings.androidcommon.stories.StoriesActivityTracking;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.stories.DestinationCTA;
import com.expedia.bookings.stories.HotelCTA;
import com.expedia.bookings.stories.StandardImpressionProvider;
import com.expedia.bookings.stories.StoriesActivityTrackingImpl;
import com.expedia.bookings.stories.StoriesActivityViewModel;
import com.expedia.bookings.stories.StoriesImpressionProvider;
import com.expedia.bookings.stories.StoryCTA;
import com.expedia.bookings.stories.TravelStoryFullScreenActivityViewModel;
import com.expedia.bookings.stories.WatchAllImpressionProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoriesModule.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rH\u0007J\u001a\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/dagger/StoriesModule;", "", "<init>", "()V", "provideCTA", "Lcom/expedia/bookings/stories/StoryCTA;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "hotelCTA", "Lcom/expedia/bookings/stories/HotelCTA;", "destinationCTA", "Lcom/expedia/bookings/stories/DestinationCTA;", "storiesTnL", "Lcom/expedia/bookings/data/tnl/TnLMVTValue;", "provideImpressionProvider", "Lcom/expedia/bookings/stories/StoriesImpressionProvider;", "isWatchAll", "", "standardImpressionProvider", "Lcom/expedia/bookings/stories/StandardImpressionProvider;", "Declarations", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class StoriesModule {
    public static final int $stable = 0;

    /* compiled from: StoriesModule.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\fH'¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/dagger/StoriesModule$Declarations;", "", "Lcom/expedia/bookings/stories/StoriesActivityTrackingImpl;", "impl", "Lcom/expedia/bookings/androidcommon/stories/StoriesActivityTracking;", "provideTracking", "(Lcom/expedia/bookings/stories/StoriesActivityTrackingImpl;)Lcom/expedia/bookings/androidcommon/stories/StoriesActivityTracking;", "Lcom/expedia/bookings/stories/StoriesActivityViewModel;", "viewModel", "Landroidx/lifecycle/d1;", "bindsStoriesActivityViewModel", "(Lcom/expedia/bookings/stories/StoriesActivityViewModel;)Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/stories/TravelStoryFullScreenActivityViewModel;", "bindsTravelStoryFullScreenActivityViewModel", "(Lcom/expedia/bookings/stories/TravelStoryFullScreenActivityViewModel;)Landroidx/lifecycle/d1;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Declarations {
        @ViewModelKey(StoriesActivityViewModel.class)
        @NotNull
        AbstractC4086d1 bindsStoriesActivityViewModel(@NotNull StoriesActivityViewModel viewModel);

        @ViewModelKey(TravelStoryFullScreenActivityViewModel.class)
        @NotNull
        AbstractC4086d1 bindsTravelStoryFullScreenActivityViewModel(@NotNull TravelStoryFullScreenActivityViewModel viewModel);

        @NotNull
        StoriesActivityTracking provideTracking(@NotNull StoriesActivityTrackingImpl impl);
    }

    @NotNull
    public final StoryCTA provideCTA(@NotNull TnLEvaluator tnLEvaluator, @NotNull HotelCTA hotelCTA, @NotNull DestinationCTA destinationCTA, @NotNull TnLMVTValue storiesTnL) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(hotelCTA, "hotelCTA");
        Intrinsics.checkNotNullParameter(destinationCTA, "destinationCTA");
        Intrinsics.checkNotNullParameter(storiesTnL, "storiesTnL");
        return TnLEvaluator.DefaultImpls.isVariantOne$default(tnLEvaluator, storiesTnL, false, 2, null) ? hotelCTA : destinationCTA;
    }

    @NotNull
    public final StoriesImpressionProvider provideImpressionProvider(boolean isWatchAll, @NotNull StandardImpressionProvider standardImpressionProvider) {
        Intrinsics.checkNotNullParameter(standardImpressionProvider, "standardImpressionProvider");
        return isWatchAll ? WatchAllImpressionProvider.INSTANCE : standardImpressionProvider;
    }
}

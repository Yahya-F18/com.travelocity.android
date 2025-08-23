package com.expedia.bookings.stories;

import android.content.Context;
import com.expedia.bookings.androidcommon.action.StoriesCarouselAction;
import com.expedia.bookings.androidcommon.stories.StoriesCarouselTracking;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import com.expedia.bookings.utils.navigation.NavUtils;
import kotlin.EnumC77065h;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoriesActionHandler.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/stories/StoriesActionHandler;", "", "intentFactory", "Lcom/expedia/bookings/utils/intent/EGIntentFactory;", "storiesTracking", "Lcom/expedia/bookings/androidcommon/stories/StoriesCarouselTracking;", "<init>", "(Lcom/expedia/bookings/utils/intent/EGIntentFactory;Lcom/expedia/bookings/androidcommon/stories/StoriesCarouselTracking;)V", "handle", "", "action", "Lcom/expedia/bookings/androidcommon/action/StoriesCarouselAction;", "context", "Landroid/content/Context;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class StoriesActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final EGIntentFactory intentFactory;

    @NotNull
    private final StoriesCarouselTracking storiesTracking;

    /* compiled from: StoriesActionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC77065h.values().length];
            try {
                iArr[EnumC77065h.f313058d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC77065h.f313059e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC77065h.f313060f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC77065h.f313061g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public StoriesActionHandler(@NotNull EGIntentFactory intentFactory, @NotNull StoriesCarouselTracking storiesTracking) {
        Intrinsics.checkNotNullParameter(intentFactory, "intentFactory");
        Intrinsics.checkNotNullParameter(storiesTracking, "storiesTracking");
        this.intentFactory = intentFactory;
        this.storiesTracking = storiesTracking;
    }

    public final void handle(@NotNull StoriesCarouselAction action, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(context, "context");
        int i14 = WhenMappings.$EnumSwitchMapping$0[action.getActionType().ordinal()];
        if (i14 == 1) {
            this.storiesTracking.carouselCellClick(action.getVideoIndex(), action.getVideoId());
            NavUtils.navigateToOldStories(context, action.getVideoId(), false, this.intentFactory);
        } else if (i14 == 2) {
            this.storiesTracking.watchAllCarouselClick();
            NavUtils.navigateToOldStories(context, action.getVideoId(), true, this.intentFactory);
        } else if (i14 == 3) {
            NavUtils.navigateToNewStories(context, action.getVideoId(), false, this.intentFactory);
        } else {
            if (i14 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            NavUtils.navigateToNewStories(context, action.getVideoId(), true, this.intentFactory);
        }
    }
}

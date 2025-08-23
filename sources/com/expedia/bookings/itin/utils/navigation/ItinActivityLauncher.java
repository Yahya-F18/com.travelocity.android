package com.expedia.bookings.itin.utils.navigation;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinActivityLauncher.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/navigation/ItinActivityLauncher;", "", "launchActivity", "", "intentable", "Lcom/expedia/bookings/itin/utils/navigation/Intentable;", "itinIdentifier", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "animationDirection", "Lcom/expedia/bookings/itin/utils/navigation/AnimationDirection;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ItinActivityLauncher {

    /* compiled from: ItinActivityLauncher.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void launchActivity$default(ItinActivityLauncher itinActivityLauncher, Intentable intentable, ItinIdentifier itinIdentifier, AnimationDirection animationDirection, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchActivity");
            }
            if ((i14 & 4) != 0) {
                animationDirection = AnimationDirection.SLIDE_RIGHT;
            }
            itinActivityLauncher.launchActivity(intentable, itinIdentifier, animationDirection);
        }
    }

    void launchActivity(@NotNull Intentable intentable, @NotNull ItinIdentifier itinIdentifier, @NotNull AnimationDirection animationDirection);
}

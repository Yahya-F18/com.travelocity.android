package com.expedia.bookings.engagement.dagger;

import com.expedia.bookings.engagement.appUpgrade.ForceUpgradeActivityViewModel;
import com.expedia.bookings.engagement.appUpgrade.ForceUpgradeActivityViewModelImpl;
import com.expedia.bookings.engagement.home.TravelTriviaActionHandler;
import com.expedia.bookings.engagement.home.TravelTriviaActionHandlerImpl;
import com.expedia.bookings.engagement.viewmodel.TravelTriviaActivityViewModel;
import com.expedia.bookings.engagement.viewmodel.TravelTriviaActivityViewModelImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EngagementModule.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\rH\u0007¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/engagement/dagger/EngagementModule;", "", "<init>", "()V", "provideTravelTriviaActivityViewModel", "Lcom/expedia/bookings/engagement/viewmodel/TravelTriviaActivityViewModel;", "impl", "Lcom/expedia/bookings/engagement/viewmodel/TravelTriviaActivityViewModelImpl;", "provideTravelTriviaActionHandler", "Lcom/expedia/bookings/engagement/home/TravelTriviaActionHandler;", "Lcom/expedia/bookings/engagement/home/TravelTriviaActionHandlerImpl;", "provideForceUpgradeViewModel", "Lcom/expedia/bookings/engagement/appUpgrade/ForceUpgradeActivityViewModel;", "Lcom/expedia/bookings/engagement/appUpgrade/ForceUpgradeActivityViewModelImpl;", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class EngagementModule {
    public static final int $stable = 0;

    @NotNull
    public final ForceUpgradeActivityViewModel provideForceUpgradeViewModel(@NotNull ForceUpgradeActivityViewModelImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final TravelTriviaActionHandler provideTravelTriviaActionHandler(@NotNull TravelTriviaActionHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final TravelTriviaActivityViewModel provideTravelTriviaActivityViewModel(@NotNull TravelTriviaActivityViewModelImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}

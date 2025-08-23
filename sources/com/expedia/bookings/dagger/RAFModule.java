package com.expedia.bookings.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.dagger.ViewModelKey;
import com.expedia.bookings.launch.referral.ShortJourneyViewModel;
import com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl;
import com.expedia.bookings.launch.referral.landing.LandingFriendViewModel;
import com.expedia.bookings.launch.referral.landing.LandingFriendViewModelImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RAFModule.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/dagger/RAFModule;", "", "<init>", "()V", "Lcom/expedia/bookings/launch/referral/landing/LandingFriendViewModelImpl;", "impl", "Lcom/expedia/bookings/launch/referral/landing/LandingFriendViewModel;", "landingFriendViewModel", "(Lcom/expedia/bookings/launch/referral/landing/LandingFriendViewModelImpl;)Lcom/expedia/bookings/launch/referral/landing/LandingFriendViewModel;", "Lcom/expedia/bookings/launch/referral/ShortJourneyViewModelImpl;", "Landroidx/lifecycle/d1;", "provideShortJourneyViewModelImpl", "(Lcom/expedia/bookings/launch/referral/ShortJourneyViewModelImpl;)Landroidx/lifecycle/d1;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RAFModule {
    public static final int $stable = 0;

    @NotNull
    public final LandingFriendViewModel landingFriendViewModel(@NotNull LandingFriendViewModelImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @ViewModelKey(ShortJourneyViewModel.class)
    @NotNull
    public final AbstractC4086d1 provideShortJourneyViewModelImpl(@NotNull ShortJourneyViewModelImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}

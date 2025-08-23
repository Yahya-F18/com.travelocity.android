package com.expedia.bookings.dagger.tags;

import com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotDetector;
import com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotSharingProviderConfirmation;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerProvider;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerViewModel;
import com.expedia.bookings.androidcommon.socialshare.providers.GrowthMobileProvider;
import com.expedia.bookings.androidcommon.socialshare.utils.ShareScreenshot;
import com.expedia.bookings.growth.p077vm.ScreenshotDetectorImpl;
import com.expedia.bookings.growth.p077vm.ShareBannerViewModelImpl;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.growth.providers.HotelsShareBannerProvider;
import com.expedia.bookings.growth.providers.TripsShareBannerProvider;
import com.expedia.bookings.growth.utils.ShareScreenshotImpl;
import com.expedia.bookings.screenshotsharing.ScreenshotSharingProviderConfirmationImpl;
import com.expedia.hotels.utils.HotelPDPBannerHelper;
import com.expedia.hotels.utils.HotelPDPBannerHelperImpl;
import com.expedia.trips.provider.TripInviteProvider;
import com.expedia.trips.provider.TripInviteProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ScreenShotDetectorModule.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0016H\u0007J\u0010\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0018H\u0007J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u001bH\u0007J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u001eH\u0007¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/dagger/tags/ScreenShotDetectorModule;", "", "<init>", "()V", "screenshotDetector", "Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotDetector;", "impl", "Lcom/expedia/bookings/growth/vm/ScreenshotDetectorImpl;", "shareScreenshot", "Lcom/expedia/bookings/androidcommon/socialshare/utils/ShareScreenshot;", "Lcom/expedia/bookings/growth/utils/ShareScreenshotImpl;", "providesGrowthMobileProvider", "Lcom/expedia/bookings/androidcommon/socialshare/providers/GrowthMobileProvider;", "Lcom/expedia/bookings/growth/providers/GrowthMobileProviderImpl;", "providesTripInviteProvider", "Lcom/expedia/trips/provider/TripInviteProvider;", "Lcom/expedia/trips/provider/TripInviteProviderImpl;", "providesShareBannerViewModel", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerViewModel;", "Lcom/expedia/bookings/growth/vm/ShareBannerViewModelImpl;", "tripsShareBannerProvider", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "Lcom/expedia/bookings/growth/providers/TripsShareBannerProvider;", "hotelsShareBannerProvider", "Lcom/expedia/bookings/growth/providers/HotelsShareBannerProvider;", "hotelPdpBannerProvider", "Lcom/expedia/hotels/utils/HotelPDPBannerHelper;", "Lcom/expedia/hotels/utils/HotelPDPBannerHelperImpl;", "providesScreenshotSharingProvider", "Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotSharingProviderConfirmation;", "Lcom/expedia/bookings/screenshotsharing/ScreenshotSharingProviderConfirmationImpl;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ScreenShotDetectorModule {
    public static final int $stable = 0;

    @NotNull
    public final HotelPDPBannerHelper hotelPdpBannerProvider(@NotNull HotelPDPBannerHelperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ShareBannerProvider hotelsShareBannerProvider(@NotNull HotelsShareBannerProvider impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final GrowthMobileProvider providesGrowthMobileProvider(@NotNull GrowthMobileProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ScreenshotSharingProviderConfirmation providesScreenshotSharingProvider(@NotNull ScreenshotSharingProviderConfirmationImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ShareBannerViewModel providesShareBannerViewModel(@NotNull ShareBannerViewModelImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final TripInviteProvider providesTripInviteProvider(@NotNull TripInviteProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ScreenshotDetector screenshotDetector(@NotNull ScreenshotDetectorImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ShareScreenshot shareScreenshot(@NotNull ShareScreenshotImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ShareBannerProvider tripsShareBannerProvider(@NotNull TripsShareBannerProvider impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}

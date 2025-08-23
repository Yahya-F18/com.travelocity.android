package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.navigation.TripsActionFactory;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.trips.TripsNavUtils;
import com.expedia.bookings.androidcommon.trips.TripsSnackbarViewModelFactory;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandlerImpl;
import com.expedia.bookings.sdui.factory.TripsActionFactoryImpl;
import com.expedia.bookings.sdui.factory.TripsSnackbarViewModelFactoryImpl;
import com.expedia.bookings.sdui.factory.TripsWishlistFactory;
import com.expedia.bookings.sdui.navigation.TripsNavigationEventProducerImpl;
import com.expedia.bookings.sdui.wishlist.WishlistRouter;
import com.expedia.bookings.tripplanning.wishlist.TripsWishlistFactoryImpl;
import com.expedia.bookings.tripplanning.wishlist.WishlistRouterImpl;
import com.expedia.bookings.trips.TripsNavUtilsImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsCommonModule.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\bH'J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000bH'J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u000eH'J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0011H'J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0014H'J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u0017H'¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/dagger/TripsCommonModule;", "", "bindsTripsNavigationEventProducer", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "impl", "Lcom/expedia/bookings/sdui/navigation/TripsNavigationEventProducerImpl;", "bindsTripsActionFactory", "Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;", "Lcom/expedia/bookings/sdui/factory/TripsActionFactoryImpl;", "bindsSnackbarViewModelFactory", "Lcom/expedia/bookings/androidcommon/trips/TripsSnackbarViewModelFactory;", "Lcom/expedia/bookings/sdui/factory/TripsSnackbarViewModelFactoryImpl;", "bindsTripsNavUtils", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "Lcom/expedia/bookings/trips/TripsNavUtilsImpl;", "bindsTripsViewDataHandler", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandlerImpl;", "bindsWishlistDestination", "Lcom/expedia/bookings/sdui/factory/TripsWishlistFactory;", "Lcom/expedia/bookings/tripplanning/wishlist/TripsWishlistFactoryImpl;", "bindsWishlistRouter", "Lcom/expedia/bookings/sdui/wishlist/WishlistRouter;", "Lcom/expedia/bookings/tripplanning/wishlist/WishlistRouterImpl;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface TripsCommonModule {
    @NotNull
    TripsSnackbarViewModelFactory bindsSnackbarViewModelFactory(@NotNull TripsSnackbarViewModelFactoryImpl impl);

    @NotNull
    TripsActionFactory bindsTripsActionFactory(@NotNull TripsActionFactoryImpl impl);

    @NotNull
    TripsNavUtils bindsTripsNavUtils(@NotNull TripsNavUtilsImpl impl);

    @NotNull
    TripsNavigationEventProducer bindsTripsNavigationEventProducer(@NotNull TripsNavigationEventProducerImpl impl);

    @NotNull
    TripsViewDataHandler bindsTripsViewDataHandler(@NotNull TripsViewDataHandlerImpl impl);

    @NotNull
    TripsWishlistFactory bindsWishlistDestination(@NotNull TripsWishlistFactoryImpl impl);

    @NotNull
    WishlistRouter bindsWishlistRouter(@NotNull WishlistRouterImpl impl);
}

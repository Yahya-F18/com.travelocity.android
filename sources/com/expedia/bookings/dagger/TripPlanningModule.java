package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.dagger.ActivityScope;
import com.expedia.bookings.sdui.factory.TripPlanningEGCItemFactory;
import com.expedia.bookings.sdui.factory.TripPlanningFullBleedImageCardFactory;
import com.expedia.bookings.tripplanning.TripPlanningRouter;
import com.expedia.bookings.tripplanning.TripPlanningRouterImpl;
import com.expedia.bookings.tripplanning.searchhistory.TripPlanningEGCItemFactoryImpl;
import com.expedia.bookings.tripplanning.searchhistory.TripPlanningFullBleedImageCardFactoryImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningModule.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\bH'J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000bH'¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/dagger/TripPlanningModule;", "", "bindsTripPlanningEGCItemFactory", "Lcom/expedia/bookings/sdui/factory/TripPlanningEGCItemFactory;", "impl", "Lcom/expedia/bookings/tripplanning/searchhistory/TripPlanningEGCItemFactoryImpl;", "bindsTripPlanningFullBleed", "Lcom/expedia/bookings/sdui/factory/TripPlanningFullBleedImageCardFactory;", "Lcom/expedia/bookings/tripplanning/searchhistory/TripPlanningFullBleedImageCardFactoryImpl;", "bindsTripPlanningRouter", "Lcom/expedia/bookings/tripplanning/TripPlanningRouter;", "Lcom/expedia/bookings/tripplanning/TripPlanningRouterImpl;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface TripPlanningModule {
    @ActivityScope
    @NotNull
    TripPlanningEGCItemFactory bindsTripPlanningEGCItemFactory(@NotNull TripPlanningEGCItemFactoryImpl impl);

    @ActivityScope
    @NotNull
    TripPlanningFullBleedImageCardFactory bindsTripPlanningFullBleed(@NotNull TripPlanningFullBleedImageCardFactoryImpl impl);

    @ActivityScope
    @NotNull
    TripPlanningRouter bindsTripPlanningRouter(@NotNull TripPlanningRouterImpl impl);
}

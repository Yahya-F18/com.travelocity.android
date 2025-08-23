package com.expedia.bookings.tripplanning;

import android.content.Context;
import com.expedia.bookings.p090vo.SearchHistoryFilter;
import com.expedia.bookings.p090vo.TripPlanningArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningRouter.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/TripPlanningRouterImpl;", "Lcom/expedia/bookings/tripplanning/TripPlanningRouter;", "<init>", "()V", "launchTripPlanningOverview", "", "context", "Landroid/content/Context;", "searchFilter", "Lcom/expedia/bookings/vo/SearchHistoryFilter;", "tripName", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripPlanningRouterImpl implements TripPlanningRouter {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.tripplanning.TripPlanningRouter
    public void launchTripPlanningOverview(@NotNull Context context, @NotNull SearchHistoryFilter searchFilter, @NotNull String tripName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(searchFilter, "searchFilter");
        Intrinsics.checkNotNullParameter(tripName, "tripName");
        context.startActivity(TripPlanningFoldersActivity.INSTANCE.launchIntent(context, new TripPlanningArgs(searchFilter.getGaiaId(), searchFilter.getStartDate(), searchFilter.getEndDate(), tripName, searchFilter.getRegionType())));
    }
}

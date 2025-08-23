package com.expedia.bookings.tripplanning.p089lx;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.tripplanning.TripPlanningFoldersTracking;
import com.expedia.bookings.tripplanning.searchcard.TripPlanningSearchCardDataItem;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.p125lx.common.LXNavigator;
import com.expedia.p125lx.common.LXSearchCardParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: TripPlanningLxSearchCardFactory.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ&\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/lx/TripPlanningLxSearchCardFactory;", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "tripPlanningFoldersTracking", "Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;", "lxNavigator", "Lcom/expedia/lx/common/LXNavigator;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;Lcom/expedia/lx/common/LXNavigator;)V", "create", "Lcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardDataItem;", "gaiaId", "", "startDate", "Lorg/joda/time/LocalDate;", "endDate", "location", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripPlanningLxSearchCardFactory {
    public static final int $stable = 8;

    @NotNull
    private final LXNavigator lxNavigator;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TripPlanningFoldersTracking tripPlanningFoldersTracking;

    public TripPlanningLxSearchCardFactory(@NotNull StringSource stringSource, @NotNull TripPlanningFoldersTracking tripPlanningFoldersTracking, @NotNull LXNavigator lxNavigator) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(tripPlanningFoldersTracking, "tripPlanningFoldersTracking");
        Intrinsics.checkNotNullParameter(lxNavigator, "lxNavigator");
        this.stringSource = stringSource;
        this.tripPlanningFoldersTracking = tripPlanningFoldersTracking;
        this.lxNavigator = lxNavigator;
    }

    @NotNull
    public final TripPlanningSearchCardDataItem create(@NotNull String gaiaId, @NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull String location) {
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(location, "location");
        String strLocalDateToMMMd = LocaleBasedDateFormatUtils.localDateToMMMd(startDate);
        String strLocalDateToMMMd2 = LocaleBasedDateFormatUtils.localDateToMMMd(endDate);
        return new TripPlanningSearchCardDataItem(1, new TripPlanningLxSearchCardViewModel(this.stringSource.fetch(C9869R.string.trip_planning_folder_lx_search_card_title_see_all_activities), Intrinsics.m123810e(strLocalDateToMMMd, strLocalDateToMMMd2) ? strLocalDateToMMMd : this.stringSource.template(C9869R.string.trip_planning_card_subtitle_TEMPLATE).put("startdate", strLocalDateToMMMd).put("enddate", strLocalDateToMMMd2).format().toString(), this.stringSource.template(C9869R.string.trip_planning_destination_lx_card_cont_desc_TEMPLATE).put("city", location).put("startdate", strLocalDateToMMMd).put("enddate", strLocalDateToMMMd2).format().toString(), new LXSearchCardParams(gaiaId, location, startDate.toDate().getTime(), endDate.toDate().getTime()), this.lxNavigator, this.tripPlanningFoldersTracking));
    }
}

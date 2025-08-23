package com.expedia.bookings.launch.tripplanning;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.shared.data.DrawableProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.p090vo.SearchHistoryFilter;
import com.expedia.bookings.sdui.SearchedTrip;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: SearchedTripExtensions.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0002\u001a\u0012\u0010\u0005\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\b\u001a\u0012\u0010\t\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\b\u001a\u001e\u0010\u0005\u001a\u00020\u0006*\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bH\u0002¨\u0006\f"}, m122960d2 = {"getDrawableProvider", "Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider;", "Lcom/expedia/bookings/sdui/SearchedTrip;", "getSearchHistoryFilter", "Lcom/expedia/bookings/vo/SearchHistoryFilter;", "getDateRange", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getDateRangeContDesc", "stringRes", "", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SearchedTripExtensionsKt {
    @NotNull
    public static final String getDateRange(@NotNull SearchedTrip searchedTrip, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(searchedTrip, "<this>");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        return getDateRange(searchedTrip, C10001R.string.start_dash_end_date_range_TEMPLATE, stringSource);
    }

    @NotNull
    public static final String getDateRangeContDesc(@NotNull SearchedTrip searchedTrip, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(searchedTrip, "<this>");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        return getDateRange(searchedTrip, C10001R.string.start_to_end_date_range_cont_desc_TEMPLATE, stringSource);
    }

    public static final DrawableProvider getDrawableProvider(@NotNull SearchedTrip searchedTrip) {
        Intrinsics.checkNotNullParameter(searchedTrip, "<this>");
        if (searchedTrip.getImageUrl() == null) {
            return null;
        }
        String imageUrl = searchedTrip.getImageUrl();
        Intrinsics.m123812g(imageUrl);
        return new DrawableProvider.URLHolder(imageUrl, searchedTrip.getImageContentDescription(), false, 4, null);
    }

    @NotNull
    public static final SearchHistoryFilter getSearchHistoryFilter(@NotNull SearchedTrip searchedTrip) {
        Intrinsics.checkNotNullParameter(searchedTrip, "<this>");
        return new SearchHistoryFilter(searchedTrip.getGaiaId(), searchedTrip.getStartDate(), searchedTrip.getEndDate(), searchedTrip.getRegionType());
    }

    private static final String getDateRange(SearchedTrip searchedTrip, int i14, StringSource stringSource) {
        LocalDate localDate = new LocalDate(searchedTrip.getStartDate());
        LocalDate localDate2 = new LocalDate(searchedTrip.getEndDate());
        String strLocalDateToEEEMMMd = LocaleBasedDateFormatUtils.localDateToEEEMMMd(localDate);
        return stringSource.template(i14).put("startdate", strLocalDateToEEEMMMd).put("enddate", LocaleBasedDateFormatUtils.localDateToEEEMMMd(localDate2)).format().toString();
    }
}

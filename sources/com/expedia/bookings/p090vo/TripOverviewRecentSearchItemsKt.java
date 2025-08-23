package com.expedia.bookings.p090vo;

import com.expedia.bookings.platformfeatures.result.EGResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripOverviewRecentSearchItems.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002\u001a\u0010\u0010\u0004\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\u0005"}, m122960d2 = {"isLoadingAndNoItems", "", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/vo/TripOverviewRecentSearchItems;", "isErrorAndNoItems", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripOverviewRecentSearchItemsKt {
    public static final boolean isErrorAndNoItems(@NotNull EGResult<TripOverviewRecentSearchItems> eGResult) {
        Intrinsics.checkNotNullParameter(eGResult, "<this>");
        if (!(eGResult instanceof EGResult.Error)) {
            return false;
        }
        TripOverviewRecentSearchItems tripOverviewRecentSearchItems = (TripOverviewRecentSearchItems) ((EGResult.Error) eGResult).getData();
        return tripOverviewRecentSearchItems == null || !tripOverviewRecentSearchItems.hasItems();
    }

    public static final boolean isLoadingAndNoItems(@NotNull EGResult<TripOverviewRecentSearchItems> eGResult) {
        Intrinsics.checkNotNullParameter(eGResult, "<this>");
        if (!(eGResult instanceof EGResult.Loading)) {
            return false;
        }
        TripOverviewRecentSearchItems tripOverviewRecentSearchItems = (TripOverviewRecentSearchItems) ((EGResult.Loading) eGResult).getData();
        return tripOverviewRecentSearchItems == null || !tripOverviewRecentSearchItems.hasItems();
    }
}

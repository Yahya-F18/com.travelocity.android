package com.expedia.bookings.launch.reviewcollection;

import com.expedia.bookings.androidcommon.uilistitem.RecentTripsReviewCollectionItem;
import d00.TripsReviewCollectionQuery;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentTripsReviewCollectionItemFactory.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ld00/e$h;", "Lcom/expedia/bookings/androidcommon/uilistitem/RecentTripsReviewCollectionItem;", "toRecentTripReviewCollectionItem", "(Ld00/e$h;)Lcom/expedia/bookings/androidcommon/uilistitem/RecentTripsReviewCollectionItem;", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RecentTripsReviewCollectionItemFactoryKt {
    public static final RecentTripsReviewCollectionItem toRecentTripReviewCollectionItem(@NotNull TripsReviewCollectionQuery.TripsReviewCollection hVar) {
        TripsReviewCollectionQuery.Carousel aVarM61725a;
        Intrinsics.checkNotNullParameter(hVar, "<this>");
        TripsReviewCollectionQuery.ReviewsCarousel fVarM61730a = hVar.getReviewsCarousel();
        List<TripsReviewCollectionQuery.Item> listM61718a = (fVarM61730a == null || (aVarM61725a = fVarM61730a.getCarousel()) == null) ? null : aVarM61725a.m61718a();
        if (listM61718a == null || listM61718a.isEmpty()) {
            return null;
        }
        TripsReviewCollectionQuery.ReviewsCarousel fVarM61730a2 = hVar.getReviewsCarousel();
        Intrinsics.m123812g(fVarM61730a2);
        return new RecentTripsReviewCollectionItem(fVarM61730a2);
    }
}

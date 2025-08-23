package com.expedia.bookings.launch.reviewcollection;

import com.expedia.bookings.androidcommon.uilistitem.RecentTripsReviewCollectionItem;
import com.expedia.cars.utils.ReqResponseLog;
import d00.TripsReviewCollectionQuery;
import kotlin.Metadata;

/* compiled from: RecentTripsReviewCollectionItemFactory.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/launch/reviewcollection/RecentTripsReviewCollectionItemFactory;", "", "Ld00/e$h;", ReqResponseLog.KEY_RESPONSE, "Lcom/expedia/bookings/androidcommon/uilistitem/RecentTripsReviewCollectionItem;", "create", "(Ld00/e$h;)Lcom/expedia/bookings/androidcommon/uilistitem/RecentTripsReviewCollectionItem;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface RecentTripsReviewCollectionItemFactory {
    RecentTripsReviewCollectionItem create(TripsReviewCollectionQuery.TripsReviewCollection response);
}

package com.expedia.bookings.launch.reviewcollection;

import com.expedia.bookings.androidcommon.uilistitem.RecentTripsReviewCollectionItem;
import com.expedia.cars.utils.ReqResponseLog;
import d00.TripsReviewCollectionQuery;
import kotlin.Metadata;

/* compiled from: RecentTripsReviewCollectionItemFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/launch/reviewcollection/RecentTripsReviewCollectionItemFactoryImpl;", "Lcom/expedia/bookings/launch/reviewcollection/RecentTripsReviewCollectionItemFactory;", "<init>", "()V", "Ld00/e$h;", ReqResponseLog.KEY_RESPONSE, "Lcom/expedia/bookings/androidcommon/uilistitem/RecentTripsReviewCollectionItem;", "create", "(Ld00/e$h;)Lcom/expedia/bookings/androidcommon/uilistitem/RecentTripsReviewCollectionItem;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RecentTripsReviewCollectionItemFactoryImpl implements RecentTripsReviewCollectionItemFactory {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.launch.reviewcollection.RecentTripsReviewCollectionItemFactory
    public RecentTripsReviewCollectionItem create(TripsReviewCollectionQuery.TripsReviewCollection response) {
        if (response != null) {
            return RecentTripsReviewCollectionItemFactoryKt.toRecentTripReviewCollectionItem(response);
        }
        return null;
    }
}

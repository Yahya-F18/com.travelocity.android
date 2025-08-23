package com.expedia.bookings.storefront.collections;

import com.expedia.bookings.services.collections.CollectionsQueryParams;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionsBucketingHelper.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/storefront/collections/CollectionsBucketingHelper;", "", "buildCollectionsQueryParams", "Lcom/expedia/bookings/services/collections/CollectionsQueryParams;", "showCollectionsCarousel", "", "show1DLLastMinuteDeals", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CollectionsBucketingHelper {
    @NotNull
    CollectionsQueryParams buildCollectionsQueryParams();

    boolean show1DLLastMinuteDeals();

    boolean showCollectionsCarousel();
}

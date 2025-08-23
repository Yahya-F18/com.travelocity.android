package com.expedia.flights.shared.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PostPurchaseIdentity.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/flights/shared/tracking/PostPurchaseIdentity;", "", "getPostAncillaryPagerIdentity", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface PostPurchaseIdentity {
    @NotNull
    UISPrimeData.PageIdentity getPostAncillaryPagerIdentity();
}

package com.expedia.flights.shared.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.flights.shared.FlightsConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PostPurchasePagerIdentityImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/flights/shared/tracking/PostPurchasePagerIdentityImpl;", "Lcom/expedia/flights/shared/tracking/PostPurchaseIdentity;", "<init>", "()V", "getPostAncillaryPagerIdentity", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PostPurchasePagerIdentityImpl implements PostPurchaseIdentity {
    public static final int $stable = 0;

    @Override // com.expedia.flights.shared.tracking.PostPurchaseIdentity
    @NotNull
    public UISPrimeData.PageIdentity getPostAncillaryPagerIdentity() {
        return new UISPrimeData.PageIdentity(30, "F", FlightsConstants.POST_PURCHASE_PAGE_IDENTIFIER);
    }
}

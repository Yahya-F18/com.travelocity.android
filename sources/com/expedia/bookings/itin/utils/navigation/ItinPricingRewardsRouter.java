package com.expedia.bookings.itin.utils.navigation;

import com.expedia.bookings.itin.tripstore.data.Itin;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinPricingRewardsRouter.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/navigation/ItinPricingRewardsRouter;", "", "launchItinPricingAndRewardsActivity", "", "itin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itinIdentifier", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ItinPricingRewardsRouter {
    void launchItinPricingAndRewardsActivity(@NotNull Itin itin, @NotNull ItinIdentifier itinIdentifier);
}

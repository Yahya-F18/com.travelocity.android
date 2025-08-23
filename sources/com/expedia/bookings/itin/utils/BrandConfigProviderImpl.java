package com.expedia.bookings.itin.utils;

import com.expedia.bookings.featureconfig.ProductFlavorFeatureConfiguration;
import kotlin.Metadata;

/* compiled from: BrandConfigProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/BrandConfigProviderImpl;", "Lcom/expedia/bookings/itin/utils/BrandConfigProvider;", "<init>", "()V", "shouldShowItinBasePoints", "", "shouldShowItinPendingPoints", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class BrandConfigProviderImpl implements BrandConfigProvider {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.itin.utils.BrandConfigProvider
    public boolean shouldShowItinBasePoints() {
        return ProductFlavorFeatureConfiguration.getInstance().shouldShowItinRewardsBasePoints();
    }

    @Override // com.expedia.bookings.itin.utils.BrandConfigProvider
    public boolean shouldShowItinPendingPoints() {
        return ProductFlavorFeatureConfiguration.getInstance().shouldShowItinPendingPoints();
    }
}

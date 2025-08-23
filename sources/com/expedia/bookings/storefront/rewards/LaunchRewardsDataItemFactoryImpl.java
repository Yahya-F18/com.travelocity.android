package com.expedia.bookings.storefront.rewards;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.uilistitem.LaunchRewardItem;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchRewardsDataItemFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\n\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/storefront/rewards/LaunchRewardsDataItemFactoryImpl;", "Lcom/expedia/bookings/storefront/rewards/LaunchRewardsDataItemFactory;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "featureConfiguration", "Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;)V", "createRewardItem", "Lcom/expedia/bookings/androidcommon/uilistitem/LaunchRewardItem;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LaunchRewardsDataItemFactoryImpl implements LaunchRewardsDataItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final BaseFeatureConfiguration featureConfiguration;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final StringSource stringSource;

    public LaunchRewardsDataItemFactoryImpl(@NotNull StringSource stringSource, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull BaseFeatureConfiguration featureConfiguration) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(featureConfiguration, "featureConfiguration");
        this.stringSource = stringSource;
        this.pointOfSaleSource = pointOfSaleSource;
        this.featureConfiguration = featureConfiguration;
    }

    @Override // com.expedia.bookings.storefront.rewards.LaunchRewardsDataItemFactory
    public LaunchRewardItem createRewardItem() {
        return this.featureConfiguration.getStoreFrontLaunchRewardItem(this.stringSource, this.pointOfSaleSource.getPointOfSale().getRewardsInfoURL());
    }
}

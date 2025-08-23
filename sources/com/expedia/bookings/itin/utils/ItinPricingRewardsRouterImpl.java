package com.expedia.bookings.itin.utils;

import com.expedia.bookings.itin.car.pricingRewards.CarItinPricingRewardsActivity;
import com.expedia.bookings.itin.common.pricing.rewards.activity.FlightItinPricingRewardsActivity;
import com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingRewardsActivity;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.TripProducts;
import com.expedia.bookings.itin.utils.navigation.ItinActivityLauncher;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.itin.utils.navigation.ItinPricingRewardsRouter;
import com.expedia.bookings.itin.utils.navigation.ItinProductFinder;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinPricingRewardsRouterImpl.kt */
@Deprecated
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/ItinPricingRewardsRouterImpl;", "Lcom/expedia/bookings/itin/utils/navigation/ItinPricingRewardsRouter;", "itinActivityLauncher", "Lcom/expedia/bookings/itin/utils/navigation/ItinActivityLauncher;", "productFinder", "Lcom/expedia/bookings/itin/utils/navigation/ItinProductFinder;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "<init>", "(Lcom/expedia/bookings/itin/utils/navigation/ItinActivityLauncher;Lcom/expedia/bookings/itin/utils/navigation/ItinProductFinder;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "launchItinPricingAndRewardsActivity", "", "itin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itinIdentifier", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinPricingRewardsRouterImpl implements ItinPricingRewardsRouter {
    public static final int $stable = 8;

    @NotNull
    private final ItinActivityLauncher itinActivityLauncher;

    @NotNull
    private final ItinProductFinder productFinder;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    /* compiled from: ItinPricingRewardsRouterImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TripProducts.values().length];
            try {
                iArr[TripProducts.FLIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TripProducts.HOTEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TripProducts.CAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ItinPricingRewardsRouterImpl(@NotNull ItinActivityLauncher itinActivityLauncher, @NotNull ItinProductFinder productFinder, @NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(itinActivityLauncher, "itinActivityLauncher");
        Intrinsics.checkNotNullParameter(productFinder, "productFinder");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.itinActivityLauncher = itinActivityLauncher;
        this.productFinder = productFinder;
        this.systemEventLogger = systemEventLogger;
    }

    @Override // com.expedia.bookings.itin.utils.navigation.ItinPricingRewardsRouter
    public void launchItinPricingAndRewardsActivity(@NotNull Itin itin, @NotNull ItinIdentifier itinIdentifier) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        Intrinsics.checkNotNullParameter(itinIdentifier, "itinIdentifier");
        String uniqueId = itinIdentifier.getUniqueId();
        if (uniqueId != null) {
            TripProducts productType = this.productFinder.getProductType(itin, uniqueId);
            int i14 = productType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[productType.ordinal()];
            if (i14 == 1) {
                ItinActivityLauncher.DefaultImpls.launchActivity$default(this.itinActivityLauncher, FlightItinPricingRewardsActivity.INSTANCE, itinIdentifier, null, 4, null);
                return;
            }
            if (i14 == 2) {
                ItinActivityLauncher.DefaultImpls.launchActivity$default(this.itinActivityLauncher, HotelItinPricingRewardsActivity.INSTANCE, itinIdentifier, null, 4, null);
            } else if (i14 != 3) {
                SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new ItinConfirmationNoMatchingProductEvent(), null, null, 6, null);
            } else {
                ItinActivityLauncher.DefaultImpls.launchActivity$default(this.itinActivityLauncher, CarItinPricingRewardsActivity.INSTANCE, itinIdentifier, null, 4, null);
            }
        }
    }
}

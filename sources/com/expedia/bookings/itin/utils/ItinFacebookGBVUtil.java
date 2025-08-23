package com.expedia.bookings.itin.utils;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.analytics.legacy.facebook.IFacebookTracking;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinFacebookGBVUtil.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0002\u0010\fJ\u0017\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u000eJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u000eJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u000eJ\u0017\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u000eJ\u0017\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/ItinFacebookGBVUtil;", "", "facebookTracking", "Lcom/expedia/analytics/legacy/facebook/IFacebookTracking;", "featureConfiguration", "Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;", "<init>", "(Lcom/expedia/analytics/legacy/facebook/IFacebookTracking;Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;)V", "getMultipliedPrice", "", AppsFlyerConstants.PRICE, "multiplier", "(Ljava/lang/Double;D)Ljava/lang/Double;", "getMultipliedPriceForHotels", "(Ljava/lang/Double;)Ljava/lang/Double;", "getMultipliedPriceForFlights", "getMultipliedPriceForActivity", "getMultipliedPriceForCar", "getMultipliedPriceForPackage", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinFacebookGBVUtil {
    public static final int $stable = 8;

    @NotNull
    private final IFacebookTracking facebookTracking;

    @NotNull
    private final BaseFeatureConfiguration featureConfiguration;

    public ItinFacebookGBVUtil(@NotNull IFacebookTracking facebookTracking, @NotNull BaseFeatureConfiguration featureConfiguration) {
        Intrinsics.checkNotNullParameter(facebookTracking, "facebookTracking");
        Intrinsics.checkNotNullParameter(featureConfiguration, "featureConfiguration");
        this.facebookTracking = facebookTracking;
        this.featureConfiguration = featureConfiguration;
    }

    public final Double getMultipliedPrice(Double price, double multiplier) {
        if (!this.facebookTracking.isGBVMultiplierEnabled()) {
            return price;
        }
        if (price != null) {
            return Double.valueOf(new BigDecimal(price.doubleValue() * multiplier).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        }
        return null;
    }

    public final Double getMultipliedPriceForActivity(Double price) {
        return getMultipliedPrice(price, this.featureConfiguration.getMultiplierForFBGBV().getActivity());
    }

    public final Double getMultipliedPriceForCar(Double price) {
        return getMultipliedPrice(price, this.featureConfiguration.getMultiplierForFBGBV().getCar());
    }

    public final Double getMultipliedPriceForFlights(Double price) {
        return getMultipliedPrice(price, this.featureConfiguration.getMultiplierForFBGBV().getFlights());
    }

    public final Double getMultipliedPriceForHotels(Double price) {
        return getMultipliedPrice(price, this.featureConfiguration.getMultiplierForFBGBV().getHotel());
    }

    public final Double getMultipliedPriceForPackage(Double price) {
        return getMultipliedPrice(price, this.featureConfiguration.getMultiplierForFBGBV().getPackag());
    }
}

package com.expedia.legacy.utils;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.pos.PointOfSaleId;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.packages.C16389R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageTitleProvider.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tJ\b\u0010\n\u001a\u00020\u000bH\u0002J\u0006\u0010\f\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/legacy/utils/PackageTitleProvider;", "", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "egTnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "getTitleResId", "", "isLMPoSale", "", "isTitleABTestEnabled", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PackageTitleProvider {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator egTnLEvaluator;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    public PackageTitleProvider(@NotNull PointOfSaleSource pointOfSaleSource, @NotNull TnLEvaluator egTnLEvaluator) {
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(egTnLEvaluator, "egTnLEvaluator");
        this.pointOfSaleSource = pointOfSaleSource;
        this.egTnLEvaluator = egTnLEvaluator;
    }

    private final boolean isLMPoSale() {
        PointOfSaleId pointOfSaleId = this.pointOfSaleSource.getPointOfSale().getPointOfSaleId();
        return pointOfSaleId == PointOfSaleId.LASTMINUTE || pointOfSaleId == PointOfSaleId.LASTMINUTE_NZ;
    }

    public final int getTitleResId() {
        PointOfSaleId pointOfSaleId = this.pointOfSaleSource.getPointOfSale().getPointOfSaleId();
        return (TnLEvaluator.DefaultImpls.isVariantOne$default(this.egTnLEvaluator, TnLMVTValue.PACKAGES_STORE_FRONT_FLIGHT_AND_CAR, false, 2, null) || isTitleABTestEnabled()) ? C16389R.string.nav_packages : (pointOfSaleId == PointOfSaleId.SINGAPORE || pointOfSaleId == PointOfSaleId.MALAYSIA || pointOfSaleId == PointOfSaleId.JAPAN || pointOfSaleId == PointOfSaleId.HONG_KONG || pointOfSaleId == PointOfSaleId.GERMANY || pointOfSaleId == PointOfSaleId.THAILAND || pointOfSaleId == PointOfSaleId.ITALY || pointOfSaleId == PointOfSaleId.FRANCE || pointOfSaleId == PointOfSaleId.SOUTH_KOREA || pointOfSaleId == PointOfSaleId.MEXICO || pointOfSaleId == PointOfSaleId.EBOOKERS_GERMANY || pointOfSaleId == PointOfSaleId.EBOOKERS_FRANCE || pointOfSaleId == PointOfSaleId.AUSTRALIA) ? C16389R.string.nav_title_packages : (pointOfSaleId == PointOfSaleId.NEW_ZEALND || isLMPoSale()) ? C16389R.string.nav_hotel_plus_flight_deals : (pointOfSaleId == PointOfSaleId.WOTIF || pointOfSaleId == PointOfSaleId.WOTIF_NZ) ? C16389R.string.nav_holiday_packages : (pointOfSaleId == PointOfSaleId.CANADA || pointOfSaleId == PointOfSaleId.TRAVELOCITY_CA || pointOfSaleId == PointOfSaleId.SWITZERLAND) ? C16389R.string.nav_flight_plus_hotel : C16389R.string.nav_packages;
    }

    public final boolean isTitleABTestEnabled() {
        PointOfSaleId pointOfSaleId = this.pointOfSaleSource.getPointOfSale().getPointOfSaleId();
        return pointOfSaleId == PointOfSaleId.UNITED_STATES || pointOfSaleId == PointOfSaleId.UNITED_KINGDOM;
    }
}

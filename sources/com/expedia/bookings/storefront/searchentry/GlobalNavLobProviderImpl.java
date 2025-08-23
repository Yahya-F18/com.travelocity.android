package com.expedia.bookings.storefront.searchentry;

import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.searchentry.GlobalNavLobProvider;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import com.expedia.legacy.utils.PackageUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GlobalNavLobProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/storefront/searchentry/GlobalNavLobProviderImpl;", "Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavLobProvider;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "productFlavorFeatureConfiguration", "Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", "featureSource", "Lcom/expedia/bookings/features/FeatureSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;Lcom/expedia/bookings/features/FeatureSource;)V", "lobs", "", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class GlobalNavLobProviderImpl implements GlobalNavLobProvider {
    public static final int $stable = 8;

    @NotNull
    private final FeatureSource featureSource;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final BaseFeatureConfigurationInterface productFlavorFeatureConfiguration;

    public GlobalNavLobProviderImpl(@NotNull PointOfSaleSource pointOfSaleSource, @NotNull BaseFeatureConfigurationInterface productFlavorFeatureConfiguration, @NotNull FeatureSource featureSource) {
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(productFlavorFeatureConfiguration, "productFlavorFeatureConfiguration");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        this.pointOfSaleSource = pointOfSaleSource;
        this.productFlavorFeatureConfiguration = productFlavorFeatureConfiguration;
        this.featureSource = featureSource;
    }

    @Override // com.expedia.bookings.androidcommon.searchentry.GlobalNavLobProvider
    @NotNull
    public List<LineOfBusiness> lobs() {
        IPointOfSale pointOfSale = this.pointOfSaleSource.getPointOfSale();
        ArrayList arrayList = new ArrayList();
        if (!this.productFlavorFeatureConfiguration.shouldHandleForCarRentals()) {
            arrayList.add(LineOfBusiness.HOTELS);
        }
        LineOfBusiness lineOfBusiness = LineOfBusiness.FLIGHTS;
        if (pointOfSale.supports(lineOfBusiness)) {
            arrayList.add(lineOfBusiness);
        }
        LineOfBusiness lineOfBusiness2 = LineOfBusiness.CARS;
        if (pointOfSale.supports(lineOfBusiness2)) {
            arrayList.add(lineOfBusiness2);
        }
        if (PackageUtil.INSTANCE.isPackagesSupported(pointOfSale, this.featureSource)) {
            arrayList.add(LineOfBusiness.PACKAGES);
        }
        LineOfBusiness lineOfBusiness3 = LineOfBusiness.f48938LX;
        if (pointOfSale.supports(lineOfBusiness3)) {
            arrayList.add(lineOfBusiness3);
        }
        LineOfBusiness lineOfBusiness4 = LineOfBusiness.CRUISE;
        if (pointOfSale.supports(lineOfBusiness4)) {
            arrayList.add(lineOfBusiness4);
        }
        return arrayList;
    }
}

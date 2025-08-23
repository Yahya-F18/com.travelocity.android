package com.expedia.bookings.itin.hotel.pricingRewards;

import androidx.view.InterfaceC4149x;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.FontProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.common.TaxesLabelProvider;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.itin.tripstore.ItinRepoInterface;
import com.expedia.bookings.itin.utils.ItinInsuranceUtil;
import com.expedia.bookings.itin.utils.navigation.ItinActivityLauncher;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.itin.utils.tracking.ITripsTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelItinPricingSummaryViewModel_Factory implements InterfaceC86007c<HotelItinPricingSummaryViewModel> {
    private final InterfaceC83974a<ItinActivityLauncher> activityLauncherProvider;
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<FontProvider> fontProvider;
    private final InterfaceC83974a<ItinIdentifier> identifierProvider;
    private final InterfaceC83974a<ItinInsuranceUtil> itinInsuranceUtilProvider;
    private final InterfaceC83974a<ItinRepoInterface> itinRepoProvider;
    private final InterfaceC83974a<InterfaceC4149x> lifecycleOwnerProvider;
    private final InterfaceC83974a<StringSource> stringsProvider;
    private final InterfaceC83974a<TaxesLabelProvider> taxesLabelProvider;
    private final InterfaceC83974a<TripsFeatureEligibilityChecker> tripsEligibilityCheckerProvider;
    private final InterfaceC83974a<ITripsTracking> tripsTrackingProvider;

    public HotelItinPricingSummaryViewModel_Factory(InterfaceC83974a<InterfaceC4149x> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<ItinRepoInterface> interfaceC83974a3, InterfaceC83974a<ItinActivityLauncher> interfaceC83974a4, InterfaceC83974a<ITripsTracking> interfaceC83974a5, InterfaceC83974a<ItinIdentifier> interfaceC83974a6, InterfaceC83974a<FontProvider> interfaceC83974a7, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a8, InterfaceC83974a<BrandNameSource> interfaceC83974a9, InterfaceC83974a<ItinInsuranceUtil> interfaceC83974a10, InterfaceC83974a<TaxesLabelProvider> interfaceC83974a11) {
        this.lifecycleOwnerProvider = interfaceC83974a;
        this.stringsProvider = interfaceC83974a2;
        this.itinRepoProvider = interfaceC83974a3;
        this.activityLauncherProvider = interfaceC83974a4;
        this.tripsTrackingProvider = interfaceC83974a5;
        this.identifierProvider = interfaceC83974a6;
        this.fontProvider = interfaceC83974a7;
        this.tripsEligibilityCheckerProvider = interfaceC83974a8;
        this.brandNameSourceProvider = interfaceC83974a9;
        this.itinInsuranceUtilProvider = interfaceC83974a10;
        this.taxesLabelProvider = interfaceC83974a11;
    }

    public static HotelItinPricingSummaryViewModel_Factory create(InterfaceC83974a<InterfaceC4149x> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<ItinRepoInterface> interfaceC83974a3, InterfaceC83974a<ItinActivityLauncher> interfaceC83974a4, InterfaceC83974a<ITripsTracking> interfaceC83974a5, InterfaceC83974a<ItinIdentifier> interfaceC83974a6, InterfaceC83974a<FontProvider> interfaceC83974a7, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a8, InterfaceC83974a<BrandNameSource> interfaceC83974a9, InterfaceC83974a<ItinInsuranceUtil> interfaceC83974a10, InterfaceC83974a<TaxesLabelProvider> interfaceC83974a11) {
        return new HotelItinPricingSummaryViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11);
    }

    public static HotelItinPricingSummaryViewModel newInstance(InterfaceC4149x interfaceC4149x, StringSource stringSource, ItinRepoInterface itinRepoInterface, ItinActivityLauncher itinActivityLauncher, ITripsTracking iTripsTracking, ItinIdentifier itinIdentifier, FontProvider fontProvider, TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker, BrandNameSource brandNameSource, ItinInsuranceUtil itinInsuranceUtil, TaxesLabelProvider taxesLabelProvider) {
        return new HotelItinPricingSummaryViewModel(interfaceC4149x, stringSource, itinRepoInterface, itinActivityLauncher, iTripsTracking, itinIdentifier, fontProvider, tripsFeatureEligibilityChecker, brandNameSource, itinInsuranceUtil, taxesLabelProvider);
    }

    @Override // xt3.InterfaceC83974a
    public HotelItinPricingSummaryViewModel get() {
        return newInstance(this.lifecycleOwnerProvider.get(), this.stringsProvider.get(), this.itinRepoProvider.get(), this.activityLauncherProvider.get(), this.tripsTrackingProvider.get(), this.identifierProvider.get(), this.fontProvider.get(), this.tripsEligibilityCheckerProvider.get(), this.brandNameSourceProvider.get(), this.itinInsuranceUtilProvider.get(), this.taxesLabelProvider.get());
    }
}

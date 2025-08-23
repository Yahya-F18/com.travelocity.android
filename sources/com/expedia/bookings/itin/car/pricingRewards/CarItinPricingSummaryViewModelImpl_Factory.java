package com.expedia.bookings.itin.car.pricingRewards;

import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.FontProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.common.TaxesLabelProvider;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.utils.ItinPriceUtil;
import com.expedia.bookings.itin.utils.navigation.ItinActivityLauncher;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.itin.utils.tracking.ITripsTracking;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import vt3.C78331a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CarItinPricingSummaryViewModelImpl_Factory implements InterfaceC86007c<CarItinPricingSummaryViewModelImpl> {
    private final InterfaceC83974a<ItinActivityLauncher> activityLauncherProvider;
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<FontProvider> fontProvider;
    private final InterfaceC83974a<ItinIdentifier> identifierProvider;
    private final InterfaceC83974a<ItinPriceUtil> itinPriceUtilProvider;
    private final InterfaceC83974a<C78331a<Itin>> itinSubjectProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;
    private final InterfaceC83974a<StringSource> stringsProvider;
    private final InterfaceC83974a<TaxesLabelProvider> taxesLabelProvider;
    private final InterfaceC83974a<ITripsTracking> tripsTrackingProvider;

    public CarItinPricingSummaryViewModelImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<ItinIdentifier> interfaceC83974a2, InterfaceC83974a<FontProvider> interfaceC83974a3, InterfaceC83974a<C78331a<Itin>> interfaceC83974a4, InterfaceC83974a<ItinActivityLauncher> interfaceC83974a5, InterfaceC83974a<ITripsTracking> interfaceC83974a6, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a7, InterfaceC83974a<BrandNameSource> interfaceC83974a8, InterfaceC83974a<ItinPriceUtil> interfaceC83974a9, InterfaceC83974a<TaxesLabelProvider> interfaceC83974a10) {
        this.stringsProvider = interfaceC83974a;
        this.identifierProvider = interfaceC83974a2;
        this.fontProvider = interfaceC83974a3;
        this.itinSubjectProvider = interfaceC83974a4;
        this.activityLauncherProvider = interfaceC83974a5;
        this.tripsTrackingProvider = interfaceC83974a6;
        this.posInfoProvider = interfaceC83974a7;
        this.brandNameSourceProvider = interfaceC83974a8;
        this.itinPriceUtilProvider = interfaceC83974a9;
        this.taxesLabelProvider = interfaceC83974a10;
    }

    public static CarItinPricingSummaryViewModelImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<ItinIdentifier> interfaceC83974a2, InterfaceC83974a<FontProvider> interfaceC83974a3, InterfaceC83974a<C78331a<Itin>> interfaceC83974a4, InterfaceC83974a<ItinActivityLauncher> interfaceC83974a5, InterfaceC83974a<ITripsTracking> interfaceC83974a6, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a7, InterfaceC83974a<BrandNameSource> interfaceC83974a8, InterfaceC83974a<ItinPriceUtil> interfaceC83974a9, InterfaceC83974a<TaxesLabelProvider> interfaceC83974a10) {
        return new CarItinPricingSummaryViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10);
    }

    public static CarItinPricingSummaryViewModelImpl newInstance(StringSource stringSource, ItinIdentifier itinIdentifier, FontProvider fontProvider, C78331a<Itin> c78331a, ItinActivityLauncher itinActivityLauncher, ITripsTracking iTripsTracking, IPOSInfoProvider iPOSInfoProvider, BrandNameSource brandNameSource, ItinPriceUtil itinPriceUtil, TaxesLabelProvider taxesLabelProvider) {
        return new CarItinPricingSummaryViewModelImpl(stringSource, itinIdentifier, fontProvider, c78331a, itinActivityLauncher, iTripsTracking, iPOSInfoProvider, brandNameSource, itinPriceUtil, taxesLabelProvider);
    }

    @Override // xt3.InterfaceC83974a
    public CarItinPricingSummaryViewModelImpl get() {
        return newInstance(this.stringsProvider.get(), this.identifierProvider.get(), this.fontProvider.get(), this.itinSubjectProvider.get(), this.activityLauncherProvider.get(), this.tripsTrackingProvider.get(), this.posInfoProvider.get(), this.brandNameSourceProvider.get(), this.itinPriceUtilProvider.get(), this.taxesLabelProvider.get());
    }
}

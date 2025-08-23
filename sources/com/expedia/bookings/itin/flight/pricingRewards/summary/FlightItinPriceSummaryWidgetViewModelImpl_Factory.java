package com.expedia.bookings.itin.flight.pricingRewards.summary;

import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.FontProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.common.TaxesLabelProvider;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.utils.ItinInsuranceUtil;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import vt3.C78331a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FlightItinPriceSummaryWidgetViewModelImpl_Factory implements InterfaceC86007c<FlightItinPriceSummaryWidgetViewModelImpl> {
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<FontProvider> fontProvider;
    private final InterfaceC83974a<ItinIdentifier> identifierProvider;
    private final InterfaceC83974a<ItinInsuranceUtil> itinInsuranceUtilProvider;
    private final InterfaceC83974a<C78331a<Itin>> itinSubjectProvider;
    private final InterfaceC83974a<StringSource> stringProvider;
    private final InterfaceC83974a<TaxesLabelProvider> taxesLabelProvider;
    private final InterfaceC83974a<TripsFeatureEligibilityChecker> tripsFeatureEligibilityCheckerProvider;

    public FlightItinPriceSummaryWidgetViewModelImpl_Factory(InterfaceC83974a<C78331a<Itin>> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<FontProvider> interfaceC83974a3, InterfaceC83974a<ItinIdentifier> interfaceC83974a4, InterfaceC83974a<BrandNameSource> interfaceC83974a5, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a6, InterfaceC83974a<ItinInsuranceUtil> interfaceC83974a7, InterfaceC83974a<TaxesLabelProvider> interfaceC83974a8) {
        this.itinSubjectProvider = interfaceC83974a;
        this.stringProvider = interfaceC83974a2;
        this.fontProvider = interfaceC83974a3;
        this.identifierProvider = interfaceC83974a4;
        this.brandNameSourceProvider = interfaceC83974a5;
        this.tripsFeatureEligibilityCheckerProvider = interfaceC83974a6;
        this.itinInsuranceUtilProvider = interfaceC83974a7;
        this.taxesLabelProvider = interfaceC83974a8;
    }

    public static FlightItinPriceSummaryWidgetViewModelImpl_Factory create(InterfaceC83974a<C78331a<Itin>> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<FontProvider> interfaceC83974a3, InterfaceC83974a<ItinIdentifier> interfaceC83974a4, InterfaceC83974a<BrandNameSource> interfaceC83974a5, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a6, InterfaceC83974a<ItinInsuranceUtil> interfaceC83974a7, InterfaceC83974a<TaxesLabelProvider> interfaceC83974a8) {
        return new FlightItinPriceSummaryWidgetViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static FlightItinPriceSummaryWidgetViewModelImpl newInstance(C78331a<Itin> c78331a, StringSource stringSource, FontProvider fontProvider, ItinIdentifier itinIdentifier, BrandNameSource brandNameSource, TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker, ItinInsuranceUtil itinInsuranceUtil, TaxesLabelProvider taxesLabelProvider) {
        return new FlightItinPriceSummaryWidgetViewModelImpl(c78331a, stringSource, fontProvider, itinIdentifier, brandNameSource, tripsFeatureEligibilityChecker, itinInsuranceUtil, taxesLabelProvider);
    }

    @Override // xt3.InterfaceC83974a
    public FlightItinPriceSummaryWidgetViewModelImpl get() {
        return newInstance(this.itinSubjectProvider.get(), this.stringProvider.get(), this.fontProvider.get(), this.identifierProvider.get(), this.brandNameSourceProvider.get(), this.tripsFeatureEligibilityCheckerProvider.get(), this.itinInsuranceUtilProvider.get(), this.taxesLabelProvider.get());
    }
}

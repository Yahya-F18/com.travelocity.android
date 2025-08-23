package com.expedia.packages.hotels.results;

import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.statemanagers.PackagesErrorDetails;
import java.util.Map;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesHotelResultsFragmentViewModelImpl_Factory implements InterfaceC86007c<PackagesHotelResultsFragmentViewModelImpl> {
    private final InterfaceC83974a<CalendarRules> calendarRulesProvider;
    private final InterfaceC83974a<Map<Component, Map<String, Object>>> extensionsDataProvider;
    private final InterfaceC83974a<PackagesErrorDetails> packagesErrorDetailsProvider;
    private final InterfaceC83974a<PackagesNavigationSource> packagesNavSourceProvider;
    private final InterfaceC83974a<PackagesSharedViewModel> pkgSharedViewModelProvider;

    public PackagesHotelResultsFragmentViewModelImpl_Factory(InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a, InterfaceC83974a<CalendarRules> interfaceC83974a2, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a3, InterfaceC83974a<PackagesNavigationSource> interfaceC83974a4, InterfaceC83974a<PackagesErrorDetails> interfaceC83974a5) {
        this.pkgSharedViewModelProvider = interfaceC83974a;
        this.calendarRulesProvider = interfaceC83974a2;
        this.extensionsDataProvider = interfaceC83974a3;
        this.packagesNavSourceProvider = interfaceC83974a4;
        this.packagesErrorDetailsProvider = interfaceC83974a5;
    }

    public static PackagesHotelResultsFragmentViewModelImpl_Factory create(InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a, InterfaceC83974a<CalendarRules> interfaceC83974a2, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a3, InterfaceC83974a<PackagesNavigationSource> interfaceC83974a4, InterfaceC83974a<PackagesErrorDetails> interfaceC83974a5) {
        return new PackagesHotelResultsFragmentViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static PackagesHotelResultsFragmentViewModelImpl newInstance(PackagesSharedViewModel packagesSharedViewModel, CalendarRules calendarRules, Map<Component, Map<String, Object>> map, PackagesNavigationSource packagesNavigationSource, PackagesErrorDetails packagesErrorDetails) {
        return new PackagesHotelResultsFragmentViewModelImpl(packagesSharedViewModel, calendarRules, map, packagesNavigationSource, packagesErrorDetails);
    }

    @Override // xt3.InterfaceC83974a
    public PackagesHotelResultsFragmentViewModelImpl get() {
        return newInstance(this.pkgSharedViewModelProvider.get(), this.calendarRulesProvider.get(), this.extensionsDataProvider.get(), this.packagesNavSourceProvider.get(), this.packagesErrorDetailsProvider.get());
    }
}

package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.packages.network.initiate.PackagesSessionInitiateNetworkDataSource;
import com.expedia.packages.network.initiate.PackagesSessionInitiateRepository;
import com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLogger;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvidePkgSessionInitiateRepository$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C11016x2f0cff83 implements InterfaceC86007c<PackagesSessionInitiateRepository> {
    private final InterfaceC83974a<CalendarRules> hotelCalendarRulesProvider;
    private final InterfaceC83974a<PackagesSessionInitiateNetworkDataSource> networkDataSourceProvider;
    private final InterfaceC83974a<PSRTelemetryLogger> psrTelemetryLoggerProvider;
    private final InterfaceC83974a<ISuggestionV4Services> suggestionsServiceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public C11016x2f0cff83(InterfaceC83974a<PackagesSessionInitiateNetworkDataSource> interfaceC83974a, InterfaceC83974a<CalendarRules> interfaceC83974a2, InterfaceC83974a<ISuggestionV4Services> interfaceC83974a3, InterfaceC83974a<PSRTelemetryLogger> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5) {
        this.networkDataSourceProvider = interfaceC83974a;
        this.hotelCalendarRulesProvider = interfaceC83974a2;
        this.suggestionsServiceProvider = interfaceC83974a3;
        this.psrTelemetryLoggerProvider = interfaceC83974a4;
        this.tnLEvaluatorProvider = interfaceC83974a5;
    }

    public static C11016x2f0cff83 create(InterfaceC83974a<PackagesSessionInitiateNetworkDataSource> interfaceC83974a, InterfaceC83974a<CalendarRules> interfaceC83974a2, InterfaceC83974a<ISuggestionV4Services> interfaceC83974a3, InterfaceC83974a<PSRTelemetryLogger> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5) {
        return new C11016x2f0cff83(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static PackagesSessionInitiateRepository providePkgSessionInitiateRepository$project_travelocityRelease(PackagesSessionInitiateNetworkDataSource packagesSessionInitiateNetworkDataSource, CalendarRules calendarRules, ISuggestionV4Services iSuggestionV4Services, PSRTelemetryLogger pSRTelemetryLogger, TnLEvaluator tnLEvaluator) {
        return (PackagesSessionInitiateRepository) C86010f.m270122e(PackageModuleV2.INSTANCE.providePkgSessionInitiateRepository$project_travelocityRelease(packagesSessionInitiateNetworkDataSource, calendarRules, iSuggestionV4Services, pSRTelemetryLogger, tnLEvaluator));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesSessionInitiateRepository get() {
        return providePkgSessionInitiateRepository$project_travelocityRelease(this.networkDataSourceProvider.get(), this.hotelCalendarRulesProvider.get(), this.suggestionsServiceProvider.get(), this.psrTelemetryLoggerProvider.get(), this.tnLEvaluatorProvider.get());
    }
}

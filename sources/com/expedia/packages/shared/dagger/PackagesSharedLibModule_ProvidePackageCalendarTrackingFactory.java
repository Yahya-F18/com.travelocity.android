package com.expedia.packages.shared.dagger;

import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.packages.tracking.PackageCalendarTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesSharedLibModule_ProvidePackageCalendarTrackingFactory implements InterfaceC86007c<CalendarTracking> {
    private final InterfaceC83974a<PackageCalendarTracking> calendarTrackingProvider;
    private final PackagesSharedLibModule module;

    public PackagesSharedLibModule_ProvidePackageCalendarTrackingFactory(PackagesSharedLibModule packagesSharedLibModule, InterfaceC83974a<PackageCalendarTracking> interfaceC83974a) {
        this.module = packagesSharedLibModule;
        this.calendarTrackingProvider = interfaceC83974a;
    }

    public static PackagesSharedLibModule_ProvidePackageCalendarTrackingFactory create(PackagesSharedLibModule packagesSharedLibModule, InterfaceC83974a<PackageCalendarTracking> interfaceC83974a) {
        return new PackagesSharedLibModule_ProvidePackageCalendarTrackingFactory(packagesSharedLibModule, interfaceC83974a);
    }

    public static CalendarTracking providePackageCalendarTracking(PackagesSharedLibModule packagesSharedLibModule, PackageCalendarTracking packageCalendarTracking) {
        return (CalendarTracking) C86010f.m270122e(packagesSharedLibModule.providePackageCalendarTracking(packageCalendarTracking));
    }

    @Override // xt3.InterfaceC83974a
    public CalendarTracking get() {
        return providePackageCalendarTracking(this.module, this.calendarTrackingProvider.get());
    }
}

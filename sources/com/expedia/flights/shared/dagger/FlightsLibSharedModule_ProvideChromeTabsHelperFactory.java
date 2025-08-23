package com.expedia.flights.shared.dagger;

import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import kotlin.jvm.functions.Function1;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsLibSharedModule_ProvideChromeTabsHelperFactory implements InterfaceC86007c<Function1<String, ChromeTabsHelper>> {
    private final FlightsLibSharedModule module;

    public FlightsLibSharedModule_ProvideChromeTabsHelperFactory(FlightsLibSharedModule flightsLibSharedModule) {
        this.module = flightsLibSharedModule;
    }

    public static FlightsLibSharedModule_ProvideChromeTabsHelperFactory create(FlightsLibSharedModule flightsLibSharedModule) {
        return new FlightsLibSharedModule_ProvideChromeTabsHelperFactory(flightsLibSharedModule);
    }

    public static Function1<String, ChromeTabsHelper> provideChromeTabsHelper(FlightsLibSharedModule flightsLibSharedModule) {
        return (Function1) C86010f.m270122e(flightsLibSharedModule.provideChromeTabsHelper());
    }

    @Override // xt3.InterfaceC83974a
    public Function1<String, ChromeTabsHelper> get() {
        return provideChromeTabsHelper(this.module);
    }
}

package com.expedia.bookings.dagger;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.navigation.FlightNavUtils;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NavModule_ProvidesFlightNavUtilsFactory implements InterfaceC86007c<FlightNavUtils> {
    private final NavModule module;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public NavModule_ProvidesFlightNavUtilsFactory(NavModule navModule, InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.module = navModule;
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static NavModule_ProvidesFlightNavUtilsFactory create(NavModule navModule, InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new NavModule_ProvidesFlightNavUtilsFactory(navModule, interfaceC83974a);
    }

    public static FlightNavUtils providesFlightNavUtils(NavModule navModule, TnLEvaluator tnLEvaluator) {
        return (FlightNavUtils) C86010f.m270122e(navModule.providesFlightNavUtils(tnLEvaluator));
    }

    @Override // xt3.InterfaceC83974a
    public FlightNavUtils get() {
        return providesFlightNavUtils(this.module, this.tnLEvaluatorProvider.get());
    }
}

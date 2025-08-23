package com.expedia.bookings.navigation;

import android.content.Context;
import com.expedia.bookings.utils.navigation.FlightNavUtils;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FlightLauncherImpl_Factory implements InterfaceC86007c<FlightLauncherImpl> {
    private final InterfaceC83974a<Context> activityProvider;
    private final InterfaceC83974a<FlightNavUtils> flightNavUtilsProvider;

    public FlightLauncherImpl_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<FlightNavUtils> interfaceC83974a2) {
        this.activityProvider = interfaceC83974a;
        this.flightNavUtilsProvider = interfaceC83974a2;
    }

    public static FlightLauncherImpl_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<FlightNavUtils> interfaceC83974a2) {
        return new FlightLauncherImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FlightLauncherImpl newInstance(Context context, FlightNavUtils flightNavUtils) {
        return new FlightLauncherImpl(context, flightNavUtils);
    }

    @Override // xt3.InterfaceC83974a
    public FlightLauncherImpl get() {
        return newInstance(this.activityProvider.get(), this.flightNavUtilsProvider.get());
    }
}

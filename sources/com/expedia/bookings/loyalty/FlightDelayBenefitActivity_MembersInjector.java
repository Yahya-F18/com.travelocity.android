package com.expedia.bookings.loyalty;

import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class FlightDelayBenefitActivity_MembersInjector implements InterfaceC53110b<FlightDelayBenefitActivity> {
    private final InterfaceC83974a<INavUtilsWrapper> navUtilsProvider;
    private final InterfaceC83974a<FDBTelemetryProvider> telemetryProvider;

    public FlightDelayBenefitActivity_MembersInjector(InterfaceC83974a<INavUtilsWrapper> interfaceC83974a, InterfaceC83974a<FDBTelemetryProvider> interfaceC83974a2) {
        this.navUtilsProvider = interfaceC83974a;
        this.telemetryProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<FlightDelayBenefitActivity> create(InterfaceC83974a<INavUtilsWrapper> interfaceC83974a, InterfaceC83974a<FDBTelemetryProvider> interfaceC83974a2) {
        return new FlightDelayBenefitActivity_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectNavUtils(FlightDelayBenefitActivity flightDelayBenefitActivity, INavUtilsWrapper iNavUtilsWrapper) {
        flightDelayBenefitActivity.navUtils = iNavUtilsWrapper;
    }

    public static void injectTelemetryProvider(FlightDelayBenefitActivity flightDelayBenefitActivity, FDBTelemetryProvider fDBTelemetryProvider) {
        flightDelayBenefitActivity.telemetryProvider = fDBTelemetryProvider;
    }

    public void injectMembers(FlightDelayBenefitActivity flightDelayBenefitActivity) {
        injectNavUtils(flightDelayBenefitActivity, this.navUtilsProvider.get());
        injectTelemetryProvider(flightDelayBenefitActivity, this.telemetryProvider.get());
    }
}

package com.expedia.bookings.dagger;

import com.expedia.packages.flights.shared.PackagesNearbyAirportSessionInfoHandler;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvidePackagesNearbyAirportSuggestionSessionInfoHandlerFactory */
/* loaded from: classes4.dex */
public final class C11009xe7f82bfe implements InterfaceC86007c<PackagesNearbyAirportSessionInfoHandler> {

    /* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvidePackagesNearbyAirportSuggestionSessionInfoHandlerFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C11009xe7f82bfe INSTANCE = new C11009xe7f82bfe();

        private InstanceHolder() {
        }
    }

    public static C11009xe7f82bfe create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackagesNearbyAirportSessionInfoHandler providePackagesNearbyAirportSuggestionSessionInfoHandler() {
        return (PackagesNearbyAirportSessionInfoHandler) C86010f.m270122e(PackageModuleV2.INSTANCE.providePackagesNearbyAirportSuggestionSessionInfoHandler());
    }

    @Override // xt3.InterfaceC83974a
    public PackagesNearbyAirportSessionInfoHandler get() {
        return providePackagesNearbyAirportSuggestionSessionInfoHandler();
    }
}

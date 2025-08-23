package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.search.suggestion.FlightSuggestionVMProvider;
import com.expedia.shopping.flights.search.flightSuggestion.p143vm.FlightSuggestionVMProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideFlightsSuggestionVMProviderFactory implements InterfaceC86007c<FlightSuggestionVMProvider> {
    private final InterfaceC83974a<FlightSuggestionVMProviderImpl> implProvider;

    public AppModule_ProvideFlightsSuggestionVMProviderFactory(InterfaceC83974a<FlightSuggestionVMProviderImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideFlightsSuggestionVMProviderFactory create(InterfaceC83974a<FlightSuggestionVMProviderImpl> interfaceC83974a) {
        return new AppModule_ProvideFlightsSuggestionVMProviderFactory(interfaceC83974a);
    }

    public static FlightSuggestionVMProvider provideFlightsSuggestionVMProvider(FlightSuggestionVMProviderImpl flightSuggestionVMProviderImpl) {
        return (FlightSuggestionVMProvider) C86010f.m270122e(AppModule.INSTANCE.provideFlightsSuggestionVMProvider(flightSuggestionVMProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightSuggestionVMProvider get() {
        return provideFlightsSuggestionVMProvider(this.implProvider.get());
    }
}

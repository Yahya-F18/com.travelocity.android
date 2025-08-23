package com.expedia.shopping.flights.search.flightSuggestion.p143vm;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightSuggestionVMProviderImpl_Factory implements InterfaceC86007c<FlightSuggestionVMProviderImpl> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public FlightSuggestionVMProviderImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static FlightSuggestionVMProviderImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new FlightSuggestionVMProviderImpl_Factory(interfaceC83974a);
    }

    public static FlightSuggestionVMProviderImpl newInstance(StringSource stringSource) {
        return new FlightSuggestionVMProviderImpl(stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public FlightSuggestionVMProviderImpl get() {
        return newInstance(this.stringSourceProvider.get());
    }
}

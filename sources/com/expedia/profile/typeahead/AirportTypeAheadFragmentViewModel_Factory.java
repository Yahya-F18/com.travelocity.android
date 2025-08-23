package com.expedia.profile.typeahead;

import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.bookings.utils.CompositeDisposableProvider;
import com.expedia.profile.utils.TypeaheadFlowProvider;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class AirportTypeAheadFragmentViewModel_Factory implements InterfaceC86007c<AirportTypeAheadFragmentViewModel> {
    private final InterfaceC83974a<FlightPreferenceSuggestionAdapter> adapterProvider;
    private final InterfaceC83974a<CompositeDisposableProvider> compositeProvider;
    private final InterfaceC83974a<CoroutineHelper> coroutineHelperProvider;
    private final InterfaceC83974a<TypeaheadFlowProvider> flowProvider;
    private final InterfaceC83974a<AbstractC84087k0> ioCoroutineDispatcherProvider;

    public AirportTypeAheadFragmentViewModel_Factory(InterfaceC83974a<FlightPreferenceSuggestionAdapter> interfaceC83974a, InterfaceC83974a<TypeaheadFlowProvider> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3, InterfaceC83974a<CoroutineHelper> interfaceC83974a4, InterfaceC83974a<CompositeDisposableProvider> interfaceC83974a5) {
        this.adapterProvider = interfaceC83974a;
        this.flowProvider = interfaceC83974a2;
        this.ioCoroutineDispatcherProvider = interfaceC83974a3;
        this.coroutineHelperProvider = interfaceC83974a4;
        this.compositeProvider = interfaceC83974a5;
    }

    public static AirportTypeAheadFragmentViewModel_Factory create(InterfaceC83974a<FlightPreferenceSuggestionAdapter> interfaceC83974a, InterfaceC83974a<TypeaheadFlowProvider> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3, InterfaceC83974a<CoroutineHelper> interfaceC83974a4, InterfaceC83974a<CompositeDisposableProvider> interfaceC83974a5) {
        return new AirportTypeAheadFragmentViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static AirportTypeAheadFragmentViewModel newInstance(FlightPreferenceSuggestionAdapter flightPreferenceSuggestionAdapter, TypeaheadFlowProvider typeaheadFlowProvider, AbstractC84087k0 abstractC84087k0, CoroutineHelper coroutineHelper, CompositeDisposableProvider compositeDisposableProvider) {
        return new AirportTypeAheadFragmentViewModel(flightPreferenceSuggestionAdapter, typeaheadFlowProvider, abstractC84087k0, coroutineHelper, compositeDisposableProvider);
    }

    @Override // xt3.InterfaceC83974a
    public AirportTypeAheadFragmentViewModel get() {
        return newInstance(this.adapterProvider.get(), this.flowProvider.get(), this.ioCoroutineDispatcherProvider.get(), this.coroutineHelperProvider.get(), this.compositeProvider.get());
    }
}

package com.expedia.search.fallback;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchHubFallbackItemsFactoryImpl_Factory implements InterfaceC86007c<SearchHubFallbackItemsFactoryImpl> {
    private final InterfaceC83974a<SearchHubFallbackDateFieldFactory> dateFieldFactoryProvider;
    private final InterfaceC83974a<SearchHubFallbackDestinationFieldFactory> destinationFieldFactoryProvider;
    private final InterfaceC83974a<SearchHubFallbackTravelersFieldFactory> travelersFieldFactoryProvider;

    public SearchHubFallbackItemsFactoryImpl_Factory(InterfaceC83974a<SearchHubFallbackDateFieldFactory> interfaceC83974a, InterfaceC83974a<SearchHubFallbackDestinationFieldFactory> interfaceC83974a2, InterfaceC83974a<SearchHubFallbackTravelersFieldFactory> interfaceC83974a3) {
        this.dateFieldFactoryProvider = interfaceC83974a;
        this.destinationFieldFactoryProvider = interfaceC83974a2;
        this.travelersFieldFactoryProvider = interfaceC83974a3;
    }

    public static SearchHubFallbackItemsFactoryImpl_Factory create(InterfaceC83974a<SearchHubFallbackDateFieldFactory> interfaceC83974a, InterfaceC83974a<SearchHubFallbackDestinationFieldFactory> interfaceC83974a2, InterfaceC83974a<SearchHubFallbackTravelersFieldFactory> interfaceC83974a3) {
        return new SearchHubFallbackItemsFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static SearchHubFallbackItemsFactoryImpl newInstance(SearchHubFallbackDateFieldFactory searchHubFallbackDateFieldFactory, SearchHubFallbackDestinationFieldFactory searchHubFallbackDestinationFieldFactory, SearchHubFallbackTravelersFieldFactory searchHubFallbackTravelersFieldFactory) {
        return new SearchHubFallbackItemsFactoryImpl(searchHubFallbackDateFieldFactory, searchHubFallbackDestinationFieldFactory, searchHubFallbackTravelersFieldFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SearchHubFallbackItemsFactoryImpl get() {
        return newInstance(this.dateFieldFactoryProvider.get(), this.destinationFieldFactoryProvider.get(), this.travelersFieldFactoryProvider.get());
    }
}

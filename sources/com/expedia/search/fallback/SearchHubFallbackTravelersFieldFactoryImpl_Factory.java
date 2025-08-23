package com.expedia.search.fallback;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchHubFallbackTravelersFieldFactoryImpl_Factory implements InterfaceC86007c<SearchHubFallbackTravelersFieldFactoryImpl> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public SearchHubFallbackTravelersFieldFactoryImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static SearchHubFallbackTravelersFieldFactoryImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new SearchHubFallbackTravelersFieldFactoryImpl_Factory(interfaceC83974a);
    }

    public static SearchHubFallbackTravelersFieldFactoryImpl newInstance(StringSource stringSource) {
        return new SearchHubFallbackTravelersFieldFactoryImpl(stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public SearchHubFallbackTravelersFieldFactoryImpl get() {
        return newInstance(this.stringSourceProvider.get());
    }
}

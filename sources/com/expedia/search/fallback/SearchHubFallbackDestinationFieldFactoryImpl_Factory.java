package com.expedia.search.fallback;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchHubFallbackDestinationFieldFactoryImpl_Factory implements InterfaceC86007c<SearchHubFallbackDestinationFieldFactoryImpl> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public SearchHubFallbackDestinationFieldFactoryImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static SearchHubFallbackDestinationFieldFactoryImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new SearchHubFallbackDestinationFieldFactoryImpl_Factory(interfaceC83974a);
    }

    public static SearchHubFallbackDestinationFieldFactoryImpl newInstance(StringSource stringSource) {
        return new SearchHubFallbackDestinationFieldFactoryImpl(stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public SearchHubFallbackDestinationFieldFactoryImpl get() {
        return newInstance(this.stringSourceProvider.get());
    }
}

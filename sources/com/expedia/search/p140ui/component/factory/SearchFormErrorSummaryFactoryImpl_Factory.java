package com.expedia.search.p140ui.component.factory;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchFormErrorSummaryFactoryImpl_Factory implements InterfaceC86007c<SearchFormErrorSummaryFactoryImpl> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public SearchFormErrorSummaryFactoryImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static SearchFormErrorSummaryFactoryImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new SearchFormErrorSummaryFactoryImpl_Factory(interfaceC83974a);
    }

    public static SearchFormErrorSummaryFactoryImpl newInstance(StringSource stringSource) {
        return new SearchFormErrorSummaryFactoryImpl(stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public SearchFormErrorSummaryFactoryImpl get() {
        return newInstance(this.stringSourceProvider.get());
    }
}

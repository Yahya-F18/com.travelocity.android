package com.expedia.bookings.storefront.searchentry;

import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchToolsLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ProductSelectorItemFactoryImpl_Factory implements InterfaceC86007c<ProductSelectorItemFactoryImpl> {
    private final InterfaceC83974a<SearchToolsLogger> loggerProvider;
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;

    public ProductSelectorItemFactoryImpl_Factory(InterfaceC83974a<SearchToolsLogger> interfaceC83974a, InterfaceC83974a<SearchFormHelper> interfaceC83974a2) {
        this.loggerProvider = interfaceC83974a;
        this.searchFormHelperProvider = interfaceC83974a2;
    }

    public static ProductSelectorItemFactoryImpl_Factory create(InterfaceC83974a<SearchToolsLogger> interfaceC83974a, InterfaceC83974a<SearchFormHelper> interfaceC83974a2) {
        return new ProductSelectorItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ProductSelectorItemFactoryImpl newInstance(SearchToolsLogger searchToolsLogger, SearchFormHelper searchFormHelper) {
        return new ProductSelectorItemFactoryImpl(searchToolsLogger, searchFormHelper);
    }

    @Override // xt3.InterfaceC83974a
    public ProductSelectorItemFactoryImpl get() {
        return newInstance(this.loggerProvider.get(), this.searchFormHelperProvider.get());
    }
}

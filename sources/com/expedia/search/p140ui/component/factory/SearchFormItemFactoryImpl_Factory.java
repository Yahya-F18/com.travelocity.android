package com.expedia.search.p140ui.component.factory;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchFormItemFactoryImpl_Factory implements InterfaceC86007c<SearchFormItemFactoryImpl> {
    private final InterfaceC83974a<SearchFormDateFieldFactory> dateFieldFactoryProvider;
    private final InterfaceC83974a<SearchFormErrorSummaryFactory> errorSummaryProvider;
    private final InterfaceC83974a<SearchFormInputFieldFactory> inputFieldFactoryProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public SearchFormItemFactoryImpl_Factory(InterfaceC83974a<SearchFormInputFieldFactory> interfaceC83974a, InterfaceC83974a<SearchFormDateFieldFactory> interfaceC83974a2, InterfaceC83974a<SearchFormErrorSummaryFactory> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a5) {
        this.inputFieldFactoryProvider = interfaceC83974a;
        this.dateFieldFactoryProvider = interfaceC83974a2;
        this.errorSummaryProvider = interfaceC83974a3;
        this.stringSourceProvider = interfaceC83974a4;
        this.productFlavourFeatureConfigProvider = interfaceC83974a5;
    }

    public static SearchFormItemFactoryImpl_Factory create(InterfaceC83974a<SearchFormInputFieldFactory> interfaceC83974a, InterfaceC83974a<SearchFormDateFieldFactory> interfaceC83974a2, InterfaceC83974a<SearchFormErrorSummaryFactory> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a5) {
        return new SearchFormItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static SearchFormItemFactoryImpl newInstance(SearchFormInputFieldFactory searchFormInputFieldFactory, SearchFormDateFieldFactory searchFormDateFieldFactory, SearchFormErrorSummaryFactory searchFormErrorSummaryFactory, StringSource stringSource, ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        return new SearchFormItemFactoryImpl(searchFormInputFieldFactory, searchFormDateFieldFactory, searchFormErrorSummaryFactory, stringSource, productFlavourFeatureConfig);
    }

    @Override // xt3.InterfaceC83974a
    public SearchFormItemFactoryImpl get() {
        return newInstance(this.inputFieldFactoryProvider.get(), this.dateFieldFactoryProvider.get(), this.errorSummaryProvider.get(), this.stringSourceProvider.get(), this.productFlavourFeatureConfigProvider.get());
    }
}

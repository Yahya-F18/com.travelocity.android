package com.expedia.search.p140ui.component.factory;

import com.expedia.bookings.androidcommon.utils.IconResIdHolderFactory;
import com.expedia.search.event.SearchFormActionHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchFormInputFieldFactoryImpl_Factory implements InterfaceC86007c<SearchFormInputFieldFactoryImpl> {
    private final InterfaceC83974a<SearchFormActionHandler> actionHandlerProvider;
    private final InterfaceC83974a<IconResIdHolderFactory> iconResIdHolderFactoryProvider;

    public SearchFormInputFieldFactoryImpl_Factory(InterfaceC83974a<SearchFormActionHandler> interfaceC83974a, InterfaceC83974a<IconResIdHolderFactory> interfaceC83974a2) {
        this.actionHandlerProvider = interfaceC83974a;
        this.iconResIdHolderFactoryProvider = interfaceC83974a2;
    }

    public static SearchFormInputFieldFactoryImpl_Factory create(InterfaceC83974a<SearchFormActionHandler> interfaceC83974a, InterfaceC83974a<IconResIdHolderFactory> interfaceC83974a2) {
        return new SearchFormInputFieldFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SearchFormInputFieldFactoryImpl newInstance(SearchFormActionHandler searchFormActionHandler, IconResIdHolderFactory iconResIdHolderFactory) {
        return new SearchFormInputFieldFactoryImpl(searchFormActionHandler, iconResIdHolderFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SearchFormInputFieldFactoryImpl get() {
        return newInstance(this.actionHandlerProvider.get(), this.iconResIdHolderFactoryProvider.get());
    }
}

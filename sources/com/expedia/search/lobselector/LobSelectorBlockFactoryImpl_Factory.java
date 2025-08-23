package com.expedia.search.lobselector;

import com.expedia.bookings.androidcommon.searchentry.AppGlobalNavItemFactory;
import com.expedia.bookings.androidcommon.searchentry.GlobalNavLobProvider;
import com.expedia.bookings.androidcommon.searchentry.ProductSelectorHelper;
import com.expedia.search.utils.SearchFormHelper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LobSelectorBlockFactoryImpl_Factory implements InterfaceC86007c<LobSelectorBlockFactoryImpl> {
    private final InterfaceC83974a<GlobalNavLobProvider> lobsProvider;
    private final InterfaceC83974a<AppGlobalNavItemFactory> navItemFactoryProvider;
    private final InterfaceC83974a<ProductSelectorHelper> productSelectorHelperProvider;
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;

    public LobSelectorBlockFactoryImpl_Factory(InterfaceC83974a<AppGlobalNavItemFactory> interfaceC83974a, InterfaceC83974a<GlobalNavLobProvider> interfaceC83974a2, InterfaceC83974a<SearchFormHelper> interfaceC83974a3, InterfaceC83974a<ProductSelectorHelper> interfaceC83974a4) {
        this.navItemFactoryProvider = interfaceC83974a;
        this.lobsProvider = interfaceC83974a2;
        this.searchFormHelperProvider = interfaceC83974a3;
        this.productSelectorHelperProvider = interfaceC83974a4;
    }

    public static LobSelectorBlockFactoryImpl_Factory create(InterfaceC83974a<AppGlobalNavItemFactory> interfaceC83974a, InterfaceC83974a<GlobalNavLobProvider> interfaceC83974a2, InterfaceC83974a<SearchFormHelper> interfaceC83974a3, InterfaceC83974a<ProductSelectorHelper> interfaceC83974a4) {
        return new LobSelectorBlockFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static LobSelectorBlockFactoryImpl newInstance(AppGlobalNavItemFactory appGlobalNavItemFactory, GlobalNavLobProvider globalNavLobProvider, SearchFormHelper searchFormHelper, ProductSelectorHelper productSelectorHelper) {
        return new LobSelectorBlockFactoryImpl(appGlobalNavItemFactory, globalNavLobProvider, searchFormHelper, productSelectorHelper);
    }

    @Override // xt3.InterfaceC83974a
    public LobSelectorBlockFactoryImpl get() {
        return newInstance(this.navItemFactoryProvider.get(), this.lobsProvider.get(), this.searchFormHelperProvider.get(), this.productSelectorHelperProvider.get());
    }
}

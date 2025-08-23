package com.expedia.search.p140ui.blockcomposer;

import com.expedia.bookings.androidcommon.searchentry.ProductSelectorActionFactory;
import com.expedia.bookings.androidcommon.searchentry.ProductSelectorMapper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LobSelectorBlockComposer_Factory implements InterfaceC86007c<LobSelectorBlockComposer> {
    private final InterfaceC83974a<ProductSelectorActionFactory> actionFactoryProvider;
    private final InterfaceC83974a<ProductSelectorMapper> productSelectorMapperProvider;

    public LobSelectorBlockComposer_Factory(InterfaceC83974a<ProductSelectorActionFactory> interfaceC83974a, InterfaceC83974a<ProductSelectorMapper> interfaceC83974a2) {
        this.actionFactoryProvider = interfaceC83974a;
        this.productSelectorMapperProvider = interfaceC83974a2;
    }

    public static LobSelectorBlockComposer_Factory create(InterfaceC83974a<ProductSelectorActionFactory> interfaceC83974a, InterfaceC83974a<ProductSelectorMapper> interfaceC83974a2) {
        return new LobSelectorBlockComposer_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static LobSelectorBlockComposer newInstance(ProductSelectorActionFactory productSelectorActionFactory, ProductSelectorMapper productSelectorMapper) {
        return new LobSelectorBlockComposer(productSelectorActionFactory, productSelectorMapper);
    }

    @Override // xt3.InterfaceC83974a
    public LobSelectorBlockComposer get() {
        return newInstance(this.actionFactoryProvider.get(), this.productSelectorMapperProvider.get());
    }
}

package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.filters.adapter.CompositeFilterAdapter;
import com.expedia.bookings.androidcommon.filters.adapter.ShoppingCompositeFilterAdapter;
import p813zj.ShoppingSortAndFilters;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LXFilterModule_ProvideShoppingCompositeFilterAdapterFactory implements InterfaceC86007c<CompositeFilterAdapter<ShoppingSortAndFilters>> {
    private final InterfaceC83974a<ShoppingCompositeFilterAdapter> implProvider;

    public LXFilterModule_ProvideShoppingCompositeFilterAdapterFactory(InterfaceC83974a<ShoppingCompositeFilterAdapter> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static LXFilterModule_ProvideShoppingCompositeFilterAdapterFactory create(InterfaceC83974a<ShoppingCompositeFilterAdapter> interfaceC83974a) {
        return new LXFilterModule_ProvideShoppingCompositeFilterAdapterFactory(interfaceC83974a);
    }

    public static CompositeFilterAdapter<ShoppingSortAndFilters> provideShoppingCompositeFilterAdapter(ShoppingCompositeFilterAdapter shoppingCompositeFilterAdapter) {
        return (CompositeFilterAdapter) C86010f.m270122e(LXFilterModule.INSTANCE.provideShoppingCompositeFilterAdapter(shoppingCompositeFilterAdapter));
    }

    @Override // xt3.InterfaceC83974a
    public CompositeFilterAdapter<ShoppingSortAndFilters> get() {
        return provideShoppingCompositeFilterAdapter(this.implProvider.get());
    }
}

package com.expedia.bookings.androidcommon.filters.adapter;

import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ShoppingCompositeFilterAdapter_Factory implements InterfaceC86007c<ShoppingCompositeFilterAdapter> {
    private final InterfaceC83974a<NamedDrawableFinder> namedDrawableFinderProvider;

    public ShoppingCompositeFilterAdapter_Factory(InterfaceC83974a<NamedDrawableFinder> interfaceC83974a) {
        this.namedDrawableFinderProvider = interfaceC83974a;
    }

    public static ShoppingCompositeFilterAdapter_Factory create(InterfaceC83974a<NamedDrawableFinder> interfaceC83974a) {
        return new ShoppingCompositeFilterAdapter_Factory(interfaceC83974a);
    }

    public static ShoppingCompositeFilterAdapter newInstance(NamedDrawableFinder namedDrawableFinder) {
        return new ShoppingCompositeFilterAdapter(namedDrawableFinder);
    }

    @Override // xt3.InterfaceC83974a
    public ShoppingCompositeFilterAdapter get() {
        return newInstance(this.namedDrawableFinderProvider.get());
    }
}

package com.expedia.data;

import androidx.view.C4135s0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ShoppingStore_Factory implements InterfaceC86007c<ShoppingStore> {
    private final InterfaceC83974a<C4135s0> savedStateHandleProvider;

    public ShoppingStore_Factory(InterfaceC83974a<C4135s0> interfaceC83974a) {
        this.savedStateHandleProvider = interfaceC83974a;
    }

    public static ShoppingStore_Factory create(InterfaceC83974a<C4135s0> interfaceC83974a) {
        return new ShoppingStore_Factory(interfaceC83974a);
    }

    public static ShoppingStore newInstance(C4135s0 c4135s0) {
        return new ShoppingStore(c4135s0);
    }

    @Override // xt3.InterfaceC83974a
    public ShoppingStore get() {
        return newInstance(this.savedStateHandleProvider.get());
    }
}

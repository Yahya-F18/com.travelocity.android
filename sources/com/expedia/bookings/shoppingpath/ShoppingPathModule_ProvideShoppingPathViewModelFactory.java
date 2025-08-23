package com.expedia.bookings.shoppingpath;

import androidx.view.AbstractC4086d1;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ShoppingPathModule_ProvideShoppingPathViewModelFactory implements InterfaceC86007c<AbstractC4086d1> {
    private final InterfaceC83974a<ShoppingPathViewModel> implProvider;
    private final ShoppingPathModule module;

    public ShoppingPathModule_ProvideShoppingPathViewModelFactory(ShoppingPathModule shoppingPathModule, InterfaceC83974a<ShoppingPathViewModel> interfaceC83974a) {
        this.module = shoppingPathModule;
        this.implProvider = interfaceC83974a;
    }

    public static ShoppingPathModule_ProvideShoppingPathViewModelFactory create(ShoppingPathModule shoppingPathModule, InterfaceC83974a<ShoppingPathViewModel> interfaceC83974a) {
        return new ShoppingPathModule_ProvideShoppingPathViewModelFactory(shoppingPathModule, interfaceC83974a);
    }

    public static AbstractC4086d1 provideShoppingPathViewModel(ShoppingPathModule shoppingPathModule, ShoppingPathViewModel shoppingPathViewModel) {
        return (AbstractC4086d1) C86010f.m270122e(shoppingPathModule.provideShoppingPathViewModel(shoppingPathViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC4086d1 get() {
        return provideShoppingPathViewModel(this.module, this.implProvider.get());
    }
}

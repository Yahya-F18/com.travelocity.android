package com.expedia.productdetails.presentation.toolbar;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import vj0.InterfaceC77835d;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FavoriteToolbarAction_Factory implements InterfaceC86007c<FavoriteToolbarAction> {
    private final InterfaceC83974a<InterfaceC77835d> egSignalProvider;
    private final InterfaceC83974a<StringProvider> stringProvider;

    public FavoriteToolbarAction_Factory(InterfaceC83974a<InterfaceC77835d> interfaceC83974a, InterfaceC83974a<StringProvider> interfaceC83974a2) {
        this.egSignalProvider = interfaceC83974a;
        this.stringProvider = interfaceC83974a2;
    }

    public static FavoriteToolbarAction_Factory create(InterfaceC83974a<InterfaceC77835d> interfaceC83974a, InterfaceC83974a<StringProvider> interfaceC83974a2) {
        return new FavoriteToolbarAction_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FavoriteToolbarAction newInstance(InterfaceC77835d interfaceC77835d, StringProvider stringProvider) {
        return new FavoriteToolbarAction(interfaceC77835d, stringProvider);
    }

    @Override // xt3.InterfaceC83974a
    public FavoriteToolbarAction get() {
        return newInstance(this.egSignalProvider.get(), this.stringProvider.get());
    }
}

package com.expedia.bookings.itin.confirmation.common.wallet;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class WalletRepoImpl_Factory implements InterfaceC86007c<WalletRepoImpl> {
    private final InterfaceC83974a<WalletApi> walletApiProvider;

    public WalletRepoImpl_Factory(InterfaceC83974a<WalletApi> interfaceC83974a) {
        this.walletApiProvider = interfaceC83974a;
    }

    public static WalletRepoImpl_Factory create(InterfaceC83974a<WalletApi> interfaceC83974a) {
        return new WalletRepoImpl_Factory(interfaceC83974a);
    }

    public static WalletRepoImpl newInstance(WalletApi walletApi) {
        return new WalletRepoImpl(walletApi);
    }

    @Override // xt3.InterfaceC83974a
    public WalletRepoImpl get() {
        return newInstance(this.walletApiProvider.get());
    }
}

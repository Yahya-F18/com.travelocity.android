package com.expedia.bookings.itin.confirmation.common;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinConfirmationWalletButtonViewModelImpl_Factory implements InterfaceC86007c<ItinConfirmationWalletButtonViewModelImpl> {
    private final InterfaceC83974a<WalletListener> listenerProvider;

    public ItinConfirmationWalletButtonViewModelImpl_Factory(InterfaceC83974a<WalletListener> interfaceC83974a) {
        this.listenerProvider = interfaceC83974a;
    }

    public static ItinConfirmationWalletButtonViewModelImpl_Factory create(InterfaceC83974a<WalletListener> interfaceC83974a) {
        return new ItinConfirmationWalletButtonViewModelImpl_Factory(interfaceC83974a);
    }

    public static ItinConfirmationWalletButtonViewModelImpl newInstance(WalletListener walletListener) {
        return new ItinConfirmationWalletButtonViewModelImpl(walletListener);
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationWalletButtonViewModelImpl get() {
        return newInstance(this.listenerProvider.get());
    }
}

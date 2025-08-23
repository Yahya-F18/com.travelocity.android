package com.expedia.bookings.sdui.bottomSheet;

import com.expedia.bookings.itin.confirmation.common.wallet.WalletRepo;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsAddToWalletActionHandlerImpl_Factory implements InterfaceC86007c<TripsAddToWalletActionHandlerImpl> {
    private final InterfaceC83974a<WalletRepo> walletRepoProvider;

    public TripsAddToWalletActionHandlerImpl_Factory(InterfaceC83974a<WalletRepo> interfaceC83974a) {
        this.walletRepoProvider = interfaceC83974a;
    }

    public static TripsAddToWalletActionHandlerImpl_Factory create(InterfaceC83974a<WalletRepo> interfaceC83974a) {
        return new TripsAddToWalletActionHandlerImpl_Factory(interfaceC83974a);
    }

    public static TripsAddToWalletActionHandlerImpl newInstance(WalletRepo walletRepo) {
        return new TripsAddToWalletActionHandlerImpl(walletRepo);
    }

    @Override // xt3.InterfaceC83974a
    public TripsAddToWalletActionHandlerImpl get() {
        return newInstance(this.walletRepoProvider.get());
    }
}

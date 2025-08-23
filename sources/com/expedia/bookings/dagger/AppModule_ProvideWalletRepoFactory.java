package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.common.wallet.WalletApi;
import com.expedia.bookings.itin.confirmation.common.wallet.WalletRepo;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideWalletRepoFactory implements InterfaceC86007c<WalletRepo> {
    private final InterfaceC83974a<WalletApi> apiProvider;

    public AppModule_ProvideWalletRepoFactory(InterfaceC83974a<WalletApi> interfaceC83974a) {
        this.apiProvider = interfaceC83974a;
    }

    public static AppModule_ProvideWalletRepoFactory create(InterfaceC83974a<WalletApi> interfaceC83974a) {
        return new AppModule_ProvideWalletRepoFactory(interfaceC83974a);
    }

    public static WalletRepo provideWalletRepo(WalletApi walletApi) {
        return (WalletRepo) C86010f.m270122e(AppModule.INSTANCE.provideWalletRepo(walletApi));
    }

    @Override // xt3.InterfaceC83974a
    public WalletRepo get() {
        return provideWalletRepo(this.apiProvider.get());
    }
}

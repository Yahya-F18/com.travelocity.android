package com.expedia.creditcard.wallet.data.repository;

import com.expedia.creditcard.wallet.data.remote.service.DigitalWalletService;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DigitalWalletRepository_Factory implements InterfaceC86007c<DigitalWalletRepository> {
    private final InterfaceC83974a<DigitalWalletService> apiServiceProvider;

    public DigitalWalletRepository_Factory(InterfaceC83974a<DigitalWalletService> interfaceC83974a) {
        this.apiServiceProvider = interfaceC83974a;
    }

    public static DigitalWalletRepository_Factory create(InterfaceC83974a<DigitalWalletService> interfaceC83974a) {
        return new DigitalWalletRepository_Factory(interfaceC83974a);
    }

    public static DigitalWalletRepository newInstance(DigitalWalletService digitalWalletService) {
        return new DigitalWalletRepository(digitalWalletService);
    }

    @Override // xt3.InterfaceC83974a
    public DigitalWalletRepository get() {
        return newInstance(this.apiServiceProvider.get());
    }
}

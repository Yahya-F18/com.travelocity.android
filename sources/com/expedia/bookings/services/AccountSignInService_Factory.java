package com.expedia.bookings.services;

import ws3.AbstractC80857y;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class AccountSignInService_Factory implements InterfaceC86007c<AccountSignInService> {
    private final InterfaceC83974a<AccountSignInApi> accountSignInApiProvider;
    private final InterfaceC83974a<AbstractC80857y> observeOnProvider;
    private final InterfaceC83974a<AbstractC80857y> subscribeOnProvider;

    public AccountSignInService_Factory(InterfaceC83974a<AccountSignInApi> interfaceC83974a, InterfaceC83974a<AbstractC80857y> interfaceC83974a2, InterfaceC83974a<AbstractC80857y> interfaceC83974a3) {
        this.accountSignInApiProvider = interfaceC83974a;
        this.observeOnProvider = interfaceC83974a2;
        this.subscribeOnProvider = interfaceC83974a3;
    }

    public static AccountSignInService_Factory create(InterfaceC83974a<AccountSignInApi> interfaceC83974a, InterfaceC83974a<AbstractC80857y> interfaceC83974a2, InterfaceC83974a<AbstractC80857y> interfaceC83974a3) {
        return new AccountSignInService_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static AccountSignInService newInstance(AccountSignInApi accountSignInApi, AbstractC80857y abstractC80857y, AbstractC80857y abstractC80857y2) {
        return new AccountSignInService(accountSignInApi, abstractC80857y, abstractC80857y2);
    }

    @Override // xt3.InterfaceC83974a
    public AccountSignInService get() {
        return newInstance(this.accountSignInApiProvider.get(), this.observeOnProvider.get(), this.subscribeOnProvider.get());
    }
}

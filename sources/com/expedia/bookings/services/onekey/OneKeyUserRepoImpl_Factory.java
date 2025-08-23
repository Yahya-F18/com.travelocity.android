package com.expedia.bookings.services.onekey;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class OneKeyUserRepoImpl_Factory implements InterfaceC86007c<OneKeyUserRepoImpl> {
    private final InterfaceC83974a<OneKeyUserApi> oneKeyUserApiProvider;

    public OneKeyUserRepoImpl_Factory(InterfaceC83974a<OneKeyUserApi> interfaceC83974a) {
        this.oneKeyUserApiProvider = interfaceC83974a;
    }

    public static OneKeyUserRepoImpl_Factory create(InterfaceC83974a<OneKeyUserApi> interfaceC83974a) {
        return new OneKeyUserRepoImpl_Factory(interfaceC83974a);
    }

    public static OneKeyUserRepoImpl newInstance(OneKeyUserApi oneKeyUserApi) {
        return new OneKeyUserRepoImpl(oneKeyUserApi);
    }

    @Override // xt3.InterfaceC83974a
    public OneKeyUserRepoImpl get() {
        return newInstance(this.oneKeyUserApiProvider.get());
    }
}

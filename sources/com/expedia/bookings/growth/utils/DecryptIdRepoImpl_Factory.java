package com.expedia.bookings.growth.utils;

import com.expedia.bookings.services.IGrowthDecryptIdService;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DecryptIdRepoImpl_Factory implements InterfaceC86007c<DecryptIdRepoImpl> {
    private final InterfaceC83974a<IGrowthDecryptIdService> decryptIdServiceProvider;

    public DecryptIdRepoImpl_Factory(InterfaceC83974a<IGrowthDecryptIdService> interfaceC83974a) {
        this.decryptIdServiceProvider = interfaceC83974a;
    }

    public static DecryptIdRepoImpl_Factory create(InterfaceC83974a<IGrowthDecryptIdService> interfaceC83974a) {
        return new DecryptIdRepoImpl_Factory(interfaceC83974a);
    }

    public static DecryptIdRepoImpl newInstance(IGrowthDecryptIdService iGrowthDecryptIdService) {
        return new DecryptIdRepoImpl(iGrowthDecryptIdService);
    }

    @Override // xt3.InterfaceC83974a
    public DecryptIdRepoImpl get() {
        return newInstance(this.decryptIdServiceProvider.get());
    }
}

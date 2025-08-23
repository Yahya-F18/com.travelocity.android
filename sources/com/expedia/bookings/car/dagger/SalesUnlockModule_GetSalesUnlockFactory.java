package com.expedia.bookings.car.dagger;

import com.expedia.cars.data.search.SalesUnlocked;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SalesUnlockModule_GetSalesUnlockFactory implements InterfaceC86007c<SalesUnlocked> {
    private final SalesUnlockModule module;

    public SalesUnlockModule_GetSalesUnlockFactory(SalesUnlockModule salesUnlockModule) {
        this.module = salesUnlockModule;
    }

    public static SalesUnlockModule_GetSalesUnlockFactory create(SalesUnlockModule salesUnlockModule) {
        return new SalesUnlockModule_GetSalesUnlockFactory(salesUnlockModule);
    }

    public static SalesUnlocked getSalesUnlock(SalesUnlockModule salesUnlockModule) {
        return (SalesUnlocked) C86010f.m270122e(salesUnlockModule.getSalesUnlock());
    }

    @Override // xt3.InterfaceC83974a
    public SalesUnlocked get() {
        return getSalesUnlock(this.module);
    }
}

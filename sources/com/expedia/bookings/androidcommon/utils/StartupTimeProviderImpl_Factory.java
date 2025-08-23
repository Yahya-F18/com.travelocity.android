package com.expedia.bookings.androidcommon.utils;

import com.expedia.bookings.androidcommon.BexSystemClock;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class StartupTimeProviderImpl_Factory implements InterfaceC86007c<StartupTimeProviderImpl> {
    private final InterfaceC83974a<BexSystemClock> systemClockProvider;

    public StartupTimeProviderImpl_Factory(InterfaceC83974a<BexSystemClock> interfaceC83974a) {
        this.systemClockProvider = interfaceC83974a;
    }

    public static StartupTimeProviderImpl_Factory create(InterfaceC83974a<BexSystemClock> interfaceC83974a) {
        return new StartupTimeProviderImpl_Factory(interfaceC83974a);
    }

    public static StartupTimeProviderImpl newInstance(BexSystemClock bexSystemClock) {
        return new StartupTimeProviderImpl(bexSystemClock);
    }

    @Override // xt3.InterfaceC83974a
    public StartupTimeProviderImpl get() {
        return newInstance(this.systemClockProvider.get());
    }
}

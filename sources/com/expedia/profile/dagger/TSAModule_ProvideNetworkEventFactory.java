package com.expedia.profile.dagger;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TSAModule_ProvideNetworkEventFactory implements InterfaceC86007c<SystemEvent> {
    private final TSAModule module;

    public TSAModule_ProvideNetworkEventFactory(TSAModule tSAModule) {
        this.module = tSAModule;
    }

    public static TSAModule_ProvideNetworkEventFactory create(TSAModule tSAModule) {
        return new TSAModule_ProvideNetworkEventFactory(tSAModule);
    }

    public static SystemEvent provideNetworkEvent(TSAModule tSAModule) {
        return (SystemEvent) C86010f.m270122e(tSAModule.provideNetworkEvent());
    }

    @Override // xt3.InterfaceC83974a
    public SystemEvent get() {
        return provideNetworkEvent(this.module);
    }
}

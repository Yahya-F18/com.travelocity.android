package com.expedia.profile.dagger;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PassportModule_ProvideNetworkEventFactory implements InterfaceC86007c<SystemEvent> {
    private final PassportModule module;

    public PassportModule_ProvideNetworkEventFactory(PassportModule passportModule) {
        this.module = passportModule;
    }

    public static PassportModule_ProvideNetworkEventFactory create(PassportModule passportModule) {
        return new PassportModule_ProvideNetworkEventFactory(passportModule);
    }

    public static SystemEvent provideNetworkEvent(PassportModule passportModule) {
        return (SystemEvent) C86010f.m270122e(passportModule.provideNetworkEvent());
    }

    @Override // xt3.InterfaceC83974a
    public SystemEvent get() {
        return provideNetworkEvent(this.module);
    }
}

package com.expedia.profile.dagger;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FFMModule_ProvideNetworkEventFactory implements InterfaceC86007c<SystemEvent> {
    private final FFMModule module;

    public FFMModule_ProvideNetworkEventFactory(FFMModule fFMModule) {
        this.module = fFMModule;
    }

    public static FFMModule_ProvideNetworkEventFactory create(FFMModule fFMModule) {
        return new FFMModule_ProvideNetworkEventFactory(fFMModule);
    }

    public static SystemEvent provideNetworkEvent(FFMModule fFMModule) {
        return (SystemEvent) C86010f.m270122e(fFMModule.provideNetworkEvent());
    }

    @Override // xt3.InterfaceC83974a
    public SystemEvent get() {
        return provideNetworkEvent(this.module);
    }
}

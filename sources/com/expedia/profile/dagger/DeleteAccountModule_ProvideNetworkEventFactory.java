package com.expedia.profile.dagger;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DeleteAccountModule_ProvideNetworkEventFactory implements InterfaceC86007c<SystemEvent> {
    private final DeleteAccountModule module;

    public DeleteAccountModule_ProvideNetworkEventFactory(DeleteAccountModule deleteAccountModule) {
        this.module = deleteAccountModule;
    }

    public static DeleteAccountModule_ProvideNetworkEventFactory create(DeleteAccountModule deleteAccountModule) {
        return new DeleteAccountModule_ProvideNetworkEventFactory(deleteAccountModule);
    }

    public static SystemEvent provideNetworkEvent(DeleteAccountModule deleteAccountModule) {
        return (SystemEvent) C86010f.m270122e(deleteAccountModule.provideNetworkEvent());
    }

    @Override // xt3.InterfaceC83974a
    public SystemEvent get() {
        return provideNetworkEvent(this.module);
    }
}

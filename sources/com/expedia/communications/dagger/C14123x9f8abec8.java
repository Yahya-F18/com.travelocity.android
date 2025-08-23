package com.expedia.communications.dagger;

import ur1.C76257d;
import ur1.InterfaceC76256c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.communications.dagger.CommunicationCenterInboxModule_Companion_ProvideCommCenterClickProviderFactory */
/* loaded from: classes5.dex */
public final class C14123x9f8abec8 implements InterfaceC86007c<C76257d> {
    private final InterfaceC83974a<InterfaceC76256c> commsCenterActionHandlerProvider;

    public C14123x9f8abec8(InterfaceC83974a<InterfaceC76256c> interfaceC83974a) {
        this.commsCenterActionHandlerProvider = interfaceC83974a;
    }

    public static C14123x9f8abec8 create(InterfaceC83974a<InterfaceC76256c> interfaceC83974a) {
        return new C14123x9f8abec8(interfaceC83974a);
    }

    public static C76257d provideCommCenterClickProvider(InterfaceC76256c interfaceC76256c) {
        return (C76257d) C86010f.m270122e(CommunicationCenterInboxModule.INSTANCE.provideCommCenterClickProvider(interfaceC76256c));
    }

    @Override // xt3.InterfaceC83974a
    public C76257d get() {
        return provideCommCenterClickProvider(this.commsCenterActionHandlerProvider.get());
    }
}

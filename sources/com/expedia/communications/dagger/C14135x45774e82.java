package com.expedia.communications.dagger;

import com.expedia.communications.util.OptionalContextInputProvider;
import com.expedia.communications.util.OptionalContextInputSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.communications.dagger.CommunicationsModule_ProvideOptionalContextInputSource$communications_releaseFactory */
/* loaded from: classes5.dex */
public final class C14135x45774e82 implements InterfaceC86007c<OptionalContextInputSource> {
    private final InterfaceC83974a<OptionalContextInputProvider> implProvider;
    private final CommunicationsModule module;

    public C14135x45774e82(CommunicationsModule communicationsModule, InterfaceC83974a<OptionalContextInputProvider> interfaceC83974a) {
        this.module = communicationsModule;
        this.implProvider = interfaceC83974a;
    }

    public static C14135x45774e82 create(CommunicationsModule communicationsModule, InterfaceC83974a<OptionalContextInputProvider> interfaceC83974a) {
        return new C14135x45774e82(communicationsModule, interfaceC83974a);
    }

    public static OptionalContextInputSource provideOptionalContextInputSource$communications_release(CommunicationsModule communicationsModule, OptionalContextInputProvider optionalContextInputProvider) {
        return (OptionalContextInputSource) C86010f.m270122e(communicationsModule.provideOptionalContextInputSource$communications_release(optionalContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public OptionalContextInputSource get() {
        return provideOptionalContextInputSource$communications_release(this.module, this.implProvider.get());
    }
}

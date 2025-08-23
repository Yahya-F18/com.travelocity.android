package com.expedia.profile.dagger;

import com.expedia.profile.utils.DefaultPositionProvider;
import com.expedia.profile.utils.PositionProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PassportModule_ProvidePositionProviderFactory implements InterfaceC86007c<PositionProvider> {
    private final InterfaceC83974a<DefaultPositionProvider> implProvider;
    private final PassportModule module;

    public PassportModule_ProvidePositionProviderFactory(PassportModule passportModule, InterfaceC83974a<DefaultPositionProvider> interfaceC83974a) {
        this.module = passportModule;
        this.implProvider = interfaceC83974a;
    }

    public static PassportModule_ProvidePositionProviderFactory create(PassportModule passportModule, InterfaceC83974a<DefaultPositionProvider> interfaceC83974a) {
        return new PassportModule_ProvidePositionProviderFactory(passportModule, interfaceC83974a);
    }

    public static PositionProvider providePositionProvider(PassportModule passportModule, DefaultPositionProvider defaultPositionProvider) {
        return (PositionProvider) C86010f.m270122e(passportModule.providePositionProvider(defaultPositionProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PositionProvider get() {
        return providePositionProvider(this.module, this.implProvider.get());
    }
}

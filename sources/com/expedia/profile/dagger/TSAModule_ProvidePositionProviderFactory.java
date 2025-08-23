package com.expedia.profile.dagger;

import com.expedia.profile.utils.DefaultPositionProvider;
import com.expedia.profile.utils.PositionProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TSAModule_ProvidePositionProviderFactory implements InterfaceC86007c<PositionProvider> {
    private final InterfaceC83974a<DefaultPositionProvider> implProvider;
    private final TSAModule module;

    public TSAModule_ProvidePositionProviderFactory(TSAModule tSAModule, InterfaceC83974a<DefaultPositionProvider> interfaceC83974a) {
        this.module = tSAModule;
        this.implProvider = interfaceC83974a;
    }

    public static TSAModule_ProvidePositionProviderFactory create(TSAModule tSAModule, InterfaceC83974a<DefaultPositionProvider> interfaceC83974a) {
        return new TSAModule_ProvidePositionProviderFactory(tSAModule, interfaceC83974a);
    }

    public static PositionProvider providePositionProvider(TSAModule tSAModule, DefaultPositionProvider defaultPositionProvider) {
        return (PositionProvider) C86010f.m270122e(tSAModule.providePositionProvider(defaultPositionProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PositionProvider get() {
        return providePositionProvider(this.module, this.implProvider.get());
    }
}

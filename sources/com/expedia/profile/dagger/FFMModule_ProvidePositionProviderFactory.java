package com.expedia.profile.dagger;

import com.expedia.profile.utils.DefaultPositionProvider;
import com.expedia.profile.utils.PositionProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FFMModule_ProvidePositionProviderFactory implements InterfaceC86007c<PositionProvider> {
    private final InterfaceC83974a<DefaultPositionProvider> implProvider;
    private final FFMModule module;

    public FFMModule_ProvidePositionProviderFactory(FFMModule fFMModule, InterfaceC83974a<DefaultPositionProvider> interfaceC83974a) {
        this.module = fFMModule;
        this.implProvider = interfaceC83974a;
    }

    public static FFMModule_ProvidePositionProviderFactory create(FFMModule fFMModule, InterfaceC83974a<DefaultPositionProvider> interfaceC83974a) {
        return new FFMModule_ProvidePositionProviderFactory(fFMModule, interfaceC83974a);
    }

    public static PositionProvider providePositionProvider(FFMModule fFMModule, DefaultPositionProvider defaultPositionProvider) {
        return (PositionProvider) C86010f.m270122e(fFMModule.providePositionProvider(defaultPositionProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PositionProvider get() {
        return providePositionProvider(this.module, this.implProvider.get());
    }
}

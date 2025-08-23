package com.expedia.profile.dagger;

import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FFMModule_ProvidePageNameFactory implements InterfaceC86007c<String> {
    private final FFMModule module;

    public FFMModule_ProvidePageNameFactory(FFMModule fFMModule) {
        this.module = fFMModule;
    }

    public static FFMModule_ProvidePageNameFactory create(FFMModule fFMModule) {
        return new FFMModule_ProvidePageNameFactory(fFMModule);
    }

    public static String providePageName(FFMModule fFMModule) {
        return (String) C86010f.m270122e(fFMModule.providePageName());
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return providePageName(this.module);
    }
}

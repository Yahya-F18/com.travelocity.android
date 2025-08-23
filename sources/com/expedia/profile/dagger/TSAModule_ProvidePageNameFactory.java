package com.expedia.profile.dagger;

import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TSAModule_ProvidePageNameFactory implements InterfaceC86007c<String> {
    private final TSAModule module;

    public TSAModule_ProvidePageNameFactory(TSAModule tSAModule) {
        this.module = tSAModule;
    }

    public static TSAModule_ProvidePageNameFactory create(TSAModule tSAModule) {
        return new TSAModule_ProvidePageNameFactory(tSAModule);
    }

    public static String providePageName(TSAModule tSAModule) {
        return (String) C86010f.m270122e(tSAModule.providePageName());
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return providePageName(this.module);
    }
}

package com.expedia.profile.dagger;

import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PassportModule_ProvidePageNameFactory implements InterfaceC86007c<String> {
    private final PassportModule module;

    public PassportModule_ProvidePageNameFactory(PassportModule passportModule) {
        this.module = passportModule;
    }

    public static PassportModule_ProvidePageNameFactory create(PassportModule passportModule) {
        return new PassportModule_ProvidePageNameFactory(passportModule);
    }

    public static String providePageName(PassportModule passportModule) {
        return (String) C86010f.m270122e(passportModule.providePageName());
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return providePageName(this.module);
    }
}

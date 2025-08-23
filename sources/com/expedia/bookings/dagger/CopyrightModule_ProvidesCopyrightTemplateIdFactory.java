package com.expedia.bookings.dagger;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CopyrightModule_ProvidesCopyrightTemplateIdFactory implements InterfaceC86007c<Integer> {
    private final CopyrightModule module;

    public CopyrightModule_ProvidesCopyrightTemplateIdFactory(CopyrightModule copyrightModule) {
        this.module = copyrightModule;
    }

    public static CopyrightModule_ProvidesCopyrightTemplateIdFactory create(CopyrightModule copyrightModule) {
        return new CopyrightModule_ProvidesCopyrightTemplateIdFactory(copyrightModule);
    }

    public static int providesCopyrightTemplateId(CopyrightModule copyrightModule) {
        return copyrightModule.providesCopyrightTemplateId();
    }

    @Override // xt3.InterfaceC83974a
    public Integer get() {
        return Integer.valueOf(providesCopyrightTemplateId(this.module));
    }
}

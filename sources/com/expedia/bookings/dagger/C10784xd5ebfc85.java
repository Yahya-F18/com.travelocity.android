package com.expedia.bookings.dagger;

import com.p063eg.clickstream.ClickstreamApplicationDataProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ApplicationClickstreamModule_ProvideApplicationDataProviderFactory */
/* loaded from: classes4.dex */
public final class C10784xd5ebfc85 implements InterfaceC86007c<ClickstreamApplicationDataProvider> {
    private final InterfaceC83974a<ClickstreamApplicationDataProvider> implProvider;
    private final ApplicationClickstreamModule module;

    public C10784xd5ebfc85(ApplicationClickstreamModule applicationClickstreamModule, InterfaceC83974a<ClickstreamApplicationDataProvider> interfaceC83974a) {
        this.module = applicationClickstreamModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10784xd5ebfc85 create(ApplicationClickstreamModule applicationClickstreamModule, InterfaceC83974a<ClickstreamApplicationDataProvider> interfaceC83974a) {
        return new C10784xd5ebfc85(applicationClickstreamModule, interfaceC83974a);
    }

    public static ClickstreamApplicationDataProvider provideApplicationDataProvider(ApplicationClickstreamModule applicationClickstreamModule, ClickstreamApplicationDataProvider clickstreamApplicationDataProvider) {
        return (ClickstreamApplicationDataProvider) C86010f.m270122e(applicationClickstreamModule.provideApplicationDataProvider(clickstreamApplicationDataProvider));
    }

    @Override // xt3.InterfaceC83974a
    public ClickstreamApplicationDataProvider get() {
        return provideApplicationDataProvider(this.module, this.implProvider.get());
    }
}

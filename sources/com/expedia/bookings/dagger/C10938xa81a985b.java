package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.utils.ItinScreenNameProvider;
import com.expedia.bookings.itin.utils.ItinScreenNameProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideItinScreenNameProvider$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10938xa81a985b implements InterfaceC86007c<ItinScreenNameProvider> {
    private final InterfaceC83974a<ItinScreenNameProviderImpl> implProvider;
    private final ItinScreenModule module;

    public C10938xa81a985b(ItinScreenModule itinScreenModule, InterfaceC83974a<ItinScreenNameProviderImpl> interfaceC83974a) {
        this.module = itinScreenModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10938xa81a985b create(ItinScreenModule itinScreenModule, InterfaceC83974a<ItinScreenNameProviderImpl> interfaceC83974a) {
        return new C10938xa81a985b(itinScreenModule, interfaceC83974a);
    }

    public static ItinScreenNameProvider provideItinScreenNameProvider$project_travelocityRelease(ItinScreenModule itinScreenModule, ItinScreenNameProviderImpl itinScreenNameProviderImpl) {
        return (ItinScreenNameProvider) C86010f.m270122e(itinScreenModule.provideItinScreenNameProvider$project_travelocityRelease(itinScreenNameProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinScreenNameProvider get() {
        return provideItinScreenNameProvider$project_travelocityRelease(this.module, this.implProvider.get());
    }
}

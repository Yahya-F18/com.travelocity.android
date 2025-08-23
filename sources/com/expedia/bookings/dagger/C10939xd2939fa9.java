package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.utils.ItinScreenNameProviderImpl;
import com.expedia.bookings.itin.utils.ItinScreenNameSetter;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideItinScreenNameSetter$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10939xd2939fa9 implements InterfaceC86007c<ItinScreenNameSetter> {
    private final InterfaceC83974a<ItinScreenNameProviderImpl> implProvider;
    private final ItinScreenModule module;

    public C10939xd2939fa9(ItinScreenModule itinScreenModule, InterfaceC83974a<ItinScreenNameProviderImpl> interfaceC83974a) {
        this.module = itinScreenModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10939xd2939fa9 create(ItinScreenModule itinScreenModule, InterfaceC83974a<ItinScreenNameProviderImpl> interfaceC83974a) {
        return new C10939xd2939fa9(itinScreenModule, interfaceC83974a);
    }

    public static ItinScreenNameSetter provideItinScreenNameSetter$project_travelocityRelease(ItinScreenModule itinScreenModule, ItinScreenNameProviderImpl itinScreenNameProviderImpl) {
        return (ItinScreenNameSetter) C86010f.m270122e(itinScreenModule.provideItinScreenNameSetter$project_travelocityRelease(itinScreenNameProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinScreenNameSetter get() {
        return provideItinScreenNameSetter$project_travelocityRelease(this.module, this.implProvider.get());
    }
}

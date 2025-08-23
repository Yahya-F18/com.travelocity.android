package com.expedia.bookings.dagger;

import xj0.C83042e;
import xj0.InterfaceC83041d;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.AppModule_ProvideTemplateRepository$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10779x8d94026c implements InterfaceC86007c<InterfaceC83041d> {
    private final InterfaceC83974a<C83042e> implProvider;

    public C10779x8d94026c(InterfaceC83974a<C83042e> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static C10779x8d94026c create(InterfaceC83974a<C83042e> interfaceC83974a) {
        return new C10779x8d94026c(interfaceC83974a);
    }

    public static InterfaceC83041d provideTemplateRepository$project_travelocityRelease(C83042e c83042e) {
        return (InterfaceC83041d) C86010f.m270122e(AppModule.INSTANCE.provideTemplateRepository$project_travelocityRelease(c83042e));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC83041d get() {
        return provideTemplateRepository$project_travelocityRelease(this.implProvider.get());
    }
}

package com.expedia.bookings.dagger;

import hy2.C33375v2;
import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideRomieTrackingFactory implements InterfaceC86007c<C33375v2> {
    private final InterfaceC83974a<InterfaceC74590v> aiAgentTrackingProvider;

    public AppModule_ProvideRomieTrackingFactory(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        this.aiAgentTrackingProvider = interfaceC83974a;
    }

    public static AppModule_ProvideRomieTrackingFactory create(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        return new AppModule_ProvideRomieTrackingFactory(interfaceC83974a);
    }

    public static C33375v2 provideRomieTracking(InterfaceC74590v interfaceC74590v) {
        return (C33375v2) C86010f.m270122e(AppModule.INSTANCE.provideRomieTracking(interfaceC74590v));
    }

    @Override // xt3.InterfaceC83974a
    public C33375v2 get() {
        return provideRomieTracking(this.aiAgentTrackingProvider.get());
    }
}

package com.expedia.bookings.dagger;

import com.expedia.bookings.launch.warmstartname.WarmStartNameTracking;
import com.expedia.bookings.tracking.IWarmStartNameTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideWarmStartNameTrackingFactory implements InterfaceC86007c<IWarmStartNameTracking> {
    private final InterfaceC83974a<WarmStartNameTracking> implProvider;

    public AppModule_ProvideWarmStartNameTrackingFactory(InterfaceC83974a<WarmStartNameTracking> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideWarmStartNameTrackingFactory create(InterfaceC83974a<WarmStartNameTracking> interfaceC83974a) {
        return new AppModule_ProvideWarmStartNameTrackingFactory(interfaceC83974a);
    }

    public static IWarmStartNameTracking provideWarmStartNameTracking(WarmStartNameTracking warmStartNameTracking) {
        return (IWarmStartNameTracking) C86010f.m270122e(AppModule.INSTANCE.provideWarmStartNameTracking(warmStartNameTracking));
    }

    @Override // xt3.InterfaceC83974a
    public IWarmStartNameTracking get() {
        return provideWarmStartNameTracking(this.implProvider.get());
    }
}

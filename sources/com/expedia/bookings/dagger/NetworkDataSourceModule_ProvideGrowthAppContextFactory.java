package com.expedia.bookings.dagger;

import com.expedia.bookings.growth.utils.GrowthAppContextImpl;
import com.expedia.bookings.utils.GrowthAppContext;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkDataSourceModule_ProvideGrowthAppContextFactory implements InterfaceC86007c<GrowthAppContext> {
    private final InterfaceC83974a<GrowthAppContextImpl> implProvider;

    public NetworkDataSourceModule_ProvideGrowthAppContextFactory(InterfaceC83974a<GrowthAppContextImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static NetworkDataSourceModule_ProvideGrowthAppContextFactory create(InterfaceC83974a<GrowthAppContextImpl> interfaceC83974a) {
        return new NetworkDataSourceModule_ProvideGrowthAppContextFactory(interfaceC83974a);
    }

    public static GrowthAppContext provideGrowthAppContext(GrowthAppContextImpl growthAppContextImpl) {
        return (GrowthAppContext) C86010f.m270122e(NetworkDataSourceModule.INSTANCE.provideGrowthAppContext(growthAppContextImpl));
    }

    @Override // xt3.InterfaceC83974a
    public GrowthAppContext get() {
        return provideGrowthAppContext(this.implProvider.get());
    }
}

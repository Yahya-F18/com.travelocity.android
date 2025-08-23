package com.expedia.packages.udp.dagger;

import ih1.C34619c;
import jh1.LXCarouselDataModel;
import r72.InterfaceC63813b;
import sk.ActivityCrossSellQuery;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideLXCarouselUDPMapperFactory implements InterfaceC86007c<InterfaceC63813b<ActivityCrossSellQuery.Data, LXCarouselDataModel>> {
    private final InterfaceC83974a<C34619c> lxUdpCarouselDataMapperProvider;
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvideLXCarouselUDPMapperFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<C34619c> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.lxUdpCarouselDataMapperProvider = interfaceC83974a;
    }

    public static PackagesUDPModule_ProvideLXCarouselUDPMapperFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<C34619c> interfaceC83974a) {
        return new PackagesUDPModule_ProvideLXCarouselUDPMapperFactory(packagesUDPModule, interfaceC83974a);
    }

    public static InterfaceC63813b<ActivityCrossSellQuery.Data, LXCarouselDataModel> provideLXCarouselUDPMapper(PackagesUDPModule packagesUDPModule, C34619c c34619c) {
        return (InterfaceC63813b) C86010f.m270122e(packagesUDPModule.provideLXCarouselUDPMapper(c34619c));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC63813b<ActivityCrossSellQuery.Data, LXCarouselDataModel> get() {
        return provideLXCarouselUDPMapper(this.module, this.lxUdpCarouselDataMapperProvider.get());
    }
}

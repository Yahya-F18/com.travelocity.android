package com.expedia.packages.udp.dagger;

import com.expedia.packages.network.analytics.MergeMultiItemAnalyticsRepo;
import com.expedia.packages.network.analytics.MergeMultiItemAnalyticsRepoImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideMergeMultiItemAnalyticsRepoFactory implements InterfaceC86007c<MergeMultiItemAnalyticsRepo> {
    private final InterfaceC83974a<MergeMultiItemAnalyticsRepoImpl> implProvider;
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvideMergeMultiItemAnalyticsRepoFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<MergeMultiItemAnalyticsRepoImpl> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.implProvider = interfaceC83974a;
    }

    public static PackagesUDPModule_ProvideMergeMultiItemAnalyticsRepoFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<MergeMultiItemAnalyticsRepoImpl> interfaceC83974a) {
        return new PackagesUDPModule_ProvideMergeMultiItemAnalyticsRepoFactory(packagesUDPModule, interfaceC83974a);
    }

    public static MergeMultiItemAnalyticsRepo provideMergeMultiItemAnalyticsRepo(PackagesUDPModule packagesUDPModule, MergeMultiItemAnalyticsRepoImpl mergeMultiItemAnalyticsRepoImpl) {
        return (MergeMultiItemAnalyticsRepo) C86010f.m270122e(packagesUDPModule.provideMergeMultiItemAnalyticsRepo(mergeMultiItemAnalyticsRepoImpl));
    }

    @Override // xt3.InterfaceC83974a
    public MergeMultiItemAnalyticsRepo get() {
        return provideMergeMultiItemAnalyticsRepo(this.module, this.implProvider.get());
    }
}

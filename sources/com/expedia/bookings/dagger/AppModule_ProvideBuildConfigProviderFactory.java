package com.expedia.bookings.dagger;

import com.expedia.bookings.featureconfig.BuildConfigProviderImpl;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideBuildConfigProviderFactory implements InterfaceC86007c<BuildConfigProvider> {
    private final InterfaceC83974a<BuildConfigProviderImpl> implProvider;

    public AppModule_ProvideBuildConfigProviderFactory(InterfaceC83974a<BuildConfigProviderImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideBuildConfigProviderFactory create(InterfaceC83974a<BuildConfigProviderImpl> interfaceC83974a) {
        return new AppModule_ProvideBuildConfigProviderFactory(interfaceC83974a);
    }

    public static BuildConfigProvider provideBuildConfigProvider(BuildConfigProviderImpl buildConfigProviderImpl) {
        return (BuildConfigProvider) C86010f.m270122e(AppModule.INSTANCE.provideBuildConfigProvider(buildConfigProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public BuildConfigProvider get() {
        return provideBuildConfigProvider(this.implProvider.get());
    }
}

package com.expedia.profile.dagger;

import com.expedia.profile.personalinfo.GQLFragmentCollector;
import com.expedia.profile.personalinfo.GQLFragmentCollectorImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideGQLFragmentCollectorFactory implements InterfaceC86007c<GQLFragmentCollector> {
    private final InterfaceC83974a<GQLFragmentCollectorImpl> collectorProvider;
    private final ProfileModule module;

    public ProfileModule_ProvideGQLFragmentCollectorFactory(ProfileModule profileModule, InterfaceC83974a<GQLFragmentCollectorImpl> interfaceC83974a) {
        this.module = profileModule;
        this.collectorProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvideGQLFragmentCollectorFactory create(ProfileModule profileModule, InterfaceC83974a<GQLFragmentCollectorImpl> interfaceC83974a) {
        return new ProfileModule_ProvideGQLFragmentCollectorFactory(profileModule, interfaceC83974a);
    }

    public static GQLFragmentCollector provideGQLFragmentCollector(ProfileModule profileModule, GQLFragmentCollectorImpl gQLFragmentCollectorImpl) {
        return (GQLFragmentCollector) C86010f.m270122e(profileModule.provideGQLFragmentCollector(gQLFragmentCollectorImpl));
    }

    @Override // xt3.InterfaceC83974a
    public GQLFragmentCollector get() {
        return provideGQLFragmentCollector(this.module, this.collectorProvider.get());
    }
}

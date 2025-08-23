package com.expedia.profile.personalinfo;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfilePageLoader_Factory implements InterfaceC86007c<ProfilePageLoader> {
    private final InterfaceC83974a<GQLFragmentCollector> fragmentCollectorProvider;
    private final InterfaceC83974a<GQLFragmentSource> fragmentSourceProvider;

    public ProfilePageLoader_Factory(InterfaceC83974a<GQLFragmentSource> interfaceC83974a, InterfaceC83974a<GQLFragmentCollector> interfaceC83974a2) {
        this.fragmentSourceProvider = interfaceC83974a;
        this.fragmentCollectorProvider = interfaceC83974a2;
    }

    public static ProfilePageLoader_Factory create(InterfaceC83974a<GQLFragmentSource> interfaceC83974a, InterfaceC83974a<GQLFragmentCollector> interfaceC83974a2) {
        return new ProfilePageLoader_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ProfilePageLoader newInstance(GQLFragmentSource gQLFragmentSource, GQLFragmentCollector gQLFragmentCollector) {
        return new ProfilePageLoader(gQLFragmentSource, gQLFragmentCollector);
    }

    @Override // xt3.InterfaceC83974a
    public ProfilePageLoader get() {
        return newInstance(this.fragmentSourceProvider.get(), this.fragmentCollectorProvider.get());
    }
}

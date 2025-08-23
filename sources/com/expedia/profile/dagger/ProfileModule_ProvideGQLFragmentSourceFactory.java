package com.expedia.profile.dagger;

import com.expedia.profile.personalinfo.GQLFragmentSource;
import com.expedia.profile.personalinfo.GQLFragmentSubmitSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideGQLFragmentSourceFactory implements InterfaceC86007c<GQLFragmentSource> {
    private final ProfileModule module;
    private final InterfaceC83974a<GQLFragmentSubmitSource> sourceProvider;

    public ProfileModule_ProvideGQLFragmentSourceFactory(ProfileModule profileModule, InterfaceC83974a<GQLFragmentSubmitSource> interfaceC83974a) {
        this.module = profileModule;
        this.sourceProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvideGQLFragmentSourceFactory create(ProfileModule profileModule, InterfaceC83974a<GQLFragmentSubmitSource> interfaceC83974a) {
        return new ProfileModule_ProvideGQLFragmentSourceFactory(profileModule, interfaceC83974a);
    }

    public static GQLFragmentSource provideGQLFragmentSource(ProfileModule profileModule, GQLFragmentSubmitSource gQLFragmentSubmitSource) {
        return (GQLFragmentSource) C86010f.m270122e(profileModule.provideGQLFragmentSource(gQLFragmentSubmitSource));
    }

    @Override // xt3.InterfaceC83974a
    public GQLFragmentSource get() {
        return provideGQLFragmentSource(this.module, this.sourceProvider.get());
    }
}

package com.expedia.profile.dagger;

import com.expedia.profile.personalinfo.GQLFragmentSubmitSource;
import com.expedia.profile.repo.PassportSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PassportModule_ProvideGQLFragmentSourceFactory implements InterfaceC86007c<GQLFragmentSubmitSource> {
    private final PassportModule module;
    private final InterfaceC83974a<PassportSource> sourceProvider;

    public PassportModule_ProvideGQLFragmentSourceFactory(PassportModule passportModule, InterfaceC83974a<PassportSource> interfaceC83974a) {
        this.module = passportModule;
        this.sourceProvider = interfaceC83974a;
    }

    public static PassportModule_ProvideGQLFragmentSourceFactory create(PassportModule passportModule, InterfaceC83974a<PassportSource> interfaceC83974a) {
        return new PassportModule_ProvideGQLFragmentSourceFactory(passportModule, interfaceC83974a);
    }

    public static GQLFragmentSubmitSource provideGQLFragmentSource(PassportModule passportModule, PassportSource passportSource) {
        return (GQLFragmentSubmitSource) C86010f.m270122e(passportModule.provideGQLFragmentSource(passportSource));
    }

    @Override // xt3.InterfaceC83974a
    public GQLFragmentSubmitSource get() {
        return provideGQLFragmentSource(this.module, this.sourceProvider.get());
    }
}

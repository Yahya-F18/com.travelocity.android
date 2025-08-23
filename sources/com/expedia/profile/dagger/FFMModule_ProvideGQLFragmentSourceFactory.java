package com.expedia.profile.dagger;

import com.expedia.profile.personalinfo.GQLFragmentSubmitSource;
import com.expedia.profile.repo.FFMSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FFMModule_ProvideGQLFragmentSourceFactory implements InterfaceC86007c<GQLFragmentSubmitSource> {
    private final FFMModule module;
    private final InterfaceC83974a<FFMSource> sourceProvider;

    public FFMModule_ProvideGQLFragmentSourceFactory(FFMModule fFMModule, InterfaceC83974a<FFMSource> interfaceC83974a) {
        this.module = fFMModule;
        this.sourceProvider = interfaceC83974a;
    }

    public static FFMModule_ProvideGQLFragmentSourceFactory create(FFMModule fFMModule, InterfaceC83974a<FFMSource> interfaceC83974a) {
        return new FFMModule_ProvideGQLFragmentSourceFactory(fFMModule, interfaceC83974a);
    }

    public static GQLFragmentSubmitSource provideGQLFragmentSource(FFMModule fFMModule, FFMSource fFMSource) {
        return (GQLFragmentSubmitSource) C86010f.m270122e(fFMModule.provideGQLFragmentSource(fFMSource));
    }

    @Override // xt3.InterfaceC83974a
    public GQLFragmentSubmitSource get() {
        return provideGQLFragmentSource(this.module, this.sourceProvider.get());
    }
}

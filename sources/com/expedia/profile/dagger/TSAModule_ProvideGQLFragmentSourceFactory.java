package com.expedia.profile.dagger;

import com.expedia.profile.personalinfo.GQLFragmentSubmitSource;
import com.expedia.profile.repo.TSASource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TSAModule_ProvideGQLFragmentSourceFactory implements InterfaceC86007c<GQLFragmentSubmitSource> {
    private final TSAModule module;
    private final InterfaceC83974a<TSASource> sourceProvider;

    public TSAModule_ProvideGQLFragmentSourceFactory(TSAModule tSAModule, InterfaceC83974a<TSASource> interfaceC83974a) {
        this.module = tSAModule;
        this.sourceProvider = interfaceC83974a;
    }

    public static TSAModule_ProvideGQLFragmentSourceFactory create(TSAModule tSAModule, InterfaceC83974a<TSASource> interfaceC83974a) {
        return new TSAModule_ProvideGQLFragmentSourceFactory(tSAModule, interfaceC83974a);
    }

    public static GQLFragmentSubmitSource provideGQLFragmentSource(TSAModule tSAModule, TSASource tSASource) {
        return (GQLFragmentSubmitSource) C86010f.m270122e(tSAModule.provideGQLFragmentSource(tSASource));
    }

    @Override // xt3.InterfaceC83974a
    public GQLFragmentSubmitSource get() {
        return provideGQLFragmentSource(this.module, this.sourceProvider.get());
    }
}

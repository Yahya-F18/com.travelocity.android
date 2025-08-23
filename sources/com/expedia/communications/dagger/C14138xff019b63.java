package com.expedia.communications.dagger;

import com.expedia.communications.util.ExploreTripsDefaultUrlProvider;
import com.expedia.communications.util.ExploreTripsDefaultUrlProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.communications.dagger.CommunicationsModule_ProvidesExploreTripsDefaultUrlProvider$communications_releaseFactory */
/* loaded from: classes5.dex */
public final class C14138xff019b63 implements InterfaceC86007c<ExploreTripsDefaultUrlProvider> {
    private final InterfaceC83974a<ExploreTripsDefaultUrlProviderImpl> implProvider;
    private final CommunicationsModule module;

    public C14138xff019b63(CommunicationsModule communicationsModule, InterfaceC83974a<ExploreTripsDefaultUrlProviderImpl> interfaceC83974a) {
        this.module = communicationsModule;
        this.implProvider = interfaceC83974a;
    }

    public static C14138xff019b63 create(CommunicationsModule communicationsModule, InterfaceC83974a<ExploreTripsDefaultUrlProviderImpl> interfaceC83974a) {
        return new C14138xff019b63(communicationsModule, interfaceC83974a);
    }

    public static ExploreTripsDefaultUrlProvider providesExploreTripsDefaultUrlProvider$communications_release(CommunicationsModule communicationsModule, ExploreTripsDefaultUrlProviderImpl exploreTripsDefaultUrlProviderImpl) {
        return (ExploreTripsDefaultUrlProvider) C86010f.m270122e(communicationsModule.providesExploreTripsDefaultUrlProvider$communications_release(exploreTripsDefaultUrlProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ExploreTripsDefaultUrlProvider get() {
        return providesExploreTripsDefaultUrlProvider$communications_release(this.module, this.implProvider.get());
    }
}

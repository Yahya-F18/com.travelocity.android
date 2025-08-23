package com.expedia.bookings.dagger;

import com.expedia.bookings.tnl.TnLExperimentCache;
import com.expedia.bookings.tnl.TnLExperimentCacheImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TnlModule_ProvideExperimentLoggerFactory implements InterfaceC86007c<TnLExperimentCache> {
    private final InterfaceC83974a<TnLExperimentCacheImpl> tnLExperimentCacheImplProvider;

    public TnlModule_ProvideExperimentLoggerFactory(InterfaceC83974a<TnLExperimentCacheImpl> interfaceC83974a) {
        this.tnLExperimentCacheImplProvider = interfaceC83974a;
    }

    public static TnlModule_ProvideExperimentLoggerFactory create(InterfaceC83974a<TnLExperimentCacheImpl> interfaceC83974a) {
        return new TnlModule_ProvideExperimentLoggerFactory(interfaceC83974a);
    }

    public static TnLExperimentCache provideExperimentLogger(TnLExperimentCacheImpl tnLExperimentCacheImpl) {
        return (TnLExperimentCache) C86010f.m270122e(TnlModule.INSTANCE.provideExperimentLogger(tnLExperimentCacheImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TnLExperimentCache get() {
        return provideExperimentLogger(this.tnLExperimentCacheImplProvider.get());
    }
}

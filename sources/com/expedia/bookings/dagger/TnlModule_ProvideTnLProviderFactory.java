package com.expedia.bookings.dagger;

import com.expedia.bookings.tnl.TnLEvaluatorImpl;
import com.expedia.bookings.tnl.TnLProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TnlModule_ProvideTnLProviderFactory implements InterfaceC86007c<TnLProvider> {
    private final InterfaceC83974a<TnLEvaluatorImpl> implProvider;

    public TnlModule_ProvideTnLProviderFactory(InterfaceC83974a<TnLEvaluatorImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static TnlModule_ProvideTnLProviderFactory create(InterfaceC83974a<TnLEvaluatorImpl> interfaceC83974a) {
        return new TnlModule_ProvideTnLProviderFactory(interfaceC83974a);
    }

    public static TnLProvider provideTnLProvider(TnLEvaluatorImpl tnLEvaluatorImpl) {
        return (TnLProvider) C86010f.m270122e(TnlModule.INSTANCE.provideTnLProvider(tnLEvaluatorImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TnLProvider get() {
        return provideTnLProvider(this.implProvider.get());
    }
}

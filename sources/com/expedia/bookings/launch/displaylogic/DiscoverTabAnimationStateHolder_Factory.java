package com.expedia.bookings.launch.displaylogic;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DiscoverTabAnimationStateHolder_Factory implements InterfaceC86007c<DiscoverTabAnimationStateHolder> {
    private final InterfaceC83974a<InterfaceC84103o0> mainScopeProvider;
    private final InterfaceC83974a<PersistenceProvider> persistenceProvider;

    public DiscoverTabAnimationStateHolder_Factory(InterfaceC83974a<PersistenceProvider> interfaceC83974a, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a2) {
        this.persistenceProvider = interfaceC83974a;
        this.mainScopeProvider = interfaceC83974a2;
    }

    public static DiscoverTabAnimationStateHolder_Factory create(InterfaceC83974a<PersistenceProvider> interfaceC83974a, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a2) {
        return new DiscoverTabAnimationStateHolder_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static DiscoverTabAnimationStateHolder newInstance(PersistenceProvider persistenceProvider, InterfaceC84103o0 interfaceC84103o0) {
        return new DiscoverTabAnimationStateHolder(persistenceProvider, interfaceC84103o0);
    }

    @Override // xt3.InterfaceC83974a
    public DiscoverTabAnimationStateHolder get() {
        return newInstance(this.persistenceProvider.get(), this.mainScopeProvider.get());
    }
}

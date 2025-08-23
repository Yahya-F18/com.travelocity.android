package com.expedia.p125lx.search;

import com.expedia.p125lx.dependency.LXDependencySource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LXSearchActivityViewModel_Factory implements InterfaceC86007c<LXSearchActivityViewModel> {
    private final InterfaceC83974a<LXDependencySource> lxDependencySourceProvider;

    public LXSearchActivityViewModel_Factory(InterfaceC83974a<LXDependencySource> interfaceC83974a) {
        this.lxDependencySourceProvider = interfaceC83974a;
    }

    public static LXSearchActivityViewModel_Factory create(InterfaceC83974a<LXDependencySource> interfaceC83974a) {
        return new LXSearchActivityViewModel_Factory(interfaceC83974a);
    }

    public static LXSearchActivityViewModel newInstance(LXDependencySource lXDependencySource) {
        return new LXSearchActivityViewModel(lXDependencySource);
    }

    @Override // xt3.InterfaceC83974a
    public LXSearchActivityViewModel get() {
        return newInstance(this.lxDependencySourceProvider.get());
    }
}

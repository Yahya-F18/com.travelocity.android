package com.expedia.profile.utils;

import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PositionObserver_Factory implements InterfaceC86007c<PositionObserver> {
    private final InterfaceC83974a<InterfaceC84103o0> scopeProvider;

    public PositionObserver_Factory(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a) {
        this.scopeProvider = interfaceC83974a;
    }

    public static PositionObserver_Factory create(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a) {
        return new PositionObserver_Factory(interfaceC83974a);
    }

    public static PositionObserver newInstance(InterfaceC84103o0 interfaceC84103o0) {
        return new PositionObserver(interfaceC84103o0);
    }

    @Override // xt3.InterfaceC83974a
    public PositionObserver get() {
        return newInstance(this.scopeProvider.get());
    }
}

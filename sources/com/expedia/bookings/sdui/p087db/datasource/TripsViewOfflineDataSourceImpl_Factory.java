package com.expedia.bookings.sdui.p087db.datasource;

import com.expedia.bookings.sdui.p087db.dao.TripsViewDao;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsViewOfflineDataSourceImpl_Factory implements InterfaceC86007c<TripsViewOfflineDataSourceImpl> {
    private final InterfaceC83974a<TripsViewDao> daoProvider;
    private final InterfaceC83974a<InterfaceC84103o0> scopeProvider;

    public TripsViewOfflineDataSourceImpl_Factory(InterfaceC83974a<TripsViewDao> interfaceC83974a, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a2) {
        this.daoProvider = interfaceC83974a;
        this.scopeProvider = interfaceC83974a2;
    }

    public static TripsViewOfflineDataSourceImpl_Factory create(InterfaceC83974a<TripsViewDao> interfaceC83974a, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a2) {
        return new TripsViewOfflineDataSourceImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripsViewOfflineDataSourceImpl newInstance(TripsViewDao tripsViewDao, InterfaceC84103o0 interfaceC84103o0) {
        return new TripsViewOfflineDataSourceImpl(tripsViewDao, interfaceC84103o0);
    }

    @Override // xt3.InterfaceC83974a
    public TripsViewOfflineDataSourceImpl get() {
        return newInstance(this.daoProvider.get(), this.scopeProvider.get());
    }
}

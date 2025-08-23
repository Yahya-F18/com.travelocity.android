package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.takeover.TakeOverDataStore;
import com.expedia.bookings.growth.takeover.TakeOverDataStoreImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TakeOverModule_TakeOverDataStoreFactory implements InterfaceC86007c<TakeOverDataStore> {
    private final InterfaceC83974a<TakeOverDataStoreImpl> implProvider;
    private final TakeOverModule module;

    public TakeOverModule_TakeOverDataStoreFactory(TakeOverModule takeOverModule, InterfaceC83974a<TakeOverDataStoreImpl> interfaceC83974a) {
        this.module = takeOverModule;
        this.implProvider = interfaceC83974a;
    }

    public static TakeOverModule_TakeOverDataStoreFactory create(TakeOverModule takeOverModule, InterfaceC83974a<TakeOverDataStoreImpl> interfaceC83974a) {
        return new TakeOverModule_TakeOverDataStoreFactory(takeOverModule, interfaceC83974a);
    }

    public static TakeOverDataStore takeOverDataStore(TakeOverModule takeOverModule, TakeOverDataStoreImpl takeOverDataStoreImpl) {
        return (TakeOverDataStore) C86010f.m270122e(takeOverModule.takeOverDataStore(takeOverDataStoreImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TakeOverDataStore get() {
        return takeOverDataStore(this.module, this.implProvider.get());
    }
}

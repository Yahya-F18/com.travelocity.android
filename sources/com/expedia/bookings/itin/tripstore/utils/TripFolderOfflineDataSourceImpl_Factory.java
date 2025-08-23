package com.expedia.bookings.itin.tripstore.utils;

import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripFolderOfflineDataSourceImpl_Factory implements InterfaceC86007c<TripFolderOfflineDataSourceImpl> {
    private final InterfaceC83974a<AbstractC84087k0> dispatcherProvider;
    private final InterfaceC83974a<FolderProvider> folderReaderProvider;

    public TripFolderOfflineDataSourceImpl_Factory(InterfaceC83974a<FolderProvider> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2) {
        this.folderReaderProvider = interfaceC83974a;
        this.dispatcherProvider = interfaceC83974a2;
    }

    public static TripFolderOfflineDataSourceImpl_Factory create(InterfaceC83974a<FolderProvider> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2) {
        return new TripFolderOfflineDataSourceImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripFolderOfflineDataSourceImpl newInstance(FolderProvider folderProvider, AbstractC84087k0 abstractC84087k0) {
        return new TripFolderOfflineDataSourceImpl(folderProvider, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public TripFolderOfflineDataSourceImpl get() {
        return newInstance(this.folderReaderProvider.get(), this.dispatcherProvider.get());
    }
}

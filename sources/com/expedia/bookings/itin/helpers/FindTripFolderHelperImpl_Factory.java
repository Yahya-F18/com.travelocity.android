package com.expedia.bookings.itin.helpers;

import com.expedia.bookings.itin.tripstore.utils.FolderProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FindTripFolderHelperImpl_Factory implements InterfaceC86007c<FindTripFolderHelperImpl> {
    private final InterfaceC83974a<FolderProvider> jsonToFolderUtilProvider;

    public FindTripFolderHelperImpl_Factory(InterfaceC83974a<FolderProvider> interfaceC83974a) {
        this.jsonToFolderUtilProvider = interfaceC83974a;
    }

    public static FindTripFolderHelperImpl_Factory create(InterfaceC83974a<FolderProvider> interfaceC83974a) {
        return new FindTripFolderHelperImpl_Factory(interfaceC83974a);
    }

    public static FindTripFolderHelperImpl newInstance(FolderProvider folderProvider) {
        return new FindTripFolderHelperImpl(folderProvider);
    }

    @Override // xt3.InterfaceC83974a
    public FindTripFolderHelperImpl get() {
        return newInstance(this.jsonToFolderUtilProvider.get());
    }
}

package com.expedia.bookings.itin.utils;

import com.expedia.bookings.itin.helpers.FindTripFolderHelper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GuestAndSharedHelperImpl_Factory implements InterfaceC86007c<GuestAndSharedHelperImpl> {
    private final InterfaceC83974a<FindTripFolderHelper> findTripFolderHelperProvider;

    public GuestAndSharedHelperImpl_Factory(InterfaceC83974a<FindTripFolderHelper> interfaceC83974a) {
        this.findTripFolderHelperProvider = interfaceC83974a;
    }

    public static GuestAndSharedHelperImpl_Factory create(InterfaceC83974a<FindTripFolderHelper> interfaceC83974a) {
        return new GuestAndSharedHelperImpl_Factory(interfaceC83974a);
    }

    public static GuestAndSharedHelperImpl newInstance(FindTripFolderHelper findTripFolderHelper) {
        return new GuestAndSharedHelperImpl(findTripFolderHelper);
    }

    @Override // xt3.InterfaceC83974a
    public GuestAndSharedHelperImpl get() {
        return newInstance(this.findTripFolderHelperProvider.get());
    }
}

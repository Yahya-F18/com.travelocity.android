package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.helpers.FindTripFolderHelper;
import com.expedia.bookings.itin.helpers.FindTripFolderHelperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideFindTripFolderHelperFactory implements InterfaceC86007c<FindTripFolderHelper> {
    private final InterfaceC83974a<FindTripFolderHelperImpl> implProvider;

    public AppModule_ProvideFindTripFolderHelperFactory(InterfaceC83974a<FindTripFolderHelperImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideFindTripFolderHelperFactory create(InterfaceC83974a<FindTripFolderHelperImpl> interfaceC83974a) {
        return new AppModule_ProvideFindTripFolderHelperFactory(interfaceC83974a);
    }

    public static FindTripFolderHelper provideFindTripFolderHelper(FindTripFolderHelperImpl findTripFolderHelperImpl) {
        return (FindTripFolderHelper) C86010f.m270122e(AppModule.INSTANCE.provideFindTripFolderHelper(findTripFolderHelperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FindTripFolderHelper get() {
        return provideFindTripFolderHelper(this.implProvider.get());
    }
}

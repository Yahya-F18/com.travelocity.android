package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.utils.ItinFolderDetailsResponseStorageUtil;
import com.expedia.bookings.itin.confirmation.utils.ItinFolderDetailsResponseStorageUtilImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripModule_ProvideItinFolderDetailsResponseStorageUtilFactory implements InterfaceC86007c<ItinFolderDetailsResponseStorageUtil> {
    private final TripModule module;
    private final InterfaceC83974a<ItinFolderDetailsResponseStorageUtilImpl> utilProvider;

    public TripModule_ProvideItinFolderDetailsResponseStorageUtilFactory(TripModule tripModule, InterfaceC83974a<ItinFolderDetailsResponseStorageUtilImpl> interfaceC83974a) {
        this.module = tripModule;
        this.utilProvider = interfaceC83974a;
    }

    public static TripModule_ProvideItinFolderDetailsResponseStorageUtilFactory create(TripModule tripModule, InterfaceC83974a<ItinFolderDetailsResponseStorageUtilImpl> interfaceC83974a) {
        return new TripModule_ProvideItinFolderDetailsResponseStorageUtilFactory(tripModule, interfaceC83974a);
    }

    public static ItinFolderDetailsResponseStorageUtil provideItinFolderDetailsResponseStorageUtil(TripModule tripModule, ItinFolderDetailsResponseStorageUtilImpl itinFolderDetailsResponseStorageUtilImpl) {
        return (ItinFolderDetailsResponseStorageUtil) C86010f.m270122e(tripModule.provideItinFolderDetailsResponseStorageUtil(itinFolderDetailsResponseStorageUtilImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinFolderDetailsResponseStorageUtil get() {
        return provideItinFolderDetailsResponseStorageUtil(this.module, this.utilProvider.get());
    }
}

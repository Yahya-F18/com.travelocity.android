package com.expedia.bookings.dagger;

import com.expedia.bookings.oneidentity.OneIdentityItemFactory;
import com.expedia.bookings.oneidentity.OneIdentityItemFactoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinConfirmationScreenModule_BindOneIdentityItemFactoryFactory implements InterfaceC86007c<OneIdentityItemFactory> {
    private final InterfaceC83974a<OneIdentityItemFactoryImpl> implProvider;
    private final ItinConfirmationScreenModule module;

    public ItinConfirmationScreenModule_BindOneIdentityItemFactoryFactory(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<OneIdentityItemFactoryImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.implProvider = interfaceC83974a;
    }

    public static OneIdentityItemFactory bindOneIdentityItemFactory(ItinConfirmationScreenModule itinConfirmationScreenModule, OneIdentityItemFactoryImpl oneIdentityItemFactoryImpl) {
        return (OneIdentityItemFactory) C86010f.m270122e(itinConfirmationScreenModule.bindOneIdentityItemFactory(oneIdentityItemFactoryImpl));
    }

    public static ItinConfirmationScreenModule_BindOneIdentityItemFactoryFactory create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<OneIdentityItemFactoryImpl> interfaceC83974a) {
        return new ItinConfirmationScreenModule_BindOneIdentityItemFactoryFactory(itinConfirmationScreenModule, interfaceC83974a);
    }

    @Override // xt3.InterfaceC83974a
    public OneIdentityItemFactory get() {
        return bindOneIdentityItemFactory(this.module, this.implProvider.get());
    }
}

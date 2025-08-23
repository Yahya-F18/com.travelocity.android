package com.expedia.bookings.dagger;

import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideAnchorUrl$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10825x8e84cd1d implements InterfaceC86007c<String> {
    private final InterfaceC83974a<ItinConfirmationType> confirmationTypeProvider;
    private final ItinConfirmationScreenModule module;

    public C10825x8e84cd1d(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationType> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.confirmationTypeProvider = interfaceC83974a;
    }

    public static C10825x8e84cd1d create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationType> interfaceC83974a) {
        return new C10825x8e84cd1d(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static String provideAnchorUrl$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, ItinConfirmationType itinConfirmationType) {
        return (String) C86010f.m270122e(itinConfirmationScreenModule.provideAnchorUrl$trips_release(itinConfirmationType));
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return provideAnchorUrl$trips_release(this.module, this.confirmationTypeProvider.get());
    }
}

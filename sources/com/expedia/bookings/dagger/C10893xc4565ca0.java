package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationFolderIdFetchEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideOrderConfirmationViewItineraryEvent$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10893xc4565ca0 implements InterfaceC86007c<SystemEvent> {
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<ItinConfirmationFolderIdFetchEvent> systemEventProvider;

    public C10893xc4565ca0(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationFolderIdFetchEvent> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.systemEventProvider = interfaceC83974a;
    }

    public static C10893xc4565ca0 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationFolderIdFetchEvent> interfaceC83974a) {
        return new C10893xc4565ca0(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static SystemEvent provideOrderConfirmationViewItineraryEvent$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, ItinConfirmationFolderIdFetchEvent itinConfirmationFolderIdFetchEvent) {
        return (SystemEvent) C86010f.m270122e(itinConfirmationScreenModule.provideOrderConfirmationViewItineraryEvent$trips_release(itinConfirmationFolderIdFetchEvent));
    }

    @Override // xt3.InterfaceC83974a
    public SystemEvent get() {
        return provideOrderConfirmationViewItineraryEvent$trips_release(this.module, this.systemEventProvider.get());
    }
}

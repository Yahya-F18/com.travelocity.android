package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoHeaderViewModel;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideHotelItinConfirmationTimingInfoHeaderViewModel$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10849xfb554873 implements InterfaceC86007c<ItinConfirmationTimingInfoHeaderViewModel> {
    private final InterfaceC83974a<ItinIdentifier> itinIdentifierProvider;
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;

    public C10849xfb554873(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<ItinIdentifier> interfaceC83974a2) {
        this.module = itinConfirmationScreenModule;
        this.repositoryProvider = interfaceC83974a;
        this.itinIdentifierProvider = interfaceC83974a2;
    }

    public static C10849xfb554873 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<ItinIdentifier> interfaceC83974a2) {
        return new C10849xfb554873(itinConfirmationScreenModule, interfaceC83974a, interfaceC83974a2);
    }

    /* renamed from: provideHotelItinConfirmationTimingInfoHeaderViewModel$trips_release */
    public static ItinConfirmationTimingInfoHeaderViewModel m40738x40d13959(ItinConfirmationScreenModule itinConfirmationScreenModule, ItinConfirmationRepository itinConfirmationRepository, ItinIdentifier itinIdentifier) {
        return (ItinConfirmationTimingInfoHeaderViewModel) C86010f.m270122e(itinConfirmationScreenModule.m40727x40d13959(itinConfirmationRepository, itinIdentifier));
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationTimingInfoHeaderViewModel get() {
        return m40738x40d13959(this.module, this.repositoryProvider.get(), this.itinIdentifierProvider.get());
    }
}

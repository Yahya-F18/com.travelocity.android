package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.earnedmessaging.ItinConfirmationEarnedMessagingViewModel;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideEarnedMessagingViewModel$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10839x2aa8a2 implements InterfaceC86007c<ItinConfirmationEarnedMessagingViewModel> {
    private final InterfaceC83974a<ItinConfirmationTracking> confirmationTrackingProvider;
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;

    public C10839x2aa8a2(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a2) {
        this.module = itinConfirmationScreenModule;
        this.repositoryProvider = interfaceC83974a;
        this.confirmationTrackingProvider = interfaceC83974a2;
    }

    public static C10839x2aa8a2 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a2) {
        return new C10839x2aa8a2(itinConfirmationScreenModule, interfaceC83974a, interfaceC83974a2);
    }

    public static ItinConfirmationEarnedMessagingViewModel provideEarnedMessagingViewModel$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, ItinConfirmationRepository itinConfirmationRepository, ItinConfirmationTracking itinConfirmationTracking) {
        return (ItinConfirmationEarnedMessagingViewModel) C86010f.m270122e(itinConfirmationScreenModule.provideEarnedMessagingViewModel$trips_release(itinConfirmationRepository, itinConfirmationTracking));
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationEarnedMessagingViewModel get() {
        return provideEarnedMessagingViewModel$trips_release(this.module, this.repositoryProvider.get(), this.confirmationTrackingProvider.get());
    }
}

package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepositoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinConfirmationRepository$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10868x42abfe0a implements InterfaceC86007c<ItinConfirmationRepository> {
    private final InterfaceC83974a<ItinConfirmationRepositoryImpl> itinConfirmationRepositoryProvider;
    private final ItinConfirmationScreenModule module;

    public C10868x42abfe0a(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationRepositoryImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.itinConfirmationRepositoryProvider = interfaceC83974a;
    }

    public static C10868x42abfe0a create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationRepositoryImpl> interfaceC83974a) {
        return new C10868x42abfe0a(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static ItinConfirmationRepository provideItinConfirmationRepository$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, ItinConfirmationRepositoryImpl itinConfirmationRepositoryImpl) {
        return (ItinConfirmationRepository) C86010f.m270122e(itinConfirmationScreenModule.provideItinConfirmationRepository$trips_release(itinConfirmationRepositoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationRepository get() {
        return provideItinConfirmationRepository$trips_release(this.module, this.itinConfirmationRepositoryProvider.get());
    }
}

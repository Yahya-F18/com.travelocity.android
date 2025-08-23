package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.common.ItinConfirmationDividerViewModel;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinConfirmationDividerViewModel$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10860xc3581289 implements InterfaceC86007c<ItinConfirmationDividerViewModel> {
    private final ItinConfirmationScreenModule module;

    public C10860xc3581289(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10860xc3581289 create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10860xc3581289(itinConfirmationScreenModule);
    }

    public static ItinConfirmationDividerViewModel provideItinConfirmationDividerViewModel$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (ItinConfirmationDividerViewModel) C86010f.m270122e(itinConfirmationScreenModule.provideItinConfirmationDividerViewModel$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationDividerViewModel get() {
        return provideItinConfirmationDividerViewModel$trips_release(this.module);
    }
}

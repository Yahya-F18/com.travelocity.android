package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.common.ItinSlimConfirmationTextViewModel;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinSlimConfirmationTextViewModel$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10883xd771d342 implements InterfaceC86007c<ItinSlimConfirmationTextViewModel> {
    private final ItinConfirmationScreenModule module;

    public C10883xd771d342(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10883xd771d342 create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10883xd771d342(itinConfirmationScreenModule);
    }

    public static ItinSlimConfirmationTextViewModel provideItinSlimConfirmationTextViewModel$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (ItinSlimConfirmationTextViewModel) C86010f.m270122e(itinConfirmationScreenModule.provideItinSlimConfirmationTextViewModel$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public ItinSlimConfirmationTextViewModel get() {
        return provideItinSlimConfirmationTextViewModel$trips_release(this.module);
    }
}

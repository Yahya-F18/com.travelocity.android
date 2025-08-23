package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinConfirmationSpacingDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10872xe0625db4 implements InterfaceC86007c<IViewAdapterDelegate> {
    private final ItinConfirmationScreenModule module;

    public C10872xe0625db4(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10872xe0625db4 create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10872xe0625db4(itinConfirmationScreenModule);
    }

    public static IViewAdapterDelegate provideItinConfirmationSpacingDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideItinConfirmationSpacingDelegate$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideItinConfirmationSpacingDelegate$trips_release(this.module);
    }
}

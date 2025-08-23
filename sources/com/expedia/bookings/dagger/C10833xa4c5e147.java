package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideCollisionProtectionDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10833xa4c5e147 implements InterfaceC86007c<IViewAdapterDelegate> {
    private final ItinConfirmationScreenModule module;

    public C10833xa4c5e147(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10833xa4c5e147 create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10833xa4c5e147(itinConfirmationScreenModule);
    }

    public static IViewAdapterDelegate provideCollisionProtectionDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideCollisionProtectionDelegate$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideCollisionProtectionDelegate$trips_release(this.module);
    }
}

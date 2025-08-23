package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinConfirmationEarnedMessagingDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10861xee371fea implements InterfaceC86007c<IViewAdapterDelegate> {
    private final ItinConfirmationScreenModule module;

    public C10861xee371fea(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10861xee371fea create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10861xee371fea(itinConfirmationScreenModule);
    }

    public static IViewAdapterDelegate provideItinConfirmationEarnedMessagingDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideItinConfirmationEarnedMessagingDelegate$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideItinConfirmationEarnedMessagingDelegate$trips_release(this.module);
    }
}

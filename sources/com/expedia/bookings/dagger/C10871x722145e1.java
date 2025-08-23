package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinConfirmationShareTripButtonDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10871x722145e1 implements InterfaceC86007c<IViewAdapterDelegate> {
    private final InterfaceC83974a<EGLayoutInflater> inflaterSourceProvider;
    private final ItinConfirmationScreenModule module;

    public C10871x722145e1(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<EGLayoutInflater> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.inflaterSourceProvider = interfaceC83974a;
    }

    public static C10871x722145e1 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<EGLayoutInflater> interfaceC83974a) {
        return new C10871x722145e1(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static IViewAdapterDelegate provideItinConfirmationShareTripButtonDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, EGLayoutInflater eGLayoutInflater) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideItinConfirmationShareTripButtonDelegate$trips_release(eGLayoutInflater));
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideItinConfirmationShareTripButtonDelegate$trips_release(this.module, this.inflaterSourceProvider.get());
    }
}

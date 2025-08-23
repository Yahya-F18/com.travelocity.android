package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import com.expedia.trips.common.navigation.TripsNavigator;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinConfirmationTripsAttachSavings$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10875xbb47a66e implements InterfaceC86007c<IViewAdapterDelegate> {
    private final InterfaceC83974a<EGLayoutInflater> inflaterSourceProvider;
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<TripsNavigator> tripsNavigatorProvider;

    public C10875xbb47a66e(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<EGLayoutInflater> interfaceC83974a, InterfaceC83974a<TripsNavigator> interfaceC83974a2) {
        this.module = itinConfirmationScreenModule;
        this.inflaterSourceProvider = interfaceC83974a;
        this.tripsNavigatorProvider = interfaceC83974a2;
    }

    public static C10875xbb47a66e create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<EGLayoutInflater> interfaceC83974a, InterfaceC83974a<TripsNavigator> interfaceC83974a2) {
        return new C10875xbb47a66e(itinConfirmationScreenModule, interfaceC83974a, interfaceC83974a2);
    }

    public static IViewAdapterDelegate provideItinConfirmationTripsAttachSavings$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, EGLayoutInflater eGLayoutInflater, TripsNavigator tripsNavigator) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideItinConfirmationTripsAttachSavings$trips_release(eGLayoutInflater, tripsNavigator));
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideItinConfirmationTripsAttachSavings$trips_release(this.module, this.inflaterSourceProvider.get(), this.tripsNavigatorProvider.get());
    }
}

package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinConfirmationAttachBannerDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10858x115caf5e implements InterfaceC86007c<IViewAdapterDelegate> {
    private final InterfaceC83974a<ItinConfirmationTracking> analyticsTrackingProvider;
    private final InterfaceC83974a<DeepLinkActionHandler> deepLinkActionHandlerProvider;
    private final InterfaceC83974a<EGLayoutInflater> inflaterSourceProvider;
    private final ItinConfirmationScreenModule module;

    public C10858x115caf5e(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<EGLayoutInflater> interfaceC83974a, InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a2, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a3) {
        this.module = itinConfirmationScreenModule;
        this.inflaterSourceProvider = interfaceC83974a;
        this.deepLinkActionHandlerProvider = interfaceC83974a2;
        this.analyticsTrackingProvider = interfaceC83974a3;
    }

    public static C10858x115caf5e create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<EGLayoutInflater> interfaceC83974a, InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a2, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a3) {
        return new C10858x115caf5e(itinConfirmationScreenModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static IViewAdapterDelegate provideItinConfirmationAttachBannerDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, EGLayoutInflater eGLayoutInflater, DeepLinkActionHandler deepLinkActionHandler, ItinConfirmationTracking itinConfirmationTracking) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideItinConfirmationAttachBannerDelegate$trips_release(eGLayoutInflater, deepLinkActionHandler, itinConfirmationTracking));
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideItinConfirmationAttachBannerDelegate$trips_release(this.module, this.inflaterSourceProvider.get(), this.deepLinkActionHandlerProvider.get(), this.analyticsTrackingProvider.get());
    }
}

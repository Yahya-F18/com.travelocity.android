package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinConfirmationOneKeyBannerDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10862x72c5d70a implements InterfaceC86007c<IViewAdapterDelegate> {
    private final InterfaceC83974a<DeepLinkActionHandler> actionHandlerProvider;
    private final InterfaceC83974a<EGLayoutInflater> inflaterSourceProvider;
    private final ItinConfirmationScreenModule module;

    public C10862x72c5d70a(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<EGLayoutInflater> interfaceC83974a, InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a2) {
        this.module = itinConfirmationScreenModule;
        this.inflaterSourceProvider = interfaceC83974a;
        this.actionHandlerProvider = interfaceC83974a2;
    }

    public static C10862x72c5d70a create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<EGLayoutInflater> interfaceC83974a, InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a2) {
        return new C10862x72c5d70a(itinConfirmationScreenModule, interfaceC83974a, interfaceC83974a2);
    }

    public static IViewAdapterDelegate provideItinConfirmationOneKeyBannerDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, EGLayoutInflater eGLayoutInflater, DeepLinkActionHandler deepLinkActionHandler) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideItinConfirmationOneKeyBannerDelegate$trips_release(eGLayoutInflater, deepLinkActionHandler));
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideItinConfirmationOneKeyBannerDelegate$trips_release(this.module, this.inflaterSourceProvider.get(), this.actionHandlerProvider.get());
    }
}

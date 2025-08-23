package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.productdescription.ItineraryNumberTextViewModel;
import com.expedia.bookings.itin.confirmation.productdescription.ItineraryNumberTextViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItineraryNumberTextViewModel$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10885x8f748e56 implements InterfaceC86007c<ItineraryNumberTextViewModel> {
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<ItineraryNumberTextViewModelImpl> viewModelProvider;

    public C10885x8f748e56(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItineraryNumberTextViewModelImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10885x8f748e56 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItineraryNumberTextViewModelImpl> interfaceC83974a) {
        return new C10885x8f748e56(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static ItineraryNumberTextViewModel provideItineraryNumberTextViewModel$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, ItineraryNumberTextViewModelImpl itineraryNumberTextViewModelImpl) {
        return (ItineraryNumberTextViewModel) C86010f.m270122e(itinConfirmationScreenModule.provideItineraryNumberTextViewModel$trips_release(itineraryNumberTextViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItineraryNumberTextViewModel get() {
        return provideItineraryNumberTextViewModel$trips_release(this.module, this.viewModelProvider.get());
    }
}

package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.bundle.BundleItinConfirmationViewModelImpl;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinSlimConfirmationViewModelImpl;
import com.expedia.bookings.itin.confirmation.flight.FlightItinConfirmationViewModelImpl;
import com.expedia.bookings.itin.confirmation.hotel.HotelItinConfirmationViewModelImpl;
import com.expedia.bookings.itin.confirmation.p078lx.LxItinConfirmationViewModelImpl;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinConfirmationViewModel$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10878x9edbad98 implements InterfaceC86007c<ItinConfirmationViewModel> {
    private final InterfaceC83974a<BundleItinConfirmationViewModelImpl> bundleConfirmationViewModelProvider;
    private final InterfaceC83974a<ItinConfirmationType> confirmationTypeProvider;
    private final InterfaceC83974a<FlightItinConfirmationViewModelImpl> flightConfirmationViewModelProvider;
    private final InterfaceC83974a<HotelItinConfirmationViewModelImpl> hotelConfirmationViewModelProvider;
    private final InterfaceC83974a<LxItinConfirmationViewModelImpl> lxConfirmationViewModelProvider;
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<ItinSlimConfirmationViewModelImpl> slimFallbackViewModelProvider;

    public C10878x9edbad98(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationType> interfaceC83974a, InterfaceC83974a<HotelItinConfirmationViewModelImpl> interfaceC83974a2, InterfaceC83974a<FlightItinConfirmationViewModelImpl> interfaceC83974a3, InterfaceC83974a<BundleItinConfirmationViewModelImpl> interfaceC83974a4, InterfaceC83974a<LxItinConfirmationViewModelImpl> interfaceC83974a5, InterfaceC83974a<ItinSlimConfirmationViewModelImpl> interfaceC83974a6) {
        this.module = itinConfirmationScreenModule;
        this.confirmationTypeProvider = interfaceC83974a;
        this.hotelConfirmationViewModelProvider = interfaceC83974a2;
        this.flightConfirmationViewModelProvider = interfaceC83974a3;
        this.bundleConfirmationViewModelProvider = interfaceC83974a4;
        this.lxConfirmationViewModelProvider = interfaceC83974a5;
        this.slimFallbackViewModelProvider = interfaceC83974a6;
    }

    public static C10878x9edbad98 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationType> interfaceC83974a, InterfaceC83974a<HotelItinConfirmationViewModelImpl> interfaceC83974a2, InterfaceC83974a<FlightItinConfirmationViewModelImpl> interfaceC83974a3, InterfaceC83974a<BundleItinConfirmationViewModelImpl> interfaceC83974a4, InterfaceC83974a<LxItinConfirmationViewModelImpl> interfaceC83974a5, InterfaceC83974a<ItinSlimConfirmationViewModelImpl> interfaceC83974a6) {
        return new C10878x9edbad98(itinConfirmationScreenModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static ItinConfirmationViewModel provideItinConfirmationViewModel$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, ItinConfirmationType itinConfirmationType, HotelItinConfirmationViewModelImpl hotelItinConfirmationViewModelImpl, FlightItinConfirmationViewModelImpl flightItinConfirmationViewModelImpl, BundleItinConfirmationViewModelImpl bundleItinConfirmationViewModelImpl, LxItinConfirmationViewModelImpl lxItinConfirmationViewModelImpl, ItinSlimConfirmationViewModelImpl itinSlimConfirmationViewModelImpl) {
        return (ItinConfirmationViewModel) C86010f.m270122e(itinConfirmationScreenModule.provideItinConfirmationViewModel$trips_release(itinConfirmationType, hotelItinConfirmationViewModelImpl, flightItinConfirmationViewModelImpl, bundleItinConfirmationViewModelImpl, lxItinConfirmationViewModelImpl, itinSlimConfirmationViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationViewModel get() {
        return provideItinConfirmationViewModel$trips_release(this.module, this.confirmationTypeProvider.get(), this.hotelConfirmationViewModelProvider.get(), this.flightConfirmationViewModelProvider.get(), this.bundleConfirmationViewModelProvider.get(), this.lxConfirmationViewModelProvider.get(), this.slimFallbackViewModelProvider.get());
    }
}

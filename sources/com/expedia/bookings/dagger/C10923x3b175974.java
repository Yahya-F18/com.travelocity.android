package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.pricing.rewards.activity.FlightItinViewReceiptViewModelImpl;
import com.expedia.bookings.itin.common.viewreceipt.ItinViewReceiptViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideFlightItinViewReceiptViewModel$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10923x3b175974 implements InterfaceC86007c<ItinViewReceiptViewModel> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<FlightItinViewReceiptViewModelImpl> viewModelProvider;

    public C10923x3b175974(ItinScreenModule itinScreenModule, InterfaceC83974a<FlightItinViewReceiptViewModelImpl> interfaceC83974a) {
        this.module = itinScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10923x3b175974 create(ItinScreenModule itinScreenModule, InterfaceC83974a<FlightItinViewReceiptViewModelImpl> interfaceC83974a) {
        return new C10923x3b175974(itinScreenModule, interfaceC83974a);
    }

    public static ItinViewReceiptViewModel provideFlightItinViewReceiptViewModel$project_travelocityRelease(ItinScreenModule itinScreenModule, FlightItinViewReceiptViewModelImpl flightItinViewReceiptViewModelImpl) {
        return (ItinViewReceiptViewModel) C86010f.m270122e(itinScreenModule.provideFlightItinViewReceiptViewModel$project_travelocityRelease(flightItinViewReceiptViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinViewReceiptViewModel get() {
        return provideFlightItinViewReceiptViewModel$project_travelocityRelease(this.module, this.viewModelProvider.get());
    }
}

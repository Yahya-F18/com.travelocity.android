package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.viewreceipt.ItinViewReceiptViewModel;
import com.expedia.bookings.itin.hotel.details.viewreceipt.HotelItinViewReceiptViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideHotelItinViewReceiptViewModel$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10928x257a1e24 implements InterfaceC86007c<ItinViewReceiptViewModel> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<HotelItinViewReceiptViewModel> viewModelProvider;

    public C10928x257a1e24(ItinScreenModule itinScreenModule, InterfaceC83974a<HotelItinViewReceiptViewModel> interfaceC83974a) {
        this.module = itinScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10928x257a1e24 create(ItinScreenModule itinScreenModule, InterfaceC83974a<HotelItinViewReceiptViewModel> interfaceC83974a) {
        return new C10928x257a1e24(itinScreenModule, interfaceC83974a);
    }

    public static ItinViewReceiptViewModel provideHotelItinViewReceiptViewModel$project_travelocityRelease(ItinScreenModule itinScreenModule, HotelItinViewReceiptViewModel hotelItinViewReceiptViewModel) {
        return (ItinViewReceiptViewModel) C86010f.m270122e(itinScreenModule.provideHotelItinViewReceiptViewModel$project_travelocityRelease(hotelItinViewReceiptViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public ItinViewReceiptViewModel get() {
        return provideHotelItinViewReceiptViewModel$project_travelocityRelease(this.module, this.viewModelProvider.get());
    }
}

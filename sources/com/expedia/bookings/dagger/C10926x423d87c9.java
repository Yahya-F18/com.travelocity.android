package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.cancelledmessage.CancelledMessageWidgetViewModel;
import com.expedia.bookings.itin.hotel.cancelledmessage.HotelItinCancelledMessageWidgetViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideHotelItinCancelledMessageWidgetViewModel$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10926x423d87c9 implements InterfaceC86007c<CancelledMessageWidgetViewModel> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<HotelItinCancelledMessageWidgetViewModel> vmProvider;

    public C10926x423d87c9(ItinScreenModule itinScreenModule, InterfaceC83974a<HotelItinCancelledMessageWidgetViewModel> interfaceC83974a) {
        this.module = itinScreenModule;
        this.vmProvider = interfaceC83974a;
    }

    public static C10926x423d87c9 create(ItinScreenModule itinScreenModule, InterfaceC83974a<HotelItinCancelledMessageWidgetViewModel> interfaceC83974a) {
        return new C10926x423d87c9(itinScreenModule, interfaceC83974a);
    }

    /* renamed from: provideHotelItinCancelledMessageWidgetViewModel$project_travelocityRelease */
    public static CancelledMessageWidgetViewModel m40774xf5272f0a(ItinScreenModule itinScreenModule, HotelItinCancelledMessageWidgetViewModel hotelItinCancelledMessageWidgetViewModel) {
        return (CancelledMessageWidgetViewModel) C86010f.m270122e(itinScreenModule.m40758xf5272f0a(hotelItinCancelledMessageWidgetViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public CancelledMessageWidgetViewModel get() {
        return m40774xf5272f0a(this.module, this.vmProvider.get());
    }
}

package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.car.cancelledmessage.CarItinCancelledMessageWidgetViewModel;
import com.expedia.bookings.itin.common.cancelledmessage.CancelledMessageWidgetViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideCarItinCancelledMessageWidgetViewModel$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10908x93074029 implements InterfaceC86007c<CancelledMessageWidgetViewModel> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<CarItinCancelledMessageWidgetViewModel> vmProvider;

    public C10908x93074029(ItinScreenModule itinScreenModule, InterfaceC83974a<CarItinCancelledMessageWidgetViewModel> interfaceC83974a) {
        this.module = itinScreenModule;
        this.vmProvider = interfaceC83974a;
    }

    public static C10908x93074029 create(ItinScreenModule itinScreenModule, InterfaceC83974a<CarItinCancelledMessageWidgetViewModel> interfaceC83974a) {
        return new C10908x93074029(itinScreenModule, interfaceC83974a);
    }

    /* renamed from: provideCarItinCancelledMessageWidgetViewModel$project_travelocityRelease */
    public static CancelledMessageWidgetViewModel m40763x3240d0ea(ItinScreenModule itinScreenModule, CarItinCancelledMessageWidgetViewModel carItinCancelledMessageWidgetViewModel) {
        return (CancelledMessageWidgetViewModel) C86010f.m270122e(itinScreenModule.m40747x3240d0ea(carItinCancelledMessageWidgetViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public CancelledMessageWidgetViewModel get() {
        return m40763x3240d0ea(this.module, this.vmProvider.get());
    }
}

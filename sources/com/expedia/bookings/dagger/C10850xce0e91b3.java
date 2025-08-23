package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoHeaderViewModel;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import kotlin.jvm.functions.Function1;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideHotelItinConfirmationTimingInfoHeaderViewModelFactory$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10850xce0e91b3 implements InterfaceC86007c<Function1<ItinHotel, ItinConfirmationTimingInfoHeaderViewModel>> {
    private final ItinConfirmationScreenModule module;

    public C10850xce0e91b3(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10850xce0e91b3 create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10850xce0e91b3(itinConfirmationScreenModule);
    }

    /* renamed from: provideHotelItinConfirmationTimingInfoHeaderViewModelFactory$trips_release */
    public static Function1<ItinHotel, ItinConfirmationTimingInfoHeaderViewModel> m40739x3cd75855(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (Function1) C86010f.m270122e(itinConfirmationScreenModule.m40728x3cd75855());
    }

    @Override // xt3.InterfaceC83974a
    public Function1<ItinHotel, ItinConfirmationTimingInfoHeaderViewModel> get() {
        return m40739x3cd75855(this.module);
    }
}

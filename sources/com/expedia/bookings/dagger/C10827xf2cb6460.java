package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel;
import com.expedia.bookings.itin.tripstore.data.ItinCar;
import kotlin.jvm.functions.Function1;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideCarItinConfirmationTimingInfoViewModelFactory$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10827xf2cb6460 implements InterfaceC86007c<Function1<ItinCar, ItinConfirmationTimingInfoViewModel>> {
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public C10827xf2cb6460(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<StringSource> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.stringSourceProvider = interfaceC83974a;
    }

    public static C10827xf2cb6460 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<StringSource> interfaceC83974a) {
        return new C10827xf2cb6460(itinConfirmationScreenModule, interfaceC83974a);
    }

    /* renamed from: provideCarItinConfirmationTimingInfoViewModelFactory$trips_release */
    public static Function1<ItinCar, ItinConfirmationTimingInfoViewModel> m40734xce4c5c48(ItinConfirmationScreenModule itinConfirmationScreenModule, StringSource stringSource) {
        return (Function1) C86010f.m270122e(itinConfirmationScreenModule.m40723xce4c5c48(stringSource));
    }

    @Override // xt3.InterfaceC83974a
    public Function1<ItinCar, ItinConfirmationTimingInfoViewModel> get() {
        return m40734xce4c5c48(this.module, this.stringSourceProvider.get());
    }
}

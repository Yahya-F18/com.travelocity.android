package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import kotlin.jvm.functions.Function1;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideHotelItinConfirmationTimingInfoViewModelFactory$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10852x485d92c0 implements InterfaceC86007c<Function1<ItinHotel, ItinConfirmationTimingInfoViewModel>> {
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public C10852x485d92c0(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<StringSource> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.stringSourceProvider = interfaceC83974a;
    }

    public static C10852x485d92c0 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<StringSource> interfaceC83974a) {
        return new C10852x485d92c0(itinConfirmationScreenModule, interfaceC83974a);
    }

    /* renamed from: provideHotelItinConfirmationTimingInfoViewModelFactory$trips_release */
    public static Function1<ItinHotel, ItinConfirmationTimingInfoViewModel> m40740xdc5bd268(ItinConfirmationScreenModule itinConfirmationScreenModule, StringSource stringSource) {
        return (Function1) C86010f.m270122e(itinConfirmationScreenModule.m40729xdc5bd268(stringSource));
    }

    @Override // xt3.InterfaceC83974a
    public Function1<ItinHotel, ItinConfirmationTimingInfoViewModel> get() {
        return m40740xdc5bd268(this.module, this.stringSourceProvider.get());
    }
}

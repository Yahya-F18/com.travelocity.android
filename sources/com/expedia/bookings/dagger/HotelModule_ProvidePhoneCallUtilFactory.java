package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.PhoneCallUtil;
import com.expedia.bookings.itin.utils.PhoneCallUtilImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvidePhoneCallUtilFactory implements InterfaceC86007c<PhoneCallUtil> {
    private final InterfaceC83974a<PhoneCallUtilImpl> implProvider;
    private final HotelModule module;

    public HotelModule_ProvidePhoneCallUtilFactory(HotelModule hotelModule, InterfaceC83974a<PhoneCallUtilImpl> interfaceC83974a) {
        this.module = hotelModule;
        this.implProvider = interfaceC83974a;
    }

    public static HotelModule_ProvidePhoneCallUtilFactory create(HotelModule hotelModule, InterfaceC83974a<PhoneCallUtilImpl> interfaceC83974a) {
        return new HotelModule_ProvidePhoneCallUtilFactory(hotelModule, interfaceC83974a);
    }

    public static PhoneCallUtil providePhoneCallUtil(HotelModule hotelModule, PhoneCallUtilImpl phoneCallUtilImpl) {
        return (PhoneCallUtil) C86010f.m270122e(hotelModule.providePhoneCallUtil(phoneCallUtilImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PhoneCallUtil get() {
        return providePhoneCallUtil(this.module, this.implProvider.get());
    }
}

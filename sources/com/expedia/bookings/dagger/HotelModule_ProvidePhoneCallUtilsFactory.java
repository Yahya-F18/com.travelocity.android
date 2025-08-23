package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.itin.utils.PhoneCallUtilImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvidePhoneCallUtilsFactory implements InterfaceC86007c<PhoneCallUtilImpl> {
    private final InterfaceC83974a<Context> contextProvider;
    private final HotelModule module;

    public HotelModule_ProvidePhoneCallUtilsFactory(HotelModule hotelModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = hotelModule;
        this.contextProvider = interfaceC83974a;
    }

    public static HotelModule_ProvidePhoneCallUtilsFactory create(HotelModule hotelModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new HotelModule_ProvidePhoneCallUtilsFactory(hotelModule, interfaceC83974a);
    }

    public static PhoneCallUtilImpl providePhoneCallUtils(HotelModule hotelModule, Context context) {
        return (PhoneCallUtilImpl) C86010f.m270122e(hotelModule.providePhoneCallUtils(context));
    }

    @Override // xt3.InterfaceC83974a
    public PhoneCallUtilImpl get() {
        return providePhoneCallUtils(this.module, this.contextProvider.get());
    }
}

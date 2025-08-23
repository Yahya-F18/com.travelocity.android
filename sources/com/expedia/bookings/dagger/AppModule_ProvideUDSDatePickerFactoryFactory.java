package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.calendar.UDSDatePickerFactory;
import com.expedia.bookings.androidcommon.calendar.UDSDatePickerFactoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideUDSDatePickerFactoryFactory implements InterfaceC86007c<UDSDatePickerFactory> {
    private final InterfaceC83974a<UDSDatePickerFactoryImpl> implProvider;

    public AppModule_ProvideUDSDatePickerFactoryFactory(InterfaceC83974a<UDSDatePickerFactoryImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideUDSDatePickerFactoryFactory create(InterfaceC83974a<UDSDatePickerFactoryImpl> interfaceC83974a) {
        return new AppModule_ProvideUDSDatePickerFactoryFactory(interfaceC83974a);
    }

    public static UDSDatePickerFactory provideUDSDatePickerFactory(UDSDatePickerFactoryImpl uDSDatePickerFactoryImpl) {
        return (UDSDatePickerFactory) C86010f.m270122e(AppModule.INSTANCE.provideUDSDatePickerFactory(uDSDatePickerFactoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public UDSDatePickerFactory get() {
        return provideUDSDatePickerFactory(this.implProvider.get());
    }
}

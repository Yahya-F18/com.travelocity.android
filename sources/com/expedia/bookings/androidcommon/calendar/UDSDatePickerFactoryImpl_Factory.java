package com.expedia.bookings.androidcommon.calendar;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.LocalDateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class UDSDatePickerFactoryImpl_Factory implements InterfaceC86007c<UDSDatePickerFactoryImpl> {
    private final InterfaceC83974a<LocalDateTimeSource> localDateTimeSourceProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public UDSDatePickerFactoryImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<LocalDateTimeSource> interfaceC83974a2, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a3) {
        this.stringSourceProvider = interfaceC83974a;
        this.localDateTimeSourceProvider = interfaceC83974a2;
        this.productFlavourFeatureConfigProvider = interfaceC83974a3;
    }

    public static UDSDatePickerFactoryImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<LocalDateTimeSource> interfaceC83974a2, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a3) {
        return new UDSDatePickerFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static UDSDatePickerFactoryImpl newInstance(StringSource stringSource, LocalDateTimeSource localDateTimeSource, ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        return new UDSDatePickerFactoryImpl(stringSource, localDateTimeSource, productFlavourFeatureConfig);
    }

    @Override // xt3.InterfaceC83974a
    public UDSDatePickerFactoryImpl get() {
        return newInstance(this.stringSourceProvider.get(), this.localDateTimeSourceProvider.get(), this.productFlavourFeatureConfigProvider.get());
    }
}

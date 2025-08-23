package com.expedia.bookings.utils;

import com.expedia.bookings.androidcommon.utils.SettingUtilsWrapper;
import com.expedia.bookings.itin.utils.PrivateDataUtil;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CountryChangeHandler_Factory implements InterfaceC86007c<CountryChangeHandler> {
    private final InterfaceC83974a<PointOfSaleHelper> posHelperProvider;
    private final InterfaceC83974a<PrivateDataUtil> privateDataUtilProvider;
    private final InterfaceC83974a<SettingUtilsWrapper> settingUtilsWrapperProvider;

    public CountryChangeHandler_Factory(InterfaceC83974a<PrivateDataUtil> interfaceC83974a, InterfaceC83974a<PointOfSaleHelper> interfaceC83974a2, InterfaceC83974a<SettingUtilsWrapper> interfaceC83974a3) {
        this.privateDataUtilProvider = interfaceC83974a;
        this.posHelperProvider = interfaceC83974a2;
        this.settingUtilsWrapperProvider = interfaceC83974a3;
    }

    public static CountryChangeHandler_Factory create(InterfaceC83974a<PrivateDataUtil> interfaceC83974a, InterfaceC83974a<PointOfSaleHelper> interfaceC83974a2, InterfaceC83974a<SettingUtilsWrapper> interfaceC83974a3) {
        return new CountryChangeHandler_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CountryChangeHandler newInstance(PrivateDataUtil privateDataUtil, PointOfSaleHelper pointOfSaleHelper, SettingUtilsWrapper settingUtilsWrapper) {
        return new CountryChangeHandler(privateDataUtil, pointOfSaleHelper, settingUtilsWrapper);
    }

    @Override // xt3.InterfaceC83974a
    public CountryChangeHandler get() {
        return newInstance(this.privateDataUtilProvider.get(), this.posHelperProvider.get(), this.settingUtilsWrapperProvider.get());
    }
}

package com.expedia.bookings.cruise.common;

import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.navigation.CruiseNavUtils;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CruiseLauncherImpl_Factory implements InterfaceC86007c<CruiseLauncherImpl> {
    private final InterfaceC83974a<CruiseNavUtils> cruiseNavUtilsProvider;
    private final InterfaceC83974a<IPointOfSale> pointOfSaleProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public CruiseLauncherImpl_Factory(InterfaceC83974a<CruiseNavUtils> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<IPointOfSale> interfaceC83974a3) {
        this.cruiseNavUtilsProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.pointOfSaleProvider = interfaceC83974a3;
    }

    public static CruiseLauncherImpl_Factory create(InterfaceC83974a<CruiseNavUtils> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<IPointOfSale> interfaceC83974a3) {
        return new CruiseLauncherImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CruiseLauncherImpl newInstance(CruiseNavUtils cruiseNavUtils, StringSource stringSource, IPointOfSale iPointOfSale) {
        return new CruiseLauncherImpl(cruiseNavUtils, stringSource, iPointOfSale);
    }

    @Override // xt3.InterfaceC83974a
    public CruiseLauncherImpl get() {
        return newInstance(this.cruiseNavUtilsProvider.get(), this.stringSourceProvider.get(), this.pointOfSaleProvider.get());
    }
}

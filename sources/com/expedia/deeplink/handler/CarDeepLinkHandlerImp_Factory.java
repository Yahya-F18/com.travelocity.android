package com.expedia.deeplink.handler;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarDeepLinkHandlerImp_Factory implements InterfaceC86007c<CarDeepLinkHandlerImp> {

    public static final class InstanceHolder {
        private static final CarDeepLinkHandlerImp_Factory INSTANCE = new CarDeepLinkHandlerImp_Factory();

        private InstanceHolder() {
        }
    }

    public static CarDeepLinkHandlerImp_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CarDeepLinkHandlerImp newInstance() {
        return new CarDeepLinkHandlerImp();
    }

    @Override // xt3.InterfaceC83974a
    public CarDeepLinkHandlerImp get() {
        return newInstance();
    }
}

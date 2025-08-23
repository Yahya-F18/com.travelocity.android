package com.expedia.bookings.androidcommon.egcomponents;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class EGCTypographyItemFactoryImpl_Factory implements InterfaceC86007c<EGCTypographyItemFactoryImpl> {

    public static final class InstanceHolder {
        private static final EGCTypographyItemFactoryImpl_Factory INSTANCE = new EGCTypographyItemFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static EGCTypographyItemFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static EGCTypographyItemFactoryImpl newInstance() {
        return new EGCTypographyItemFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public EGCTypographyItemFactoryImpl get() {
        return newInstance();
    }
}

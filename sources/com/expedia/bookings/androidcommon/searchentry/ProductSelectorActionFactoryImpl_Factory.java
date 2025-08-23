package com.expedia.bookings.androidcommon.searchentry;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ProductSelectorActionFactoryImpl_Factory implements InterfaceC86007c<ProductSelectorActionFactoryImpl> {

    public static final class InstanceHolder {
        private static final ProductSelectorActionFactoryImpl_Factory INSTANCE = new ProductSelectorActionFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static ProductSelectorActionFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ProductSelectorActionFactoryImpl newInstance() {
        return new ProductSelectorActionFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public ProductSelectorActionFactoryImpl get() {
        return newInstance();
    }
}

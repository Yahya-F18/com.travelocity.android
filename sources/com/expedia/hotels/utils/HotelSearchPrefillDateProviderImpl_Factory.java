package com.expedia.hotels.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelSearchPrefillDateProviderImpl_Factory implements InterfaceC86007c<HotelSearchPrefillDateProviderImpl> {

    public static final class InstanceHolder {
        private static final HotelSearchPrefillDateProviderImpl_Factory INSTANCE = new HotelSearchPrefillDateProviderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static HotelSearchPrefillDateProviderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HotelSearchPrefillDateProviderImpl newInstance() {
        return new HotelSearchPrefillDateProviderImpl();
    }

    @Override // xt3.InterfaceC83974a
    public HotelSearchPrefillDateProviderImpl get() {
        return newInstance();
    }
}

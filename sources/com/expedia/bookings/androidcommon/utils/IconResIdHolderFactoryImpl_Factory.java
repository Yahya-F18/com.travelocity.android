package com.expedia.bookings.androidcommon.utils;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class IconResIdHolderFactoryImpl_Factory implements InterfaceC86007c<IconResIdHolderFactoryImpl> {
    private final InterfaceC83974a<ResourceFinder> finderProvider;

    public IconResIdHolderFactoryImpl_Factory(InterfaceC83974a<ResourceFinder> interfaceC83974a) {
        this.finderProvider = interfaceC83974a;
    }

    public static IconResIdHolderFactoryImpl_Factory create(InterfaceC83974a<ResourceFinder> interfaceC83974a) {
        return new IconResIdHolderFactoryImpl_Factory(interfaceC83974a);
    }

    public static IconResIdHolderFactoryImpl newInstance(ResourceFinder resourceFinder) {
        return new IconResIdHolderFactoryImpl(resourceFinder);
    }

    @Override // xt3.InterfaceC83974a
    public IconResIdHolderFactoryImpl get() {
        return newInstance(this.finderProvider.get());
    }
}

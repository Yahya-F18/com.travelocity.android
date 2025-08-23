package com.expedia.bookings.androidcommon.data;

import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class DrawableResIdHolderFactoryImpl_Factory implements InterfaceC86007c<DrawableResIdHolderFactoryImpl> {
    private final InterfaceC83974a<ResourceFinder> finderProvider;

    public DrawableResIdHolderFactoryImpl_Factory(InterfaceC83974a<ResourceFinder> interfaceC83974a) {
        this.finderProvider = interfaceC83974a;
    }

    public static DrawableResIdHolderFactoryImpl_Factory create(InterfaceC83974a<ResourceFinder> interfaceC83974a) {
        return new DrawableResIdHolderFactoryImpl_Factory(interfaceC83974a);
    }

    public static DrawableResIdHolderFactoryImpl newInstance(ResourceFinder resourceFinder) {
        return new DrawableResIdHolderFactoryImpl(resourceFinder);
    }

    @Override // xt3.InterfaceC83974a
    public DrawableResIdHolderFactoryImpl get() {
        return newInstance(this.finderProvider.get());
    }
}

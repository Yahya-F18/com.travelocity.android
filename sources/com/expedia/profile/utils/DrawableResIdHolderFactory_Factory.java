package com.expedia.profile.utils;

import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DrawableResIdHolderFactory_Factory implements InterfaceC86007c<DrawableResIdHolderFactory> {
    private final InterfaceC83974a<ResourceFinder> finderProvider;

    public DrawableResIdHolderFactory_Factory(InterfaceC83974a<ResourceFinder> interfaceC83974a) {
        this.finderProvider = interfaceC83974a;
    }

    public static DrawableResIdHolderFactory_Factory create(InterfaceC83974a<ResourceFinder> interfaceC83974a) {
        return new DrawableResIdHolderFactory_Factory(interfaceC83974a);
    }

    public static DrawableResIdHolderFactory newInstance(ResourceFinder resourceFinder) {
        return new DrawableResIdHolderFactory(resourceFinder);
    }

    @Override // xt3.InterfaceC83974a
    public DrawableResIdHolderFactory get() {
        return newInstance(this.finderProvider.get());
    }
}

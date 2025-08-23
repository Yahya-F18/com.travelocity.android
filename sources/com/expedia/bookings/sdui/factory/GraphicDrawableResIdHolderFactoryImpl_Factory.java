package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class GraphicDrawableResIdHolderFactoryImpl_Factory implements InterfaceC86007c<GraphicDrawableResIdHolderFactoryImpl> {
    private final InterfaceC83974a<ResourceFinder> finderProvider;

    public GraphicDrawableResIdHolderFactoryImpl_Factory(InterfaceC83974a<ResourceFinder> interfaceC83974a) {
        this.finderProvider = interfaceC83974a;
    }

    public static GraphicDrawableResIdHolderFactoryImpl_Factory create(InterfaceC83974a<ResourceFinder> interfaceC83974a) {
        return new GraphicDrawableResIdHolderFactoryImpl_Factory(interfaceC83974a);
    }

    public static GraphicDrawableResIdHolderFactoryImpl newInstance(ResourceFinder resourceFinder) {
        return new GraphicDrawableResIdHolderFactoryImpl(resourceFinder);
    }

    @Override // xt3.InterfaceC83974a
    public GraphicDrawableResIdHolderFactoryImpl get() {
        return newInstance(this.finderProvider.get());
    }
}

package com.expedia.bookings.androidcommon.utils.imageloader;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SVGImageLoaderImpl_Factory implements InterfaceC86007c<SVGImageLoaderImpl> {

    public static final class InstanceHolder {
        private static final SVGImageLoaderImpl_Factory INSTANCE = new SVGImageLoaderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SVGImageLoaderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SVGImageLoaderImpl newInstance() {
        return new SVGImageLoaderImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SVGImageLoaderImpl get() {
        return newInstance();
    }
}

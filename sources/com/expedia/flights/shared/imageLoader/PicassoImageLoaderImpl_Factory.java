package com.expedia.flights.shared.imageLoader;

import com.squareup.picasso.C20383s;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PicassoImageLoaderImpl_Factory implements InterfaceC86007c<PicassoImageLoaderImpl> {
    private final InterfaceC83974a<C20383s> picassoProvider;

    public PicassoImageLoaderImpl_Factory(InterfaceC83974a<C20383s> interfaceC83974a) {
        this.picassoProvider = interfaceC83974a;
    }

    public static PicassoImageLoaderImpl_Factory create(InterfaceC83974a<C20383s> interfaceC83974a) {
        return new PicassoImageLoaderImpl_Factory(interfaceC83974a);
    }

    public static PicassoImageLoaderImpl newInstance(C20383s c20383s) {
        return new PicassoImageLoaderImpl(c20383s);
    }

    @Override // xt3.InterfaceC83974a
    public PicassoImageLoaderImpl get() {
        return newInstance(this.picassoProvider.get());
    }
}

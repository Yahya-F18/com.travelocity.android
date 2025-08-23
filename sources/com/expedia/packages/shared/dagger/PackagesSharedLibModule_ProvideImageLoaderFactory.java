package com.expedia.packages.shared.dagger;

import com.expedia.flights.shared.imageLoader.PicassoImageLoader;
import com.squareup.picasso.C20383s;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesSharedLibModule_ProvideImageLoaderFactory implements InterfaceC86007c<PicassoImageLoader> {
    private final PackagesSharedLibModule module;
    private final InterfaceC83974a<C20383s> picassoProvider;

    public PackagesSharedLibModule_ProvideImageLoaderFactory(PackagesSharedLibModule packagesSharedLibModule, InterfaceC83974a<C20383s> interfaceC83974a) {
        this.module = packagesSharedLibModule;
        this.picassoProvider = interfaceC83974a;
    }

    public static PackagesSharedLibModule_ProvideImageLoaderFactory create(PackagesSharedLibModule packagesSharedLibModule, InterfaceC83974a<C20383s> interfaceC83974a) {
        return new PackagesSharedLibModule_ProvideImageLoaderFactory(packagesSharedLibModule, interfaceC83974a);
    }

    public static PicassoImageLoader provideImageLoader(PackagesSharedLibModule packagesSharedLibModule, C20383s c20383s) {
        return (PicassoImageLoader) C86010f.m270122e(packagesSharedLibModule.provideImageLoader(c20383s));
    }

    @Override // xt3.InterfaceC83974a
    public PicassoImageLoader get() {
        return provideImageLoader(this.module, this.picassoProvider.get());
    }
}

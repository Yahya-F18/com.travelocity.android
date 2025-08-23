package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.shared.imageLoader.PicassoImageLoader;
import com.expedia.flights.shared.imageLoader.PicassoImageLoaderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsModule_ProvideImageLoaderFactory implements InterfaceC86007c<PicassoImageLoader> {
    private final InterfaceC83974a<PicassoImageLoaderImpl> implProvider;
    private final FlightsRateDetailsModule module;

    public FlightsRateDetailsModule_ProvideImageLoaderFactory(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<PicassoImageLoaderImpl> interfaceC83974a) {
        this.module = flightsRateDetailsModule;
        this.implProvider = interfaceC83974a;
    }

    public static FlightsRateDetailsModule_ProvideImageLoaderFactory create(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<PicassoImageLoaderImpl> interfaceC83974a) {
        return new FlightsRateDetailsModule_ProvideImageLoaderFactory(flightsRateDetailsModule, interfaceC83974a);
    }

    public static PicassoImageLoader provideImageLoader(FlightsRateDetailsModule flightsRateDetailsModule, PicassoImageLoaderImpl picassoImageLoaderImpl) {
        return (PicassoImageLoader) C86010f.m270122e(flightsRateDetailsModule.provideImageLoader(picassoImageLoaderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PicassoImageLoader get() {
        return provideImageLoader(this.module, this.implProvider.get());
    }
}

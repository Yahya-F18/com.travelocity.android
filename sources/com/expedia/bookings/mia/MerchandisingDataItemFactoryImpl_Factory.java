package com.expedia.bookings.mia;

import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.utils.AnimationAnimatorSource;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.EGImageLoader;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class MerchandisingDataItemFactoryImpl_Factory implements InterfaceC86007c<MerchandisingDataItemFactoryImpl> {
    private final InterfaceC83974a<AnimationAnimatorSource> animationAnimatorSourceProvider;
    private final InterfaceC83974a<DeepLinkIntentFactory> deepLinkIntentFactoryProvider;
    private final InterfaceC83974a<EGImageLoader> imageLoaderProvider;
    private final InterfaceC83974a<EGIntentFactory> intentFactoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<MerchandisingScreenTracking> trackingProvider;
    private final InterfaceC83974a<UriProvider> uriProvider;

    public MerchandisingDataItemFactoryImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<EGIntentFactory> interfaceC83974a2, InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a3, InterfaceC83974a<UriProvider> interfaceC83974a4, InterfaceC83974a<MerchandisingScreenTracking> interfaceC83974a5, InterfaceC83974a<EGImageLoader> interfaceC83974a6, InterfaceC83974a<AnimationAnimatorSource> interfaceC83974a7) {
        this.stringSourceProvider = interfaceC83974a;
        this.intentFactoryProvider = interfaceC83974a2;
        this.deepLinkIntentFactoryProvider = interfaceC83974a3;
        this.uriProvider = interfaceC83974a4;
        this.trackingProvider = interfaceC83974a5;
        this.imageLoaderProvider = interfaceC83974a6;
        this.animationAnimatorSourceProvider = interfaceC83974a7;
    }

    public static MerchandisingDataItemFactoryImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<EGIntentFactory> interfaceC83974a2, InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a3, InterfaceC83974a<UriProvider> interfaceC83974a4, InterfaceC83974a<MerchandisingScreenTracking> interfaceC83974a5, InterfaceC83974a<EGImageLoader> interfaceC83974a6, InterfaceC83974a<AnimationAnimatorSource> interfaceC83974a7) {
        return new MerchandisingDataItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static MerchandisingDataItemFactoryImpl newInstance(StringSource stringSource, EGIntentFactory eGIntentFactory, DeepLinkIntentFactory deepLinkIntentFactory, UriProvider uriProvider, MerchandisingScreenTracking merchandisingScreenTracking, EGImageLoader eGImageLoader, AnimationAnimatorSource animationAnimatorSource) {
        return new MerchandisingDataItemFactoryImpl(stringSource, eGIntentFactory, deepLinkIntentFactory, uriProvider, merchandisingScreenTracking, eGImageLoader, animationAnimatorSource);
    }

    @Override // xt3.InterfaceC83974a
    public MerchandisingDataItemFactoryImpl get() {
        return newInstance(this.stringSourceProvider.get(), this.intentFactoryProvider.get(), this.deepLinkIntentFactoryProvider.get(), this.uriProvider.get(), this.trackingProvider.get(), this.imageLoaderProvider.get(), this.animationAnimatorSourceProvider.get());
    }
}

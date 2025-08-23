package com.expedia.bookings.dagger;

import com.expedia.bookings.storefront.destinationtravelguide.DestinationTravelGuideItemHelper;
import com.expedia.bookings.storefront.destinationtravelguide.DestinationTravelGuideItemHelperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideDestinationTravelGuideItemHelperFactory implements InterfaceC86007c<DestinationTravelGuideItemHelper> {
    private final InterfaceC83974a<DestinationTravelGuideItemHelperImpl> helperImplementationProvider;

    public AppModule_ProvideDestinationTravelGuideItemHelperFactory(InterfaceC83974a<DestinationTravelGuideItemHelperImpl> interfaceC83974a) {
        this.helperImplementationProvider = interfaceC83974a;
    }

    public static AppModule_ProvideDestinationTravelGuideItemHelperFactory create(InterfaceC83974a<DestinationTravelGuideItemHelperImpl> interfaceC83974a) {
        return new AppModule_ProvideDestinationTravelGuideItemHelperFactory(interfaceC83974a);
    }

    public static DestinationTravelGuideItemHelper provideDestinationTravelGuideItemHelper(DestinationTravelGuideItemHelperImpl destinationTravelGuideItemHelperImpl) {
        return (DestinationTravelGuideItemHelper) C86010f.m270122e(AppModule.INSTANCE.provideDestinationTravelGuideItemHelper(destinationTravelGuideItemHelperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public DestinationTravelGuideItemHelper get() {
        return provideDestinationTravelGuideItemHelper(this.helperImplementationProvider.get());
    }
}

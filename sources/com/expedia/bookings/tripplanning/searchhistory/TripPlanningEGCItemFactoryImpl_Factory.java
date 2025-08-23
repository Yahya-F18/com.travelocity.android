package com.expedia.bookings.tripplanning.searchhistory;

import com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactory;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.sdui.factory.TripPlanningFullBleedImageCardFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TripPlanningEGCItemFactoryImpl_Factory implements InterfaceC86007c<TripPlanningEGCItemFactoryImpl> {
    private final InterfaceC83974a<TripPlanningFullBleedImageCardFactory> fullBleedCardFactoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<EGCTypographyItemFactory> typographyFactoryProvider;

    public TripPlanningEGCItemFactoryImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<TripPlanningFullBleedImageCardFactory> interfaceC83974a2, InterfaceC83974a<EGCTypographyItemFactory> interfaceC83974a3) {
        this.stringSourceProvider = interfaceC83974a;
        this.fullBleedCardFactoryProvider = interfaceC83974a2;
        this.typographyFactoryProvider = interfaceC83974a3;
    }

    public static TripPlanningEGCItemFactoryImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<TripPlanningFullBleedImageCardFactory> interfaceC83974a2, InterfaceC83974a<EGCTypographyItemFactory> interfaceC83974a3) {
        return new TripPlanningEGCItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripPlanningEGCItemFactoryImpl newInstance(StringSource stringSource, TripPlanningFullBleedImageCardFactory tripPlanningFullBleedImageCardFactory, EGCTypographyItemFactory eGCTypographyItemFactory) {
        return new TripPlanningEGCItemFactoryImpl(stringSource, tripPlanningFullBleedImageCardFactory, eGCTypographyItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripPlanningEGCItemFactoryImpl get() {
        return newInstance(this.stringSourceProvider.get(), this.fullBleedCardFactoryProvider.get(), this.typographyFactoryProvider.get());
    }
}

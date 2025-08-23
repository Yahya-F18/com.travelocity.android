package com.expedia.bookings.dagger;

import com.expedia.hotels.search.thematicsearch.IHotelThematicSearchCriteriaHandler;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideHotelThematicSearchCriteriaHandlerFactory implements InterfaceC86007c<IHotelThematicSearchCriteriaHandler> {
    private final HotelModule module;

    public HotelModule_ProvideHotelThematicSearchCriteriaHandlerFactory(HotelModule hotelModule) {
        this.module = hotelModule;
    }

    public static HotelModule_ProvideHotelThematicSearchCriteriaHandlerFactory create(HotelModule hotelModule) {
        return new HotelModule_ProvideHotelThematicSearchCriteriaHandlerFactory(hotelModule);
    }

    public static IHotelThematicSearchCriteriaHandler provideHotelThematicSearchCriteriaHandler(HotelModule hotelModule) {
        return (IHotelThematicSearchCriteriaHandler) C86010f.m270122e(hotelModule.provideHotelThematicSearchCriteriaHandler());
    }

    @Override // xt3.InterfaceC83974a
    public IHotelThematicSearchCriteriaHandler get() {
        return provideHotelThematicSearchCriteriaHandler(this.module);
    }
}

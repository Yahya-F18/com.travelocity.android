package com.expedia.hotels.infosite.widgetManager;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelInfoSiteWidgetManager_Factory implements InterfaceC86007c<HotelInfoSiteWidgetManager> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public HotelInfoSiteWidgetManager_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static HotelInfoSiteWidgetManager_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new HotelInfoSiteWidgetManager_Factory(interfaceC83974a);
    }

    public static HotelInfoSiteWidgetManager newInstance(TnLEvaluator tnLEvaluator) {
        return new HotelInfoSiteWidgetManager(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public HotelInfoSiteWidgetManager get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}

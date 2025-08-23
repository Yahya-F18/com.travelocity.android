package com.expedia.bookings.itin.tracking;

import com.expedia.analytics.legacy.facebook.FacebookEvents;
import com.expedia.bookings.itin.utils.ItinFacebookGBVUtil;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinFacebookTracking_Factory implements InterfaceC86007c<ItinFacebookTracking> {
    private final InterfaceC83974a<FacebookEvents> facebookEventsProvider;
    private final InterfaceC83974a<ItinFacebookGBVUtil> itinFacebookGBVUtilProvider;

    public ItinFacebookTracking_Factory(InterfaceC83974a<FacebookEvents> interfaceC83974a, InterfaceC83974a<ItinFacebookGBVUtil> interfaceC83974a2) {
        this.facebookEventsProvider = interfaceC83974a;
        this.itinFacebookGBVUtilProvider = interfaceC83974a2;
    }

    public static ItinFacebookTracking_Factory create(InterfaceC83974a<FacebookEvents> interfaceC83974a, InterfaceC83974a<ItinFacebookGBVUtil> interfaceC83974a2) {
        return new ItinFacebookTracking_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ItinFacebookTracking newInstance(FacebookEvents facebookEvents, ItinFacebookGBVUtil itinFacebookGBVUtil) {
        return new ItinFacebookTracking(facebookEvents, itinFacebookGBVUtil);
    }

    @Override // xt3.InterfaceC83974a
    public ItinFacebookTracking get() {
        return newInstance(this.facebookEventsProvider.get(), this.itinFacebookGBVUtilProvider.get());
    }
}

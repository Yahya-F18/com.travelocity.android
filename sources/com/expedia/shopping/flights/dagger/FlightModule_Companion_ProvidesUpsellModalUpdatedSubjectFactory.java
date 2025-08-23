package com.expedia.shopping.flights.dagger;

import com.expedia.legacy.rateDetails.upsell.data.ListUpSellCarouselFragmentData;
import vt3.C78332b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightModule_Companion_ProvidesUpsellModalUpdatedSubjectFactory implements InterfaceC86007c<C78332b<ListUpSellCarouselFragmentData>> {

    public static final class InstanceHolder {
        private static final FlightModule_Companion_ProvidesUpsellModalUpdatedSubjectFactory INSTANCE = new FlightModule_Companion_ProvidesUpsellModalUpdatedSubjectFactory();

        private InstanceHolder() {
        }
    }

    public static FlightModule_Companion_ProvidesUpsellModalUpdatedSubjectFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static C78332b<ListUpSellCarouselFragmentData> providesUpsellModalUpdatedSubject() {
        return (C78332b) C86010f.m270122e(FlightModule.INSTANCE.providesUpsellModalUpdatedSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78332b<ListUpSellCarouselFragmentData> get() {
        return providesUpsellModalUpdatedSubject();
    }
}

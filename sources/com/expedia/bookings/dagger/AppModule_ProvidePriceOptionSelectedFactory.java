package com.expedia.bookings.dagger;

import com.expedia.hotels.infosite.pricebreakdown.PriceDetailData;
import vt3.C78332b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidePriceOptionSelectedFactory implements InterfaceC86007c<C78332b<PriceDetailData>> {

    public static final class InstanceHolder {
        private static final AppModule_ProvidePriceOptionSelectedFactory INSTANCE = new AppModule_ProvidePriceOptionSelectedFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvidePriceOptionSelectedFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static C78332b<PriceDetailData> providePriceOptionSelected() {
        return (C78332b) C86010f.m270122e(AppModule.INSTANCE.providePriceOptionSelected());
    }

    @Override // xt3.InterfaceC83974a
    public C78332b<PriceDetailData> get() {
        return providePriceOptionSelected();
    }
}

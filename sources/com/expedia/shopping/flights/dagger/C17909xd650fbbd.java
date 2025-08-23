package com.expedia.shopping.flights.dagger;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.flights.results.trackPricesWidget.TrackPricesPointOfSale;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideTrackPricesPointOfSale$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17909xd650fbbd implements InterfaceC86007c<TrackPricesPointOfSale> {
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleInfoProvider;

    public C17909xd650fbbd(InterfaceC83974a<PointOfSaleSource> interfaceC83974a) {
        this.pointOfSaleInfoProvider = interfaceC83974a;
    }

    public static C17909xd650fbbd create(InterfaceC83974a<PointOfSaleSource> interfaceC83974a) {
        return new C17909xd650fbbd(interfaceC83974a);
    }

    public static TrackPricesPointOfSale provideTrackPricesPointOfSale$project_travelocityRelease(PointOfSaleSource pointOfSaleSource) {
        return (TrackPricesPointOfSale) C86010f.m270122e(FlightModule.INSTANCE.provideTrackPricesPointOfSale$project_travelocityRelease(pointOfSaleSource));
    }

    @Override // xt3.InterfaceC83974a
    public TrackPricesPointOfSale get() {
        return provideTrackPricesPointOfSale$project_travelocityRelease(this.pointOfSaleInfoProvider.get());
    }
}

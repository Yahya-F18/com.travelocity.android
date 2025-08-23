package com.expedia.shopping.flights.dagger;

import com.expedia.flights.fdo.data.FlightDetailSideSheetRepositoryImpl;
import com.expedia.flights.fdo.domain.FlightDetailSideSheetRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvidesFlightDetailSideSheetFSRRepositoryFactory */
/* loaded from: classes6.dex */
public final class C17911x6378d57a implements InterfaceC86007c<FlightDetailSideSheetRepository> {
    private final InterfaceC83974a<FlightDetailSideSheetRepositoryImpl> flightDetailSideSheetRepositoryImplProvider;

    public C17911x6378d57a(InterfaceC83974a<FlightDetailSideSheetRepositoryImpl> interfaceC83974a) {
        this.flightDetailSideSheetRepositoryImplProvider = interfaceC83974a;
    }

    public static C17911x6378d57a create(InterfaceC83974a<FlightDetailSideSheetRepositoryImpl> interfaceC83974a) {
        return new C17911x6378d57a(interfaceC83974a);
    }

    public static FlightDetailSideSheetRepository providesFlightDetailSideSheetFSRRepository(FlightDetailSideSheetRepositoryImpl flightDetailSideSheetRepositoryImpl) {
        return (FlightDetailSideSheetRepository) C86010f.m270122e(FlightModule.INSTANCE.providesFlightDetailSideSheetFSRRepository(flightDetailSideSheetRepositoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightDetailSideSheetRepository get() {
        return providesFlightDetailSideSheetFSRRepository(this.flightDetailSideSheetRepositoryImplProvider.get());
    }
}

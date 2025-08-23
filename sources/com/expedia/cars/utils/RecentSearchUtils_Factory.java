package com.expedia.cars.utils;

import android.content.Context;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.cars.telemetry.CarsTelemetryLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class RecentSearchUtils_Factory implements InterfaceC86007c<RecentSearchUtils> {
    private final InterfaceC83974a<CarsTelemetryLogger> carsTelemetryLoggerProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleProvider;

    public RecentSearchUtils_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<CarsTelemetryLogger> interfaceC83974a3) {
        this.contextProvider = interfaceC83974a;
        this.pointOfSaleProvider = interfaceC83974a2;
        this.carsTelemetryLoggerProvider = interfaceC83974a3;
    }

    public static RecentSearchUtils_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<CarsTelemetryLogger> interfaceC83974a3) {
        return new RecentSearchUtils_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static RecentSearchUtils newInstance(Context context, PointOfSaleSource pointOfSaleSource, CarsTelemetryLogger carsTelemetryLogger) {
        return new RecentSearchUtils(context, pointOfSaleSource, carsTelemetryLogger);
    }

    @Override // xt3.InterfaceC83974a
    public RecentSearchUtils get() {
        return newInstance(this.contextProvider.get(), this.pointOfSaleProvider.get(), this.carsTelemetryLoggerProvider.get());
    }
}

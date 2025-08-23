package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.map.EGCameraUpdateFactory;
import com.expedia.bookings.androidcommon.map.MapPinFactory;
import com.expedia.bookings.androidcommon.map.MapStyleProvider;
import com.expedia.bookings.data.sdui.trips.SDUIMapCard;
import com.expedia.bookings.sdui.TripsMapViewModel;
import j23.AbstractC36062d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsMapCardFactory.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsMapCardFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsMapCardFactory;", "Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;", "clickListenerFactory", "Lcom/expedia/bookings/androidcommon/map/MapStyleProvider;", "mapStyleProvider", "Lcom/expedia/bookings/androidcommon/map/EGCameraUpdateFactory;", "cameraUpdateFactory", "Lcom/expedia/bookings/androidcommon/map/MapPinFactory;", "mapPinFactory", "<init>", "(Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;Lcom/expedia/bookings/androidcommon/map/MapStyleProvider;Lcom/expedia/bookings/androidcommon/map/EGCameraUpdateFactory;Lcom/expedia/bookings/androidcommon/map/MapPinFactory;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUIMapCard;", "map", "Lj23/d$m0;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUIMapCard;)Lj23/d$m0;", "Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;", "Lcom/expedia/bookings/androidcommon/map/MapStyleProvider;", "Lcom/expedia/bookings/androidcommon/map/EGCameraUpdateFactory;", "Lcom/expedia/bookings/androidcommon/map/MapPinFactory;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsMapCardFactoryImpl implements TripsMapCardFactory {
    public static final int $stable = 8;

    @NotNull
    private final EGCameraUpdateFactory cameraUpdateFactory;

    @NotNull
    private final EGClickListenerFactory clickListenerFactory;

    @NotNull
    private final MapPinFactory mapPinFactory;

    @NotNull
    private final MapStyleProvider mapStyleProvider;

    public TripsMapCardFactoryImpl(@NotNull EGClickListenerFactory clickListenerFactory, @NotNull MapStyleProvider mapStyleProvider, @NotNull EGCameraUpdateFactory cameraUpdateFactory, @NotNull MapPinFactory mapPinFactory) {
        Intrinsics.checkNotNullParameter(clickListenerFactory, "clickListenerFactory");
        Intrinsics.checkNotNullParameter(mapStyleProvider, "mapStyleProvider");
        Intrinsics.checkNotNullParameter(cameraUpdateFactory, "cameraUpdateFactory");
        Intrinsics.checkNotNullParameter(mapPinFactory, "mapPinFactory");
        this.clickListenerFactory = clickListenerFactory;
        this.mapStyleProvider = mapStyleProvider;
        this.cameraUpdateFactory = cameraUpdateFactory;
        this.mapPinFactory = mapPinFactory;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsMapCardFactory
    @NotNull
    public AbstractC36062d.MapCard create(@NotNull SDUIMapCard map) {
        Intrinsics.checkNotNullParameter(map, "map");
        return new AbstractC36062d.MapCard(new TripsMapViewModel(map.getLatitude(), map.getLongitude(), map.getZoom(), map.getImpressionAnalytics(), this.clickListenerFactory.create(map.getAction()), this.mapStyleProvider, this.cameraUpdateFactory, this.mapPinFactory));
    }
}

package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalyticsExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsComposableDrawer;
import s30.TripsViewHeader;

/* compiled from: SDUITripsDrawerFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawerFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawerFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElementAndContainerFactory;", "elementAndContainerFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsHeaderFactory;", "drawerHeaderFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElementAndContainerFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsHeaderFactory;)V", "Ls30/b5;", "apiTripsDrawer", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;", "create", "(Ls30/b5;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElementAndContainerFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsHeaderFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsDrawerFactoryImpl implements SDUITripsDrawerFactory {

    @NotNull
    private final SDUITripsHeaderFactory drawerHeaderFactory;

    @NotNull
    private final SDUITripsComposableElementAndContainerFactory elementAndContainerFactory;

    public SDUITripsDrawerFactoryImpl(@NotNull SDUITripsComposableElementAndContainerFactory elementAndContainerFactory, @NotNull SDUITripsHeaderFactory drawerHeaderFactory) {
        Intrinsics.checkNotNullParameter(elementAndContainerFactory, "elementAndContainerFactory");
        Intrinsics.checkNotNullParameter(drawerHeaderFactory, "drawerHeaderFactory");
        this.elementAndContainerFactory = elementAndContainerFactory;
        this.drawerHeaderFactory = drawerHeaderFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsDrawerFactory
    @NotNull
    public SDUITripsDrawer create(TripsComposableDrawer apiTripsDrawer) {
        ArrayList arrayList;
        TripsComposableDrawer.TripsViewHeader tripsViewHeader;
        TripsViewHeader tripsViewHeader2;
        List<TripsComposableDrawer.Element> listM210654a;
        if (apiTripsDrawer == null || (listM210654a = apiTripsDrawer.m210654a()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            Iterator<T> it = listM210654a.iterator();
            while (it.hasNext()) {
                SDUITripsComposableElement sDUITripsComposableElementCreate = this.elementAndContainerFactory.create(((TripsComposableDrawer.Element) it.next()).getTripsComposableElementOrContainer());
                if (sDUITripsComposableElementCreate != null) {
                    arrayList.add(sDUITripsComposableElementCreate);
                }
            }
        }
        return new SDUITripsDrawer((apiTripsDrawer == null || (tripsViewHeader = apiTripsDrawer.getTripsViewHeader()) == null || (tripsViewHeader2 = tripsViewHeader.getTripsViewHeader()) == null) ? null : this.drawerHeaderFactory.create(tripsViewHeader2), arrayList, SDUIAnalyticsExtensionsKt.toSDUIAnalytics(apiTripsDrawer != null ? apiTripsDrawer.getImpressionTracking() : null));
    }
}

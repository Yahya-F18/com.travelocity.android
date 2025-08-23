package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIContainerTheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.p40;
import org.jetbrains.annotations.NotNull;
import s30.TripsSectionContainer;

/* compiled from: SDUITripsSectionContainerFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSectionContainerFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSectionContainerFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsElementFactory;", "elementFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsElementFactory;)V", "Ls30/ul;", "container", "Lcom/expedia/bookings/data/sdui/trips/SDUISectionContainer;", "create", "(Ls30/ul;)Lcom/expedia/bookings/data/sdui/trips/SDUISectionContainer;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsElementFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsSectionContainerFactoryImpl implements SDUITripsSectionContainerFactory {

    @NotNull
    private final SDUITripsElementFactory elementFactory;

    public SDUITripsSectionContainerFactoryImpl(@NotNull SDUITripsElementFactory elementFactory) {
        Intrinsics.checkNotNullParameter(elementFactory, "elementFactory");
        this.elementFactory = elementFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsSectionContainerFactory
    @NotNull
    public SDUISectionContainer create(@NotNull TripsSectionContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
        List<TripsSectionContainer.Element> listM212607a = container.m212607a();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM212607a.iterator();
        while (it.hasNext()) {
            SDUITripsComposableElement sDUITripsComposableElementCreate = this.elementFactory.create(((TripsSectionContainer.Element) it.next()).getTripsComposableElement(), container.getLayout());
            if (sDUITripsComposableElementCreate != null) {
                arrayList.add(sDUITripsComposableElementCreate);
            }
        }
        String heading = container.getHeading();
        List<String> listM212611e = container.m212611e();
        if (listM212611e == null) {
            listM212611e = C41063f.m123527n();
        }
        List<String> list = listM212611e;
        List<String> listM212610d = container.m212610d();
        if (listM212610d == null) {
            listM212610d = C41063f.m123527n();
        }
        return new SDUISectionContainer(arrayList, heading, list, listM212610d, container.getTheme() == p40.f197484h ? SDUIContainerTheme.IMPORTANT : SDUIContainerTheme.DEFAULT, (SDUITripsSignal) null, 32, (DefaultConstructorMarker) null);
    }
}

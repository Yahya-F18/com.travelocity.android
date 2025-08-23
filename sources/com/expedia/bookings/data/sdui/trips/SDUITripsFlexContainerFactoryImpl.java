package com.expedia.bookings.data.sdui.trips;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsFlexContainer;

/* compiled from: SDUITripsFlexContainerFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsFlexContainerFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFlexContainerFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFlexContainerItemFactory;", "tripsFlexContainerItemFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsFlexContainerItemFactory;)V", "Ls30/fa;", "flexContainer", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFlexContainer;", "create", "(Ls30/fa;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsFlexContainer;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFlexContainerItemFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsFlexContainerFactoryImpl implements SDUITripsFlexContainerFactory {

    @NotNull
    private final SDUITripsFlexContainerItemFactory tripsFlexContainerItemFactory;

    public SDUITripsFlexContainerFactoryImpl(@NotNull SDUITripsFlexContainerItemFactory tripsFlexContainerItemFactory) {
        Intrinsics.checkNotNullParameter(tripsFlexContainerItemFactory, "tripsFlexContainerItemFactory");
        this.tripsFlexContainerItemFactory = tripsFlexContainerItemFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsFlexContainerFactory
    @NotNull
    public SDUITripsFlexContainer create(@NotNull TripsFlexContainer flexContainer) {
        Intrinsics.checkNotNullParameter(flexContainer, "flexContainer");
        SDUITripsFlexContainerHelper sDUITripsFlexContainerHelper = SDUITripsFlexContainerHelper.INSTANCE;
        SDUIFlexAlignItems alignItems = sDUITripsFlexContainerHelper.getAlignItems(flexContainer.getAlignItems());
        SDUIFlexDirection direction = sDUITripsFlexContainerHelper.getDirection(flexContainer.getDirection());
        SDUIFlexWrap wrap = sDUITripsFlexContainerHelper.getWrap(flexContainer.getWrap());
        SDUIFlexJustifyContent justifyContent = sDUITripsFlexContainerHelper.getJustifyContent(flexContainer.getJustifyContent());
        List<TripsFlexContainer.Element> listM211060c = flexContainer.m211060c();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM211060c.iterator();
        while (it.hasNext()) {
            SDUITripsFlexContainerItem sDUITripsFlexContainerItemCreate = this.tripsFlexContainerItemFactory.create(((TripsFlexContainer.Element) it.next()).getTripsFlexContainerItem());
            if (sDUITripsFlexContainerItemCreate != null) {
                arrayList.add(sDUITripsFlexContainerItemCreate);
            }
        }
        return new SDUITripsFlexContainer(alignItems, direction, arrayList, justifyContent, wrap);
    }
}

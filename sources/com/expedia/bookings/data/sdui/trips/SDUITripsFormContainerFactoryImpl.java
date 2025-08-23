package com.expedia.bookings.data.sdui.trips;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsFormContainer;

/* compiled from: SDUITripsFormContainerFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsFormContainerFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFormContainerFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsElementFactory;", "elementFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsElementFactory;)V", "Ls30/cb;", "form", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "create", "(Ls30/cb;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsElementFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsFormContainerFactoryImpl implements SDUITripsFormContainerFactory {

    @NotNull
    private final SDUITripsElementFactory elementFactory;

    public SDUITripsFormContainerFactoryImpl(@NotNull SDUITripsElementFactory elementFactory) {
        Intrinsics.checkNotNullParameter(elementFactory, "elementFactory");
        this.elementFactory = elementFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsFormContainerFactory
    public SDUITripsComposableElement create(TripsFormContainer form) {
        List<TripsFormContainer.Element> listM210766a;
        if (form == null || (listM210766a = form.m210766a()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM210766a.iterator();
        while (it.hasNext()) {
            SDUITripsComposableElement sDUITripsComposableElementCreate = this.elementFactory.create(((TripsFormContainer.Element) it.next()).getTripsComposableElement(), null);
            if (sDUITripsComposableElementCreate != null) {
                arrayList.add(sDUITripsComposableElementCreate);
            }
        }
        return new SDUITripsFormContainer(arrayList);
    }
}

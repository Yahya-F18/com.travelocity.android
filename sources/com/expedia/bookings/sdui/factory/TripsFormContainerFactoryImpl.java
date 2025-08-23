package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.data.sdui.trips.SDUITripsComposableElement;
import com.expedia.bookings.data.sdui.trips.SDUITripsFormContainer;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsFormContainerFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsFormContainerFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsFormContainerFactory;", "Lcom/expedia/bookings/sdui/factory/TripsElementEGCItemFactory;", "elementItemFactory", "<init>", "(Lcom/expedia/bookings/sdui/factory/TripsElementEGCItemFactory;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFormContainer;", "formContainer", "", "Lj23/d;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsFormContainer;)Ljava/util/List;", "Lcom/expedia/bookings/sdui/factory/TripsElementEGCItemFactory;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsFormContainerFactoryImpl implements TripsFormContainerFactory {
    public static final int $stable = 8;

    @NotNull
    private final TripsElementEGCItemFactory elementItemFactory;

    public TripsFormContainerFactoryImpl(@NotNull TripsElementEGCItemFactory elementItemFactory) {
        Intrinsics.checkNotNullParameter(elementItemFactory, "elementItemFactory");
        this.elementItemFactory = elementItemFactory;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsFormContainerFactory
    @NotNull
    public List<AbstractC36062d<?>> create(@NotNull SDUITripsFormContainer formContainer) {
        Intrinsics.checkNotNullParameter(formContainer, "formContainer");
        List<SDUITripsComposableElement> elements = formContainer.getElements();
        TripsElementEGCItemFactory tripsElementEGCItemFactory = this.elementItemFactory;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = elements.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, tripsElementEGCItemFactory.create((SDUITripsComposableElement) it.next()));
        }
        return arrayList;
    }
}

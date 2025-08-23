package com.expedia.bookings.data.sdui.trips;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsViewContentLineItem;

/* compiled from: SDUITripsViewContentLineItemFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentLineItemFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentLineItemFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentItemFactory;", "tripsViewContentItemFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentItemFactory;)V", "Ls30/op;", "tripsViewContentLineItem", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentLineItem;", "create", "(Ls30/op;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentLineItem;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentItemFactory;", "getTripsViewContentItemFactory", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentItemFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsViewContentLineItemFactoryImpl implements SDUITripsViewContentLineItemFactory {

    @NotNull
    private final SDUITripsViewContentItemFactory tripsViewContentItemFactory;

    public SDUITripsViewContentLineItemFactoryImpl(@NotNull SDUITripsViewContentItemFactory tripsViewContentItemFactory) {
        Intrinsics.checkNotNullParameter(tripsViewContentItemFactory, "tripsViewContentItemFactory");
        this.tripsViewContentItemFactory = tripsViewContentItemFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsViewContentLineItemFactory
    @NotNull
    public SDUITripsViewContentLineItem create(@NotNull TripsViewContentLineItem tripsViewContentLineItem) {
        Intrinsics.checkNotNullParameter(tripsViewContentLineItem, "tripsViewContentLineItem");
        List<TripsViewContentLineItem.Item> listM212000a = tripsViewContentLineItem.m212000a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM212000a, 10));
        Iterator<T> it = listM212000a.iterator();
        while (it.hasNext()) {
            arrayList.add(this.tripsViewContentItemFactory.create(((TripsViewContentLineItem.Item) it.next()).getTripsViewContentItem()));
        }
        return new SDUITripsViewContentLineItem(arrayList);
    }

    @NotNull
    public final SDUITripsViewContentItemFactory getTripsViewContentItemFactory() {
        return this.tripsViewContentItemFactory;
    }
}

package com.expedia.bookings.data.sdui.trips;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p775yg.TripsActionList;

/* compiled from: SDUITripsActionListFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionListFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionListFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionListItemFactory;", "actionListItemFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionListItemFactory;)V", "Lyg/b;", "list", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionList;", "createActionList", "(Lyg/b;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionList;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionListItemFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsActionListFactoryImpl implements SDUITripsActionListFactory {

    @NotNull
    private final SDUITripsActionListItemFactory actionListItemFactory;

    public SDUITripsActionListFactoryImpl(@NotNull SDUITripsActionListItemFactory actionListItemFactory) {
        Intrinsics.checkNotNullParameter(actionListItemFactory, "actionListItemFactory");
        this.actionListItemFactory = actionListItemFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsActionListFactory
    @NotNull
    public SDUITripsActionList createActionList(@NotNull TripsActionList list) {
        Intrinsics.checkNotNullParameter(list, "list");
        String primary = list.getPrimary();
        List<TripsActionList.ActionList> listM268178b = list.m268178b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM268178b, 10));
        Iterator<T> it = listM268178b.iterator();
        while (it.hasNext()) {
            arrayList.add(this.actionListItemFactory.createActionListItem(((TripsActionList.ActionList) it.next()).getTripsActionListItem()));
        }
        return new SDUITripsActionList(primary, arrayList, list.getAccessibility());
    }
}

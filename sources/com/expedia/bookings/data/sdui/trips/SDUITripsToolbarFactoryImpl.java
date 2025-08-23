package com.expedia.bookings.data.sdui.trips;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsToolbar;
import s30.TripsToolbarActions;

/* compiled from: SDUITripsToolbarFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsToolbarFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToolbarFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsButtonFactory;", "buttonFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsButtonFactory;)V", "Ls30/io;", "apiToolbar", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToolbar;", "create", "(Ls30/io;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsToolbar;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsButtonFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsToolbarFactoryImpl implements SDUITripsToolbarFactory {

    @NotNull
    private final SDUITripsButtonFactory buttonFactory;

    public SDUITripsToolbarFactoryImpl(@NotNull SDUITripsButtonFactory buttonFactory) {
        Intrinsics.checkNotNullParameter(buttonFactory, "buttonFactory");
        this.buttonFactory = buttonFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsToolbarFactory
    @NotNull
    public SDUITripsToolbar create(@NotNull TripsToolbar apiToolbar) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(apiToolbar, "apiToolbar");
        TripsToolbarActions tripsToolbarActions = apiToolbar.getActions().getTripsToolbarActions();
        SDUIButton sDUIButtonCreate = this.buttonFactory.create(tripsToolbarActions.getPrimary().getTripsButton());
        List<TripsToolbarActions.Secondary> listM211621b = tripsToolbarActions.m211621b();
        if (listM211621b != null) {
            List<TripsToolbarActions.Secondary> list = listM211621b;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(this.buttonFactory.create(((TripsToolbarActions.Secondary) it.next()).getTripsButton()));
            }
        } else {
            arrayList = null;
        }
        return new SDUITripsToolbar(new SDUITripsToolbarActions(sDUIButtonCreate, arrayList));
    }
}

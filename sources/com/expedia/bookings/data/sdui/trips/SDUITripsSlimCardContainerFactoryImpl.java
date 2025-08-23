package com.expedia.bookings.data.sdui.trips;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsSlimCardContainer;

/* compiled from: SDUITripsSlimCardContainerFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardContainerFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardContainerFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardFactory;", "sduiTripsSlimCardFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardSubTextFactory;", "sduiTripsSlimCardSubTextFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardSubTextFactory;)V", "Ls30/rm;", "slimCardContainer", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardContainer;", "create", "(Ls30/rm;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardContainer;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardSubTextFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsSlimCardContainerFactoryImpl implements SDUITripsSlimCardContainerFactory {

    @NotNull
    private final SDUITripsSlimCardFactory sduiTripsSlimCardFactory;

    @NotNull
    private final SDUITripsSlimCardSubTextFactory sduiTripsSlimCardSubTextFactory;

    public SDUITripsSlimCardContainerFactoryImpl(@NotNull SDUITripsSlimCardFactory sduiTripsSlimCardFactory, @NotNull SDUITripsSlimCardSubTextFactory sduiTripsSlimCardSubTextFactory) {
        Intrinsics.checkNotNullParameter(sduiTripsSlimCardFactory, "sduiTripsSlimCardFactory");
        Intrinsics.checkNotNullParameter(sduiTripsSlimCardSubTextFactory, "sduiTripsSlimCardSubTextFactory");
        this.sduiTripsSlimCardFactory = sduiTripsSlimCardFactory;
        this.sduiTripsSlimCardSubTextFactory = sduiTripsSlimCardSubTextFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsSlimCardContainerFactory
    @NotNull
    public SDUITripsSlimCardContainer create(@NotNull TripsSlimCardContainer slimCardContainer) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(slimCardContainer, "slimCardContainer");
        String heading = slimCardContainer.getHeading();
        List<TripsSlimCardContainer.SlimCard> listM212324b = slimCardContainer.m212324b();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM212324b, 10));
        Iterator<T> it = listM212324b.iterator();
        while (it.hasNext()) {
            arrayList2.add(this.sduiTripsSlimCardFactory.create(((TripsSlimCardContainer.SlimCard) it.next()).getTripsSlimCard()));
        }
        List<TripsSlimCardContainer.SubHeader> listM212325c = slimCardContainer.m212325c();
        if (listM212325c != null) {
            List<TripsSlimCardContainer.SubHeader> list = listM212325c;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it4 = list.iterator();
            while (it4.hasNext()) {
                arrayList.add(this.sduiTripsSlimCardSubTextFactory.create(((TripsSlimCardContainer.SubHeader) it4.next()).getTripsText()));
            }
        } else {
            arrayList = null;
        }
        return new SDUITripsSlimCardContainer(heading, arrayList2, arrayList);
    }
}

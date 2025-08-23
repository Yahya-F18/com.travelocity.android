package com.expedia.bookings.data.sdui.trips;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsGraphicTextGroup;
import s30.TripsText;

/* compiled from: SDUIEnrichedSecondaryFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIEnrichedSecondaryFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUIEnrichedSecondaryFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardSubTextFactory;", "slimCardSubTextFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardSubTextFactory;)V", "Ls30/yb;", "graphicTextGroup", "Lcom/expedia/bookings/data/sdui/trips/SDUIEnrichedSecondary;", "create", "(Ls30/yb;)Lcom/expedia/bookings/data/sdui/trips/SDUIEnrichedSecondary;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardSubTextFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUIEnrichedSecondaryFactoryImpl implements SDUIEnrichedSecondaryFactory {

    @NotNull
    private final SDUITripsSlimCardSubTextFactory slimCardSubTextFactory;

    public SDUIEnrichedSecondaryFactoryImpl(@NotNull SDUITripsSlimCardSubTextFactory slimCardSubTextFactory) {
        Intrinsics.checkNotNullParameter(slimCardSubTextFactory, "slimCardSubTextFactory");
        this.slimCardSubTextFactory = slimCardSubTextFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUIEnrichedSecondaryFactory
    @NotNull
    public SDUIEnrichedSecondary create(@NotNull TripsGraphicTextGroup graphicTextGroup) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(graphicTextGroup, "graphicTextGroup");
        String accessibility = graphicTextGroup.getAccessibility();
        List<TripsGraphicTextGroup.Item> listM212969b = graphicTextGroup.m212969b();
        ArrayList arrayList2 = null;
        if (listM212969b != null) {
            List<TripsGraphicTextGroup.Item> list = listM212969b;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((TripsGraphicTextGroup.Item) it.next()).getTripsText());
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            SDUITripsSlimCardSubTextFactory sDUITripsSlimCardSubTextFactory = this.slimCardSubTextFactory;
            arrayList2 = new ArrayList();
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                SDUISlimCardSubText sDUISlimCardSubTextCreate = sDUITripsSlimCardSubTextFactory.create((TripsText) it4.next());
                if (sDUISlimCardSubTextCreate != null) {
                    arrayList2.add(sDUISlimCardSubTextCreate);
                }
            }
        }
        return new SDUIEnrichedSecondary(accessibility, arrayList2);
    }
}

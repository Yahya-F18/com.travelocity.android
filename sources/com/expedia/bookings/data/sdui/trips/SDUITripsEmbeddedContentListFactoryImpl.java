package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.trips.SDUITripsContent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsEmbeddedContentLineItem;
import s30.TripsEmbeddedContentList;

/* compiled from: SDUITripsEmbeddedContentListFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentListFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentListFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentItemFactory;", "embeddedContentItemFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentItemFactory;)V", "Ls30/r9;", "embeddedContentList", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsEmbeddedContentList;", "create", "(Ls30/r9;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsEmbeddedContentList;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentItemFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsEmbeddedContentListFactoryImpl implements SDUITripsEmbeddedContentListFactory {

    @NotNull
    private final SDUITripsEmbeddedContentItemFactory embeddedContentItemFactory;

    public SDUITripsEmbeddedContentListFactoryImpl(@NotNull SDUITripsEmbeddedContentItemFactory embeddedContentItemFactory) {
        Intrinsics.checkNotNullParameter(embeddedContentItemFactory, "embeddedContentItemFactory");
        this.embeddedContentItemFactory = embeddedContentItemFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsEmbeddedContentListFactory
    @NotNull
    public SDUITripsContent.TripsEmbeddedContentList create(@NotNull TripsEmbeddedContentList embeddedContentList) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(embeddedContentList, "embeddedContentList");
        String primary = embeddedContentList.getPrimary();
        List<String> listM212286c = embeddedContentList.m212286c();
        if (listM212286c == null) {
            listM212286c = C41063f.m123527n();
        }
        SDUITripsContentTheme sDUITripsContentTheme = SDUITripsContentKt.toSDUITripsContentTheme(embeddedContentList.getTheme());
        List<TripsEmbeddedContentList.Item> listM212284a = embeddedContentList.m212284a();
        if (listM212284a != null) {
            List<TripsEmbeddedContentList.Item> list = listM212284a;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<TripsEmbeddedContentLineItem.Item> listM211963a = ((TripsEmbeddedContentList.Item) it.next()).getTripsEmbeddedContentLineItem().m211963a();
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM211963a, 10));
                Iterator<T> it4 = listM211963a.iterator();
                while (it4.hasNext()) {
                    arrayList2.add(this.embeddedContentItemFactory.create(((TripsEmbeddedContentLineItem.Item) it4.next()).getTripsEmbeddedContentItem()));
                }
                arrayList.add(new SDUITripsEmbeddedContentLineItem(arrayList2));
            }
        } else {
            arrayList = null;
        }
        return new SDUITripsContent.TripsEmbeddedContentList(primary, listM212286c, sDUITripsContentTheme, arrayList);
    }
}

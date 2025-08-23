package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUITripsEmblem;
import com.expedia.bookings.data.sdui.trips.SDUITripsContent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsContent;
import s30.TripsContentColumns;
import s30.TripsContentList;
import s30.TripsEmblemsInlineContent;

/* compiled from: SDUITripsContentFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentListFactory;", "tripsContentListFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmblemsInlineContentFactory;", "tripsEmblemsInlineContentFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentListFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmblemsInlineContentFactory;)V", "Ls30/m5;", "apiTripsContent", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent;", "create", "(Ls30/m5;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentListFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmblemsInlineContentFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsContentFactoryImpl implements SDUITripsContentFactory {

    @NotNull
    private final SDUITripsContentListFactory tripsContentListFactory;

    @NotNull
    private final SDUITripsEmblemsInlineContentFactory tripsEmblemsInlineContentFactory;

    public SDUITripsContentFactoryImpl(@NotNull SDUITripsContentListFactory tripsContentListFactory, @NotNull SDUITripsEmblemsInlineContentFactory tripsEmblemsInlineContentFactory) {
        Intrinsics.checkNotNullParameter(tripsContentListFactory, "tripsContentListFactory");
        Intrinsics.checkNotNullParameter(tripsEmblemsInlineContentFactory, "tripsEmblemsInlineContentFactory");
        this.tripsContentListFactory = tripsContentListFactory;
        this.tripsEmblemsInlineContentFactory = tripsEmblemsInlineContentFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsContentFactory
    public SDUITripsContent create(@NotNull TripsContent apiTripsContent) {
        Intrinsics.checkNotNullParameter(apiTripsContent, "apiTripsContent");
        TripsContentColumns tripsContentColumns = apiTripsContent.getTripsContentColumns();
        TripsContentList tripsContentList = apiTripsContent.getTripsContentList();
        TripsEmblemsInlineContent tripsEmblemsInlineContent = apiTripsContent.getTripsEmblemsInlineContent();
        if (tripsContentColumns != null) {
            String primary = tripsContentColumns.getPrimary();
            List<String> listM212275c = tripsContentColumns.m212275c();
            if (listM212275c == null) {
                listM212275c = C41063f.m123527n();
            }
            List<TripsContentColumns.Column> listM212273a = tripsContentColumns.m212273a();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listM212273a.iterator();
            while (it.hasNext()) {
                SDUITripsContent.TripsContentList tripsContentListCreate = this.tripsContentListFactory.create(((TripsContentColumns.Column) it.next()).getTripsContentList());
                if (tripsContentListCreate != null) {
                    arrayList.add(tripsContentListCreate);
                }
            }
            return new SDUITripsContent.TripsContentColumns(primary, listM212275c, arrayList);
        }
        if (tripsEmblemsInlineContent == null) {
            return this.tripsContentListFactory.create(tripsContentList);
        }
        String primary2 = tripsEmblemsInlineContent.getPrimary();
        List<String> listM212537c = tripsEmblemsInlineContent.m212537c();
        if (listM212537c == null) {
            listM212537c = C41063f.m123527n();
        }
        List<TripsEmblemsInlineContent.Emblem> listM212535a = tripsEmblemsInlineContent.m212535a();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it4 = listM212535a.iterator();
        while (it4.hasNext()) {
            SDUITripsEmblem sDUITripsEmblemCreate = this.tripsEmblemsInlineContentFactory.create((TripsEmblemsInlineContent.Emblem) it4.next());
            if (sDUITripsEmblemCreate != null) {
                arrayList2.add(sDUITripsEmblemCreate);
            }
        }
        return new SDUITripsContent.TripsEmblemsInlineContent(primary2, listM212537c, arrayList2);
    }
}

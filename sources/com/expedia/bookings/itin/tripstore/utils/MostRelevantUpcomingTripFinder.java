package com.expedia.bookings.itin.tripstore.utils;

import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.itin.tripstore.data.TripFolderLOB;
import cu3.C20691b;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: MostRelevantUpcomingTripFinder.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tJ\u0016\u0010\n\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tJ\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tJ\u0016\u0010\f\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tJ\u0014\u0010\r\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tJ\u0018\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\t*\b\u0012\u0004\u0012\u00020\u00070\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/MostRelevantUpcomingTripFinder;", "", "folderFilters", "Lcom/expedia/bookings/itin/tripstore/utils/TripFolderFilterUtil;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/utils/TripFolderFilterUtil;)V", "getMostRelevantUpcomingTripFolder", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "folders", "", "getNext24HoursFlightTripFolder", "getImminentHotelTripFolder", "getMostImminentTripFolder", "hasUpcomingCarsTrip", "", "filterCurrentOrUpcoming", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class MostRelevantUpcomingTripFinder {
    public static final int $stable = TripFolderFilterUtil.$stable;

    @NotNull
    private final TripFolderFilterUtil folderFilters;

    public MostRelevantUpcomingTripFinder(@NotNull TripFolderFilterUtil folderFilters) {
        Intrinsics.checkNotNullParameter(folderFilters, "folderFilters");
        this.folderFilters = folderFilters;
    }

    private final List<TripFolder> filterCurrentOrUpcoming(List<TripFolder> list) {
        return this.folderFilters.filterCurrentOrUpcomingTripFolders(list);
    }

    public final TripFolder getImminentHotelTripFolder(@NotNull List<TripFolder> folders) {
        Intrinsics.checkNotNullParameter(folders, "folders");
        return (TripFolder) CollectionsKt.firstOrNull(CollectionsKt.m123330f1(this.folderFilters.filterTripFoldersWithImminentHotel(folders), new Comparator() { // from class: com.expedia.bookings.itin.tripstore.utils.MostRelevantUpcomingTripFinder$getImminentHotelTripFolder$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t14, T t15) {
                return C20691b.m60631d(((TripFolder) t14).getStartTime(), ((TripFolder) t15).getStartTime());
            }
        }));
    }

    public final TripFolder getMostImminentTripFolder(@NotNull List<TripFolder> folders) {
        Intrinsics.checkNotNullParameter(folders, "folders");
        TripFolder next24HoursFlightTripFolder = getNext24HoursFlightTripFolder(folders);
        TripFolder imminentHotelTripFolder = getImminentHotelTripFolder(folders);
        TripFolder mostRelevantUpcomingTripFolder = getMostRelevantUpcomingTripFolder(folders);
        if (mostRelevantUpcomingTripFolder == null) {
            return null;
        }
        return next24HoursFlightTripFolder == null ? imminentHotelTripFolder == null ? mostRelevantUpcomingTripFolder : imminentHotelTripFolder : next24HoursFlightTripFolder;
    }

    public final TripFolder getMostRelevantUpcomingTripFolder(@NotNull List<TripFolder> folders) {
        Intrinsics.checkNotNullParameter(folders, "folders");
        return (TripFolder) CollectionsKt.firstOrNull(filterCurrentOrUpcoming(folders));
    }

    public final TripFolder getNext24HoursFlightTripFolder(@NotNull List<TripFolder> folders) {
        Intrinsics.checkNotNullParameter(folders, "folders");
        return (TripFolder) CollectionsKt.firstOrNull(CollectionsKt.m123330f1(this.folderFilters.filterTripFoldersWith24HoursFlight(folders), new Comparator() { // from class: com.expedia.bookings.itin.tripstore.utils.MostRelevantUpcomingTripFinder$getNext24HoursFlightTripFolder$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t14, T t15) {
                return C20691b.m60631d(((TripFolder) t14).getStartTime(), ((TripFolder) t15).getStartTime());
            }
        }));
    }

    public final boolean hasUpcomingCarsTrip(@NotNull List<TripFolder> folders) {
        Intrinsics.checkNotNullParameter(folders, "folders");
        List<TripFolder> listFilterCurrentOrUpcoming = filterCurrentOrUpcoming(folders);
        if ((listFilterCurrentOrUpcoming instanceof Collection) && listFilterCurrentOrUpcoming.isEmpty()) {
            return false;
        }
        Iterator<T> it = listFilterCurrentOrUpcoming.iterator();
        while (it.hasNext()) {
            if (((TripFolder) it.next()).getLobs().contains(TripFolderLOB.CAR)) {
                return true;
            }
        }
        return false;
    }
}

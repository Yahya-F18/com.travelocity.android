package com.expedia.bookings.itin.tripstore.utils;

import com.expedia.bookings.itin.tripstore.data.BookingStatus;
import com.expedia.bookings.itin.tripstore.data.CustomerSupport;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinDetailsResponse;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.itin.tripstore.data.TripFolderLevelOfDetail;
import com.expedia.bookings.itin.tripstore.data.TripFolderProduct;
import com.expedia.bookings.itin.tripstore.data.TripFolderState;
import com.expedia.bookings.itin.tripstore.extensions.TripFolderExtensionsKt;
import com.expedia.bookings.utils.DateTimeSource;
import cu3.C20691b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.joda.time.ReadableInstant;

/* compiled from: TripFolderFilterUtil.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016J\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\bH\u0002J\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00172\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/TripFolderFilterUtil;", "Lcom/expedia/bookings/itin/tripstore/utils/BookedTripFilter;", "dateTimeSource", "Lcom/expedia/bookings/utils/DateTimeSource;", "<init>", "(Lcom/expedia/bookings/utils/DateTimeSource;)V", "filterCurrentOrUpcomingTripFolders", "", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "folders", "filterCurrentTripFolders", "filterUpcomingTripFolders", "filterPastTripFolders", "filterCancelledProducts", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderProduct;", "filterPastTripFoldersToUpdate", "filterCancelledTripFoldersToUpdate", "filterTripFoldersWith24HoursFlight", "filterTripFoldersWithImminentHotel", "shouldUpdateFolder", "", "folder", "filterCancelledTripFolderItinForFirstCancelRefundURL", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class TripFolderFilterUtil implements BookedTripFilter {
    public static final int $stable = 8;

    @NotNull
    private final DateTimeSource dateTimeSource;

    public TripFolderFilterUtil(@NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        this.dateTimeSource = dateTimeSource;
    }

    private final boolean shouldUpdateFolder(TripFolder folder) {
        return (folder.getTripFolderLevelOfDetail() == TripFolderLevelOfDetail.SUMMARY) || (folder.getEndTime().compareTo((ReadableInstant) this.dateTimeSource.now().minusDays(60)) > 0);
    }

    @NotNull
    public final List<TripFolderProduct> filterCancelledProducts(@NotNull List<TripFolder> folders) {
        Intrinsics.checkNotNullParameter(folders, "folders");
        ArrayList arrayList = new ArrayList();
        for (Object obj : folders) {
            if (((TripFolder) obj).getTripFolderLevelOfDetail() == TripFolderLevelOfDetail.DETAIL) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList2, ((TripFolder) it.next()).getProducts());
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (((TripFolderProduct) obj2).getBookingStatus() == TripFolderState.CANCELLED) {
                arrayList3.add(obj2);
            }
        }
        return CollectionsKt.m123330f1(arrayList3, new Comparator() { // from class: com.expedia.bookings.itin.tripstore.utils.TripFolderFilterUtil$filterCancelledProducts$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t14, T t15) {
                return C20691b.m60631d(((TripFolderProduct) t15).getEndTime(), ((TripFolderProduct) t14).getEndTime());
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String filterCancelledTripFolderItinForFirstCancelRefundURL(@NotNull List<TripFolder> folders) {
        String cancelRefundInCrisisInfoURL;
        Intrinsics.checkNotNullParameter(folders, "folders");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = folders.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, ((TripFolder) it.next()).getTripDetails());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            Itin itin = ((ItinDetailsResponse) it4.next()).getItin();
            if (itin != null) {
                arrayList2.add(itin);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (((Itin) obj).getBookingStatus() == BookingStatus.CANCELLED) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it5 = arrayList3.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            CustomerSupport customerSupport = ((Itin) it5.next()).getCustomerSupport();
            cancelRefundInCrisisInfoURL = customerSupport != null ? customerSupport.getCancelRefundInCrisisInfoURL() : null;
            if (cancelRefundInCrisisInfoURL != null) {
                arrayList4.add(cancelRefundInCrisisInfoURL);
            }
        }
        Iterator it6 = arrayList4.iterator();
        while (true) {
            if (!it6.hasNext()) {
                break;
            }
            Object next = it6.next();
            if (!StringsKt.m130339n0((String) next)) {
                cancelRefundInCrisisInfoURL = next;
                break;
            }
        }
        return cancelRefundInCrisisInfoURL;
    }

    @NotNull
    public final List<TripFolder> filterCancelledTripFoldersToUpdate(@NotNull List<TripFolder> folders) {
        Intrinsics.checkNotNullParameter(folders, "folders");
        ArrayList arrayList = new ArrayList();
        for (Object obj : folders) {
            TripFolder tripFolder = (TripFolder) obj;
            if (tripFolder.getBookingStatus() == TripFolderState.CANCELLED && shouldUpdateFolder(tripFolder)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.m123330f1(arrayList, new Comparator() { // from class: com.expedia.bookings.itin.tripstore.utils.TripFolderFilterUtil$filterCancelledTripFoldersToUpdate$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t14, T t15) {
                return C20691b.m60631d(((TripFolder) t15).getEndTime(), ((TripFolder) t14).getEndTime());
            }
        });
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.BookedTripFilter
    @NotNull
    public List<TripFolder> filterCurrentOrUpcomingTripFolders(@NotNull List<TripFolder> folders) {
        Intrinsics.checkNotNullParameter(folders, "folders");
        ArrayList arrayList = new ArrayList();
        for (Object obj : folders) {
            if (TripFolderExtensionsKt.isCurrentOrUpcomingAndNotCancelled((TripFolder) obj, this.dateTimeSource)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.m123330f1(arrayList, new Comparator() { // from class: com.expedia.bookings.itin.tripstore.utils.TripFolderFilterUtil$filterCurrentOrUpcomingTripFolders$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t14, T t15) {
                return C20691b.m60631d(((TripFolder) t14).getStartTime(), ((TripFolder) t15).getStartTime());
            }
        });
    }

    @NotNull
    public final List<TripFolder> filterCurrentTripFolders(@NotNull List<TripFolder> folders) {
        Intrinsics.checkNotNullParameter(folders, "folders");
        ArrayList arrayList = new ArrayList();
        for (Object obj : folders) {
            if (TripFolderExtensionsKt.isCurrentAndNotCancelled((TripFolder) obj, this.dateTimeSource)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.m123330f1(arrayList, new Comparator() { // from class: com.expedia.bookings.itin.tripstore.utils.TripFolderFilterUtil$filterCurrentTripFolders$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t14, T t15) {
                return C20691b.m60631d(((TripFolder) t14).getStartTime(), ((TripFolder) t15).getStartTime());
            }
        });
    }

    @NotNull
    public final List<TripFolder> filterPastTripFolders(@NotNull List<TripFolder> folders) {
        Intrinsics.checkNotNullParameter(folders, "folders");
        ArrayList arrayList = new ArrayList();
        for (Object obj : folders) {
            if (TripFolderExtensionsKt.isPastAndNotCancelled((TripFolder) obj, this.dateTimeSource)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.m123330f1(arrayList, new Comparator() { // from class: com.expedia.bookings.itin.tripstore.utils.TripFolderFilterUtil$filterPastTripFolders$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t14, T t15) {
                return C20691b.m60631d(((TripFolder) t15).getEndTime(), ((TripFolder) t14).getEndTime());
            }
        });
    }

    @NotNull
    public final List<TripFolder> filterPastTripFoldersToUpdate(@NotNull List<TripFolder> folders) {
        Intrinsics.checkNotNullParameter(folders, "folders");
        ArrayList arrayList = new ArrayList();
        for (Object obj : folders) {
            TripFolder tripFolder = (TripFolder) obj;
            if (TripFolderExtensionsKt.isPastAndNotCancelled(tripFolder, this.dateTimeSource) && shouldUpdateFolder(tripFolder)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.m123330f1(arrayList, new Comparator() { // from class: com.expedia.bookings.itin.tripstore.utils.TripFolderFilterUtil$filterPastTripFoldersToUpdate$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t14, T t15) {
                return C20691b.m60631d(((TripFolder) t15).getEndTime(), ((TripFolder) t14).getEndTime());
            }
        });
    }

    @NotNull
    public final List<TripFolder> filterTripFoldersWith24HoursFlight(@NotNull List<TripFolder> folders) {
        Intrinsics.checkNotNullParameter(folders, "folders");
        ArrayList arrayList = new ArrayList();
        for (Object obj : folders) {
            TripFolder tripFolder = (TripFolder) obj;
            if (tripFolder.getBookingStatus() == TripFolderState.BOOKED && TripFolderExtensionsKt.getNext24HoursFlight(tripFolder, this.dateTimeSource) != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<TripFolder> filterTripFoldersWithImminentHotel(@NotNull List<TripFolder> folders) {
        Intrinsics.checkNotNullParameter(folders, "folders");
        List<TripFolder> list = folders;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            TripFolder tripFolder = (TripFolder) obj;
            if (tripFolder.getBookingStatus() == TripFolderState.BOOKED && TripFolderExtensionsKt.getNextCheckInHotel(tripFolder, this.dateTimeSource) != null) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            TripFolder tripFolder2 = (TripFolder) obj2;
            if (tripFolder2.getBookingStatus() == TripFolderState.BOOKED && TripFolderExtensionsKt.getNextCheckOutHotel(tripFolder2, this.dateTimeSource) != null) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    @NotNull
    public final List<TripFolder> filterUpcomingTripFolders(@NotNull List<TripFolder> folders) {
        Intrinsics.checkNotNullParameter(folders, "folders");
        ArrayList arrayList = new ArrayList();
        for (Object obj : folders) {
            if (TripFolderExtensionsKt.isUpcomingAndNotCancelled((TripFolder) obj, this.dateTimeSource)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.m123330f1(arrayList, new Comparator() { // from class: com.expedia.bookings.itin.tripstore.utils.TripFolderFilterUtil$filterUpcomingTripFolders$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t14, T t15) {
                return C20691b.m60631d(((TripFolder) t14).getStartTime(), ((TripFolder) t15).getStartTime());
            }
        });
    }
}

package com.expedia.bookings.itin.tripstore.extensions;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.tripstore.data.Flight;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinDetailsResponse;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.bookings.itin.tripstore.data.ItinTime;
import com.expedia.bookings.itin.tripstore.data.OwnerInfo;
import com.expedia.bookings.itin.tripstore.data.OwnerType;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.itin.tripstore.data.TripFolderLOB;
import com.expedia.bookings.itin.tripstore.data.TripFolderLevelOfDetail;
import com.expedia.bookings.itin.tripstore.data.TripFolderProduct;
import com.expedia.bookings.itin.tripstore.data.TripFolderState;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.bookings.utils.DateTimeSourceImpl;
import cu3.C20691b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.ReadableInstant;

/* compiled from: TripFolderExtensions.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0007\u001a\u0014\u0010\b\u001a\u00020\u0006*\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n\u001a\u0014\u0010\u000b\u001a\u00020\u0006*\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n\u001a\u0014\u0010\f\u001a\u00020\u0006*\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n\u001a\u0014\u0010\r\u001a\u00020\u0006*\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n\u001a\u0014\u0010\r\u001a\u00020\u0006*\u00020\u000e2\b\b\u0002\u0010\t\u001a\u00020\n\u001a\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011\u001a\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\t\u001a\u00020\n\u001a\n\u0010\u0015\u001a\u00020\u0006*\u00020\u000e\u001a\n\u0010\u0016\u001a\u00020\u0006*\u00020\u000e\u001a\n\u0010\u0017\u001a\u00020\u0006*\u00020\u000e\u001a\u0014\u0010\u0018\u001a\u00020\u0006*\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n\u001a\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u001a*\u00020\u00072\u0006\u0010\t\u001a\u00020\n\u001a\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u001c*\u00020\u00072\u0006\u0010\t\u001a\u00020\n\u001a\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u001c*\u00020\u00072\u0006\u0010\t\u001a\u00020\n\u001a\n\u0010\u001e\u001a\u00020\u0006*\u00020\u0007\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u001f"}, m122960d2 = {"iconRes", "", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderLOB;", "getIconRes", "(Lcom/expedia/bookings/itin/tripstore/data/TripFolderLOB;)I", "isDetail", "", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "isCurrentOrUpcomingAndNotCancelled", "dateTimeSource", "Lcom/expedia/bookings/utils/DateTimeSource;", "isCurrentAndNotCancelled", "isUpcomingAndNotCancelled", "isPastAndNotCancelled", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderProduct;", "isCancelled", "bookingStatus", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderState;", "isPast", "endTime", "Lorg/joda/time/DateTime;", "isGuestOrShared", "isGuest", "isShared", "startsWithin15days", "getNext24HoursFlight", "Lcom/expedia/bookings/itin/tripstore/data/Flight;", "getNextCheckInHotel", "Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;", "getNextCheckOutHotel", "hasActiveBookings", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class TripFolderExtensionsKt {

    /* compiled from: TripFolderExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TripFolderLOB.values().length];
            try {
                iArr[TripFolderLOB.ACTIVITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TripFolderLOB.HOTEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TripFolderLOB.AIR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TripFolderLOB.CAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TripFolderLOB.RAIL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TripFolderLOB.CRUISE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TripFolderLOB.INSURANCE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[TripFolderLOB.UNKNOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final int getIconRes(@NotNull TripFolderLOB tripFolderLOB) {
        Intrinsics.checkNotNullParameter(tripFolderLOB, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[tripFolderLOB.ordinal()]) {
            case 1:
                return C9867R.drawable.trip_folders_activity_lob_icon;
            case 2:
                return C9867R.drawable.trip_folders_hotel_lob_icon;
            case 3:
                return C9867R.drawable.trip_folders_flight_lob_icon;
            case 4:
                return C9867R.drawable.trip_folders_car_lob_icon;
            case 5:
                return C9867R.drawable.trip_folders_rail_lob_icon;
            case 6:
                return C9867R.drawable.trip_folders_cruise_lob_icon;
            case 7:
            case 8:
                return 0;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final Flight getNext24HoursFlight(@NotNull TripFolder tripFolder, @NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(tripFolder, "<this>");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        List<ItinDetailsResponse> tripDetails = tripFolder.getTripDetails();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = tripDetails.iterator();
        while (it.hasNext()) {
            Itin itin = ((ItinDetailsResponse) it.next()).getItin();
            Flight next24HoursFlight = itin != null ? TripExtensionsKt.getNext24HoursFlight(itin, dateTimeSource) : null;
            if (next24HoursFlight != null) {
                arrayList.add(next24HoursFlight);
            }
        }
        return (Flight) CollectionsKt.firstOrNull(CollectionsKt.m123330f1(arrayList, new Comparator() { // from class: com.expedia.bookings.itin.tripstore.extensions.TripFolderExtensionsKt$getNext24HoursFlight$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t14, T t15) {
                ItinTime departureTime = ((Flight) t14).getDepartureTime();
                DateTime dateTime = departureTime != null ? departureTime.getDateTime() : null;
                ItinTime departureTime2 = ((Flight) t15).getDepartureTime();
                return C20691b.m60631d(dateTime, departureTime2 != null ? departureTime2.getDateTime() : null);
            }
        }));
    }

    public static final ItinHotel getNextCheckInHotel(@NotNull TripFolder tripFolder, @NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(tripFolder, "<this>");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        List<ItinDetailsResponse> tripDetails = tripFolder.getTripDetails();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = tripDetails.iterator();
        while (it.hasNext()) {
            Itin itin = ((ItinDetailsResponse) it.next()).getItin();
            ItinHotel nextCheckInHotel = itin != null ? TripExtensionsKt.getNextCheckInHotel(itin, dateTimeSource) : null;
            if (nextCheckInHotel != null) {
                arrayList.add(nextCheckInHotel);
            }
        }
        return (ItinHotel) CollectionsKt.firstOrNull(CollectionsKt.m123330f1(arrayList, new Comparator() { // from class: com.expedia.bookings.itin.tripstore.extensions.TripFolderExtensionsKt$getNextCheckInHotel$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t14, T t15) {
                ItinTime checkInDateTime = ((ItinHotel) t14).getCheckInDateTime();
                DateTime dateTime = checkInDateTime != null ? checkInDateTime.getDateTime() : null;
                ItinTime checkInDateTime2 = ((ItinHotel) t15).getCheckInDateTime();
                return C20691b.m60631d(dateTime, checkInDateTime2 != null ? checkInDateTime2.getDateTime() : null);
            }
        }));
    }

    public static final ItinHotel getNextCheckOutHotel(@NotNull TripFolder tripFolder, @NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(tripFolder, "<this>");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        List<ItinDetailsResponse> tripDetails = tripFolder.getTripDetails();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = tripDetails.iterator();
        while (it.hasNext()) {
            Itin itin = ((ItinDetailsResponse) it.next()).getItin();
            ItinHotel nextCheckOutHotel = itin != null ? TripExtensionsKt.getNextCheckOutHotel(itin, dateTimeSource) : null;
            if (nextCheckOutHotel != null) {
                arrayList.add(nextCheckOutHotel);
            }
        }
        return (ItinHotel) CollectionsKt.firstOrNull(CollectionsKt.m123330f1(arrayList, new Comparator() { // from class: com.expedia.bookings.itin.tripstore.extensions.TripFolderExtensionsKt$getNextCheckOutHotel$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t14, T t15) {
                ItinTime checkOutDateTime = ((ItinHotel) t14).getCheckOutDateTime();
                DateTime dateTime = checkOutDateTime != null ? checkOutDateTime.getDateTime() : null;
                ItinTime checkOutDateTime2 = ((ItinHotel) t15).getCheckOutDateTime();
                return C20691b.m60631d(dateTime, checkOutDateTime2 != null ? checkOutDateTime2.getDateTime() : null);
            }
        }));
    }

    public static final boolean hasActiveBookings(@NotNull TripFolder tripFolder) {
        Intrinsics.checkNotNullParameter(tripFolder, "<this>");
        List<TripFolderProduct> products = tripFolder.getProducts();
        if ((products instanceof Collection) && products.isEmpty()) {
            return false;
        }
        Iterator<T> it = products.iterator();
        while (it.hasNext()) {
            if (((TripFolderProduct) it.next()).getBookingStatus() == TripFolderState.BOOKED) {
                return true;
            }
        }
        return false;
    }

    public static final boolean isCancelled(@NotNull TripFolderState bookingStatus) {
        Intrinsics.checkNotNullParameter(bookingStatus, "bookingStatus");
        return bookingStatus == TripFolderState.CANCELLED;
    }

    public static final boolean isCurrentAndNotCancelled(@NotNull TripFolder tripFolder, @NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(tripFolder, "<this>");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        return (!isPast(tripFolder.getStartTime(), dateTimeSource) || isPast(tripFolder.getEndTime(), dateTimeSource) || isCancelled(tripFolder.getBookingStatus())) ? false : true;
    }

    public static /* synthetic */ boolean isCurrentAndNotCancelled$default(TripFolder tripFolder, DateTimeSource dateTimeSource, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            dateTimeSource = new DateTimeSourceImpl();
        }
        return isCurrentAndNotCancelled(tripFolder, dateTimeSource);
    }

    public static final boolean isCurrentOrUpcomingAndNotCancelled(@NotNull TripFolder tripFolder, @NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(tripFolder, "<this>");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        return (isPast(tripFolder.getEndTime(), dateTimeSource) || isCancelled(tripFolder.getBookingStatus())) ? false : true;
    }

    public static /* synthetic */ boolean isCurrentOrUpcomingAndNotCancelled$default(TripFolder tripFolder, DateTimeSource dateTimeSource, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            dateTimeSource = new DateTimeSourceImpl();
        }
        return isCurrentOrUpcomingAndNotCancelled(tripFolder, dateTimeSource);
    }

    public static final boolean isDetail(@NotNull TripFolder tripFolder) {
        Intrinsics.checkNotNullParameter(tripFolder, "<this>");
        return tripFolder.getTripFolderLevelOfDetail() == TripFolderLevelOfDetail.DETAIL;
    }

    public static final boolean isGuest(@NotNull TripFolderProduct tripFolderProduct) {
        Intrinsics.checkNotNullParameter(tripFolderProduct, "<this>");
        OwnerInfo ownerInfo = tripFolderProduct.getOwnerInfo();
        return (ownerInfo != null ? ownerInfo.getOwnership() : null) == OwnerType.GUEST;
    }

    public static final boolean isGuestOrShared(@NotNull TripFolderProduct tripFolderProduct) {
        Intrinsics.checkNotNullParameter(tripFolderProduct, "<this>");
        return isGuest(tripFolderProduct) || isShared(tripFolderProduct);
    }

    public static final boolean isPast(@NotNull DateTime endTime, @NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        return endTime.compareTo((ReadableInstant) dateTimeSource.now()) < 0;
    }

    public static /* synthetic */ boolean isPast$default(DateTime dateTime, DateTimeSource dateTimeSource, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            dateTimeSource = new DateTimeSourceImpl();
        }
        return isPast(dateTime, dateTimeSource);
    }

    public static final boolean isPastAndNotCancelled(@NotNull TripFolder tripFolder, @NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(tripFolder, "<this>");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        return isPast(tripFolder.getEndTime(), dateTimeSource) && !isCancelled(tripFolder.getBookingStatus());
    }

    public static /* synthetic */ boolean isPastAndNotCancelled$default(TripFolder tripFolder, DateTimeSource dateTimeSource, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            dateTimeSource = new DateTimeSourceImpl();
        }
        return isPastAndNotCancelled(tripFolder, dateTimeSource);
    }

    public static final boolean isShared(@NotNull TripFolderProduct tripFolderProduct) {
        Intrinsics.checkNotNullParameter(tripFolderProduct, "<this>");
        OwnerInfo ownerInfo = tripFolderProduct.getOwnerInfo();
        return (ownerInfo != null ? ownerInfo.getOwnership() : null) == OwnerType.SHARED;
    }

    public static final boolean isUpcomingAndNotCancelled(@NotNull TripFolder tripFolder, @NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(tripFolder, "<this>");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        return (isPast(tripFolder.getStartTime(), dateTimeSource) || isCancelled(tripFolder.getBookingStatus())) ? false : true;
    }

    public static /* synthetic */ boolean isUpcomingAndNotCancelled$default(TripFolder tripFolder, DateTimeSource dateTimeSource, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            dateTimeSource = new DateTimeSourceImpl();
        }
        return isUpcomingAndNotCancelled(tripFolder, dateTimeSource);
    }

    public static final boolean startsWithin15days(@NotNull TripFolder tripFolder, @NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(tripFolder, "<this>");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        return tripFolder.getStartTime().isAfter(dateTimeSource.now()) && tripFolder.getStartTime().minusDays(15).compareTo((ReadableInstant) dateTimeSource.now()) < 0;
    }

    public static /* synthetic */ boolean startsWithin15days$default(TripFolder tripFolder, DateTimeSource dateTimeSource, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            dateTimeSource = new DateTimeSourceImpl();
        }
        return startsWithin15days(tripFolder, dateTimeSource);
    }

    public static final boolean isPastAndNotCancelled(@NotNull TripFolderProduct tripFolderProduct, @NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(tripFolderProduct, "<this>");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        return isPast(tripFolderProduct.getEndTime(), dateTimeSource) && !isCancelled(tripFolderProduct.getBookingStatus());
    }

    public static /* synthetic */ boolean isPastAndNotCancelled$default(TripFolderProduct tripFolderProduct, DateTimeSource dateTimeSource, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            dateTimeSource = new DateTimeSourceImpl();
        }
        return isPastAndNotCancelled(tripFolderProduct, dateTimeSource);
    }
}

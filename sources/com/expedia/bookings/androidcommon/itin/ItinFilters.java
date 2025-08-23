package com.expedia.bookings.androidcommon.itin;

import com.expedia.bookings.itin.tripstore.data.BookingStatus;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import com.expedia.bookings.utils.DateTimeSource;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: ItinFilters.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/itin/ItinFilters;", "Lcom/expedia/bookings/androidcommon/itin/ItinFiltersSource;", "<init>", "()V", "upcomingAndCurrent", "Lkotlin/Function2;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "Lcom/expedia/bookings/utils/DateTimeSource;", "", "getUpcomingAndCurrent", "()Lkotlin/jvm/functions/Function2;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ItinFilters implements ItinFiltersSource {
    public static final int $stable = 0;

    @NotNull
    private final Function2<Itin, DateTimeSource, Boolean> upcomingAndCurrent = new Function2() { // from class: com.expedia.bookings.androidcommon.itin.a
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return Boolean.valueOf(ItinFilters.upcomingAndCurrent$lambda$0((Itin) obj, (DateTimeSource) obj2));
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean upcomingAndCurrent$lambda$0(Itin itin, DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        DateTime dateTimeTripEndDate = TripExtensionsKt.tripEndDate(itin);
        return dateTimeTripEndDate != null && itin.getBookingStatus() == BookingStatus.BOOKED && dateTimeTripEndDate.isAfter(dateTimeSource.now());
    }

    @Override // com.expedia.bookings.androidcommon.itin.ItinFiltersSource
    @NotNull
    public Function2<Itin, DateTimeSource, Boolean> getUpcomingAndCurrent() {
        return this.upcomingAndCurrent;
    }
}

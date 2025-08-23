package com.expedia.search.utils;

import com.expedia.bookings.extensions.LocalDateGraphQLExtensionKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Date;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ChildInput;
import md0.PropertyDateRangeInput;
import md0.RoomInput;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: SearchFormsUtils.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0004\u001a\u00020\u0001*\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\t\u001a\u00020\u0001*\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00072\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lke/z;", "Lorg/joda/time/LocalDate;", "toLocalDate", "(Lke/z;)Lorg/joda/time/LocalDate;", "validateStartDate", "(Lorg/joda/time/LocalDate;)Lorg/joda/time/LocalDate;", "startDate", "", "plusDaysIfInvalid", "validateEndDate", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;I)Lorg/joda/time/LocalDate;", "endDate", "Lmd0/k03;", "getPropertyDateRange", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)Lmd0/k03;", "adults", "", "children", "Lmd0/y63;", "getRoom", "(ILjava/util/List;)Lmd0/y63;", "search_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SearchFormsUtilsKt {
    public static final PropertyDateRangeInput getPropertyDateRange(LocalDate localDate, LocalDate localDate2) {
        if (localDate == null || localDate2 == null) {
            return null;
        }
        return new PropertyDateRangeInput(LocalDateGraphQLExtensionKt.toDateInput(localDate), LocalDateGraphQLExtensionKt.toDateInput(localDate2));
    }

    @NotNull
    public static final RoomInput getRoom(int i14, List<Integer> list) {
        ArrayList arrayList;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        if (list != null) {
            List<Integer> list2 = list;
            arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new ChildInput(((Number) it.next()).intValue()));
            }
        } else {
            arrayList = null;
        }
        return new RoomInput(i14, companion.m146519c(arrayList));
    }

    @NotNull
    public static final LocalDate toLocalDate(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        return new LocalDate(date.getYear(), date.getMonth(), date.getDay());
    }

    @NotNull
    public static final LocalDate validateEndDate(LocalDate localDate, @NotNull LocalDate startDate, int i14) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        if (localDate != null) {
            if (!localDate.isAfter(startDate)) {
                localDate = null;
            }
            if (localDate != null) {
                return localDate;
            }
        }
        LocalDate localDatePlusDays = startDate.plusDays(i14);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        return localDatePlusDays;
    }

    public static /* synthetic */ LocalDate validateEndDate$default(LocalDate localDate, LocalDate localDate2, int i14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            i14 = 0;
        }
        return validateEndDate(localDate, localDate2, i14);
    }

    @NotNull
    public static final LocalDate validateStartDate(LocalDate localDate) {
        LocalDate localDate2 = new LocalDate();
        if (localDate != null) {
            if (!localDate.isAfter(localDate2)) {
                localDate = null;
            }
            if (localDate != null) {
                return localDate;
            }
        }
        return localDate2;
    }
}

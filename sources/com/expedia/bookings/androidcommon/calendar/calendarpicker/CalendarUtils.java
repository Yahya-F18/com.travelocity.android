package com.expedia.bookings.androidcommon.calendar.calendarpicker;

import com.expedia.bookings.utils.time.BaseJodaUtils;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.LocalDate;
import org.joda.time.YearMonth;

/* compiled from: CalendarUtils.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/calendar/calendarpicker/CalendarUtils;", "", "<init>", "()V", "computeVisibleDays", "", "Lorg/joda/time/LocalDate;", "displayYearMonth", "Lorg/joda/time/YearMonth;", LayoutGridElement.JSON_PROPERTY_ROWS, "", "cols", "(Lorg/joda/time/YearMonth;II)[[Lorg/joda/time/LocalDate;", "isExpired", "", "timestamp", "", "cutoff", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CalendarUtils {
    public static final int $stable = 0;

    @NotNull
    public static final CalendarUtils INSTANCE = new CalendarUtils();

    private CalendarUtils() {
    }

    @JvmStatic
    public static final boolean isExpired(long timestamp, long cutoff) {
        long millis = DateTime.now().getMillis();
        return millis < timestamp || timestamp + cutoff < millis;
    }

    @NotNull
    public final LocalDate[][] computeVisibleDays(@NotNull YearMonth displayYearMonth, int rows, int cols) {
        Intrinsics.checkNotNullParameter(displayYearMonth, "displayYearMonth");
        LocalDate[][] localDateArr = new LocalDate[rows][];
        for (int i14 = 0; i14 < rows; i14++) {
            localDateArr[i14] = new LocalDate[cols];
        }
        LocalDate localDate = displayYearMonth.toLocalDate(1);
        while (localDate.getDayOfWeek() != BaseJodaUtils.getFirstDayOfWeek()) {
            localDate = localDate.minusDays(1);
        }
        for (int i15 = 0; i15 < rows; i15++) {
            for (int i16 = 0; i16 < cols; i16++) {
                localDateArr[i15][i16] = localDate.plusDays((i15 * cols) + i16);
            }
        }
        return localDateArr;
    }
}

package com.expedia.bookings.dates;

import android.content.Context;
import android.text.format.DateUtils;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: AndroidDateRangeFormatter.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/dates/AndroidDateRangeFormatter;", "Lcom/expedia/bookings/dates/DateRangeFormatter;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "dateRangeBuffer", "", "formatAbbreviatedDateRange", "", "startDate", "Lorg/joda/time/LocalDate;", "endDate", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AndroidDateRangeFormatter implements DateRangeFormatter {
    private static final int FLAGS_DATE_ABBREV_MONTH = 65552;

    @NotNull
    private final Context context;
    private final long dateRangeBuffer;
    public static final int $stable = 8;

    public AndroidDateRangeFormatter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.dateRangeBuffer = TimeUnit.HOURS.toMillis(1L);
    }

    @Override // com.expedia.bookings.dates.DateRangeFormatter
    @NotNull
    public String formatAbbreviatedDateRange(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        String dateRange = DateUtils.formatDateRange(this.context, startDate.toDateTimeAtStartOfDay().getMillis(), this.dateRangeBuffer + endDate.toDateTimeAtStartOfDay().getMillis(), FLAGS_DATE_ABBREV_MONTH);
        Intrinsics.checkNotNullExpressionValue(dateRange, "formatDateRange(...)");
        return dateRange;
    }
}

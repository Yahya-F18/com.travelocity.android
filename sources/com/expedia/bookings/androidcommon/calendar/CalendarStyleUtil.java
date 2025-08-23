package com.expedia.bookings.androidcommon.calendar;

import android.content.Context;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.androidcommon.calendar.calendarpicker.CalendarPicker;
import com.expedia.bookings.androidcommon.calendar.calendarpicker.DaysOfWeekView;
import com.expedia.bookings.androidcommon.calendar.calendarpicker.MonthView;
import com.expediagroup.egds.tokens.AbstractC18527l;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CalendarStyleUtil.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/calendar/CalendarStyleUtil;", "", "<init>", "()V", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CalendarStyleUtil {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: CalendarStyleUtil.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0003\u0010\u000e\u001a\u00020\u000fH\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/calendar/CalendarStyleUtil$Companion;", "", "<init>", "()V", "style", "", "context", "Landroid/content/Context;", "calendar", "Lcom/expedia/bookings/androidcommon/calendar/calendarpicker/CalendarPicker;", "monthView", "Lcom/expedia/bookings/androidcommon/calendar/calendarpicker/MonthView;", "dayOfWeek", "Lcom/expedia/bookings/androidcommon/calendar/calendarpicker/DaysOfWeekView;", "textEqualsDatesColor", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void style$default(Companion companion, Context context, CalendarPicker calendarPicker, MonthView monthView, DaysOfWeekView daysOfWeekView, int i14, int i15, Object obj) {
            if ((i15 & 16) != 0) {
                i14 = C9671R.color.app_primary;
            }
            companion.style(context, calendarPicker, monthView, daysOfWeekView, i14);
        }

        @JvmStatic
        public final void style(@NotNull Context context, @NotNull CalendarPicker calendar, @NotNull MonthView monthView, @NotNull DaysOfWeekView dayOfWeek, int textEqualsDatesColor) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(calendar, "calendar");
            Intrinsics.checkNotNullParameter(monthView, "monthView");
            Intrinsics.checkNotNullParameter(dayOfWeek, "dayOfWeek");
            monthView.setTextEqualDatesColor(context.getColor(textEqualsDatesColor));
            monthView.setMaxTextSize(context.getResources().getDimension(C18515R.dimen.sizing__3x));
            dayOfWeek.setDayOfWeekRenderer(new CalendarShortDateRenderer());
            calendar.setMonthHeaderTypeface(new AbstractC18527l.d(context).getTypeface());
            dayOfWeek.setTypeface(new AbstractC18527l.d(context).getTypeface());
            monthView.setDaysTypeface(new AbstractC18527l.b(context).getTypeface());
            monthView.setTodayTypeface(new AbstractC18527l.c(context).getTypeface());
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final void style(@NotNull Context context, @NotNull CalendarPicker calendarPicker, @NotNull MonthView monthView, @NotNull DaysOfWeekView daysOfWeekView, int i14) {
        INSTANCE.style(context, calendarPicker, monthView, daysOfWeekView, i14);
    }
}

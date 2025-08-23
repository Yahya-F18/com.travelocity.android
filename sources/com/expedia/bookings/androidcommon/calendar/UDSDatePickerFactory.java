package com.expedia.bookings.androidcommon.calendar;

import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.android.design.component.datepicker.CustomDateTitleProvider;
import com.expedia.android.design.component.datepicker.UDSDatePicker;
import com.expedia.bookings.androidcommon.C10001R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSDatePickerFactory.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001Jy\u0010\u0002\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0003\u0010\u000f\u001a\u00020\u00102\b\b\u0003\u0010\u0011\u001a\u00020\u00102\u0014\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00140\u0013H&¢\u0006\u0002\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;", "", "create", "Lcom/expedia/android/design/component/datepicker/UDSDatePicker;", "oldStart", "", "oldEnd", "bottomMessage", "", "calendarRules", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "customDateTitleProvider", "Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "calendarTracking", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "startDatePlaceHolder", "", "endDatePlaceHolder", "onClick", "Lkotlin/Function1;", "", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;Lcom/expedia/android/design/component/datepicker/CalendarTracking;IILkotlin/jvm/functions/Function1;)Lcom/expedia/android/design/component/datepicker/UDSDatePicker;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface UDSDatePickerFactory {

    /* compiled from: UDSDatePickerFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ UDSDatePicker create$default(UDSDatePickerFactory uDSDatePickerFactory, Long l14, Long l15, String str, CalendarRules calendarRules, CustomDateTitleProvider customDateTitleProvider, CalendarTracking calendarTracking, int i14, int i15, Function1 function1, int i16, Object obj) {
            if (obj == null) {
                return uDSDatePickerFactory.create(l14, l15, str, calendarRules, customDateTitleProvider, calendarTracking, (i16 & 64) != 0 ? C10001R.string.date_picker_start_date : i14, (i16 & 128) != 0 ? C10001R.string.date_picker_end_date : i15, function1);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: create");
        }
    }

    @NotNull
    UDSDatePicker<? extends Object> create(Long oldStart, Long oldEnd, String bottomMessage, @NotNull CalendarRules calendarRules, CustomDateTitleProvider customDateTitleProvider, @NotNull CalendarTracking calendarTracking, int startDatePlaceHolder, int endDatePlaceHolder, @NotNull Function1<Object, Unit> onClick);
}

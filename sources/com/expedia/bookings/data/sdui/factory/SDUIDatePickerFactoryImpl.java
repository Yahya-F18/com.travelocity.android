package com.expedia.bookings.data.sdui.factory;

import com.expedia.bookings.data.sdui.element.SDUIDatePicker;
import com.expedia.bookings.data.sdui.element.SDUIDateRangePicker;
import com.expedia.bookings.data.sdui.element.SDUISingleDatePicker;
import java.util.Calendar;
import ke.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p240ff.EgdsDatePicker;
import p240ff.EgdsDateRangePicker;

/* compiled from: SDUIDatePickerFactory.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/factory/SDUIDatePickerFactoryImpl;", "Lcom/expedia/bookings/data/sdui/factory/SDUIDatePickerFactory;", "<init>", "()V", "", "maxDayRange", "getMaxSelectionDuration", "(Ljava/lang/Integer;)I", "Lke/z;", "", "toMillis", "(Lke/z;)J", "Lff/a;", "egdsDatePicker", "Lff/f;", "egdsDateRangePicker", "Lcom/expedia/bookings/data/sdui/element/SDUIDatePicker;", "createDatePicker", "(Lff/a;Lff/f;)Lcom/expedia/bookings/data/sdui/element/SDUIDatePicker;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUIDatePickerFactoryImpl implements SDUIDatePickerFactory {
    private final int getMaxSelectionDuration(Integer maxDayRange) {
        if (maxDayRange == null || maxDayRange.intValue() >= 28) {
            return 28;
        }
        return maxDayRange.intValue();
    }

    private final long toMillis(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(date.getYear(), date.getMonth() - 1, date.getDay(), 0, 0, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    @Override // com.expedia.bookings.data.sdui.factory.SDUIDatePickerFactory
    @NotNull
    public SDUIDatePicker createDatePicker(@NotNull EgdsDatePicker egdsDatePicker, EgdsDateRangePicker egdsDateRangePicker) {
        Date date;
        Date date2;
        Date date3;
        Date date4;
        Intrinsics.checkNotNullParameter(egdsDatePicker, "egdsDatePicker");
        EgdsDatePicker.SelectedStartDate selectedStartDate = egdsDatePicker.getSelectedStartDate();
        Long lValueOf = null;
        Long lValueOf2 = (selectedStartDate == null || (date4 = selectedStartDate.getDate()) == null) ? null : Long.valueOf(toMillis(date4));
        EgdsDatePicker.ValidDaysLowerBoundInclusive validDaysLowerBoundInclusive = egdsDatePicker.getValidDaysLowerBoundInclusive();
        Long lValueOf3 = (validDaysLowerBoundInclusive == null || (date3 = validDaysLowerBoundInclusive.getDate()) == null) ? null : Long.valueOf(toMillis(date3));
        EgdsDatePicker.ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive = egdsDatePicker.getValidDaysUpperBoundInclusive();
        Long lValueOf4 = (validDaysUpperBoundInclusive == null || (date2 = validDaysUpperBoundInclusive.getDate()) == null) ? null : Long.valueOf(toMillis(date2));
        if (egdsDateRangePicker == null) {
            return new SDUISingleDatePicker(egdsDatePicker.getStartDatePlaceholderText(), egdsDatePicker.getButtonText(), egdsDatePicker.getFooterText(), lValueOf2, lValueOf3, lValueOf4);
        }
        String startDatePlaceholderText = egdsDatePicker.getStartDatePlaceholderText();
        String endDatePlaceholderText = egdsDateRangePicker.getEndDatePlaceholderText();
        String buttonText = egdsDatePicker.getButtonText();
        String footerText = egdsDatePicker.getFooterText();
        EgdsDateRangePicker.SelectedEndDate selectedEndDate = egdsDateRangePicker.getSelectedEndDate();
        if (selectedEndDate != null && (date = selectedEndDate.getDate()) != null) {
            lValueOf = Long.valueOf(toMillis(date));
        }
        return new SDUIDateRangePicker(startDatePlaceholderText, endDatePlaceholderText, buttonText, footerText, lValueOf2, lValueOf, lValueOf3, lValueOf4, getMaxSelectionDuration(egdsDateRangePicker.getMaxNumberOfDaysSelected()), egdsDateRangePicker.getSameDaySelectionAllowed());
    }
}

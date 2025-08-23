package com.expedia.search.p140ui.component.factory;

import com.expedia.bookings.androidcommon.calendar.CalendarDateSource;
import com.expedia.bookings.data.sdui.SDUIOpenDatePickerAction;
import com.expedia.bookings.data.sdui.element.SDUIDatePicker;
import com.expedia.bookings.data.sdui.element.SDUIDateRangePicker;
import com.expedia.bookings.data.sdui.element.SDUISingleDatePicker;
import com.expedia.bookings.data.sdui.search.SDUISearchFormInputField;
import j23.AbstractC36062d;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalDate;

/* compiled from: SearchFormDateFieldFactory.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/search/ui/component/factory/SearchFormDateFieldFactoryImpl;", "Lcom/expedia/search/ui/component/factory/SearchFormDateFieldFactory;", "Lcom/expedia/search/ui/component/factory/SearchFormInputFieldFactory;", "inputFieldFactory", "Lcom/expedia/bookings/androidcommon/calendar/CalendarDateSource;", "calendarDateSource", "<init>", "(Lcom/expedia/search/ui/component/factory/SearchFormInputFieldFactory;Lcom/expedia/bookings/androidcommon/calendar/CalendarDateSource;)V", "Lcom/expedia/bookings/data/sdui/search/SDUISearchFormInputField;", "initialField", "Lkotlin/ranges/LongRange;", "dates", "Lcom/expedia/bookings/data/sdui/SDUIOpenDatePickerAction;", "action", "", "validationError", "", "isError", "Lj23/d$d0;", "createDateField", "(Lcom/expedia/bookings/data/sdui/search/SDUISearchFormInputField;Lkotlin/ranges/LongRange;Lcom/expedia/bookings/data/sdui/SDUIOpenDatePickerAction;Ljava/lang/String;Z)Lj23/d$d0;", "Lcom/expedia/search/ui/component/factory/SearchFormInputFieldFactory;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarDateSource;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SearchFormDateFieldFactoryImpl implements SearchFormDateFieldFactory {
    public static final int $stable = 8;

    @NotNull
    private final CalendarDateSource calendarDateSource;

    @NotNull
    private final SearchFormInputFieldFactory inputFieldFactory;

    public SearchFormDateFieldFactoryImpl(@NotNull SearchFormInputFieldFactory inputFieldFactory, @NotNull CalendarDateSource calendarDateSource) {
        Intrinsics.checkNotNullParameter(inputFieldFactory, "inputFieldFactory");
        Intrinsics.checkNotNullParameter(calendarDateSource, "calendarDateSource");
        this.inputFieldFactory = inputFieldFactory;
        this.calendarDateSource = calendarDateSource;
    }

    @Override // com.expedia.search.p140ui.component.factory.SearchFormDateFieldFactory
    @NotNull
    public AbstractC36062d.FormField createDateField(@NotNull SDUISearchFormInputField initialField, LongRange dates, @NotNull SDUIOpenDatePickerAction action, @NotNull String validationError, boolean isError) {
        SDUIDatePicker sDUIDatePickerCopy$default;
        String startDashEnd;
        Intrinsics.checkNotNullParameter(initialField, "initialField");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(validationError, "validationError");
        SDUIDatePicker datePicker = action.getDatePicker();
        if (datePicker instanceof SDUIDateRangePicker) {
            sDUIDatePickerCopy$default = SDUIDateRangePicker.copy$default((SDUIDateRangePicker) datePicker, null, null, null, null, dates != null ? dates.getStart() : null, dates != null ? dates.mo123923k() : null, null, null, 0, false, 975, null);
        } else {
            if (!(datePicker instanceof SDUISingleDatePicker)) {
                throw new NoWhenBranchMatchedException();
            }
            sDUIDatePickerCopy$default = SDUISingleDatePicker.copy$default((SDUISingleDatePicker) datePicker, null, null, null, dates != null ? dates.getStart() : null, null, null, 55, null);
        }
        if (dates != null) {
            CalendarDateSource calendarDateSource = this.calendarDateSource;
            long first = dates.getFirst();
            DateTimeZone dateTimeZone = DateTimeZone.UTC;
            startDashEnd = calendarDateSource.formatStartDashEnd(new LocalDate(first, dateTimeZone), new LocalDate(dates.getLast(), dateTimeZone));
        } else {
            startDashEnd = null;
        }
        return this.inputFieldFactory.createInputField(SDUISearchFormInputField.copy$default(initialField, null, null, null, null, null, validationError, null, SDUIOpenDatePickerAction.copy$default(action, sDUIDatePickerCopy$default, null, 2, null), null, 351, null), startDashEnd, isError);
    }
}

package com.expedia.android.design.component.datepicker;

import android.widget.BaseAdapter;
import android.widget.TextView;
import com.expedia.android.design.C9671R;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import jr3.C37921a;

/* loaded from: classes3.dex */
class MonthAdapter extends BaseAdapter {
    static final int MAXIMUM_WEEKS = UtcDates.getUtcCalendar().getMaximum(4);
    final CalendarConstraints calendarConstraints;
    CalendarStyle calendarStyle;
    final DateSelector<?> dateSelector;
    Month month;
    private Collection<Long> previouslySelectedDates;

    public MonthAdapter(Month month, DateSelector<?> dateSelector, CalendarStyle calendarStyle, CalendarConstraints calendarConstraints) {
        this.month = month;
        this.dateSelector = dateSelector;
        this.calendarConstraints = calendarConstraints;
        this.calendarStyle = calendarStyle;
        this.previouslySelectedDates = dateSelector.getSelectedDays();
    }

    private boolean isSelected(long j14) {
        Iterator<Long> it = this.dateSelector.getSelectedDays().iterator();
        while (it.hasNext()) {
            if (UtcDates.canonicalYearMonthDay(j14) == UtcDates.canonicalYearMonthDay(it.next().longValue())) {
                return true;
            }
        }
        return false;
    }

    private void setContentDescription(TextView textView, Long l14, CharSequence charSequence) {
        if (textView == null || l14 == null) {
            return;
        }
        if (isSelected(l14.longValue())) {
            textView.setContentDescription(C37921a.m113651c(textView.getContext(), C9671R.string.accessibility_cont_desc_date_selected_TEMPLATE).m113662l("date", charSequence).m113657b());
        } else {
            textView.setContentDescription(C37921a.m113651c(textView.getContext(), C9671R.string.accessibility_cont_desc_date_not_selected_TEMPLATE).m113662l("date", charSequence).m113657b());
        }
    }

    private void updateSelectedState(TextView textView, long j14) {
        CalendarItemStyle calendarItemStyle;
        if (textView == null) {
            return;
        }
        if (this.calendarConstraints.getDateValidator().isValid(j14)) {
            textView.setEnabled(true);
            calendarItemStyle = isSelected(j14) ? this.calendarStyle.selectedDay : this.calendarStyle.day;
        } else {
            textView.setEnabled(false);
            calendarItemStyle = this.calendarStyle.invalidDay;
        }
        calendarItemStyle.styleItem(textView);
        if (isSelected(j14) && this.dateSelector.isSameDateSelected()) {
            textView.setBackgroundResource(C9671R.drawable.date_picker_same_date_background);
        }
    }

    private void updateSelectedStateForDate(MaterialCalendarGridView materialCalendarGridView, long j14) {
        if (Month.create(j14).equals(this.month)) {
            int dayOfMonth = this.month.getDayOfMonth(j14);
            long day = this.month.getDay(dayOfMonth);
            TextView textView = (TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().dayToPosition(dayOfMonth) - materialCalendarGridView.getFirstVisiblePosition());
            updateSelectedState(textView, j14);
            if (this.month.year == Month.current().year) {
                setContentDescription(textView, Long.valueOf(j14), DateStrings.getMonthDayOfWeekDay(day, Locale.getDefault()));
            } else {
                setContentDescription(textView, Long.valueOf(j14), DateStrings.getYearMonthDayOfWeekDay(day, Locale.getDefault()));
            }
        }
    }

    public int dayToPosition(int i14) {
        return firstPositionInMonth() + (i14 - 1);
    }

    public int firstPositionInMonth() {
        return this.month.daysFromStartOfWeekToFirstOfMonth();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.month.daysInMonth + firstPositionInMonth();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i14) {
        return i14 / this.month.daysInWeek;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    public boolean isFirstInRow(int i14) {
        return i14 % this.month.daysInWeek == 0;
    }

    public boolean isLastInRow(int i14) {
        return (i14 + 1) % this.month.daysInWeek == 0;
    }

    public int lastPositionInMonth() {
        return (this.month.daysFromStartOfWeekToFirstOfMonth() + this.month.daysInMonth) - 1;
    }

    public int positionToDay(int i14) {
        return (i14 - this.month.daysFromStartOfWeekToFirstOfMonth()) + 1;
    }

    public void updateSelectedStates(MaterialCalendarGridView materialCalendarGridView) {
        Iterator<Long> it = this.previouslySelectedDates.iterator();
        while (it.hasNext()) {
            updateSelectedStateForDate(materialCalendarGridView, it.next().longValue());
        }
        DateSelector<?> dateSelector = this.dateSelector;
        if (dateSelector != null) {
            Iterator<Long> it4 = dateSelector.getSelectedDays().iterator();
            while (it4.hasNext()) {
                updateSelectedStateForDate(materialCalendarGridView, it4.next().longValue());
            }
            this.previouslySelectedDates = this.dateSelector.getSelectedDays();
        }
    }

    public boolean withinMonth(int i14) {
        return i14 >= firstPositionInMonth() && i14 <= lastPositionInMonth();
    }

    @Override // android.widget.Adapter
    public Long getItem(int i14) {
        if (i14 < this.month.daysFromStartOfWeekToFirstOfMonth() || i14 > lastPositionInMonth()) {
            return null;
        }
        return Long.valueOf(this.month.getDay(positionToDay(i14)));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0079  */
    @Override // android.widget.Adapter
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.widget.TextView getView(int r6, android.view.View r7, @androidx.annotation.NonNull android.view.ViewGroup r8) {
        /*
            r5 = this;
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 0
            if (r7 != 0) goto L17
            android.content.Context r7 = r8.getContext()
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
            int r0 = com.expedia.android.design.C9671R.layout.uds_calendar_day
            android.view.View r7 = r7.inflate(r0, r8, r1)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
        L17:
            java.lang.Long r7 = r5.getItem(r6)
            int r8 = r5.firstPositionInMonth()
            int r6 = r6 - r8
            if (r6 < 0) goto L79
            com.expedia.android.design.component.datepicker.Month r8 = r5.month
            int r2 = r8.daysInMonth
            if (r6 < r2) goto L29
            goto L79
        L29:
            r0.setTag(r8)
            r8 = 1
            int r6 = r6 + r8
            android.content.res.Resources r2 = r0.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
            java.util.Locale r2 = r2.locale
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "%d"
            java.lang.String r2 = java.lang.String.format(r2, r4, r3)
            r0.setText(r2)
            com.expedia.android.design.component.datepicker.Month r2 = r5.month
            long r2 = r2.getDay(r6)
            com.expedia.android.design.component.datepicker.Month r6 = r5.month
            int r6 = r6.year
            com.expedia.android.design.component.datepicker.Month r4 = com.expedia.android.design.component.datepicker.Month.current()
            int r4 = r4.year
            if (r6 != r4) goto L67
            java.util.Locale r6 = java.util.Locale.getDefault()
            java.lang.String r6 = com.expedia.android.design.component.datepicker.DateStrings.getMonthDayOfWeekDay(r2, r6)
            r5.setContentDescription(r0, r7, r6)
            goto L72
        L67:
            java.util.Locale r6 = java.util.Locale.getDefault()
            java.lang.String r6 = com.expedia.android.design.component.datepicker.DateStrings.getYearMonthDayOfWeekDay(r2, r6)
            r5.setContentDescription(r0, r7, r6)
        L72:
            r0.setVisibility(r1)
            r0.setEnabled(r8)
            goto L81
        L79:
            r6 = 8
            r0.setVisibility(r6)
            r0.setEnabled(r1)
        L81:
            if (r7 != 0) goto L84
            return r0
        L84:
            long r6 = r7.longValue()
            r5.updateSelectedState(r0, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.android.design.component.datepicker.MonthAdapter.getView(int, android.view.View, android.view.ViewGroup):android.widget.TextView");
    }
}

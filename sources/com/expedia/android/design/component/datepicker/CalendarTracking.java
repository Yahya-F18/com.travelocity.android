package com.expedia.android.design.component.datepicker;

import java.io.Serializable;
import kotlin.Metadata;

/* compiled from: CalendarTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "Ljava/io/Serializable;", "trackCalendarDisplayed", "", "trackCalendarDoneClicked", "trackCalendarCloseClicked", "trackCalendarStartDateTabClicked", "trackCalendarEndDateTabClicked", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface CalendarTracking extends Serializable {
    void trackCalendarCloseClicked();

    void trackCalendarDisplayed();

    void trackCalendarDoneClicked();

    void trackCalendarEndDateTabClicked();

    void trackCalendarStartDateTabClicked();
}

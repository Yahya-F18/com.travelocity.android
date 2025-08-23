package com.expedia.hotels.changedates;

import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.hotels.utils.HotelCalendarDirections;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: ChangeDatesDialogFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\bJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\u0004H&¢\u0006\u0004\b\u000e\u0010\bR\u0014\u0010\u0012\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0019R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0019R\u001c\u0010\"\u001a\u00020\u001f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010)\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b&\u0010'\"\u0004\b(\u0010\u0006¨\u0006*"}, m122960d2 = {"Lcom/expedia/hotels/changedates/ChangeDatesDialogFragmentViewModel;", "", "Lcom/expedia/hotels/changedates/HotelStayDates;", "hotelStayDates", "", "presetDates", "(Lcom/expedia/hotels/changedates/HotelStayDates;)V", "onViewCreated", "()V", "onShow", "onDestroyView", "onDismiss", "dates", "datesUpdated", "doneClicked", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "getCalendarRules", "()Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "calendarRules", "Lcom/expedia/hotels/utils/HotelCalendarDirections;", "getHotelCalendarDirections", "()Lcom/expedia/hotels/utils/HotelCalendarDirections;", "hotelCalendarDirections", "Lvt3/b;", "getDatesChangedSubject", "()Lvt3/b;", "datesChangedSubject", "getDismissSubject", "dismissSubject", "getPickerViewHideToolTipSubject", "pickerViewHideToolTipSubject", "", "getDoneButtonEnabledSubject", "doneButtonEnabledSubject", "isShowInitiated", "()Z", "setShowInitiated", "(Z)V", "getInitialDates", "()Lcom/expedia/hotels/changedates/HotelStayDates;", "setInitialDates", "initialDates", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ChangeDatesDialogFragmentViewModel {
    void datesUpdated(HotelStayDates dates);

    void doneClicked();

    @NotNull
    CalendarRules getCalendarRules();

    @NotNull
    C78332b<HotelStayDates> getDatesChangedSubject();

    @NotNull
    C78332b<Unit> getDismissSubject();

    @NotNull
    C78332b<Boolean> getDoneButtonEnabledSubject();

    @NotNull
    HotelCalendarDirections getHotelCalendarDirections();

    HotelStayDates getInitialDates();

    @NotNull
    C78332b<Unit> getPickerViewHideToolTipSubject();

    boolean isShowInitiated();

    void onDestroyView();

    void onDismiss();

    void onShow();

    void onViewCreated();

    void presetDates(HotelStayDates hotelStayDates);

    void setInitialDates(HotelStayDates hotelStayDates);

    void setShowInitiated(boolean z14);
}

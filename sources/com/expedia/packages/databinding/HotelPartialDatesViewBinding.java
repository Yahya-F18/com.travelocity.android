package com.expedia.packages.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.calendar.CalendarWidgetV2;
import com.expedia.packages.C16389R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes6.dex */
public final class HotelPartialDatesViewBinding implements InterfaceC29070a {

    @NonNull
    public final CalendarWidgetV2 hotelPartialCalendarCard;

    @NonNull
    public final CheckBox hotelPartialDatesCheckbox;

    @NonNull
    private final LinearLayout rootView;

    private HotelPartialDatesViewBinding(@NonNull LinearLayout linearLayout, @NonNull CalendarWidgetV2 calendarWidgetV2, @NonNull CheckBox checkBox) {
        this.rootView = linearLayout;
        this.hotelPartialCalendarCard = calendarWidgetV2;
        this.hotelPartialDatesCheckbox = checkBox;
    }

    @NonNull
    public static HotelPartialDatesViewBinding bind(@NonNull View view) {
        int i14 = C16389R.id.hotel_partial_calendar_card;
        CalendarWidgetV2 calendarWidgetV2 = (CalendarWidgetV2) C29071b.m86554a(view, i14);
        if (calendarWidgetV2 != null) {
            i14 = C16389R.id.hotel_partial_dates_checkbox;
            CheckBox checkBox = (CheckBox) C29071b.m86554a(view, i14);
            if (checkBox != null) {
                return new HotelPartialDatesViewBinding((LinearLayout) view, calendarWidgetV2, checkBox);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static HotelPartialDatesViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static HotelPartialDatesViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16389R.layout.hotel_partial_dates_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}

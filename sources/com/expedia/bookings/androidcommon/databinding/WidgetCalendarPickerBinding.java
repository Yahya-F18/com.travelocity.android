package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.calendar.calendarpicker.DaysOfWeekView;
import com.expedia.bookings.androidcommon.calendar.calendarpicker.MonthView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class WidgetCalendarPickerBinding implements InterfaceC29070a {

    @NonNull
    public final TextView bottomNote;

    @NonNull
    public final android.widget.TextView currentMonth;

    @NonNull
    public final DaysOfWeekView daysOfWeek;

    @NonNull
    public final android.widget.TextView instructions;

    @NonNull
    public final MonthView month;

    @NonNull
    public final ImageView nextMonth;

    @NonNull
    public final ImageView previousMonth;

    @NonNull
    private final View rootView;

    private WidgetCalendarPickerBinding(@NonNull View view, @NonNull TextView textView, @NonNull android.widget.TextView textView2, @NonNull DaysOfWeekView daysOfWeekView, @NonNull android.widget.TextView textView3, @NonNull MonthView monthView, @NonNull ImageView imageView, @NonNull ImageView imageView2) {
        this.rootView = view;
        this.bottomNote = textView;
        this.currentMonth = textView2;
        this.daysOfWeek = daysOfWeekView;
        this.instructions = textView3;
        this.month = monthView;
        this.nextMonth = imageView;
        this.previousMonth = imageView2;
    }

    @NonNull
    public static WidgetCalendarPickerBinding bind(@NonNull View view) {
        int i14 = C10001R.id.bottom_note;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C10001R.id.current_month;
            android.widget.TextView textView2 = (android.widget.TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                i14 = C10001R.id.days_of_week;
                DaysOfWeekView daysOfWeekView = (DaysOfWeekView) C29071b.m86554a(view, i14);
                if (daysOfWeekView != null) {
                    i14 = C10001R.id.instructions;
                    android.widget.TextView textView3 = (android.widget.TextView) C29071b.m86554a(view, i14);
                    if (textView3 != null) {
                        i14 = C10001R.id.month;
                        MonthView monthView = (MonthView) C29071b.m86554a(view, i14);
                        if (monthView != null) {
                            i14 = C10001R.id.next_month;
                            ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
                            if (imageView != null) {
                                i14 = C10001R.id.previous_month;
                                ImageView imageView2 = (ImageView) C29071b.m86554a(view, i14);
                                if (imageView2 != null) {
                                    return new WidgetCalendarPickerBinding(view, textView, textView2, daysOfWeekView, textView3, monthView, imageView, imageView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static WidgetCalendarPickerBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C10001R.layout.widget_calendar_picker, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}

package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSButton;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.calendar.CalendarWidgetV2;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class MultiDestSearchCardBinding implements InterfaceC29070a {

    @NonNull
    public final CalendarWidgetV2 calendarCard;

    @NonNull
    public final UDSFormField destinationMultiDest;

    @NonNull
    public final TextView flightNumber;

    @NonNull
    public final UDSButton mdAddFlight;

    @NonNull
    public final ImageView mdCrossFlight;

    @NonNull
    public final UDSFormField originMultiDest;

    @NonNull
    private final LinearLayout rootView;

    private MultiDestSearchCardBinding(@NonNull LinearLayout linearLayout, @NonNull CalendarWidgetV2 calendarWidgetV2, @NonNull UDSFormField uDSFormField, @NonNull TextView textView, @NonNull UDSButton uDSButton, @NonNull ImageView imageView, @NonNull UDSFormField uDSFormField2) {
        this.rootView = linearLayout;
        this.calendarCard = calendarWidgetV2;
        this.destinationMultiDest = uDSFormField;
        this.flightNumber = textView;
        this.mdAddFlight = uDSButton;
        this.mdCrossFlight = imageView;
        this.originMultiDest = uDSFormField2;
    }

    @NonNull
    public static MultiDestSearchCardBinding bind(@NonNull View view) {
        int i14 = C9869R.id.calendar_card;
        CalendarWidgetV2 calendarWidgetV2 = (CalendarWidgetV2) C29071b.m86554a(view, i14);
        if (calendarWidgetV2 != null) {
            i14 = C9869R.id.destination_multi_dest;
            UDSFormField uDSFormField = (UDSFormField) C29071b.m86554a(view, i14);
            if (uDSFormField != null) {
                i14 = C9869R.id.flight_number;
                TextView textView = (TextView) C29071b.m86554a(view, i14);
                if (textView != null) {
                    i14 = C9869R.id.md_add_flight;
                    UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
                    if (uDSButton != null) {
                        i14 = C9869R.id.md_cross_flight;
                        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
                        if (imageView != null) {
                            i14 = C9869R.id.origin_multi_dest;
                            UDSFormField uDSFormField2 = (UDSFormField) C29071b.m86554a(view, i14);
                            if (uDSFormField2 != null) {
                                return new MultiDestSearchCardBinding((LinearLayout) view, calendarWidgetV2, uDSFormField, textView, uDSButton, imageView, uDSFormField2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static MultiDestSearchCardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static MultiDestSearchCardBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.multi_dest_search_card, viewGroup, false);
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

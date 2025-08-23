package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.widget.shared.TravelerCountSelector;
import com.expedia.flights.C14424R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class WidgetFlightTravelerPickerBinding implements InterfaceC29070a {

    @NonNull
    public final TravelerCountSelector adultCountSelector;

    @NonNull
    public final TravelerCountSelector childCountSelector;

    @NonNull
    public final TravelerCountSelector infantCountSelector;

    @NonNull
    private final View rootView;

    @NonNull
    public final ScrollView scrollContainer;

    @NonNull
    public final LinearLayout travellerCountContainer;

    @NonNull
    public final TravelerCountSelector youthCountSelector;

    private WidgetFlightTravelerPickerBinding(@NonNull View view, @NonNull TravelerCountSelector travelerCountSelector, @NonNull TravelerCountSelector travelerCountSelector2, @NonNull TravelerCountSelector travelerCountSelector3, @NonNull ScrollView scrollView, @NonNull LinearLayout linearLayout, @NonNull TravelerCountSelector travelerCountSelector4) {
        this.rootView = view;
        this.adultCountSelector = travelerCountSelector;
        this.childCountSelector = travelerCountSelector2;
        this.infantCountSelector = travelerCountSelector3;
        this.scrollContainer = scrollView;
        this.travellerCountContainer = linearLayout;
        this.youthCountSelector = travelerCountSelector4;
    }

    @NonNull
    public static WidgetFlightTravelerPickerBinding bind(@NonNull View view) {
        int i14 = C9869R.id.adult_count_selector;
        TravelerCountSelector travelerCountSelector = (TravelerCountSelector) C29071b.m86554a(view, i14);
        if (travelerCountSelector != null) {
            i14 = C9869R.id.child_count_selector;
            TravelerCountSelector travelerCountSelector2 = (TravelerCountSelector) C29071b.m86554a(view, i14);
            if (travelerCountSelector2 != null) {
                i14 = C9869R.id.infant_count_selector;
                TravelerCountSelector travelerCountSelector3 = (TravelerCountSelector) C29071b.m86554a(view, i14);
                if (travelerCountSelector3 != null) {
                    i14 = C9869R.id.scroll_container;
                    ScrollView scrollView = (ScrollView) C29071b.m86554a(view, i14);
                    if (scrollView != null) {
                        i14 = C14424R.id.traveller_count_container;
                        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                        if (linearLayout != null) {
                            i14 = C9869R.id.youth_count_selector;
                            TravelerCountSelector travelerCountSelector4 = (TravelerCountSelector) C29071b.m86554a(view, i14);
                            if (travelerCountSelector4 != null) {
                                return new WidgetFlightTravelerPickerBinding(view, travelerCountSelector, travelerCountSelector2, travelerCountSelector3, scrollView, linearLayout, travelerCountSelector4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static WidgetFlightTravelerPickerBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9869R.layout.widget_flight_traveler_picker, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}

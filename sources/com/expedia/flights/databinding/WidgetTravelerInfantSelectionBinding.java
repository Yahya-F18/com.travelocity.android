package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSRadioButton;
import com.expedia.flights.C14424R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class WidgetTravelerInfantSelectionBinding implements InterfaceC29070a {

    @NonNull
    public final RadioGroup flightTravelerRadioGroup;

    @NonNull
    public final UDSRadioButton inLap;

    @NonNull
    public final UDSRadioButton inSeat;

    @NonNull
    private final LinearLayout rootView;

    private WidgetTravelerInfantSelectionBinding(@NonNull LinearLayout linearLayout, @NonNull RadioGroup radioGroup, @NonNull UDSRadioButton uDSRadioButton, @NonNull UDSRadioButton uDSRadioButton2) {
        this.rootView = linearLayout;
        this.flightTravelerRadioGroup = radioGroup;
        this.inLap = uDSRadioButton;
        this.inSeat = uDSRadioButton2;
    }

    @NonNull
    public static WidgetTravelerInfantSelectionBinding bind(@NonNull View view) {
        int i14 = C14424R.id.flight_traveler_radio_group;
        RadioGroup radioGroup = (RadioGroup) C29071b.m86554a(view, i14);
        if (radioGroup != null) {
            i14 = C14424R.id.inLap;
            UDSRadioButton uDSRadioButton = (UDSRadioButton) C29071b.m86554a(view, i14);
            if (uDSRadioButton != null) {
                i14 = C14424R.id.inSeat;
                UDSRadioButton uDSRadioButton2 = (UDSRadioButton) C29071b.m86554a(view, i14);
                if (uDSRadioButton2 != null) {
                    return new WidgetTravelerInfantSelectionBinding((LinearLayout) view, radioGroup, uDSRadioButton, uDSRadioButton2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static WidgetTravelerInfantSelectionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static WidgetTravelerInfantSelectionBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.widget_traveler_infant_selection, viewGroup, false);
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

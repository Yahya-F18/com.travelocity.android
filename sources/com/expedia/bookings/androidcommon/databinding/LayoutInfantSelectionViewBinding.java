package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.component.UDSLink;
import com.expedia.android.design.component.UDSRadioButton;
import com.expedia.bookings.androidcommon.C10001R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class LayoutInfantSelectionViewBinding implements InterfaceC29070a {

    @NonNull
    public final UDSLink airlineAgeRulesLink;

    @NonNull
    public final RadioGroup infantPreferenceRadioGroup;

    @NonNull
    public final TextView infantSelectionTitle;

    @NonNull
    public final UDSRadioButton radioInSeat;

    @NonNull
    public final UDSRadioButton radioOnLap;

    @NonNull
    private final ConstraintLayout rootView;

    private LayoutInfantSelectionViewBinding(@NonNull ConstraintLayout constraintLayout, @NonNull UDSLink uDSLink, @NonNull RadioGroup radioGroup, @NonNull TextView textView, @NonNull UDSRadioButton uDSRadioButton, @NonNull UDSRadioButton uDSRadioButton2) {
        this.rootView = constraintLayout;
        this.airlineAgeRulesLink = uDSLink;
        this.infantPreferenceRadioGroup = radioGroup;
        this.infantSelectionTitle = textView;
        this.radioInSeat = uDSRadioButton;
        this.radioOnLap = uDSRadioButton2;
    }

    @NonNull
    public static LayoutInfantSelectionViewBinding bind(@NonNull View view) {
        int i14 = C10001R.id.airline_age_rules_link;
        UDSLink uDSLink = (UDSLink) C29071b.m86554a(view, i14);
        if (uDSLink != null) {
            i14 = C10001R.id.infant_preference_radio_group;
            RadioGroup radioGroup = (RadioGroup) C29071b.m86554a(view, i14);
            if (radioGroup != null) {
                i14 = C10001R.id.infant_selection_title;
                TextView textView = (TextView) C29071b.m86554a(view, i14);
                if (textView != null) {
                    i14 = C10001R.id.radio_in_seat;
                    UDSRadioButton uDSRadioButton = (UDSRadioButton) C29071b.m86554a(view, i14);
                    if (uDSRadioButton != null) {
                        i14 = C10001R.id.radio_on_lap;
                        UDSRadioButton uDSRadioButton2 = (UDSRadioButton) C29071b.m86554a(view, i14);
                        if (uDSRadioButton2 != null) {
                            return new LayoutInfantSelectionViewBinding((ConstraintLayout) view, uDSLink, radioGroup, textView, uDSRadioButton, uDSRadioButton2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LayoutInfantSelectionViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutInfantSelectionViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.layout_infant_selection_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

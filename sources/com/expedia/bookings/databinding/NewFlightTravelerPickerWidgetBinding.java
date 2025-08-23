package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSStepInput;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.search.travelerpicker.NewTravelerPickerErrorView;
import com.expedia.flights.C14424R;
import com.expedia.legacy.search.view.TravelerPickerInfantSelectionView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class NewFlightTravelerPickerWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final UDSStepInput adultStepInput;

    @NonNull
    public final UDSStepInput childStepInput;

    @NonNull
    public final UDSButton doneButton;

    @NonNull
    public final NewTravelerPickerErrorView errorSummaryView;

    @NonNull
    public final TravelerPickerInfantSelectionView infantSeatingPreference;

    @NonNull
    public final View infantSelectionDivider;

    @NonNull
    public final UDSStepInput infantStepInput;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final ScrollView svTraveller;

    @NonNull
    public final UDSToolbar toolbar;

    @NonNull
    public final View toolbarDropshadow;

    @NonNull
    public final LinearLayout travellerCountContainer;

    @NonNull
    public final UDSStepInput youthStepInput;

    private NewFlightTravelerPickerWidgetBinding(@NonNull ConstraintLayout constraintLayout, @NonNull UDSStepInput uDSStepInput, @NonNull UDSStepInput uDSStepInput2, @NonNull UDSButton uDSButton, @NonNull NewTravelerPickerErrorView newTravelerPickerErrorView, @NonNull TravelerPickerInfantSelectionView travelerPickerInfantSelectionView, @NonNull View view, @NonNull UDSStepInput uDSStepInput3, @NonNull ScrollView scrollView, @NonNull UDSToolbar uDSToolbar, @NonNull View view2, @NonNull LinearLayout linearLayout, @NonNull UDSStepInput uDSStepInput4) {
        this.rootView = constraintLayout;
        this.adultStepInput = uDSStepInput;
        this.childStepInput = uDSStepInput2;
        this.doneButton = uDSButton;
        this.errorSummaryView = newTravelerPickerErrorView;
        this.infantSeatingPreference = travelerPickerInfantSelectionView;
        this.infantSelectionDivider = view;
        this.infantStepInput = uDSStepInput3;
        this.svTraveller = scrollView;
        this.toolbar = uDSToolbar;
        this.toolbarDropshadow = view2;
        this.travellerCountContainer = linearLayout;
        this.youthStepInput = uDSStepInput4;
    }

    @NonNull
    public static NewFlightTravelerPickerWidgetBinding bind(@NonNull View view) {
        View viewM86554a;
        View viewM86554a2;
        int i14 = C9869R.id.adult_step_input;
        UDSStepInput uDSStepInput = (UDSStepInput) C29071b.m86554a(view, i14);
        if (uDSStepInput != null) {
            i14 = C9869R.id.child_step_input;
            UDSStepInput uDSStepInput2 = (UDSStepInput) C29071b.m86554a(view, i14);
            if (uDSStepInput2 != null) {
                i14 = C9869R.id.done_button;
                UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
                if (uDSButton != null) {
                    i14 = C9869R.id.error_summary_view;
                    NewTravelerPickerErrorView newTravelerPickerErrorView = (NewTravelerPickerErrorView) C29071b.m86554a(view, i14);
                    if (newTravelerPickerErrorView != null) {
                        i14 = C9869R.id.infant_seating_preference;
                        TravelerPickerInfantSelectionView travelerPickerInfantSelectionView = (TravelerPickerInfantSelectionView) C29071b.m86554a(view, i14);
                        if (travelerPickerInfantSelectionView != null && (viewM86554a = C29071b.m86554a(view, (i14 = C9869R.id.infant_selection_divider))) != null) {
                            i14 = C9869R.id.infant_step_input;
                            UDSStepInput uDSStepInput3 = (UDSStepInput) C29071b.m86554a(view, i14);
                            if (uDSStepInput3 != null) {
                                i14 = C9869R.id.sv_traveller;
                                ScrollView scrollView = (ScrollView) C29071b.m86554a(view, i14);
                                if (scrollView != null) {
                                    i14 = C9869R.id.toolbar;
                                    UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                                    if (uDSToolbar != null && (viewM86554a2 = C29071b.m86554a(view, (i14 = C9869R.id.toolbar_dropshadow))) != null) {
                                        i14 = C14424R.id.traveller_count_container;
                                        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                                        if (linearLayout != null) {
                                            i14 = C9869R.id.youth_step_input;
                                            UDSStepInput uDSStepInput4 = (UDSStepInput) C29071b.m86554a(view, i14);
                                            if (uDSStepInput4 != null) {
                                                return new NewFlightTravelerPickerWidgetBinding((ConstraintLayout) view, uDSStepInput, uDSStepInput2, uDSButton, newTravelerPickerErrorView, travelerPickerInfantSelectionView, viewM86554a, uDSStepInput3, scrollView, uDSToolbar, viewM86554a2, linearLayout, uDSStepInput4);
                                            }
                                        }
                                    }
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
    public static NewFlightTravelerPickerWidgetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static NewFlightTravelerPickerWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.new_flight_traveler_picker_widget, viewGroup, false);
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

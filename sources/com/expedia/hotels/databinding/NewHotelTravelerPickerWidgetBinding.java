package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSStepInput;
import com.expedia.hotels.C15181R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class NewHotelTravelerPickerWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final UDSStepInput adultStepInput;

    @NonNull
    public final LinearLayout childParentContainer;

    @NonNull
    public final Spinner childSpinner1;

    @NonNull
    public final Spinner childSpinner2;

    @NonNull
    public final Spinner childSpinner3;

    @NonNull
    public final Spinner childSpinner4;

    @NonNull
    public final Spinner childSpinner5;

    @NonNull
    public final Spinner childSpinner6;

    @NonNull
    public final UDSStepInput childStepInput;

    @NonNull
    public final LinearLayout childrenAgesBottomContainer;

    @NonNull
    public final LinearLayout childrenAgesMiddleContainer;

    @NonNull
    public final LinearLayout childrenAgesTopContainer;

    @NonNull
    private final View rootView;

    private NewHotelTravelerPickerWidgetBinding(@NonNull View view, @NonNull UDSStepInput uDSStepInput, @NonNull LinearLayout linearLayout, @NonNull Spinner spinner, @NonNull Spinner spinner2, @NonNull Spinner spinner3, @NonNull Spinner spinner4, @NonNull Spinner spinner5, @NonNull Spinner spinner6, @NonNull UDSStepInput uDSStepInput2, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull LinearLayout linearLayout4) {
        this.rootView = view;
        this.adultStepInput = uDSStepInput;
        this.childParentContainer = linearLayout;
        this.childSpinner1 = spinner;
        this.childSpinner2 = spinner2;
        this.childSpinner3 = spinner3;
        this.childSpinner4 = spinner4;
        this.childSpinner5 = spinner5;
        this.childSpinner6 = spinner6;
        this.childStepInput = uDSStepInput2;
        this.childrenAgesBottomContainer = linearLayout2;
        this.childrenAgesMiddleContainer = linearLayout3;
        this.childrenAgesTopContainer = linearLayout4;
    }

    @NonNull
    public static NewHotelTravelerPickerWidgetBinding bind(@NonNull View view) {
        int i14 = C15181R.id.adult_step_input;
        UDSStepInput uDSStepInput = (UDSStepInput) C29071b.m86554a(view, i14);
        if (uDSStepInput != null) {
            i14 = C15181R.id.child_parent_container;
            LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
            if (linearLayout != null) {
                i14 = C15181R.id.child_spinner_1;
                Spinner spinner = (Spinner) C29071b.m86554a(view, i14);
                if (spinner != null) {
                    i14 = C15181R.id.child_spinner_2;
                    Spinner spinner2 = (Spinner) C29071b.m86554a(view, i14);
                    if (spinner2 != null) {
                        i14 = C15181R.id.child_spinner_3;
                        Spinner spinner3 = (Spinner) C29071b.m86554a(view, i14);
                        if (spinner3 != null) {
                            i14 = C15181R.id.child_spinner_4;
                            Spinner spinner4 = (Spinner) C29071b.m86554a(view, i14);
                            if (spinner4 != null) {
                                i14 = C15181R.id.child_spinner_5;
                                Spinner spinner5 = (Spinner) C29071b.m86554a(view, i14);
                                if (spinner5 != null) {
                                    i14 = C15181R.id.child_spinner_6;
                                    Spinner spinner6 = (Spinner) C29071b.m86554a(view, i14);
                                    if (spinner6 != null) {
                                        i14 = C15181R.id.child_step_input;
                                        UDSStepInput uDSStepInput2 = (UDSStepInput) C29071b.m86554a(view, i14);
                                        if (uDSStepInput2 != null) {
                                            i14 = C15181R.id.children_ages_bottom_container;
                                            LinearLayout linearLayout2 = (LinearLayout) C29071b.m86554a(view, i14);
                                            if (linearLayout2 != null) {
                                                i14 = C15181R.id.children_ages_middle_container;
                                                LinearLayout linearLayout3 = (LinearLayout) C29071b.m86554a(view, i14);
                                                if (linearLayout3 != null) {
                                                    i14 = C15181R.id.children_ages_top_container;
                                                    LinearLayout linearLayout4 = (LinearLayout) C29071b.m86554a(view, i14);
                                                    if (linearLayout4 != null) {
                                                        return new NewHotelTravelerPickerWidgetBinding(view, uDSStepInput, linearLayout, spinner, spinner2, spinner3, spinner4, spinner5, spinner6, uDSStepInput2, linearLayout2, linearLayout3, linearLayout4);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static NewHotelTravelerPickerWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C15181R.layout.new_hotel_traveler_picker_widget, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}

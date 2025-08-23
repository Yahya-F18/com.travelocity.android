package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSButton;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.travelerselector.errorview.TravelerSelectorErrorView;
import com.expedia.bookings.androidcommon.travelerselector.infantseatselector.InfantSeatSelectionView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class LayoutTravelerSelectorViewBinding implements InterfaceC29070a {

    @NonNull
    public final UDSButton btnAddRoom;

    @NonNull
    public final UDSButton doneButton;

    @NonNull
    public final TravelerSelectorErrorView errorPickerView;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvTravelerSelections;

    @NonNull
    public final InfantSeatSelectionView viewInfantSeatSelection;

    private LayoutTravelerSelectorViewBinding(@NonNull ConstraintLayout constraintLayout, @NonNull UDSButton uDSButton, @NonNull UDSButton uDSButton2, @NonNull TravelerSelectorErrorView travelerSelectorErrorView, @NonNull RecyclerView recyclerView, @NonNull InfantSeatSelectionView infantSeatSelectionView) {
        this.rootView = constraintLayout;
        this.btnAddRoom = uDSButton;
        this.doneButton = uDSButton2;
        this.errorPickerView = travelerSelectorErrorView;
        this.rvTravelerSelections = recyclerView;
        this.viewInfantSeatSelection = infantSeatSelectionView;
    }

    @NonNull
    public static LayoutTravelerSelectorViewBinding bind(@NonNull View view) {
        int i14 = C10001R.id.btn_add_room;
        UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
        if (uDSButton != null) {
            i14 = C10001R.id.done_button;
            UDSButton uDSButton2 = (UDSButton) C29071b.m86554a(view, i14);
            if (uDSButton2 != null) {
                i14 = C10001R.id.error_picker_view;
                TravelerSelectorErrorView travelerSelectorErrorView = (TravelerSelectorErrorView) C29071b.m86554a(view, i14);
                if (travelerSelectorErrorView != null) {
                    i14 = C10001R.id.rv_traveler_selections;
                    RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i14);
                    if (recyclerView != null) {
                        i14 = C10001R.id.view_infant_seat_selection;
                        InfantSeatSelectionView infantSeatSelectionView = (InfantSeatSelectionView) C29071b.m86554a(view, i14);
                        if (infantSeatSelectionView != null) {
                            return new LayoutTravelerSelectorViewBinding((ConstraintLayout) view, uDSButton, uDSButton2, travelerSelectorErrorView, recyclerView, infantSeatSelectionView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LayoutTravelerSelectorViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutTravelerSelectorViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.layout_traveler_selector_view, viewGroup, false);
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

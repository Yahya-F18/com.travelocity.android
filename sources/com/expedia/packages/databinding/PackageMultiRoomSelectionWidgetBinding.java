package com.expedia.packages.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.search.travelerpicker.NewTravelerPickerErrorView;
import com.expedia.legacy.search.view.TravelerPickerInfantSelectionView;
import com.expedia.packages.C16389R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes6.dex */
public final class PackageMultiRoomSelectionWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final UDSButton doneButton;

    @NonNull
    public final NewTravelerPickerErrorView errorSummaryView;

    @NonNull
    public final TravelerPickerInfantSelectionView infantSeatingPreferenceViewMultiRoom;

    @NonNull
    public final ScrollView multiRoomScrollView;

    @NonNull
    public final UDSButton roomAddLabel;

    @NonNull
    public final LinearLayout roomsSelectionContainer;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final UDSToolbar toolbar;

    @NonNull
    public final View toolbarDropshadow;

    private PackageMultiRoomSelectionWidgetBinding(@NonNull ConstraintLayout constraintLayout, @NonNull UDSButton uDSButton, @NonNull NewTravelerPickerErrorView newTravelerPickerErrorView, @NonNull TravelerPickerInfantSelectionView travelerPickerInfantSelectionView, @NonNull ScrollView scrollView, @NonNull UDSButton uDSButton2, @NonNull LinearLayout linearLayout, @NonNull UDSToolbar uDSToolbar, @NonNull View view) {
        this.rootView = constraintLayout;
        this.doneButton = uDSButton;
        this.errorSummaryView = newTravelerPickerErrorView;
        this.infantSeatingPreferenceViewMultiRoom = travelerPickerInfantSelectionView;
        this.multiRoomScrollView = scrollView;
        this.roomAddLabel = uDSButton2;
        this.roomsSelectionContainer = linearLayout;
        this.toolbar = uDSToolbar;
        this.toolbarDropshadow = view;
    }

    @NonNull
    public static PackageMultiRoomSelectionWidgetBinding bind(@NonNull View view) {
        View viewM86554a;
        int i14 = C16389R.id.done_button;
        UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
        if (uDSButton != null) {
            i14 = C16389R.id.error_summary_view;
            NewTravelerPickerErrorView newTravelerPickerErrorView = (NewTravelerPickerErrorView) C29071b.m86554a(view, i14);
            if (newTravelerPickerErrorView != null) {
                i14 = C16389R.id.infant_seating_preference_view_multi_room;
                TravelerPickerInfantSelectionView travelerPickerInfantSelectionView = (TravelerPickerInfantSelectionView) C29071b.m86554a(view, i14);
                if (travelerPickerInfantSelectionView != null) {
                    i14 = C16389R.id.multi_room_scroll_view;
                    ScrollView scrollView = (ScrollView) C29071b.m86554a(view, i14);
                    if (scrollView != null) {
                        i14 = C16389R.id.room_add_label;
                        UDSButton uDSButton2 = (UDSButton) C29071b.m86554a(view, i14);
                        if (uDSButton2 != null) {
                            i14 = C16389R.id.rooms_selection_container;
                            LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                            if (linearLayout != null) {
                                i14 = C16389R.id.toolbar;
                                UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                                if (uDSToolbar != null && (viewM86554a = C29071b.m86554a(view, (i14 = C16389R.id.toolbar_dropshadow))) != null) {
                                    return new PackageMultiRoomSelectionWidgetBinding((ConstraintLayout) view, uDSButton, newTravelerPickerErrorView, travelerPickerInfantSelectionView, scrollView, uDSButton2, linearLayout, uDSToolbar, viewM86554a);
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
    public static PackageMultiRoomSelectionWidgetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PackageMultiRoomSelectionWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16389R.layout.package_multi_room_selection_widget, viewGroup, false);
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

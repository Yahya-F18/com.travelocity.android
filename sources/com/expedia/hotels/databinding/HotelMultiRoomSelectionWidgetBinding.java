package com.expedia.hotels.databinding;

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
import com.expedia.hotels.C15181R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class HotelMultiRoomSelectionWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final UDSButton doneButton;

    @NonNull
    public final NewTravelerPickerErrorView errorSummaryView;

    @NonNull
    public final UDSButton hotelRoomAddLabel;

    @NonNull
    public final LinearLayout hotelRoomsSelectionContainer;

    @NonNull
    public final ScrollView multiRoomScrollView;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final UDSToolbar toolbar;

    @NonNull
    public final View toolbarDropshadow;

    private HotelMultiRoomSelectionWidgetBinding(@NonNull ConstraintLayout constraintLayout, @NonNull UDSButton uDSButton, @NonNull NewTravelerPickerErrorView newTravelerPickerErrorView, @NonNull UDSButton uDSButton2, @NonNull LinearLayout linearLayout, @NonNull ScrollView scrollView, @NonNull UDSToolbar uDSToolbar, @NonNull View view) {
        this.rootView = constraintLayout;
        this.doneButton = uDSButton;
        this.errorSummaryView = newTravelerPickerErrorView;
        this.hotelRoomAddLabel = uDSButton2;
        this.hotelRoomsSelectionContainer = linearLayout;
        this.multiRoomScrollView = scrollView;
        this.toolbar = uDSToolbar;
        this.toolbarDropshadow = view;
    }

    @NonNull
    public static HotelMultiRoomSelectionWidgetBinding bind(@NonNull View view) {
        View viewM86554a;
        int i14 = C15181R.id.done_button;
        UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
        if (uDSButton != null) {
            i14 = C15181R.id.error_summary_view;
            NewTravelerPickerErrorView newTravelerPickerErrorView = (NewTravelerPickerErrorView) C29071b.m86554a(view, i14);
            if (newTravelerPickerErrorView != null) {
                i14 = C15181R.id.hotel_room_add_label;
                UDSButton uDSButton2 = (UDSButton) C29071b.m86554a(view, i14);
                if (uDSButton2 != null) {
                    i14 = C15181R.id.hotel_rooms_selection_container;
                    LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                    if (linearLayout != null) {
                        i14 = C15181R.id.multi_room_scroll_view;
                        ScrollView scrollView = (ScrollView) C29071b.m86554a(view, i14);
                        if (scrollView != null) {
                            i14 = C15181R.id.toolbar;
                            UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                            if (uDSToolbar != null && (viewM86554a = C29071b.m86554a(view, (i14 = C15181R.id.toolbar_dropshadow))) != null) {
                                return new HotelMultiRoomSelectionWidgetBinding((ConstraintLayout) view, uDSButton, newTravelerPickerErrorView, uDSButton2, linearLayout, scrollView, uDSToolbar, viewM86554a);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static HotelMultiRoomSelectionWidgetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static HotelMultiRoomSelectionWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.hotel_multi_room_selection_widget, viewGroup, false);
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

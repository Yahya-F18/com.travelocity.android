package com.expedia.packages.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.packages.C16389R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes6.dex */
public final class PackagesWidgetTravelerCabinClassVerticalBinding implements InterfaceC29070a {

    @NonNull
    public final ViewStub flightCabinClassStub;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ViewStub travelerMultiRoomStub;

    private PackagesWidgetTravelerCabinClassVerticalBinding(@NonNull LinearLayout linearLayout, @NonNull ViewStub viewStub, @NonNull ViewStub viewStub2) {
        this.rootView = linearLayout;
        this.flightCabinClassStub = viewStub;
        this.travelerMultiRoomStub = viewStub2;
    }

    @NonNull
    public static PackagesWidgetTravelerCabinClassVerticalBinding bind(@NonNull View view) {
        int i14 = C16389R.id.flight_cabin_class_stub;
        ViewStub viewStub = (ViewStub) C29071b.m86554a(view, i14);
        if (viewStub != null) {
            i14 = C16389R.id.traveler_multi_room_stub;
            ViewStub viewStub2 = (ViewStub) C29071b.m86554a(view, i14);
            if (viewStub2 != null) {
                return new PackagesWidgetTravelerCabinClassVerticalBinding((LinearLayout) view, viewStub, viewStub2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static PackagesWidgetTravelerCabinClassVerticalBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PackagesWidgetTravelerCabinClassVerticalBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16389R.layout.packages_widget_traveler_cabin_class_vertical, viewGroup, false);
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

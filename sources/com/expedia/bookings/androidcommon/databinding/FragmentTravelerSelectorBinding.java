package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.travelerselector.selectioncontainer.TravelerSelectorView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class FragmentTravelerSelectorBinding implements InterfaceC29070a {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TravelerSelectorView travelerSelector;

    @NonNull
    public final UDSToolbar udsToolbar;

    private FragmentTravelerSelectorBinding(@NonNull LinearLayout linearLayout, @NonNull TravelerSelectorView travelerSelectorView, @NonNull UDSToolbar uDSToolbar) {
        this.rootView = linearLayout;
        this.travelerSelector = travelerSelectorView;
        this.udsToolbar = uDSToolbar;
    }

    @NonNull
    public static FragmentTravelerSelectorBinding bind(@NonNull View view) {
        int i14 = C10001R.id.traveler_selector;
        TravelerSelectorView travelerSelectorView = (TravelerSelectorView) C29071b.m86554a(view, i14);
        if (travelerSelectorView != null) {
            i14 = C10001R.id.uds_toolbar;
            UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
            if (uDSToolbar != null) {
                return new FragmentTravelerSelectorBinding((LinearLayout) view, travelerSelectorView, uDSToolbar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static FragmentTravelerSelectorBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentTravelerSelectorBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.fragment_traveler_selector, viewGroup, false);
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

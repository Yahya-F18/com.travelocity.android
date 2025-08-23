package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSCardView;
import com.expedia.hotels.C15181R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class HotelTabletCellBinding implements InterfaceC29070a {

    @NonNull
    public final UDSCardView cardView;

    @NonNull
    public final FrameLayout root;

    @NonNull
    private final FrameLayout rootView;

    private HotelTabletCellBinding(@NonNull FrameLayout frameLayout, @NonNull UDSCardView uDSCardView, @NonNull FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.cardView = uDSCardView;
        this.root = frameLayout2;
    }

    @NonNull
    public static HotelTabletCellBinding bind(@NonNull View view) {
        int i14 = C15181R.id.card_view;
        UDSCardView uDSCardView = (UDSCardView) C29071b.m86554a(view, i14);
        if (uDSCardView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new HotelTabletCellBinding(frameLayout, uDSCardView, frameLayout);
    }

    @NonNull
    public static HotelTabletCellBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static HotelTabletCellBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.hotel_tablet_cell, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}

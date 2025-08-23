package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSFullBleedImageCard;
import com.expedia.android.design.component.UDSScrimTitleSubtitle;
import com.expedia.android.design.component.UDSStatusBadge;
import com.expedia.bookings.C9869R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class TripFullBleedCardBinding implements InterfaceC29070a {

    @NonNull
    public final LinearLayout lobIconContainer;

    @NonNull
    private final UDSFullBleedImageCard rootView;

    @NonNull
    public final UDSScrimTitleSubtitle tripScrimTitleSubtitle;

    @NonNull
    public final UDSStatusBadge tripStatusBadge;

    private TripFullBleedCardBinding(@NonNull UDSFullBleedImageCard uDSFullBleedImageCard, @NonNull LinearLayout linearLayout, @NonNull UDSScrimTitleSubtitle uDSScrimTitleSubtitle, @NonNull UDSStatusBadge uDSStatusBadge) {
        this.rootView = uDSFullBleedImageCard;
        this.lobIconContainer = linearLayout;
        this.tripScrimTitleSubtitle = uDSScrimTitleSubtitle;
        this.tripStatusBadge = uDSStatusBadge;
    }

    @NonNull
    public static TripFullBleedCardBinding bind(@NonNull View view) {
        int i14 = C9869R.id.lob_icon_container;
        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
        if (linearLayout != null) {
            i14 = C9869R.id.trip_scrim_title_subtitle;
            UDSScrimTitleSubtitle uDSScrimTitleSubtitle = (UDSScrimTitleSubtitle) C29071b.m86554a(view, i14);
            if (uDSScrimTitleSubtitle != null) {
                i14 = C9869R.id.trip_status_badge;
                UDSStatusBadge uDSStatusBadge = (UDSStatusBadge) C29071b.m86554a(view, i14);
                if (uDSStatusBadge != null) {
                    return new TripFullBleedCardBinding((UDSFullBleedImageCard) view, linearLayout, uDSScrimTitleSubtitle, uDSStatusBadge);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static TripFullBleedCardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TripFullBleedCardBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.trip_full_bleed_card, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public UDSFullBleedImageCard getRoot() {
        return this.rootView;
    }
}

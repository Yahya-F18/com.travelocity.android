package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoHeaderView;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ItinConfirmationTimingHeaderViewBinding implements InterfaceC29070a {

    @NonNull
    public final TextView itinTimingsHeaderText;

    @NonNull
    private final ItinConfirmationTimingInfoHeaderView rootView;

    private ItinConfirmationTimingHeaderViewBinding(@NonNull ItinConfirmationTimingInfoHeaderView itinConfirmationTimingInfoHeaderView, @NonNull TextView textView) {
        this.rootView = itinConfirmationTimingInfoHeaderView;
        this.itinTimingsHeaderText = textView;
    }

    @NonNull
    public static ItinConfirmationTimingHeaderViewBinding bind(@NonNull View view) {
        int i14 = C9867R.id.itin_timings_headerText;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            return new ItinConfirmationTimingHeaderViewBinding((ItinConfirmationTimingInfoHeaderView) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ItinConfirmationTimingHeaderViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItinConfirmationTimingHeaderViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.itin_confirmation_timing_header_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ItinConfirmationTimingInfoHeaderView getRoot() {
        return this.rootView;
    }
}

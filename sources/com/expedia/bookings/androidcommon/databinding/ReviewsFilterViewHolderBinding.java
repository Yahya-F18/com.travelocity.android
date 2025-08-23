package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSPill;
import com.expedia.bookings.androidcommon.C10001R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ReviewsFilterViewHolderBinding implements InterfaceC29070a {

    @NonNull
    public final TextView filterHeading;

    @NonNull
    public final UDSPill filterPill;

    @NonNull
    private final LinearLayout rootView;

    private ReviewsFilterViewHolderBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull UDSPill uDSPill) {
        this.rootView = linearLayout;
        this.filterHeading = textView;
        this.filterPill = uDSPill;
    }

    @NonNull
    public static ReviewsFilterViewHolderBinding bind(@NonNull View view) {
        int i14 = C10001R.id.filter_heading;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C10001R.id.filter_pill;
            UDSPill uDSPill = (UDSPill) C29071b.m86554a(view, i14);
            if (uDSPill != null) {
                return new ReviewsFilterViewHolderBinding((LinearLayout) view, textView, uDSPill);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ReviewsFilterViewHolderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ReviewsFilterViewHolderBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.reviews_filter_view_holder, viewGroup, false);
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

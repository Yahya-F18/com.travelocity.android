package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSMoreInfoTrigger;
import com.expedia.bookings.androidcommon.C10001R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ReviewsHeaderViewHolderBinding implements InterfaceC29070a {

    @NonNull
    public final TextView guestRatingTextView;

    @NonNull
    public final View headerSectionDivider;

    @NonNull
    public final UDSMoreInfoTrigger reviewCountAndDisclaimerContainer;

    @NonNull
    public final TextView reviewCountWithoutDisclaimer;

    @NonNull
    public final LinearLayout reviewsBarRatingView;

    @NonNull
    private final LinearLayout rootView;

    private ReviewsHeaderViewHolderBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull View view, @NonNull UDSMoreInfoTrigger uDSMoreInfoTrigger, @NonNull TextView textView2, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.guestRatingTextView = textView;
        this.headerSectionDivider = view;
        this.reviewCountAndDisclaimerContainer = uDSMoreInfoTrigger;
        this.reviewCountWithoutDisclaimer = textView2;
        this.reviewsBarRatingView = linearLayout2;
    }

    @NonNull
    public static ReviewsHeaderViewHolderBinding bind(@NonNull View view) {
        View viewM86554a;
        int i14 = C10001R.id.guest_rating_text_view;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null && (viewM86554a = C29071b.m86554a(view, (i14 = C10001R.id.header_section_divider))) != null) {
            i14 = C10001R.id.review_count_and_disclaimer_container;
            UDSMoreInfoTrigger uDSMoreInfoTrigger = (UDSMoreInfoTrigger) C29071b.m86554a(view, i14);
            if (uDSMoreInfoTrigger != null) {
                i14 = C10001R.id.review_count_without_disclaimer;
                TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                if (textView2 != null) {
                    i14 = C10001R.id.reviews_bar_rating_view;
                    LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                    if (linearLayout != null) {
                        return new ReviewsHeaderViewHolderBinding((LinearLayout) view, textView, viewM86554a, uDSMoreInfoTrigger, textView2, linearLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ReviewsHeaderViewHolderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ReviewsHeaderViewHolderBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.reviews_header_view_holder, viewGroup, false);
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

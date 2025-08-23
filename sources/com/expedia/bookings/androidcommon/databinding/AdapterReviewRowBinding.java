package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.component.UDSLink;
import com.expedia.bookings.androidcommon.C10001R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class AdapterReviewRowBinding implements InterfaceC29070a {

    @NonNull
    public final TextView author;

    @NonNull
    public final TextView content;

    @NonNull
    public final TextView date;

    @NonNull
    public final View reviewDivider;

    @NonNull
    public final TextView reviewRatingAndDesc;

    @NonNull
    public final TextView reviewedOn;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView stayDuration;

    @NonNull
    public final UDSLink translate;

    @NonNull
    public final TextView userLocation;

    private AdapterReviewRowBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull View view, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull UDSLink uDSLink, @NonNull TextView textView7) {
        this.rootView = constraintLayout;
        this.author = textView;
        this.content = textView2;
        this.date = textView3;
        this.reviewDivider = view;
        this.reviewRatingAndDesc = textView4;
        this.reviewedOn = textView5;
        this.stayDuration = textView6;
        this.translate = uDSLink;
        this.userLocation = textView7;
    }

    @NonNull
    public static AdapterReviewRowBinding bind(@NonNull View view) {
        View viewM86554a;
        int i14 = C10001R.id.author;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C10001R.id.content;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                i14 = C10001R.id.date;
                TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                if (textView3 != null && (viewM86554a = C29071b.m86554a(view, (i14 = C10001R.id.review_divider))) != null) {
                    i14 = C10001R.id.review_rating_and_desc;
                    TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                    if (textView4 != null) {
                        i14 = C10001R.id.reviewedOn;
                        TextView textView5 = (TextView) C29071b.m86554a(view, i14);
                        if (textView5 != null) {
                            i14 = C10001R.id.stay_duration;
                            TextView textView6 = (TextView) C29071b.m86554a(view, i14);
                            if (textView6 != null) {
                                i14 = C10001R.id.translate;
                                UDSLink uDSLink = (UDSLink) C29071b.m86554a(view, i14);
                                if (uDSLink != null) {
                                    i14 = C10001R.id.user_location;
                                    TextView textView7 = (TextView) C29071b.m86554a(view, i14);
                                    if (textView7 != null) {
                                        return new AdapterReviewRowBinding((ConstraintLayout) view, textView, textView2, textView3, viewM86554a, textView4, textView5, textView6, uDSLink, textView7);
                                    }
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
    public static AdapterReviewRowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AdapterReviewRowBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.adapter_review_row, viewGroup, false);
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

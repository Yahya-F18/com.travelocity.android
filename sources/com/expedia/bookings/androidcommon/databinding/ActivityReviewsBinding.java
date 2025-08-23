package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.utils.graphics.MessageProgressView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ActivityReviewsBinding implements InterfaceC29070a {

    @NonNull
    public final MessageProgressView messageProgressLoading;

    @NonNull
    public final RecyclerView reviewActivityRecyclerview;

    @NonNull
    public final UDSToolbar reviewActivityToolbar;

    @NonNull
    private final ConstraintLayout rootView;

    private ActivityReviewsBinding(@NonNull ConstraintLayout constraintLayout, @NonNull MessageProgressView messageProgressView, @NonNull RecyclerView recyclerView, @NonNull UDSToolbar uDSToolbar) {
        this.rootView = constraintLayout;
        this.messageProgressLoading = messageProgressView;
        this.reviewActivityRecyclerview = recyclerView;
        this.reviewActivityToolbar = uDSToolbar;
    }

    @NonNull
    public static ActivityReviewsBinding bind(@NonNull View view) {
        int i14 = C10001R.id.messageProgressLoading;
        MessageProgressView messageProgressView = (MessageProgressView) C29071b.m86554a(view, i14);
        if (messageProgressView != null) {
            i14 = C10001R.id.reviewActivityRecyclerview;
            RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i14);
            if (recyclerView != null) {
                i14 = C10001R.id.review_activity_toolbar;
                UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                if (uDSToolbar != null) {
                    return new ActivityReviewsBinding((ConstraintLayout) view, messageProgressView, recyclerView, uDSToolbar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ActivityReviewsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityReviewsBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.activity_reviews, viewGroup, false);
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

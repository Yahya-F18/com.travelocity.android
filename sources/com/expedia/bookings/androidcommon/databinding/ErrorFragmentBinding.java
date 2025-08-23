package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.component.UDSEmptyState;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.C10001R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ErrorFragmentBinding implements InterfaceC29070a {

    @NonNull
    public final UDSEmptyState errorState;

    @NonNull
    public final UDSToolbar errorToolbar;

    @NonNull
    public final ComposeView flightsErrorComposeView;

    @NonNull
    private final ConstraintLayout rootView;

    private ErrorFragmentBinding(@NonNull ConstraintLayout constraintLayout, @NonNull UDSEmptyState uDSEmptyState, @NonNull UDSToolbar uDSToolbar, @NonNull ComposeView composeView) {
        this.rootView = constraintLayout;
        this.errorState = uDSEmptyState;
        this.errorToolbar = uDSToolbar;
        this.flightsErrorComposeView = composeView;
    }

    @NonNull
    public static ErrorFragmentBinding bind(@NonNull View view) {
        int i14 = C10001R.id.error_state;
        UDSEmptyState uDSEmptyState = (UDSEmptyState) C29071b.m86554a(view, i14);
        if (uDSEmptyState != null) {
            i14 = C10001R.id.error_toolbar;
            UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
            if (uDSToolbar != null) {
                i14 = C10001R.id.flights_error_compose_view;
                ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
                if (composeView != null) {
                    return new ErrorFragmentBinding((ConstraintLayout) view, uDSEmptyState, uDSToolbar, composeView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ErrorFragmentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ErrorFragmentBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.error_fragment, viewGroup, false);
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

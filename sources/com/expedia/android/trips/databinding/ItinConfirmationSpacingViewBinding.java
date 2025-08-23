package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.common.SpacingView;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ItinConfirmationSpacingViewBinding implements InterfaceC29070a {

    @NonNull
    private final SpacingView rootView;

    private ItinConfirmationSpacingViewBinding(@NonNull SpacingView spacingView) {
        this.rootView = spacingView;
    }

    @NonNull
    public static ItinConfirmationSpacingViewBinding bind(@NonNull View view) {
        if (view != null) {
            return new ItinConfirmationSpacingViewBinding((SpacingView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static ItinConfirmationSpacingViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItinConfirmationSpacingViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.itin_confirmation_spacing_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public SpacingView getRoot() {
        return this.rootView;
    }
}

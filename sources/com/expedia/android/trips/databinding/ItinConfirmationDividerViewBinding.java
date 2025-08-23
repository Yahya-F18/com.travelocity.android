package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ItinConfirmationDividerViewBinding implements InterfaceC29070a {

    @NonNull
    private final View rootView;

    private ItinConfirmationDividerViewBinding(@NonNull View view) {
        this.rootView = view;
    }

    @NonNull
    public static ItinConfirmationDividerViewBinding bind(@NonNull View view) {
        if (view != null) {
            return new ItinConfirmationDividerViewBinding(view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static ItinConfirmationDividerViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }

    @NonNull
    public static ItinConfirmationDividerViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.itin_confirmation_divider_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}

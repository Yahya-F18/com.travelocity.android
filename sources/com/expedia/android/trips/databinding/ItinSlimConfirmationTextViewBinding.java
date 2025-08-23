package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.confirmation.common.ItinSlimConfirmationTextView;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ItinSlimConfirmationTextViewBinding implements InterfaceC29070a {

    @NonNull
    private final ItinSlimConfirmationTextView rootView;

    private ItinSlimConfirmationTextViewBinding(@NonNull ItinSlimConfirmationTextView itinSlimConfirmationTextView) {
        this.rootView = itinSlimConfirmationTextView;
    }

    @NonNull
    public static ItinSlimConfirmationTextViewBinding bind(@NonNull View view) {
        if (view != null) {
            return new ItinSlimConfirmationTextViewBinding((ItinSlimConfirmationTextView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static ItinSlimConfirmationTextViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItinSlimConfirmationTextViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.itin_slim_confirmation_text_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ItinSlimConfirmationTextView getRoot() {
        return this.rootView;
    }
}

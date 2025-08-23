package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSButton;
import com.expedia.bookings.androidcommon.C10001R;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class DisclaimerDialogButtonBinding implements InterfaceC29070a {

    @NonNull
    public final UDSButton reviewDisclaimerActionButton;

    @NonNull
    private final UDSButton rootView;

    private DisclaimerDialogButtonBinding(@NonNull UDSButton uDSButton, @NonNull UDSButton uDSButton2) {
        this.rootView = uDSButton;
        this.reviewDisclaimerActionButton = uDSButton2;
    }

    @NonNull
    public static DisclaimerDialogButtonBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        UDSButton uDSButton = (UDSButton) view;
        return new DisclaimerDialogButtonBinding(uDSButton, uDSButton);
    }

    @NonNull
    public static DisclaimerDialogButtonBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DisclaimerDialogButtonBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.disclaimer_dialog_button, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public UDSButton getRoot() {
        return this.rootView;
    }
}

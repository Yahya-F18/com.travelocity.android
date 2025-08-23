package com.expedia.creditcard.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.creditcard.C14239R;
import com.google.android.material.button.MaterialButton;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class AddToGooglepayButtonBinding implements InterfaceC29070a {

    @NonNull
    public final MaterialButton addToGooglePayButton;

    @NonNull
    private final LinearLayout rootView;

    private AddToGooglepayButtonBinding(@NonNull LinearLayout linearLayout, @NonNull MaterialButton materialButton) {
        this.rootView = linearLayout;
        this.addToGooglePayButton = materialButton;
    }

    @NonNull
    public static AddToGooglepayButtonBinding bind(@NonNull View view) {
        int i14 = C14239R.id.add_to_google_pay_button;
        MaterialButton materialButton = (MaterialButton) C29071b.m86554a(view, i14);
        if (materialButton != null) {
            return new AddToGooglepayButtonBinding((LinearLayout) view, materialButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static AddToGooglepayButtonBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AddToGooglepayButtonBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14239R.layout.add_to_googlepay_button, viewGroup, false);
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

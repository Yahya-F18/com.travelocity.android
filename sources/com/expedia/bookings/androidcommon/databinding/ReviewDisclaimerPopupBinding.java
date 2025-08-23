package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ReviewDisclaimerPopupBinding implements InterfaceC29070a {

    @NonNull
    public final LinearLayout buttonContainer;

    @NonNull
    public final TextView disclaimerMessage;

    @NonNull
    private final LinearLayout rootView;

    private ReviewDisclaimerPopupBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull TextView textView) {
        this.rootView = linearLayout;
        this.buttonContainer = linearLayout2;
        this.disclaimerMessage = textView;
    }

    @NonNull
    public static ReviewDisclaimerPopupBinding bind(@NonNull View view) {
        int i14 = C10001R.id.button_container;
        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
        if (linearLayout != null) {
            i14 = C10001R.id.disclaimer_message;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                return new ReviewDisclaimerPopupBinding((LinearLayout) view, linearLayout, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ReviewDisclaimerPopupBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ReviewDisclaimerPopupBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.review_disclaimer_popup, viewGroup, false);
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

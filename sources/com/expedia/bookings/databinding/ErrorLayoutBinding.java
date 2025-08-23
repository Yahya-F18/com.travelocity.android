package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSButton;
import com.expedia.bookings.C9869R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class ErrorLayoutBinding implements InterfaceC29070a {

    @NonNull
    public final UDSButton errorGoBackButton;

    @NonNull
    private final LinearLayout rootView;

    private ErrorLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull UDSButton uDSButton) {
        this.rootView = linearLayout;
        this.errorGoBackButton = uDSButton;
    }

    @NonNull
    public static ErrorLayoutBinding bind(@NonNull View view) {
        int i14 = C9869R.id.error_go_back_button;
        UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
        if (uDSButton != null) {
            return new ErrorLayoutBinding((LinearLayout) view, uDSButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ErrorLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ErrorLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.error_layout, viewGroup, false);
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

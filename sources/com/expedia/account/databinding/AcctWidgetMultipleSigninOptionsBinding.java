package com.expedia.account.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.account.C9510R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class AcctWidgetMultipleSigninOptionsBinding implements InterfaceC29070a {

    @NonNull
    public final ImageButton facebookSignInButton;

    @NonNull
    public final ImageButton googleSignInButton;

    @NonNull
    private final LinearLayout rootView;

    private AcctWidgetMultipleSigninOptionsBinding(@NonNull LinearLayout linearLayout, @NonNull ImageButton imageButton, @NonNull ImageButton imageButton2) {
        this.rootView = linearLayout;
        this.facebookSignInButton = imageButton;
        this.googleSignInButton = imageButton2;
    }

    @NonNull
    public static AcctWidgetMultipleSigninOptionsBinding bind(@NonNull View view) {
        int i14 = C9510R.id.facebook_sign_in_button;
        ImageButton imageButton = (ImageButton) C29071b.m86554a(view, i14);
        if (imageButton != null) {
            i14 = C9510R.id.google_sign_in_button;
            ImageButton imageButton2 = (ImageButton) C29071b.m86554a(view, i14);
            if (imageButton2 != null) {
                return new AcctWidgetMultipleSigninOptionsBinding((LinearLayout) view, imageButton, imageButton2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static AcctWidgetMultipleSigninOptionsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AcctWidgetMultipleSigninOptionsBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9510R.layout.acct__widget_multiple_signin_options, viewGroup, false);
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

package com.expedia.account.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.account.C9510R;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSLink;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class AcctMfaScreenBinding implements InterfaceC29070a {

    @NonNull
    public final UDSButton mfaButton;

    @NonNull
    public final UDSFormField mfaFormField;

    @NonNull
    public final UDSLink mfaLink;

    @NonNull
    public final TextView mfaTitle;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView securityCodeInstructions;

    private AcctMfaScreenBinding(@NonNull LinearLayout linearLayout, @NonNull UDSButton uDSButton, @NonNull UDSFormField uDSFormField, @NonNull UDSLink uDSLink, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = linearLayout;
        this.mfaButton = uDSButton;
        this.mfaFormField = uDSFormField;
        this.mfaLink = uDSLink;
        this.mfaTitle = textView;
        this.securityCodeInstructions = textView2;
    }

    @NonNull
    public static AcctMfaScreenBinding bind(@NonNull View view) {
        int i14 = C9510R.id.mfa_button;
        UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
        if (uDSButton != null) {
            i14 = C9510R.id.mfa_form_field;
            UDSFormField uDSFormField = (UDSFormField) C29071b.m86554a(view, i14);
            if (uDSFormField != null) {
                i14 = C9510R.id.mfa_link;
                UDSLink uDSLink = (UDSLink) C29071b.m86554a(view, i14);
                if (uDSLink != null) {
                    i14 = C9510R.id.mfa_title;
                    TextView textView = (TextView) C29071b.m86554a(view, i14);
                    if (textView != null) {
                        i14 = C9510R.id.security_code_instructions;
                        TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                        if (textView2 != null) {
                            return new AcctMfaScreenBinding((LinearLayout) view, uDSButton, uDSFormField, uDSLink, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static AcctMfaScreenBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AcctMfaScreenBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9510R.layout.acct__mfa_screen, viewGroup, false);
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

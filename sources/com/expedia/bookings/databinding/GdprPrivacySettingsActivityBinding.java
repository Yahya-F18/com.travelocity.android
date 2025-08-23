package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSCheckboxView;
import com.expedia.android.design.component.UDSLink;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.C9869R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class GdprPrivacySettingsActivityBinding implements InterfaceC29070a {

    @NonNull
    public final UDSButton acceptButton;

    @NonNull
    public final UDSCheckboxView advertisingAllowedCheckBox;

    @NonNull
    public final LinearLayout advertisingAllowedCheckBoxContainer;

    @NonNull
    public final UDSToolbar headerToolbar;

    @NonNull
    public final UDSCheckboxView necessaryCheckBox;

    @NonNull
    public final LinearLayout necessaryCheckBoxContainer;

    @NonNull
    public final UDSLink privacyPolicyButton;

    @NonNull
    private final ConstraintLayout rootView;

    private GdprPrivacySettingsActivityBinding(@NonNull ConstraintLayout constraintLayout, @NonNull UDSButton uDSButton, @NonNull UDSCheckboxView uDSCheckboxView, @NonNull LinearLayout linearLayout, @NonNull UDSToolbar uDSToolbar, @NonNull UDSCheckboxView uDSCheckboxView2, @NonNull LinearLayout linearLayout2, @NonNull UDSLink uDSLink) {
        this.rootView = constraintLayout;
        this.acceptButton = uDSButton;
        this.advertisingAllowedCheckBox = uDSCheckboxView;
        this.advertisingAllowedCheckBoxContainer = linearLayout;
        this.headerToolbar = uDSToolbar;
        this.necessaryCheckBox = uDSCheckboxView2;
        this.necessaryCheckBoxContainer = linearLayout2;
        this.privacyPolicyButton = uDSLink;
    }

    @NonNull
    public static GdprPrivacySettingsActivityBinding bind(@NonNull View view) {
        int i14 = C9869R.id.acceptButton;
        UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
        if (uDSButton != null) {
            i14 = C9869R.id.advertisingAllowedCheckBox;
            UDSCheckboxView uDSCheckboxView = (UDSCheckboxView) C29071b.m86554a(view, i14);
            if (uDSCheckboxView != null) {
                i14 = C9869R.id.advertisingAllowedCheckBoxContainer;
                LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                if (linearLayout != null) {
                    i14 = C9869R.id.header_toolbar;
                    UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                    if (uDSToolbar != null) {
                        i14 = C9869R.id.necessaryCheckBox;
                        UDSCheckboxView uDSCheckboxView2 = (UDSCheckboxView) C29071b.m86554a(view, i14);
                        if (uDSCheckboxView2 != null) {
                            i14 = C9869R.id.necessaryCheckBoxContainer;
                            LinearLayout linearLayout2 = (LinearLayout) C29071b.m86554a(view, i14);
                            if (linearLayout2 != null) {
                                i14 = C9869R.id.privacyPolicyButton;
                                UDSLink uDSLink = (UDSLink) C29071b.m86554a(view, i14);
                                if (uDSLink != null) {
                                    return new GdprPrivacySettingsActivityBinding((ConstraintLayout) view, uDSButton, uDSCheckboxView, linearLayout, uDSToolbar, uDSCheckboxView2, linearLayout2, uDSLink);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static GdprPrivacySettingsActivityBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static GdprPrivacySettingsActivityBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.gdpr_privacy_settings_activity, viewGroup, false);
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

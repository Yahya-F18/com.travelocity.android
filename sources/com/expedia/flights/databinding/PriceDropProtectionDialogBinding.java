package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.flights.C14424R;
import com.expediagroup.egds.components.core.views.EGDSButton;
import com.expediagroup.egds.components.core.views.EGDSLink;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class PriceDropProtectionDialogBinding implements InterfaceC29070a {

    @NonNull
    public final TextView dialogHeaderPrimaryText;

    @NonNull
    public final TextView dialogHeaderSecondaryText;

    @NonNull
    public final EGDSLink footerTermsAndConditions;

    @NonNull
    public final ComposeView illustrationComposeView;

    @NonNull
    public final TextView infoTextBottom;

    @NonNull
    public final TextView infoTextThird;

    @NonNull
    public final TextView infoTextTop;

    @NonNull
    public final EGDSButton okButton;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final ScrollView scrollView;

    @NonNull
    public final EGDSLink termsAndConditions;

    @NonNull
    public final UDSToolbar toolbar;

    private PriceDropProtectionDialogBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull EGDSLink eGDSLink, @NonNull ComposeView composeView, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull EGDSButton eGDSButton, @NonNull ScrollView scrollView, @NonNull EGDSLink eGDSLink2, @NonNull UDSToolbar uDSToolbar) {
        this.rootView = constraintLayout;
        this.dialogHeaderPrimaryText = textView;
        this.dialogHeaderSecondaryText = textView2;
        this.footerTermsAndConditions = eGDSLink;
        this.illustrationComposeView = composeView;
        this.infoTextBottom = textView3;
        this.infoTextThird = textView4;
        this.infoTextTop = textView5;
        this.okButton = eGDSButton;
        this.scrollView = scrollView;
        this.termsAndConditions = eGDSLink2;
        this.toolbar = uDSToolbar;
    }

    @NonNull
    public static PriceDropProtectionDialogBinding bind(@NonNull View view) {
        int i14 = C14424R.id.dialog_header_primary_text;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C14424R.id.dialog_header_secondary_text;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                i14 = C14424R.id.footer_terms_and_conditions;
                EGDSLink eGDSLink = (EGDSLink) C29071b.m86554a(view, i14);
                if (eGDSLink != null) {
                    i14 = C14424R.id.illustration_compose_view;
                    ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
                    if (composeView != null) {
                        i14 = C14424R.id.info_text_bottom;
                        TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                        if (textView3 != null) {
                            i14 = C14424R.id.info_text_third;
                            TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                            if (textView4 != null) {
                                i14 = C14424R.id.info_text_top;
                                TextView textView5 = (TextView) C29071b.m86554a(view, i14);
                                if (textView5 != null) {
                                    i14 = C14424R.id.ok_button;
                                    EGDSButton eGDSButton = (EGDSButton) C29071b.m86554a(view, i14);
                                    if (eGDSButton != null) {
                                        i14 = C14424R.id.scrollView;
                                        ScrollView scrollView = (ScrollView) C29071b.m86554a(view, i14);
                                        if (scrollView != null) {
                                            i14 = C14424R.id.terms_and_conditions;
                                            EGDSLink eGDSLink2 = (EGDSLink) C29071b.m86554a(view, i14);
                                            if (eGDSLink2 != null) {
                                                i14 = C14424R.id.toolbar;
                                                UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                                                if (uDSToolbar != null) {
                                                    return new PriceDropProtectionDialogBinding((ConstraintLayout) view, textView, textView2, eGDSLink, composeView, textView3, textView4, textView5, eGDSButton, scrollView, eGDSLink2, uDSToolbar);
                                                }
                                            }
                                        }
                                    }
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
    public static PriceDropProtectionDialogBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PriceDropProtectionDialogBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.price_drop_protection_dialog, viewGroup, false);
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

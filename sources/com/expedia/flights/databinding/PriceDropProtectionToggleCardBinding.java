package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.component.UDSImage;
import com.expedia.flights.C14424R;
import com.expediagroup.egds.components.core.views.EGDSSwitch;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class PriceDropProtectionToggleCardBinding implements InterfaceC29070a {

    @NonNull
    public final TextView bodyText;

    @NonNull
    public final TextView headerText;

    @NonNull
    public final TextView learnMore;

    @NonNull
    public final LinearLayout linearLayout;

    @NonNull
    public final UDSImage pdrpIcon;

    @NonNull
    public final ConstraintLayout pdrpToggleCardLayout;

    @NonNull
    public final EGDSSwitch priceDropSwitch;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView valueText;

    private PriceDropProtectionToggleCardBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull LinearLayout linearLayout, @NonNull UDSImage uDSImage, @NonNull ConstraintLayout constraintLayout2, @NonNull EGDSSwitch eGDSSwitch, @NonNull TextView textView4) {
        this.rootView = constraintLayout;
        this.bodyText = textView;
        this.headerText = textView2;
        this.learnMore = textView3;
        this.linearLayout = linearLayout;
        this.pdrpIcon = uDSImage;
        this.pdrpToggleCardLayout = constraintLayout2;
        this.priceDropSwitch = eGDSSwitch;
        this.valueText = textView4;
    }

    @NonNull
    public static PriceDropProtectionToggleCardBinding bind(@NonNull View view) {
        int i14 = C14424R.id.body_text;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C14424R.id.header_text;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                i14 = C14424R.id.learn_more;
                TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                if (textView3 != null) {
                    i14 = C14424R.id.linearLayout;
                    LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                    if (linearLayout != null) {
                        i14 = C14424R.id.pdrp_icon;
                        UDSImage uDSImage = (UDSImage) C29071b.m86554a(view, i14);
                        if (uDSImage != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                            i14 = C14424R.id.priceDropSwitch;
                            EGDSSwitch eGDSSwitch = (EGDSSwitch) C29071b.m86554a(view, i14);
                            if (eGDSSwitch != null) {
                                i14 = C14424R.id.value_text;
                                TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                                if (textView4 != null) {
                                    return new PriceDropProtectionToggleCardBinding(constraintLayout, textView, textView2, textView3, linearLayout, uDSImage, constraintLayout, eGDSSwitch, textView4);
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
    public static PriceDropProtectionToggleCardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PriceDropProtectionToggleCardBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.price_drop_protection_toggle_card, viewGroup, false);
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

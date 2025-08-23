package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSExpandoCard;
import com.expedia.flights.C14424R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class BrandPoliciesExpandoCardWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final UDSExpandoCard brandPoliciesExpandoCard;

    @NonNull
    public final LinearLayout policiesList;

    @NonNull
    private final UDSExpandoCard rootView;

    private BrandPoliciesExpandoCardWidgetBinding(@NonNull UDSExpandoCard uDSExpandoCard, @NonNull UDSExpandoCard uDSExpandoCard2, @NonNull LinearLayout linearLayout) {
        this.rootView = uDSExpandoCard;
        this.brandPoliciesExpandoCard = uDSExpandoCard2;
        this.policiesList = linearLayout;
    }

    @NonNull
    public static BrandPoliciesExpandoCardWidgetBinding bind(@NonNull View view) {
        UDSExpandoCard uDSExpandoCard = (UDSExpandoCard) view;
        int i14 = C14424R.id.policiesList;
        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
        if (linearLayout != null) {
            return new BrandPoliciesExpandoCardWidgetBinding(uDSExpandoCard, uDSExpandoCard, linearLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static BrandPoliciesExpandoCardWidgetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static BrandPoliciesExpandoCardWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.brand_policies_expando_card_widget, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public UDSExpandoCard getRoot() {
        return this.rootView;
    }
}

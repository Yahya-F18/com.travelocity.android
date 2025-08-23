package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class CarItinPricingAdditionalInformationActivityBinding implements InterfaceC29070a {

    @NonNull
    public final TextView additionalChargesOrRestrictionsContent;

    @NonNull
    public final TextView additionalChargesOrRestrictionsHeader;

    @NonNull
    public final TextView chargesForRefuelingContent;

    @NonNull
    public final TextView chargesForRefuelingHeader;

    @NonNull
    public final TextView lateFeesContent;

    @NonNull
    public final TextView lateFeesHeader;

    @NonNull
    private final ScrollView rootView;

    private CarItinPricingAdditionalInformationActivityBinding(@NonNull ScrollView scrollView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6) {
        this.rootView = scrollView;
        this.additionalChargesOrRestrictionsContent = textView;
        this.additionalChargesOrRestrictionsHeader = textView2;
        this.chargesForRefuelingContent = textView3;
        this.chargesForRefuelingHeader = textView4;
        this.lateFeesContent = textView5;
        this.lateFeesHeader = textView6;
    }

    @NonNull
    public static CarItinPricingAdditionalInformationActivityBinding bind(@NonNull View view) {
        int i14 = C9867R.id.additional_charges_or_restrictions_content;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9867R.id.additional_charges_or_restrictions_header;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                i14 = C9867R.id.charges_for_refueling_content;
                TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                if (textView3 != null) {
                    i14 = C9867R.id.charges_for_refueling_header;
                    TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                    if (textView4 != null) {
                        i14 = C9867R.id.late_fees_content;
                        TextView textView5 = (TextView) C29071b.m86554a(view, i14);
                        if (textView5 != null) {
                            i14 = C9867R.id.late_fees_header;
                            TextView textView6 = (TextView) C29071b.m86554a(view, i14);
                            if (textView6 != null) {
                                return new CarItinPricingAdditionalInformationActivityBinding((ScrollView) view, textView, textView2, textView3, textView4, textView5, textView6);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static CarItinPricingAdditionalInformationActivityBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CarItinPricingAdditionalInformationActivityBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.car_itin_pricing_additional_information_activity, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ScrollView getRoot() {
        return this.rootView;
    }
}

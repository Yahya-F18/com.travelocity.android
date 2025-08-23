package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.C9869R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class ActivityTermsAndConditionsBinding implements InterfaceC29070a {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ScrollView scrollView;

    @NonNull
    public final TextView termsAndConditionsTextview;

    @NonNull
    public final UDSToolbar tncToolbar;

    private ActivityTermsAndConditionsBinding(@NonNull LinearLayout linearLayout, @NonNull ScrollView scrollView, @NonNull TextView textView, @NonNull UDSToolbar uDSToolbar) {
        this.rootView = linearLayout;
        this.scrollView = scrollView;
        this.termsAndConditionsTextview = textView;
        this.tncToolbar = uDSToolbar;
    }

    @NonNull
    public static ActivityTermsAndConditionsBinding bind(@NonNull View view) {
        int i14 = C9869R.id.scrollView;
        ScrollView scrollView = (ScrollView) C29071b.m86554a(view, i14);
        if (scrollView != null) {
            i14 = C9869R.id.terms_and_conditions_textview;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C9869R.id.tnc_toolbar;
                UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                if (uDSToolbar != null) {
                    return new ActivityTermsAndConditionsBinding((LinearLayout) view, scrollView, textView, uDSToolbar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ActivityTermsAndConditionsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityTermsAndConditionsBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.activity_terms_and_conditions, viewGroup, false);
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

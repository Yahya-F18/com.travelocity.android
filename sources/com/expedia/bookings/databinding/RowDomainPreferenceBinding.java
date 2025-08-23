package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.C9869R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class RowDomainPreferenceBinding implements InterfaceC29070a {

    @NonNull
    public final TextView countryNameTextView;

    @NonNull
    public final TextView domainNameTextView;

    @NonNull
    public final RadioButton domainRadioButton;

    @NonNull
    public final ImageView imageView;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final RelativeLayout rowDomainPreferences;

    private RowDomainPreferenceBinding(@NonNull RelativeLayout relativeLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull RadioButton radioButton, @NonNull ImageView imageView, @NonNull RelativeLayout relativeLayout2) {
        this.rootView = relativeLayout;
        this.countryNameTextView = textView;
        this.domainNameTextView = textView2;
        this.domainRadioButton = radioButton;
        this.imageView = imageView;
        this.rowDomainPreferences = relativeLayout2;
    }

    @NonNull
    public static RowDomainPreferenceBinding bind(@NonNull View view) {
        int i14 = C9869R.id.country_name_text_view;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9869R.id.domain_name_text_view;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                i14 = C9869R.id.domain_radio_button;
                RadioButton radioButton = (RadioButton) C29071b.m86554a(view, i14);
                if (radioButton != null) {
                    i14 = C9869R.id.imageView;
                    ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
                    if (imageView != null) {
                        RelativeLayout relativeLayout = (RelativeLayout) view;
                        return new RowDomainPreferenceBinding(relativeLayout, textView, textView2, radioButton, imageView, relativeLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static RowDomainPreferenceBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowDomainPreferenceBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.row_domain_preference, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}

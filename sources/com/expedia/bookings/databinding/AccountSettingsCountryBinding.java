package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.expedia.bookings.C9869R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class AccountSettingsCountryBinding implements InterfaceC29070a {

    @NonNull
    public final TextView country;

    @NonNull
    public final TextView countryLabel;

    @NonNull
    public final ImageView flagView;

    @NonNull
    public final ImageView posSelectorImageView;

    @NonNull
    private final View rootView;

    private AccountSettingsCountryBinding(@NonNull View view, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull ImageView imageView2) {
        this.rootView = view;
        this.country = textView;
        this.countryLabel = textView2;
        this.flagView = imageView;
        this.posSelectorImageView = imageView2;
    }

    @NonNull
    public static AccountSettingsCountryBinding bind(@NonNull View view) {
        int i14 = C9869R.id.country;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9869R.id.country_label;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                i14 = C9869R.id.flagView;
                ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
                if (imageView != null) {
                    i14 = C9869R.id.pos_selector_image_view;
                    ImageView imageView2 = (ImageView) C29071b.m86554a(view, i14);
                    if (imageView2 != null) {
                        return new AccountSettingsCountryBinding(view, textView, textView2, imageView, imageView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static AccountSettingsCountryBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9869R.layout.account_settings_country, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}

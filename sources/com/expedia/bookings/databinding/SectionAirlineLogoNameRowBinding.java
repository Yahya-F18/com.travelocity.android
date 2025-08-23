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
public final class SectionAirlineLogoNameRowBinding implements InterfaceC29070a {

    @NonNull
    public final ImageView airlineLogoImageView;

    @NonNull
    public final TextView airlineTextView;

    @NonNull
    private final View rootView;

    private SectionAirlineLogoNameRowBinding(@NonNull View view, @NonNull ImageView imageView, @NonNull TextView textView) {
        this.rootView = view;
        this.airlineLogoImageView = imageView;
        this.airlineTextView = textView;
    }

    @NonNull
    public static SectionAirlineLogoNameRowBinding bind(@NonNull View view) {
        int i14 = C9869R.id.airline_logo_image_view;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C9869R.id.airline_text_view;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                return new SectionAirlineLogoNameRowBinding(view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static SectionAirlineLogoNameRowBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9869R.layout.section_airline_logo_name_row, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}

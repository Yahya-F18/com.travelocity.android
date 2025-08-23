package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.annotation.NonNull;
import com.expedia.bookings.C9869R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class WidgetLxOfferDescriptionBinding implements InterfaceC29070a {

    @NonNull
    public final TextView description;

    @NonNull
    public final ImageButton readMore;

    @NonNull
    private final View rootView;

    private WidgetLxOfferDescriptionBinding(@NonNull View view, @NonNull TextView textView, @NonNull ImageButton imageButton) {
        this.rootView = view;
        this.description = textView;
        this.readMore = imageButton;
    }

    @NonNull
    public static WidgetLxOfferDescriptionBinding bind(@NonNull View view) {
        int i14 = C9869R.id.description;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9869R.id.read_more;
            ImageButton imageButton = (ImageButton) C29071b.m86554a(view, i14);
            if (imageButton != null) {
                return new WidgetLxOfferDescriptionBinding(view, textView, imageButton);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static WidgetLxOfferDescriptionBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9869R.layout.widget_lx_offer_description, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}

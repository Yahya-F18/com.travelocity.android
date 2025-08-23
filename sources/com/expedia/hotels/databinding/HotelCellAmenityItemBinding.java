package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class HotelCellAmenityItemBinding implements InterfaceC29070a {

    @NonNull
    public final ImageView amenityIcon;

    @NonNull
    public final TextView amenityName;

    @NonNull
    private final LinearLayout rootView;

    private HotelCellAmenityItemBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull TextView textView) {
        this.rootView = linearLayout;
        this.amenityIcon = imageView;
        this.amenityName = textView;
    }

    @NonNull
    public static HotelCellAmenityItemBinding bind(@NonNull View view) {
        int i14 = C15181R.id.amenityIcon;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C15181R.id.amenityName;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                return new HotelCellAmenityItemBinding((LinearLayout) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static HotelCellAmenityItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static HotelCellAmenityItemBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.hotel_cell_amenity_item, viewGroup, false);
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

package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class HotelDetailsInformationIconDialogBinding implements InterfaceC29070a {

    @NonNull
    private final TextView rootView;

    private HotelDetailsInformationIconDialogBinding(@NonNull TextView textView) {
        this.rootView = textView;
    }

    @NonNull
    public static HotelDetailsInformationIconDialogBinding bind(@NonNull View view) {
        if (view != null) {
            return new HotelDetailsInformationIconDialogBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static HotelDetailsInformationIconDialogBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static HotelDetailsInformationIconDialogBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.hotel_details_information_icon_dialog, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public TextView getRoot() {
        return this.rootView;
    }
}

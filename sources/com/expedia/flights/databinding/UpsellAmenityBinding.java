package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.flights.C14424R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class UpsellAmenityBinding implements InterfaceC29070a {

    @NonNull
    private final TextView rootView;

    private UpsellAmenityBinding(@NonNull TextView textView) {
        this.rootView = textView;
    }

    @NonNull
    public static UpsellAmenityBinding bind(@NonNull View view) {
        if (view != null) {
            return new UpsellAmenityBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static UpsellAmenityBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UpsellAmenityBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.upsell_amenity, viewGroup, false);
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

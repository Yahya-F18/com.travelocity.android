package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class LayoutAgeSpinnerItemBinding implements InterfaceC29070a {

    @NonNull
    private final UDSFormField rootView;

    private LayoutAgeSpinnerItemBinding(@NonNull UDSFormField uDSFormField) {
        this.rootView = uDSFormField;
    }

    @NonNull
    public static LayoutAgeSpinnerItemBinding bind(@NonNull View view) {
        if (view != null) {
            return new LayoutAgeSpinnerItemBinding((UDSFormField) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static LayoutAgeSpinnerItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutAgeSpinnerItemBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.layout_age_spinner_item, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public UDSFormField getRoot() {
        return this.rootView;
    }
}

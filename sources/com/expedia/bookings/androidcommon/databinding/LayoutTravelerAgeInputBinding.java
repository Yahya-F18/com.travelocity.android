package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class LayoutTravelerAgeInputBinding implements InterfaceC29070a {

    @NonNull
    public final Spinner ageSpinner;

    @NonNull
    private final Spinner rootView;

    private LayoutTravelerAgeInputBinding(@NonNull Spinner spinner, @NonNull Spinner spinner2) {
        this.rootView = spinner;
        this.ageSpinner = spinner2;
    }

    @NonNull
    public static LayoutTravelerAgeInputBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        Spinner spinner = (Spinner) view;
        return new LayoutTravelerAgeInputBinding(spinner, spinner);
    }

    @NonNull
    public static LayoutTravelerAgeInputBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutTravelerAgeInputBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.layout_traveler_age_input, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public Spinner getRoot() {
        return this.rootView;
    }
}

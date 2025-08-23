package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class NewAgeSpinnerItemBinding implements InterfaceC29070a {

    @NonNull
    private final UDSFormField rootView;

    private NewAgeSpinnerItemBinding(@NonNull UDSFormField uDSFormField) {
        this.rootView = uDSFormField;
    }

    @NonNull
    public static NewAgeSpinnerItemBinding bind(@NonNull View view) {
        if (view != null) {
            return new NewAgeSpinnerItemBinding((UDSFormField) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static NewAgeSpinnerItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static NewAgeSpinnerItemBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.new_age_spinner_item, viewGroup, false);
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

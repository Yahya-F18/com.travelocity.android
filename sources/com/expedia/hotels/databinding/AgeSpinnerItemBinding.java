package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class AgeSpinnerItemBinding implements InterfaceC29070a {

    @NonNull
    private final TextView rootView;

    @NonNull
    public final TextView text1;

    private AgeSpinnerItemBinding(@NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = textView;
        this.text1 = textView2;
    }

    @NonNull
    public static AgeSpinnerItemBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new AgeSpinnerItemBinding(textView, textView);
    }

    @NonNull
    public static AgeSpinnerItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AgeSpinnerItemBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.age_spinner_item, viewGroup, false);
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

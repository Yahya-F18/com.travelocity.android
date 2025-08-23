package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class SuggestionDropdownLabelBinding implements InterfaceC29070a {

    @NonNull
    private final TextView rootView;

    private SuggestionDropdownLabelBinding(@NonNull TextView textView) {
        this.rootView = textView;
    }

    @NonNull
    public static SuggestionDropdownLabelBinding bind(@NonNull View view) {
        if (view != null) {
            return new SuggestionDropdownLabelBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static SuggestionDropdownLabelBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static SuggestionDropdownLabelBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.suggestion_dropdown_label, viewGroup, false);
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

package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class TextInputFilterSectionBinding implements InterfaceC29070a {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final UDSFormField textInput;

    private TextInputFilterSectionBinding(@NonNull LinearLayout linearLayout, @NonNull UDSFormField uDSFormField) {
        this.rootView = linearLayout;
        this.textInput = uDSFormField;
    }

    @NonNull
    public static TextInputFilterSectionBinding bind(@NonNull View view) {
        int i14 = C10001R.id.text_input;
        UDSFormField uDSFormField = (UDSFormField) C29071b.m86554a(view, i14);
        if (uDSFormField != null) {
            return new TextInputFilterSectionBinding((LinearLayout) view, uDSFormField);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static TextInputFilterSectionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TextInputFilterSectionBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.text_input_filter_section, viewGroup, false);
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

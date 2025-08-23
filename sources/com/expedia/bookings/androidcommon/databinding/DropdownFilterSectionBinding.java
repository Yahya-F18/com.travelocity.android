package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.components.input.UDSSelect;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class DropdownFilterSectionBinding implements InterfaceC29070a {

    @NonNull
    public final UDSSelect dropdown;

    @NonNull
    public final TextView dropdownTitle;

    @NonNull
    private final LinearLayout rootView;

    private DropdownFilterSectionBinding(@NonNull LinearLayout linearLayout, @NonNull UDSSelect uDSSelect, @NonNull TextView textView) {
        this.rootView = linearLayout;
        this.dropdown = uDSSelect;
        this.dropdownTitle = textView;
    }

    @NonNull
    public static DropdownFilterSectionBinding bind(@NonNull View view) {
        int i14 = C10001R.id.dropdown;
        UDSSelect uDSSelect = (UDSSelect) C29071b.m86554a(view, i14);
        if (uDSSelect != null) {
            i14 = C10001R.id.dropdown_title;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                return new DropdownFilterSectionBinding((LinearLayout) view, uDSSelect, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static DropdownFilterSectionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DropdownFilterSectionBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.dropdown_filter_section, viewGroup, false);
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

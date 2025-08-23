package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.filters.widget.DropdownFilter;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class DropdownFilterLayoutBinding implements InterfaceC29070a {

    @NonNull
    private final DropdownFilter rootView;

    private DropdownFilterLayoutBinding(@NonNull DropdownFilter dropdownFilter) {
        this.rootView = dropdownFilter;
    }

    @NonNull
    public static DropdownFilterLayoutBinding bind(@NonNull View view) {
        if (view != null) {
            return new DropdownFilterLayoutBinding((DropdownFilter) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static DropdownFilterLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DropdownFilterLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.dropdown_filter_layout, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public DropdownFilter getRoot() {
        return this.rootView;
    }
}

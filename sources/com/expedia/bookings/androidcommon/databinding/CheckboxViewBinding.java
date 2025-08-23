package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.filters.widget.CheckBoxFieldView;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class CheckboxViewBinding implements InterfaceC29070a {

    @NonNull
    private final CheckBoxFieldView rootView;

    private CheckboxViewBinding(@NonNull CheckBoxFieldView checkBoxFieldView) {
        this.rootView = checkBoxFieldView;
    }

    @NonNull
    public static CheckboxViewBinding bind(@NonNull View view) {
        if (view != null) {
            return new CheckboxViewBinding((CheckBoxFieldView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static CheckboxViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CheckboxViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.checkbox_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public CheckBoxFieldView getRoot() {
        return this.rootView;
    }
}

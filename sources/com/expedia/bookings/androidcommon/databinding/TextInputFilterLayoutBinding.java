package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.filters.widget.TextInputFilter;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class TextInputFilterLayoutBinding implements InterfaceC29070a {

    @NonNull
    private final TextInputFilter rootView;

    private TextInputFilterLayoutBinding(@NonNull TextInputFilter textInputFilter) {
        this.rootView = textInputFilter;
    }

    @NonNull
    public static TextInputFilterLayoutBinding bind(@NonNull View view) {
        if (view != null) {
            return new TextInputFilterLayoutBinding((TextInputFilter) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static TextInputFilterLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TextInputFilterLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.text_input_filter_layout, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public TextInputFilter getRoot() {
        return this.rootView;
    }
}

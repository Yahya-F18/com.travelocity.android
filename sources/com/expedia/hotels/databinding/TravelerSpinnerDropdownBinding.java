package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class TravelerSpinnerDropdownBinding implements InterfaceC29070a {

    @NonNull
    private final CheckedTextView rootView;

    @NonNull
    public final CheckedTextView text1;

    private TravelerSpinnerDropdownBinding(@NonNull CheckedTextView checkedTextView, @NonNull CheckedTextView checkedTextView2) {
        this.rootView = checkedTextView;
        this.text1 = checkedTextView2;
    }

    @NonNull
    public static TravelerSpinnerDropdownBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        CheckedTextView checkedTextView = (CheckedTextView) view;
        return new TravelerSpinnerDropdownBinding(checkedTextView, checkedTextView);
    }

    @NonNull
    public static TravelerSpinnerDropdownBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TravelerSpinnerDropdownBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.traveler_spinner_dropdown, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public CheckedTextView getRoot() {
        return this.rootView;
    }
}

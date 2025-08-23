package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class GreyDividerBarBinding implements InterfaceC29070a {

    @NonNull
    private final View rootView;

    private GreyDividerBarBinding(@NonNull View view) {
        this.rootView = view;
    }

    @NonNull
    public static GreyDividerBarBinding bind(@NonNull View view) {
        if (view != null) {
            return new GreyDividerBarBinding(view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static GreyDividerBarBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }

    @NonNull
    public static GreyDividerBarBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.grey_divider_bar, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}

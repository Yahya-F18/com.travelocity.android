package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSButton;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsButtonTertiaryBinding implements InterfaceC29070a {

    @NonNull
    private final UDSButton rootView;

    private UdsButtonTertiaryBinding(@NonNull UDSButton uDSButton) {
        this.rootView = uDSButton;
    }

    @NonNull
    public static UdsButtonTertiaryBinding bind(@NonNull View view) {
        if (view != null) {
            return new UdsButtonTertiaryBinding((UDSButton) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static UdsButtonTertiaryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UdsButtonTertiaryBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9671R.layout.uds_button_tertiary, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public UDSButton getRoot() {
        return this.rootView;
    }
}

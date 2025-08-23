package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSButtonToggle;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsButtonToggleStackedWithSubtitleBinding implements InterfaceC29070a {

    @NonNull
    private final UDSButtonToggle rootView;

    private UdsButtonToggleStackedWithSubtitleBinding(@NonNull UDSButtonToggle uDSButtonToggle) {
        this.rootView = uDSButtonToggle;
    }

    @NonNull
    public static UdsButtonToggleStackedWithSubtitleBinding bind(@NonNull View view) {
        if (view != null) {
            return new UdsButtonToggleStackedWithSubtitleBinding((UDSButtonToggle) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static UdsButtonToggleStackedWithSubtitleBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UdsButtonToggleStackedWithSubtitleBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9671R.layout.uds_button_toggle_stacked_with_subtitle, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public UDSButtonToggle getRoot() {
        return this.rootView;
    }
}

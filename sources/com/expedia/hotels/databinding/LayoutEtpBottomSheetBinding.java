package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.etp.views.ETPContainer;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class LayoutEtpBottomSheetBinding implements InterfaceC29070a {

    @NonNull
    public final ETPContainer etpContainer;

    @NonNull
    private final FrameLayout rootView;

    private LayoutEtpBottomSheetBinding(@NonNull FrameLayout frameLayout, @NonNull ETPContainer eTPContainer) {
        this.rootView = frameLayout;
        this.etpContainer = eTPContainer;
    }

    @NonNull
    public static LayoutEtpBottomSheetBinding bind(@NonNull View view) {
        int i14 = C15181R.id.etp_container;
        ETPContainer eTPContainer = (ETPContainer) C29071b.m86554a(view, i14);
        if (eTPContainer != null) {
            return new LayoutEtpBottomSheetBinding((FrameLayout) view, eTPContainer);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LayoutEtpBottomSheetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutEtpBottomSheetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.layout_etp_bottom_sheet, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}

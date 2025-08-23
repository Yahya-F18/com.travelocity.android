package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSToolbar;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsFullScreenDialogDarkInlinedToolbarBinding implements InterfaceC29070a {

    @NonNull
    public final FrameLayout container;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final UDSToolbar udsToolbar;

    private UdsFullScreenDialogDarkInlinedToolbarBinding(@NonNull LinearLayout linearLayout, @NonNull FrameLayout frameLayout, @NonNull UDSToolbar uDSToolbar) {
        this.rootView = linearLayout;
        this.container = frameLayout;
        this.udsToolbar = uDSToolbar;
    }

    @NonNull
    public static UdsFullScreenDialogDarkInlinedToolbarBinding bind(@NonNull View view) {
        int i14 = C9671R.id.container;
        FrameLayout frameLayout = (FrameLayout) C29071b.m86554a(view, i14);
        if (frameLayout != null) {
            i14 = C9671R.id.uds_toolbar;
            UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
            if (uDSToolbar != null) {
                return new UdsFullScreenDialogDarkInlinedToolbarBinding((LinearLayout) view, frameLayout, uDSToolbar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsFullScreenDialogDarkInlinedToolbarBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UdsFullScreenDialogDarkInlinedToolbarBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9671R.layout.uds_full_screen_dialog_dark_inlined_toolbar, viewGroup, false);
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

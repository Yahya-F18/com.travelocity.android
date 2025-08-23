package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSToolbar;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsToolbarWithStatusBarBinding implements InterfaceC29070a {

    @NonNull
    private final View rootView;

    @NonNull
    public final UDSToolbar toolbar;

    @NonNull
    public final View udsStatusBar;

    @NonNull
    public final View udsStatusBarGradient;

    @NonNull
    public final View udsToolbarGradient;

    private UdsToolbarWithStatusBarBinding(@NonNull View view, @NonNull UDSToolbar uDSToolbar, @NonNull View view2, @NonNull View view3, @NonNull View view4) {
        this.rootView = view;
        this.toolbar = uDSToolbar;
        this.udsStatusBar = view2;
        this.udsStatusBarGradient = view3;
        this.udsToolbarGradient = view4;
    }

    @NonNull
    public static UdsToolbarWithStatusBarBinding bind(@NonNull View view) {
        View viewM86554a;
        View viewM86554a2;
        View viewM86554a3;
        int i14 = C9671R.id.toolbar;
        UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
        if (uDSToolbar == null || (viewM86554a = C29071b.m86554a(view, (i14 = C9671R.id.uds_status_bar))) == null || (viewM86554a2 = C29071b.m86554a(view, (i14 = C9671R.id.uds_status_bar_gradient))) == null || (viewM86554a3 = C29071b.m86554a(view, (i14 = C9671R.id.uds_toolbar_gradient))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
        }
        return new UdsToolbarWithStatusBarBinding(view, uDSToolbar, viewM86554a, viewM86554a2, viewM86554a3);
    }

    @NonNull
    public static UdsToolbarWithStatusBarBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9671R.layout.uds_toolbar_with_status_bar, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}

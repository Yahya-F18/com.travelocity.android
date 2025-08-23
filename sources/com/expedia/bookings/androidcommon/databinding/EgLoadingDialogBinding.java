package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.component.UDSLoader;
import com.expedia.bookings.androidcommon.C10001R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class EgLoadingDialogBinding implements InterfaceC29070a {

    @NonNull
    public final UDSLoader loadingDialog;

    @NonNull
    public final ConstraintLayout loadingDialogLayout;

    @NonNull
    public final TextView loadingDialogMessage;

    @NonNull
    private final ConstraintLayout rootView;

    private EgLoadingDialogBinding(@NonNull ConstraintLayout constraintLayout, @NonNull UDSLoader uDSLoader, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView) {
        this.rootView = constraintLayout;
        this.loadingDialog = uDSLoader;
        this.loadingDialogLayout = constraintLayout2;
        this.loadingDialogMessage = textView;
    }

    @NonNull
    public static EgLoadingDialogBinding bind(@NonNull View view) {
        int i14 = C10001R.id.loading_dialog;
        UDSLoader uDSLoader = (UDSLoader) C29071b.m86554a(view, i14);
        if (uDSLoader != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            int i15 = C10001R.id.loading_dialog_message;
            TextView textView = (TextView) C29071b.m86554a(view, i15);
            if (textView != null) {
                return new EgLoadingDialogBinding(constraintLayout, uDSLoader, constraintLayout, textView);
            }
            i14 = i15;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static EgLoadingDialogBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static EgLoadingDialogBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.eg_loading_dialog, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.databinding.EgLoadingDialogBinding;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class EgDialogBinding implements InterfaceC29070a {

    @NonNull
    public final EgLoadingDialogBinding includeLoadingDialog;

    @NonNull
    public final RecyclerView recyclerView;

    @NonNull
    private final ConstraintLayout rootView;

    private EgDialogBinding(@NonNull ConstraintLayout constraintLayout, @NonNull EgLoadingDialogBinding egLoadingDialogBinding, @NonNull RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.includeLoadingDialog = egLoadingDialogBinding;
        this.recyclerView = recyclerView;
    }

    @NonNull
    public static EgDialogBinding bind(@NonNull View view) {
        int i14 = C9867R.id.includeLoadingDialog;
        View viewM86554a = C29071b.m86554a(view, i14);
        if (viewM86554a != null) {
            EgLoadingDialogBinding egLoadingDialogBindingBind = EgLoadingDialogBinding.bind(viewM86554a);
            int i15 = C9867R.id.recyclerView;
            RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i15);
            if (recyclerView != null) {
                return new EgDialogBinding((ConstraintLayout) view, egLoadingDialogBindingBind, recyclerView);
            }
            i14 = i15;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static EgDialogBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static EgDialogBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.eg_dialog, viewGroup, false);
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

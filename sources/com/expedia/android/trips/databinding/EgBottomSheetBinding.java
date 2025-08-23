package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.trips.C9867R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class EgBottomSheetBinding implements InterfaceC29070a {

    @NonNull
    public final RecyclerView bottomSheetRecyclerview;

    @NonNull
    public final TextView closeButton;

    @NonNull
    public final ComposeView offlineDialog;

    @NonNull
    private final ConstraintLayout rootView;

    private EgBottomSheetBinding(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull ComposeView composeView) {
        this.rootView = constraintLayout;
        this.bottomSheetRecyclerview = recyclerView;
        this.closeButton = textView;
        this.offlineDialog = composeView;
    }

    @NonNull
    public static EgBottomSheetBinding bind(@NonNull View view) {
        int i14 = C9867R.id.bottom_sheet_recyclerview;
        RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i14);
        if (recyclerView != null) {
            i14 = C9867R.id.close_button;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C9867R.id.offline_dialog;
                ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
                if (composeView != null) {
                    return new EgBottomSheetBinding((ConstraintLayout) view, recyclerView, textView, composeView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static EgBottomSheetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static EgBottomSheetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.eg_bottom_sheet, viewGroup, false);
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

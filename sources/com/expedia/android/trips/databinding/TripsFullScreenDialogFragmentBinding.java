package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.trips.C9867R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class TripsFullScreenDialogFragmentBinding implements InterfaceC29070a {

    @NonNull
    public final ComposeView composeToolbarContainer;

    @NonNull
    public final RecyclerView fullScreenDialogRecyclerview;

    @NonNull
    private final LinearLayout rootView;

    private TripsFullScreenDialogFragmentBinding(@NonNull LinearLayout linearLayout, @NonNull ComposeView composeView, @NonNull RecyclerView recyclerView) {
        this.rootView = linearLayout;
        this.composeToolbarContainer = composeView;
        this.fullScreenDialogRecyclerview = recyclerView;
    }

    @NonNull
    public static TripsFullScreenDialogFragmentBinding bind(@NonNull View view) {
        int i14 = C9867R.id.compose_toolbar_container;
        ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
        if (composeView != null) {
            i14 = C9867R.id.full_screen_dialog_recyclerview;
            RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i14);
            if (recyclerView != null) {
                return new TripsFullScreenDialogFragmentBinding((LinearLayout) view, composeView, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static TripsFullScreenDialogFragmentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TripsFullScreenDialogFragmentBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.trips_full_screen_dialog_fragment, viewGroup, false);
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

package com.expedia.profile.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSFloatingLoader;
import com.expedia.profile.C17494R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes6.dex */
public final class ProfileLayoutBinding implements InterfaceC29070a {

    @NonNull
    public final ConstraintLayout container;

    @NonNull
    public final Guideline guideLine;

    @NonNull
    public final UDSFloatingLoader loader;

    @NonNull
    public final RecyclerView recyclerView;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final ComposeView toolbarComposeView;

    private ProfileLayoutBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull Guideline guideline, @NonNull UDSFloatingLoader uDSFloatingLoader, @NonNull RecyclerView recyclerView, @NonNull ComposeView composeView) {
        this.rootView = constraintLayout;
        this.container = constraintLayout2;
        this.guideLine = guideline;
        this.loader = uDSFloatingLoader;
        this.recyclerView = recyclerView;
        this.toolbarComposeView = composeView;
    }

    @NonNull
    public static ProfileLayoutBinding bind(@NonNull View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i14 = C17494R.id.guideLine;
        Guideline guideline = (Guideline) C29071b.m86554a(view, i14);
        if (guideline != null) {
            i14 = C17494R.id.loader;
            UDSFloatingLoader uDSFloatingLoader = (UDSFloatingLoader) C29071b.m86554a(view, i14);
            if (uDSFloatingLoader != null) {
                i14 = C17494R.id.recycler_view;
                RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i14);
                if (recyclerView != null) {
                    i14 = C17494R.id.toolbar_composeView;
                    ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
                    if (composeView != null) {
                        return new ProfileLayoutBinding(constraintLayout, constraintLayout, guideline, uDSFloatingLoader, recyclerView, composeView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ProfileLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ProfileLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C17494R.layout.profile_layout, viewGroup, false);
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

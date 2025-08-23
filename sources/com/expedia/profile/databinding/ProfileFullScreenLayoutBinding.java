package com.expedia.profile.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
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
public final class ProfileFullScreenLayoutBinding implements InterfaceC29070a {

    @NonNull
    public final ComposeView anchoredComposeView;

    @NonNull
    public final ConstraintLayout container;

    @NonNull
    public final ComposeView dialogComposeView;

    @NonNull
    public final Guideline guideLine;

    @NonNull
    public final UDSFloatingLoader loader;

    @NonNull
    public final RecyclerView recyclerView;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final ComposeView toolbarComposeView;

    private ProfileFullScreenLayoutBinding(@NonNull FrameLayout frameLayout, @NonNull ComposeView composeView, @NonNull ConstraintLayout constraintLayout, @NonNull ComposeView composeView2, @NonNull Guideline guideline, @NonNull UDSFloatingLoader uDSFloatingLoader, @NonNull RecyclerView recyclerView, @NonNull ComposeView composeView3) {
        this.rootView = frameLayout;
        this.anchoredComposeView = composeView;
        this.container = constraintLayout;
        this.dialogComposeView = composeView2;
        this.guideLine = guideline;
        this.loader = uDSFloatingLoader;
        this.recyclerView = recyclerView;
        this.toolbarComposeView = composeView3;
    }

    @NonNull
    public static ProfileFullScreenLayoutBinding bind(@NonNull View view) {
        int i14 = C17494R.id.anchored_composeView;
        ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
        if (composeView != null) {
            i14 = C17494R.id.container;
            ConstraintLayout constraintLayout = (ConstraintLayout) C29071b.m86554a(view, i14);
            if (constraintLayout != null) {
                i14 = C17494R.id.dialog_composeView;
                ComposeView composeView2 = (ComposeView) C29071b.m86554a(view, i14);
                if (composeView2 != null) {
                    i14 = C17494R.id.guideLine;
                    Guideline guideline = (Guideline) C29071b.m86554a(view, i14);
                    if (guideline != null) {
                        i14 = C17494R.id.loader;
                        UDSFloatingLoader uDSFloatingLoader = (UDSFloatingLoader) C29071b.m86554a(view, i14);
                        if (uDSFloatingLoader != null) {
                            i14 = C17494R.id.recycler_view;
                            RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i14);
                            if (recyclerView != null) {
                                i14 = C17494R.id.toolbar_composeView;
                                ComposeView composeView3 = (ComposeView) C29071b.m86554a(view, i14);
                                if (composeView3 != null) {
                                    return new ProfileFullScreenLayoutBinding((FrameLayout) view, composeView, constraintLayout, composeView2, guideline, uDSFloatingLoader, recyclerView, composeView3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ProfileFullScreenLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ProfileFullScreenLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C17494R.layout.profile_full_screen_layout, viewGroup, false);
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

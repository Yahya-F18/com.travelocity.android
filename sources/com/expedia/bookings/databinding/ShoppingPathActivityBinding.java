package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.bookings.C9869R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class ShoppingPathActivityBinding implements InterfaceC29070a {

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final ComposeView searchformComposeview;

    private ShoppingPathActivityBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ComposeView composeView) {
        this.rootView = constraintLayout;
        this.searchformComposeview = composeView;
    }

    @NonNull
    public static ShoppingPathActivityBinding bind(@NonNull View view) {
        int i14 = C9869R.id.searchform_composeview;
        ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
        if (composeView != null) {
            return new ShoppingPathActivityBinding((ConstraintLayout) view, composeView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ShoppingPathActivityBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ShoppingPathActivityBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.shopping_path_activity, viewGroup, false);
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

package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.component.UDSLoader;
import com.expedia.bookings.C9869R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class LoadingLayoutBinding implements InterfaceC29070a {

    @NonNull
    public final UDSLoader loadingIndicator;

    @NonNull
    public final TextView loadingText;

    @NonNull
    private final ConstraintLayout rootView;

    private LoadingLayoutBinding(@NonNull ConstraintLayout constraintLayout, @NonNull UDSLoader uDSLoader, @NonNull TextView textView) {
        this.rootView = constraintLayout;
        this.loadingIndicator = uDSLoader;
        this.loadingText = textView;
    }

    @NonNull
    public static LoadingLayoutBinding bind(@NonNull View view) {
        int i14 = C9869R.id.loading_indicator;
        UDSLoader uDSLoader = (UDSLoader) C29071b.m86554a(view, i14);
        if (uDSLoader != null) {
            i14 = C9869R.id.loading_text;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                return new LoadingLayoutBinding((ConstraintLayout) view, uDSLoader, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LoadingLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LoadingLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.loading_layout, viewGroup, false);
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

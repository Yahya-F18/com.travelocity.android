package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import com.expedia.android.trips.C9867R;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class TripsTemplateLayoutBinding implements InterfaceC29070a {

    @NonNull
    private final ComposeView rootView;

    private TripsTemplateLayoutBinding(@NonNull ComposeView composeView) {
        this.rootView = composeView;
    }

    @NonNull
    public static TripsTemplateLayoutBinding bind(@NonNull View view) {
        if (view != null) {
            return new TripsTemplateLayoutBinding((ComposeView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static TripsTemplateLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TripsTemplateLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.trips_template_layout, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ComposeView getRoot() {
        return this.rootView;
    }
}

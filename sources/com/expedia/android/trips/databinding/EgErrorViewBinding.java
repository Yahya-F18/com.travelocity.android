package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.trips.C9867R;
import com.expediagroup.egds.components.core.views.EGDSButton;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class EgErrorViewBinding implements InterfaceC29070a {

    @NonNull
    public final EGDSButton errorButton;

    @NonNull
    public final ConstraintLayout errorContainer;

    @NonNull
    public final TextView errorSecondaryTextview;

    @NonNull
    public final TextView errorTitleTextview;

    @NonNull
    private final ConstraintLayout rootView;

    private EgErrorViewBinding(@NonNull ConstraintLayout constraintLayout, @NonNull EGDSButton eGDSButton, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = constraintLayout;
        this.errorButton = eGDSButton;
        this.errorContainer = constraintLayout2;
        this.errorSecondaryTextview = textView;
        this.errorTitleTextview = textView2;
    }

    @NonNull
    public static EgErrorViewBinding bind(@NonNull View view) {
        int i14 = C9867R.id.error_button;
        EGDSButton eGDSButton = (EGDSButton) C29071b.m86554a(view, i14);
        if (eGDSButton != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i14 = C9867R.id.error_secondary_textview;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C9867R.id.error_title_textview;
                TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                if (textView2 != null) {
                    return new EgErrorViewBinding(constraintLayout, eGDSButton, constraintLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static EgErrorViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static EgErrorViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.eg_error_view, viewGroup, false);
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

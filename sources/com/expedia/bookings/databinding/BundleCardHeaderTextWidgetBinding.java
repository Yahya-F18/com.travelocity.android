package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSButton;
import com.expedia.bookings.C9869R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class BundleCardHeaderTextWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final UDSButton changeButton;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final TextView stepText;

    private BundleCardHeaderTextWidgetBinding(@NonNull RelativeLayout relativeLayout, @NonNull UDSButton uDSButton, @NonNull TextView textView) {
        this.rootView = relativeLayout;
        this.changeButton = uDSButton;
        this.stepText = textView;
    }

    @NonNull
    public static BundleCardHeaderTextWidgetBinding bind(@NonNull View view) {
        int i14 = C9869R.id.change_button;
        UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
        if (uDSButton != null) {
            i14 = C9869R.id.step_text;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                return new BundleCardHeaderTextWidgetBinding((RelativeLayout) view, uDSButton, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static BundleCardHeaderTextWidgetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static BundleCardHeaderTextWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.bundle_card_header_text_widget, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}

package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class SelectedLocationLabelBinding implements InterfaceC29070a {

    @NonNull
    public final TextView clearAll;

    @NonNull
    public final TextView label;

    @NonNull
    private final RelativeLayout rootView;

    private SelectedLocationLabelBinding(@NonNull RelativeLayout relativeLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = relativeLayout;
        this.clearAll = textView;
        this.label = textView2;
    }

    @NonNull
    public static SelectedLocationLabelBinding bind(@NonNull View view) {
        int i14 = C10001R.id.clear_all;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C10001R.id.label;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                return new SelectedLocationLabelBinding((RelativeLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static SelectedLocationLabelBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static SelectedLocationLabelBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.selected_location_label, viewGroup, false);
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

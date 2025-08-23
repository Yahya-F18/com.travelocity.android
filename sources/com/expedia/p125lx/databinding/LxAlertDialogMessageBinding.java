package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.widget.ScrollView;
import com.expedia.p125lx.C16007R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxAlertDialogMessageBinding implements InterfaceC29070a {

    @NonNull
    public final TextView description;

    @NonNull
    private final ScrollView rootView;

    private LxAlertDialogMessageBinding(@NonNull ScrollView scrollView, @NonNull TextView textView) {
        this.rootView = scrollView;
        this.description = textView;
    }

    @NonNull
    public static LxAlertDialogMessageBinding bind(@NonNull View view) {
        int i14 = C16007R.id.description;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            return new LxAlertDialogMessageBinding((ScrollView) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LxAlertDialogMessageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LxAlertDialogMessageBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16007R.layout.lx_alert_dialog_message, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ScrollView getRoot() {
        return this.rootView;
    }
}

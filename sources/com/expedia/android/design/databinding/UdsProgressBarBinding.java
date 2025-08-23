package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSLoader;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsProgressBarBinding implements InterfaceC29070a {

    @NonNull
    public final UDSLoader progressBarFill;

    @NonNull
    public final TextView progressBarLabel;

    @NonNull
    public final TextView progressBarValue;

    @NonNull
    private final LinearLayout rootView;

    private UdsProgressBarBinding(@NonNull LinearLayout linearLayout, @NonNull UDSLoader uDSLoader, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = linearLayout;
        this.progressBarFill = uDSLoader;
        this.progressBarLabel = textView;
        this.progressBarValue = textView2;
    }

    @NonNull
    public static UdsProgressBarBinding bind(@NonNull View view) {
        int i14 = C9671R.id.progress_bar_fill;
        UDSLoader uDSLoader = (UDSLoader) C29071b.m86554a(view, i14);
        if (uDSLoader != null) {
            i14 = C9671R.id.progress_bar_label;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C9671R.id.progress_bar_value;
                TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                if (textView2 != null) {
                    return new UdsProgressBarBinding((LinearLayout) view, uDSLoader, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsProgressBarBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UdsProgressBarBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9671R.layout.uds_progress_bar, viewGroup, false);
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

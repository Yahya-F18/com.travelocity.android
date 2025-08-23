package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.expedia.p125lx.C16007R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxNoResultHeadingRowBinding implements InterfaceC29070a {

    @NonNull
    public final TextView activityNoResultHeading;

    @NonNull
    private final LinearLayoutCompat rootView;

    private LxNoResultHeadingRowBinding(@NonNull LinearLayoutCompat linearLayoutCompat, @NonNull TextView textView) {
        this.rootView = linearLayoutCompat;
        this.activityNoResultHeading = textView;
    }

    @NonNull
    public static LxNoResultHeadingRowBinding bind(@NonNull View view) {
        int i14 = C16007R.id.activity_no_result_heading;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            return new LxNoResultHeadingRowBinding((LinearLayoutCompat) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LxNoResultHeadingRowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LxNoResultHeadingRowBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16007R.layout.lx_no_result_heading_row, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LinearLayoutCompat getRoot() {
        return this.rootView;
    }
}

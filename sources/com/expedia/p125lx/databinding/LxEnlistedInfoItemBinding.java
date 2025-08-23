package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.p125lx.C16007R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxEnlistedInfoItemBinding implements InterfaceC29070a {

    @NonNull
    public final ImageView informationIcon;

    @NonNull
    public final LinearLayout informationParent;

    @NonNull
    public final TextView informationText;

    @NonNull
    private final LinearLayout rootView;

    private LxEnlistedInfoItemBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout2, @NonNull TextView textView) {
        this.rootView = linearLayout;
        this.informationIcon = imageView;
        this.informationParent = linearLayout2;
        this.informationText = textView;
    }

    @NonNull
    public static LxEnlistedInfoItemBinding bind(@NonNull View view) {
        int i14 = C16007R.id.information_icon;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i15 = C16007R.id.information_text;
            TextView textView = (TextView) C29071b.m86554a(view, i15);
            if (textView != null) {
                return new LxEnlistedInfoItemBinding(linearLayout, imageView, linearLayout, textView);
            }
            i14 = i15;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LxEnlistedInfoItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LxEnlistedInfoItemBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16007R.layout.lx_enlisted_info_item, viewGroup, false);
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

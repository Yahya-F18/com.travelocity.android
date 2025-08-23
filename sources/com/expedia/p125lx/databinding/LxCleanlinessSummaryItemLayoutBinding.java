package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.expedia.p125lx.C16007R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxCleanlinessSummaryItemLayoutBinding implements InterfaceC29070a {

    @NonNull
    public final ImageView itemIcon;

    @NonNull
    public final TextView itemName;

    @NonNull
    private final RelativeLayout rootView;

    private LxCleanlinessSummaryItemLayoutBinding(@NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView, @NonNull TextView textView) {
        this.rootView = relativeLayout;
        this.itemIcon = imageView;
        this.itemName = textView;
    }

    @NonNull
    public static LxCleanlinessSummaryItemLayoutBinding bind(@NonNull View view) {
        int i14 = C16007R.id.item_icon;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C16007R.id.item_name;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                return new LxCleanlinessSummaryItemLayoutBinding((RelativeLayout) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LxCleanlinessSummaryItemLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LxCleanlinessSummaryItemLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16007R.layout.lx_cleanliness_summary_item_layout, viewGroup, false);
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

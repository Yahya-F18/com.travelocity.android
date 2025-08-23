package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.itin.common.AdditionalInfoItemView;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class ItinAdditionalInfoItemBinding implements InterfaceC29070a {

    @NonNull
    public final TextView additonalInfoItemContent;

    @NonNull
    public final TextView additonalInfoItemHeading;

    @NonNull
    private final AdditionalInfoItemView rootView;

    private ItinAdditionalInfoItemBinding(@NonNull AdditionalInfoItemView additionalInfoItemView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = additionalInfoItemView;
        this.additonalInfoItemContent = textView;
        this.additonalInfoItemHeading = textView2;
    }

    @NonNull
    public static ItinAdditionalInfoItemBinding bind(@NonNull View view) {
        int i14 = C9869R.id.additonal_info_item_content;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9869R.id.additonal_info_item_heading;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                return new ItinAdditionalInfoItemBinding((AdditionalInfoItemView) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ItinAdditionalInfoItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItinAdditionalInfoItemBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.itin_additional_info_item, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public AdditionalInfoItemView getRoot() {
        return this.rootView;
    }
}

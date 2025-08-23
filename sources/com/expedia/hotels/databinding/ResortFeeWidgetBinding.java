package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class ResortFeeWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final TextView feeType;

    @NonNull
    public final TextView feesDescription;

    @NonNull
    public final TextView feesIncludedNotIncludedLabel;

    @NonNull
    public final ImageView feesInfoIcon;

    @NonNull
    public final TextView resortFeesText;

    @NonNull
    private final LinearLayout rootView;

    private ResortFeeWidgetBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ImageView imageView, @NonNull TextView textView4) {
        this.rootView = linearLayout;
        this.feeType = textView;
        this.feesDescription = textView2;
        this.feesIncludedNotIncludedLabel = textView3;
        this.feesInfoIcon = imageView;
        this.resortFeesText = textView4;
    }

    @NonNull
    public static ResortFeeWidgetBinding bind(@NonNull View view) {
        int i14 = C15181R.id.fee_type;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C15181R.id.fees_description;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                i14 = C15181R.id.fees_included_not_included_label;
                TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                if (textView3 != null) {
                    i14 = C15181R.id.fees_info_icon;
                    ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
                    if (imageView != null) {
                        i14 = C15181R.id.resort_fees_text;
                        TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                        if (textView4 != null) {
                            return new ResortFeeWidgetBinding((LinearLayout) view, textView, textView2, textView3, imageView, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ResortFeeWidgetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ResortFeeWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.resort_fee_widget, viewGroup, false);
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

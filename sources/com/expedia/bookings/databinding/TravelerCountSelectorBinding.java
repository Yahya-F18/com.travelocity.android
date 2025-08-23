package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.C9869R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class TravelerCountSelectorBinding implements InterfaceC29070a {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView travelerAgeLabel;

    @NonNull
    public final ImageButton travelerMinus;

    @NonNull
    public final ImageButton travelerPlus;

    @NonNull
    public final TextView travelerType;

    private TravelerCountSelectorBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull ImageButton imageButton, @NonNull ImageButton imageButton2, @NonNull TextView textView2) {
        this.rootView = linearLayout;
        this.travelerAgeLabel = textView;
        this.travelerMinus = imageButton;
        this.travelerPlus = imageButton2;
        this.travelerType = textView2;
    }

    @NonNull
    public static TravelerCountSelectorBinding bind(@NonNull View view) {
        int i14 = C9869R.id.traveler_age_label;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9869R.id.traveler_minus;
            ImageButton imageButton = (ImageButton) C29071b.m86554a(view, i14);
            if (imageButton != null) {
                i14 = C9869R.id.traveler_plus;
                ImageButton imageButton2 = (ImageButton) C29071b.m86554a(view, i14);
                if (imageButton2 != null) {
                    i14 = C9869R.id.traveler_type;
                    TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                    if (textView2 != null) {
                        return new TravelerCountSelectorBinding((LinearLayout) view, textView, imageButton, imageButton2, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static TravelerCountSelectorBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TravelerCountSelectorBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.traveler_count_selector, viewGroup, false);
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

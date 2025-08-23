package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class SuggestionDropdownItemBinding implements InterfaceC29070a {

    @NonNull
    public final ImageView hierarchyImageview;

    @NonNull
    public final ImageView iconImageview;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final View suggestionDropdownDivider;

    @NonNull
    public final TextView suggestionSubtitle;

    @NonNull
    public final LinearLayout suggestionTextContainer;

    @NonNull
    public final TextView titleTextview;

    private SuggestionDropdownItemBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull View view, @NonNull TextView textView, @NonNull LinearLayout linearLayout2, @NonNull TextView textView2) {
        this.rootView = linearLayout;
        this.hierarchyImageview = imageView;
        this.iconImageview = imageView2;
        this.suggestionDropdownDivider = view;
        this.suggestionSubtitle = textView;
        this.suggestionTextContainer = linearLayout2;
        this.titleTextview = textView2;
    }

    @NonNull
    public static SuggestionDropdownItemBinding bind(@NonNull View view) {
        View viewM86554a;
        int i14 = C10001R.id.hierarchy_imageview;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C10001R.id.icon_imageview;
            ImageView imageView2 = (ImageView) C29071b.m86554a(view, i14);
            if (imageView2 != null && (viewM86554a = C29071b.m86554a(view, (i14 = C10001R.id.suggestion_dropdown_divider))) != null) {
                i14 = C10001R.id.suggestion_subtitle;
                TextView textView = (TextView) C29071b.m86554a(view, i14);
                if (textView != null) {
                    i14 = C10001R.id.suggestion_text_container;
                    LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                    if (linearLayout != null) {
                        i14 = C10001R.id.title_textview;
                        TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                        if (textView2 != null) {
                            return new SuggestionDropdownItemBinding((LinearLayout) view, imageView, imageView2, viewM86554a, textView, linearLayout, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static SuggestionDropdownItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static SuggestionDropdownItemBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.suggestion_dropdown_item, viewGroup, false);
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

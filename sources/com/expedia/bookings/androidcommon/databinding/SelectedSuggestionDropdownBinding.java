package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class SelectedSuggestionDropdownBinding implements InterfaceC29070a {

    @NonNull
    public final ImageView iconImageview;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final RelativeLayout selectedSuggestionCancel;

    @NonNull
    public final TextView titleTextview;

    private SelectedSuggestionDropdownBinding(@NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView, @NonNull RelativeLayout relativeLayout2, @NonNull TextView textView) {
        this.rootView = relativeLayout;
        this.iconImageview = imageView;
        this.selectedSuggestionCancel = relativeLayout2;
        this.titleTextview = textView;
    }

    @NonNull
    public static SelectedSuggestionDropdownBinding bind(@NonNull View view) {
        int i14 = C10001R.id.icon_imageview;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C10001R.id.selected_suggestion_cancel;
            RelativeLayout relativeLayout = (RelativeLayout) C29071b.m86554a(view, i14);
            if (relativeLayout != null) {
                i14 = C10001R.id.title_textview;
                TextView textView = (TextView) C29071b.m86554a(view, i14);
                if (textView != null) {
                    return new SelectedSuggestionDropdownBinding((RelativeLayout) view, imageView, relativeLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static SelectedSuggestionDropdownBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static SelectedSuggestionDropdownBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.selected_suggestion_dropdown, viewGroup, false);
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
